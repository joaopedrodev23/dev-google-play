package com.joaop.renda.mei.financeiro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joaop.renda.mei.financeiro.data.db.entities.TransactionEntity
import com.joaop.renda.mei.financeiro.data.repository.CategoryRepository
import com.joaop.renda.mei.financeiro.data.repository.TransactionRepository
import com.joaop.renda.mei.financeiro.domain.TransactionType
import com.joaop.renda.mei.financeiro.domain.usecase.AddTransactionUseCase
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddEditTransactionViewModel(
    private val addTransactionUseCase: AddTransactionUseCase,
    private val transactionRepository: TransactionRepository,
    private val categoryRepository: CategoryRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(AddEditUiState())
    val uiState: StateFlow<AddEditUiState> = _uiState

    val categories: StateFlow<List<String>> = categoryRepository.observeAll()
        .map { list -> list.map { it.name } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private var initialized = false

    fun initialize(transactionId: Long, initialType: TransactionType) {
        if (initialized) return
        initialized = true

        viewModelScope.launch {
            categoryRepository.insertDefaultsIfEmpty()
        }

        if (transactionId <= 0L) {
            _uiState.update { it.copy(type = initialType) }
            return
        }

        viewModelScope.launch {
            val existing = transactionRepository.getById(transactionId) ?: return@launch
            _uiState.update {
                it.copy(
                    id = existing.id,
                    type = existing.type,
                    amountText = formatAmount(existing.amountCents),
                    dateText = existing.date.toString(),
                    category = existing.category.orEmpty(),
                    description = existing.description.orEmpty()
                )
            }
        }
    }

    fun updateType(type: TransactionType) {
        _uiState.update { it.copy(type = type) }
    }

    fun updateAmount(text: String) {
        _uiState.update { it.copy(amountText = text, errorMessage = null) }
    }

    fun updateDate(text: String) {
        _uiState.update { it.copy(dateText = text, errorMessage = null) }
    }

    fun updateCategory(text: String) {
        _uiState.update { it.copy(category = text) }
    }

    fun updateDescription(text: String) {
        _uiState.update { it.copy(description = text) }
    }

    fun save(onSaved: () -> Unit) {
        val current = _uiState.value
        val amountCents = parseAmountToCents(current.amountText)
        if (amountCents == null || amountCents <= 0L) {
            _uiState.update { it.copy(errorMessage = "Informe um valor válido.") }
            return
        }

        val date = runCatching { LocalDate.parse(current.dateText) }.getOrNull()
        if (date == null) {
            _uiState.update { it.copy(errorMessage = "Data inválida. Use AAAA-MM-DD.") }
            return
        }

        val category = if (current.type == TransactionType.EXPENSE) {
            current.category.trim().ifEmpty { null }
        } else {
            null
        }

        val description = current.description.trim().ifEmpty { null }

        val entity = TransactionEntity(
            id = current.id ?: 0L,
            type = current.type,
            amountCents = amountCents,
            date = date,
            category = category,
            description = description
        )

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            addTransactionUseCase(entity)
            _uiState.update { it.copy(isSaving = false) }
            onSaved()
        }
    }

    private fun parseAmountToCents(input: String): Long? {
        val normalized = input.trim().replace(".", "").replace(',', '.')
        val parsed = normalized.toBigDecimalOrNull() ?: return null
        return parsed.setScale(2, RoundingMode.HALF_UP)
            .movePointRight(2)
            .toLong()
    }

    private fun formatAmount(amountCents: Long): String {
        val value = BigDecimal(amountCents).movePointLeft(2)
        return value.setScale(2, RoundingMode.HALF_UP).toPlainString()
    }
}

data class AddEditUiState(
    val id: Long? = null,
    val type: TransactionType = TransactionType.INCOME,
    val amountText: String = "",
    val dateText: String = LocalDate.now().toString(),
    val category: String = "",
    val description: String = "",
    val isSaving: Boolean = false,
    val errorMessage: String? = null
)

