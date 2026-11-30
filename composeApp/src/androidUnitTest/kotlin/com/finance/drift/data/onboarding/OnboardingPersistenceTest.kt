package com.finance.drift.data.onboarding

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.finance.drift.data.onboarding.PreferencesOnboardingRepository
import com.finance.drift.domain.onboarding.OnboardingSetup
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import java.io.File
import kotlin.test.*

class OnboardingPersistenceTest {
    @Test fun completionAndPreferencesSurviveReopeningStore() = runTest {
        val file = File.createTempFile("onboarding-test", ".preferences_pb")
        file.delete()
        val expected = OnboardingSetup(150_000, "INR", false, false, true)
        val firstScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val secondScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        try {
            val first = PreferencesOnboardingRepository(PreferenceDataStoreFactory.create(scope = firstScope) { file })
            assertNull(first.completedSetup.first())
            first.complete(expected)
            assertEquals(expected, first.completedSetup.first())
            firstScope.coroutineContext.job.cancelAndJoin()
            val reopened = PreferencesOnboardingRepository(PreferenceDataStoreFactory.create(scope = secondScope) { file })
            assertEquals(expected, reopened.completedSetup.first())
        } finally {
            firstScope.coroutineContext.job.cancelAndJoin()
            secondScope.coroutineContext.job.cancelAndJoin()
            file.delete()
        }
    }
}
