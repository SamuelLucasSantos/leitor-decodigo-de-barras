package br.com.vpn.core.domain.usecase

import br.com.vpn.core.domain.model.BarcodeScan
import br.com.vpn.core.domain.repository.BarcodeRepository
import kotlinx.coroutines.flow.Flow

class ObserveHistoryUseCase(
    private val repository: BarcodeRepository
) {
    operator fun invoke(): Flow<List<BarcodeScan>> = repository.observeHistory()
}