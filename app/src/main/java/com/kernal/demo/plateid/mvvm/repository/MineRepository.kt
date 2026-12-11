package com.kernal.demo.plateid.mvvm.repository

import com.blankj.utilcode.util.EncryptUtils
import com.kernal.demo.base.base.mvvm.BaseRepository
import com.kernal.demo.base.bean.FeeRateBean
import com.kernal.demo.base.bean.HttpWrapper
import com.kernal.demo.base.bean.HttpWrapper2
import com.kernal.demo.base.bean.IncomeCountingBean
import com.kernal.demo.base.bean.UpdateBean
import com.kernal.demo.base.util.Constant

class MineRepository : BaseRepository() {
    /**
     * 版本更新查询
     */
    suspend fun checkUpdate(param: @JvmSuppressWildcards Map<String, Any?>): HttpWrapper<UpdateBean> {
        return mRTServer.checkUpdate(param)
    }

    /**
     * 营收打印
     */
    suspend fun incomeCounting(param: @JvmSuppressWildcards Map<String, Any?>): HttpWrapper<IncomeCountingBean> {
        return mRTServer.incomeCounting(param)
    }

    /**
     * 费率
     */
    suspend fun feeRate(roadId: String, appid: String, password: String): HttpWrapper2<List<FeeRateBean>> {
        val nonce = EncryptUtils.encryptMD5ToString(Math.random().toString()).lowercase()
        val curTime = (System.currentTimeMillis() / 1000).toString()
        val checkSum = EncryptUtils.encryptSHA1ToString(password + nonce + curTime).lowercase()
        val options: Map<String, String> = mapOf(
            "nonce" to nonce,
            "curTime" to curTime,
            "checkSum" to checkSum,
            "appId" to appid
        )
        val fullUrl = "http://roadparking.jtcx.sh.cn/service/parking/config/chargerate/" + roadId
        return mRTServer.feeRate(fullUrl, options)
    }

    /**
     * 上传经纬度
     */
    suspend fun locationUpload(param: @JvmSuppressWildcards Map<String, Any?>): HttpWrapper<Any> {
        return mRTServer.locationUpload(param)
    }
}