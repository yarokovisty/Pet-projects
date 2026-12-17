package org.yarokovisty.shift_pizza.feature.auth.login.presentation.viewmodel

import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import org.yarokovisty.shift_pizza.component.presentation.BaseViewModel
import org.yarokovisty.shift_pizza.feature.auth.login.domain.entity.Phone
import org.yarokovisty.shift_pizza.feature.auth.login.domain.repository.AuthRepository
import org.yarokovisty.shift_pizza.feature.auth.login.domain.repository.OtpRepository
import org.yarokovisty.shift_pizza.feature.auth.login.domain.usecase.StartCountDownUseCase
import org.yarokovisty.shift_pizza.feature.auth.login.domain.validation.validator.OtpValidator
import org.yarokovisty.shift_pizza.feature.auth.login.domain.validation.validator.PhoneValidator
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.intent.LoginIntent
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.LoginState
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.closePhoneEnterErrorDialog
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.finishOtpTimer
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.inputPhoneNumber
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.getPhoneEnter
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.getOtpEnter
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.getPhoneFieldInvalid
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.inputOtpCode
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.setLoadingOtpCode
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.showPhoneEnterErrorDialog
import org.yarokovisty.shift_pizza.feature.auth.login.presentation.state.tickOtpTimer
import org.yarokovisty.shift_pizza.util.validation.validated.fold
import org.yarokovisty.shift_pizza.util.validation.validated.isValid

internal class LoginViewModel(
    private val authRepository: AuthRepository,
    private val otpRepository: OtpRepository,
    private val startCountDownUseCase: StartCountDownUseCase,
    private val phoneValidator: PhoneValidator,
    private val otpValidator: OtpValidator,
) : BaseViewModel<LoginState, LoginIntent, Nothing>(getPhoneEnter()) {

    private var otpRetryTimerJob: Job? = null

    override fun onIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.ChangePhoneNumber -> changePhoneNumber(intent.phoneNumber)
            LoginIntent.RequestOtpCode -> validatePhone()
            LoginIntent.ClosePhoneEnterErrorDialog -> closePhoneEnterErrorDialog()
            is LoginIntent.ChangeOtpCode -> changeOtpCode(intent.code)
            LoginIntent.SignIn -> sign()
        }
    }

    private fun changePhoneNumber(phoneNumber: String) {
        updateState { inputPhoneNumber(phoneNumber) }
    }

    private fun validatePhone() {
        val currentState = stateValue as LoginState.PhoneEnter
        val phone = currentState.phoneInput.phone

        phoneValidator.validate(phone)
            .fold(
                onValid = {
                    requestOtpCode(phone)
                },
                onInvalid = { error ->
                    updateState { getPhoneFieldInvalid(error) }
                }
            )
    }

    private fun requestOtpCode(phone: Phone) {
        updateState { setLoadingOtpCode() }

        launchTrying {
            val expireTime = otpRepository.create(phone.fullNumber)

            updateState { getOtpEnter(phone, expireTime) }

            startOtpRetryTimer(expireTime)
        } handle {
            updateState { showPhoneEnterErrorDialog() }
        }
    }

    private fun startOtpRetryTimer(expireTime: Long) {
        otpRetryTimerJob?.cancel()
        otpRetryTimerJob = startCountDownUseCase(expireTime)
            .onEach { time ->
                updateState { tickOtpTimer(time) }
            }
            .onCompletion {
                updateState { finishOtpTimer() }
            }
            .launchIn(scope)
    }

    private fun closePhoneEnterErrorDialog() {
        updateState { this.closePhoneEnterErrorDialog() }
    }

    private fun changeOtpCode(code: String) {
        val buttonEnabled = otpValidator.validate(code).isValid()

        updateState { inputOtpCode(code, buttonEnabled) }
    }

    private fun sign() {
        val currentState = stateValue as LoginState.OtpEnter
        val phoneNumber = currentState.phone.fullNumber
        val otpCode = currentState.code

        launchTrying {
            authRepository.signIn(phoneNumber, otpCode)
        } handle {
            // TODO добавить обработку ошибок
        }
    }
}
