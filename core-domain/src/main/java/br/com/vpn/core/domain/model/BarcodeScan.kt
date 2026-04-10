package br.com.vpn.core.domain.model

import java.time.Instant

data class BarcodeScan(
    val value: BarcodeValue,
    val scannedAt: Instant
)