package com.kernal.demo.base.bean

class FeeRateBean(
    val chargeBegin: String,
    val chargeEnd: String,
    val chargeType: Int,
    val dateType: Int,
    val phases: List<Phase>
)

data class Phase(
    val duration: Int,
    val phase: Int,
    val price: Int,
    val rateDesc: String,
    val vehicleType: Int
)