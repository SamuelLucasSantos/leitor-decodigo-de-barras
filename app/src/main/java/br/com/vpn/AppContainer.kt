package br.com.vpn

import br.com.vpn.core.data.InMemoryBarcodeRepository
import br.com.vpn.core.domain.repository.BarcodeRepository
import br.com.vpn.core.domain.usecase.ObserveHistoryUseCase
import br.com.vpn.core.domain.usecase.SaveBarcodeUseCase
import br.com.vpn.core.domain.usecase.SyncPendingUseCase

class AppContainer {
    private val repository: BarcodeRepository = InMemoryBarcodeRepository()

    val saveBarcodeUseCase = SaveBarcodeUseCase(repository)
    val observeHistoryUseCase = ObserveHistoryUseCase(repository)
    val syncPendingUseCase = SyncPendingUseCase(repository)
}