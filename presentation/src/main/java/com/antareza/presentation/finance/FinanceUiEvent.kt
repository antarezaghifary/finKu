package com.antareza.presentation.finance

sealed class FinanceUiEvent {
    data class ShowToast(val message: String) : FinanceUiEvent()
    object NavigateToDetails : FinanceUiEvent()
}