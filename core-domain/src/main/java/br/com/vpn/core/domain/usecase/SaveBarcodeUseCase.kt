package br.com.vpn.core.domain.usecase

import br.com.vpn.core.domain.model.BarcodeScan
import br.com.vpn.core.domain.repository.BarcodeRepository

class SaveBarcodeUseCase(
    private val repository: BarcodeRepository
) {
    suspend operator fun invoke(scan: BarcodeScan) {
        repository.save(scan)
    }
}