package com.kernal.demo.base.bean

class FeeRateDisplayBean(
    val dateType: Int,
    val dayBegin: String = "08:00",
    val dayEnd: String = "19:30",
    val oneHourPrice: String = "2.5元/15分钟",
    val twoHourPrice: String = "3.0元/15分钟",
    val overTwoHourPrice: String = "3.5元/15分钟",
    val nightBegin: String = "19:30",
    val nightEnd: String = "07:00",
    val nightDesc: String = "夜间：1.5元/15分钟，封顶8元/次"
) {
}