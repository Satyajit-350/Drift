package com.finance.drift.presentation.ui.auth

import com.finance.drift.domain.auth.PasswordStrength
import com.finance.drift.domain.auth.SessionRepository
import com.finance.drift.domain.auth.isValidEmail
import com.finance.drift.presentation.navigation.auth.AuthRoute
import com.finance.drift.presentation.navigation.auth.selectTab
import com.finance.drift.presentation.ui.auth.state.AuthFieldError
import com.finance.drift.presentation.ui.auth.state.AuthNotice
import com.finance.drift.presentation.ui.auth.state.AuthTab
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.*
import kotlin.test.*

@OptIn(ExperimentalCoroutinesApi::class)
class AuthTest {
    private class FakeSession(val fail: Boolean = false) : SessionRepository {
        var signIns = 0
        override val isSignedIn = MutableStateFlow(false)
        override suspend fun signIn() {
            signIns++
            if (fail) error("network")
            isSignedIn.value = true
        }
        override suspend fun signOut() { isSignedIn.value = false }
    }

    @BeforeTest fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())
    @AfterTest fun tearDown() = Dispatchers.resetMain()

    @Test fun errorsStayHiddenUntilSubmitAndBlockTheSession() {
        val session = FakeSession()
        val model = AuthViewModel(session)
        model.setEmail("not-an-email")
        assertTrue(model.state.value.visibleErrors(AuthTab.SignIn).isEmpty)

        model.signIn()
        val errors = model.state.value.visibleErrors(AuthTab.SignIn)
        assertEquals(AuthFieldError.InvalidEmail, errors.email)
        assertEquals(AuthFieldError.Required, errors.password)
        assertEquals(0, session.signIns)
        assertTrue(model.state.value.visibleErrors(AuthTab.SignUp).isEmpty, "sign-up errors stay hidden")
    }

    @Test fun signUpNeedsNameAcceptablePasswordAndTerms() {
        val session = FakeSession()
        val model = AuthViewModel(session)
        model.setEmail("arjun@spend.app")
        model.setPassword("short")
        model.signUp()
        val errors = model.state.value.visibleErrors(AuthTab.SignUp)
        assertEquals(AuthFieldError.Required, errors.fullName)
        assertEquals(AuthFieldError.WeakPassword, errors.password)
        assertTrue(errors.terms)

        model.setFullName("Arjun Verma")
        model.setPassword("Drift2026!x")
        model.setAcceptedTerms(true)
        model.signUp()
        assertEquals(1, session.signIns)
        assertTrue(session.isSignedIn.value)
        assertTrue(model.state.value.isSubmitting)
    }

    @Test fun failedSessionReEnablesTheForm() {
        val model = AuthViewModel(FakeSession(fail = true))
        model.setEmail("arjun@spend.app")
        model.setPassword("anything")
        model.signIn()
        assertFalse(model.state.value.isSubmitting)
        assertEquals(AuthNotice.Failed, model.state.value.notice)
        model.setPassword("again")
        assertNull(model.state.value.notice)
    }

    @Test fun passwordStrengthAndEmailRules() {
        assertEquals(PasswordStrength.Empty, PasswordStrength.of(""))
        assertEquals(PasswordStrength.Weak, PasswordStrength.of("Ab1!"))
        assertEquals(PasswordStrength.Fair, PasswordStrength.of("abcdefg1"))
        assertEquals(PasswordStrength.Strong, PasswordStrength.of("Abcdefg12"))
        assertEquals(PasswordStrength.VeryStrong, PasswordStrength.of("Abcdefg12!"))
        assertTrue(isValidEmail(" arjun@spend.app "))
        assertFalse(isValidEmail("arjun@spend"))
    }

    @Test fun tabsPushAndPopSignUp() {
        val stack = mutableListOf<AuthRoute>(AuthRoute.Login)
        stack.selectTab(AuthTab.SignUp)
        stack.selectTab(AuthTab.SignUp)
        assertEquals(listOf<AuthRoute>(AuthRoute.Login, AuthRoute.SignUp), stack)
        stack.selectTab(AuthTab.SignIn)
        assertEquals(listOf<AuthRoute>(AuthRoute.Login), stack)
    }
}
