package br.com.vpn.core.domain.usecase

import br.com.vpn.core.domain.repository.BarcodeRepository

class SyncPendingUseCase(
    private val repository: BarcodeRepository
) {
    suspend operator fun invoke() {
        repository.syncPending()
    }
}