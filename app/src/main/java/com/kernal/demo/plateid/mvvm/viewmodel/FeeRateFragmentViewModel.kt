package com.kernal.demo.plateid.mvvm.viewmodel

import androidx.lifecycle.MutableLiveData
import com.kernal.demo.base.base.mvvm.BaseViewModel
import com.kernal.demo.base.base.mvvm.ErrorMessage
import com.kernal.demo.base.bean.FeeRateBean
import com.kernal.demo.plateid.mvvm.repository.MineRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FeeRateFragmentViewModel : BaseViewModel() {

    val mMineRepository by lazy {
        MineRepository()
    }
    val feeRateLiveData = MutableLiveData<List<FeeRateBean>>()

    fun feeRate(roadId: String, appid: String, password: String) {
        launch {
            val response = withContext(Dispatchers.IO) {
                mMineRepository.feeRate(roadId, appid, password)
            }
            executeResponse(response, {
                feeRateLiveData.value = response.data
            }, {
                traverseErrorMsg(ErrorMessage(msg = response.message, code = response.code, api = "feeRate"))
            })
        }
    }
}