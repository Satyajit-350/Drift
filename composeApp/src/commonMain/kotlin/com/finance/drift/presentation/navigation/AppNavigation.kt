package com.finance.drift.presentation.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.finance.drift.presentation.navigation.auth.AuthNavigation
import com.finance.drift.presentation.navigation.main.MainNavigation
import com.finance.drift.presentation.ui.onboarding.OnboardingRoute
import drift.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AppNavigation(model: AppViewModel = koinViewModel()) {
    //collect the destination from viewmodel
    val destination by model.destination.collectAsStateWithLifecycle()

    //navigation 3 main component starts here
    // Conditional navigation: saved state picks the flow, and each change replaces the root,
    // so Back can never return to onboarding or login once they are finished.
    NavDisplay(
        backStack = listOf(destination),
        onBack = {}, //does nothing as of now as we are maintaining only single screen
        entryDecorators = listOf(
            //gives each entry its own saved UI state, so things like rememberSaveable values and scroll positions survive rotation,
            rememberSaveableStateHolderNavEntryDecorator(),
            //gives each entry its own ViewModel store.
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = { route -> // this turns keys to screen
            NavEntry(route) {//creates the entry
                when (route) {
                    AppDestination.Onboarding -> OnboardingRoute()
                    AppDestination.Auth -> AuthNavigation()
                    AppDestination.Main -> MainNavigation()
                    AppDestination.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                    AppDestination.LoadError -> Column(
                        Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(stringResource(Res.string.ob_load_error))
                        Button(onClick = model::retry) { Text(stringResource(Res.string.ob_retry)) }
                    }
                }
            }
        },
    )
}
