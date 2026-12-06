package com.finance.drift.presentation.ui.auth

import com.finance.drift.domain.auth.PasswordStrength
import com.finance.drift.domain.auth.isValidEmail
import com.finance.drift.domain.auth.usecase.SendPasswordResetUseCase
import com.finance.drift.domain.auth.usecase.SignInUseCase
import com.finance.drift.domain.auth.usecase.SignUpUseCase
import com.finance.drift.domain.common.DomainError
import com.finance.drift.presentation.navigation.auth.AuthRoute
import com.finance.drift.presentation.navigation.auth.selectTab
import com.finance.drift.presentation.ui.auth.state.AuthFieldError
import com.finance.drift.presentation.ui.auth.state.AuthNotice
import com.finance.drift.presentation.ui.auth.state.AuthTab
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import com.finance.drift.testing.FakeAuth
import kotlinx.coroutines.test.*
import kotlin.test.*

@OptIn(ExperimentalCoroutinesApi::class)
class AuthTest {
    private fun viewModel(auth: FakeAuth) =
        AuthViewModel(SignInUseCase(auth), SignUpUseCase(auth), SendPasswordResetUseCase(auth))

    @BeforeTest fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())
    @AfterTest fun tearDown() = Dispatchers.resetMain()

    @Test fun errorsStayHiddenUntilSubmitAndBlockTheSession() {
        val auth = FakeAuth()
        val model = viewModel(auth)
        model.setEmail("not-an-email")
        assertTrue(model.state.value.visibleErrors(AuthTab.SignIn).isEmpty)

        model.signIn()
        val errors = model.state.value.visibleErrors(AuthTab.SignIn)
        assertEquals(AuthFieldError.InvalidEmail, errors.email)
        assertEquals(AuthFieldError.Required, errors.password)
        assertTrue(auth.signIns.isEmpty())
        assertTrue(model.state.value.visibleErrors(AuthTab.SignUp).isEmpty, "sign-up errors stay hidden")
    }

    @Test fun signUpNeedsNameAcceptablePasswordAndTerms() {
        val auth = FakeAuth()
        val model = viewModel(auth)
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
        assertEquals(listOf(Triple("Arjun Verma", "arjun@spend.app", "Drift2026!x")), auth.signUps)
        assertTrue(auth.isSignedIn.value)
        assertTrue(model.state.value.isSubmitting, "stays disabled until the root gate swaps to Main")
    }

    @Test fun signUpWithEmailConfirmationShowsTheNotice() {
        val model = viewModel(FakeAuth(confirmEmail = true))
        model.setFullName("Arjun Verma")
        model.setEmail("arjun@spend.app")
        model.setPassword("Drift2026!x")
        model.setAcceptedTerms(true)
        model.signUp()
        assertFalse(model.state.value.isSubmitting)
        assertEquals(AuthNotice.ConfirmEmailSent, model.state.value.notice)
    }

    @Test fun signInKeepsPasswordSpacesAndNormalisesEmail() {
        val auth = FakeAuth()
        val model = viewModel(auth)
        model.setEmail(" Arjun@Spend.app ")
        model.setPassword(" pass word ")
        model.signIn()
        assertEquals(listOf("arjun@spend.app" to " pass word "), auth.signIns)
    }

    @Test fun forgotPasswordNeedsAValidEmailAndReportsTheResult() {
        val auth = FakeAuth()
        val model = viewModel(auth)
        model.forgotPassword()
        assertEquals(AuthFieldError.Required, model.state.value.visibleErrors(AuthTab.SignIn).email)
        assertTrue(auth.resets.isEmpty())

        model.setEmail("arjun@spend.app")
        model.forgotPassword()
        assertEquals(listOf("arjun@spend.app"), auth.resets)
        assertEquals(AuthNotice.ResetEmailSent, model.state.value.notice)

        auth.failWith = DomainError.RateLimited
        model.forgotPassword()
        assertEquals(AuthNotice.Error(DomainError.RateLimited), model.state.value.notice)
        assertFalse(model.state.value.isSubmitting)
    }

    @Test fun failedSessionReEnablesTheForm() {
        val model = viewModel(FakeAuth(failWith = DomainError.Auth.InvalidCredentials))
        model.setEmail("arjun@spend.app")
        model.setPassword("anything")
        model.signIn()
        assertFalse(model.state.value.isSubmitting)
        assertEquals(AuthNotice.Error(DomainError.Auth.InvalidCredentials), model.state.value.notice)
        assertEquals("", model.state.value.password, "password is cleared after a failed attempt")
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
