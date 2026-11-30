package com.kernal.demo.base.bean

data class ParkingSpaceBean(
    var carColor: Int = 0,
    var carLicense: String = "",
    var hasPayed: String = "",
    var havePayMoney: String = "",
    var historyCount: Int = 0,
    var historySum: String = "",
    var orderNo: String = "",
    var parkingNo: String = "",
    var prepayEtime: String = "",
    var realtimeMoney: String = "",
    var startTime: String = "",
    var streetNo: String = "",
    var timeOut: String = "",
    var tradeNo: String = "",
    var orderType:String,
)