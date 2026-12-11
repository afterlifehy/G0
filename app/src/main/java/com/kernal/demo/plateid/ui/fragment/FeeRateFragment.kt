package com.kernal.demo.plateid.ui.fragment

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewbinding.ViewBinding
import com.alibaba.fastjson.JSONObject
import com.kernal.demo.base.BaseApplication
import com.kernal.demo.base.bean.FeeRateBean
import com.kernal.demo.base.bean.FeeRateDisplayBean
import com.kernal.demo.base.ext.gone
import com.kernal.demo.base.ext.show
import com.kernal.demo.base.util.Constant
import com.kernal.demo.base.util.ToastUtil
import com.kernal.demo.base.viewbase.VbBaseFragment
import com.kernal.demo.common.realm.RealmUtil
import com.kernal.demo.plateid.adapter.FeeRateAdapter
import com.kernal.demo.plateid.databinding.FragmentFeeRateBinding
import com.kernal.demo.plateid.mvvm.viewmodel.FeeRateFragmentViewModel

class FeeRateFragment : VbBaseFragment<FeeRateFragmentViewModel, FragmentFeeRateBinding>() {
    var feeRateAdapter: FeeRateAdapter? = null
    var feeRateList: MutableList<FeeRateBean> = ArrayList()
    var feeRateDisplayList: MutableList<FeeRateDisplayBean> = ArrayList()
    var streetNo = ""
    override fun initView() {
        streetNo = arguments?.getString("streetNo").toString()

        binding.rvFeeRate.setHasFixedSize(true)
        binding.rvFeeRate.layoutManager = LinearLayoutManager(BaseApplication.instance())
        feeRateAdapter = FeeRateAdapter(feeRateDisplayList)
        binding.rvFeeRate.adapter = feeRateAdapter
    }

    override fun initData() {
        showProgressDialog()
        mViewModel.feeRate(streetNo, Constant.APP_ID, Constant.PASSWORD)
    }

    override fun initListener() {
    }

    override fun startObserve() {
        super.startObserve()
        mViewModel.apply {
            feeRateLiveData.observe(this@FeeRateFragment) {
                dismissProgressDialog()
                if (it.isNotEmpty()) {
                    binding.noData.gone()
                    binding.rvFeeRate.show()
                    feeRateList = it as MutableList<FeeRateBean>
                    feeRateDisplayList = convertFeeRateList(feeRateList) as MutableList<FeeRateDisplayBean>
                    feeRateAdapter?.setList(feeRateDisplayList)
                } else {
                    binding.noData.show()
                    binding.rvFeeRate.gone()
                }
            }
            errMsg.observe(this@FeeRateFragment) {
                dismissProgressDialog()
                ToastUtil.showBottomToast(it.msg)
            }
            mException.observe(this@FeeRateFragment) {
                dismissProgressDialog()
                ToastUtil.showBottomToast(it.message)
            }
        }
    }

    fun convertFeeRateList(source: List<FeeRateBean>): List<FeeRateDisplayBean> {
        val groupMap = source.groupBy { it.dateType }
        val result = mutableListOf<FeeRateDisplayBean>()

        groupMap.forEach { (dateType, list) ->
            val dayBean = list.firstOrNull { it.chargeType == 1 }
            val nightBean = list.firstOrNull { it.chargeType == 2 }

            // 白天三档价格，默认 null
            var price1: Int? = null // 1小时内
            var price2: Int? = null // 1小时后 / 1-2h
            var price3: Int? = null // 2小时以上

            if (dayBean != null) {
                val phaseList = dayBean.phases
                for (p in phaseList) {
                    val desc = p.rateDesc
                    when {
                        "1小时内" in desc -> {
                            if (price1 == null) price1 = p.price
                        }

                        "2小时后" in desc -> {
                            if (price3 == null) price3 = p.price
                        }

                        "1小时后" in desc -> {
                            if (price2 == null) price2 = p.price
                        }
                    }
                }
            }

            // 时间格式化
            fun fmtTime(s: String?): String {
                s ?: return ""
                if (s.length < 4) return s
                return "${s.take(2)}:${s.takeLast(2)}"
            }

            result.add(
                FeeRateDisplayBean(
                    dateType = dateType,
                    dayBegin = fmtTime(dayBean?.chargeBegin),
                    dayEnd = fmtTime(dayBean?.chargeEnd),
                    oneHourPrice = toPriceStr(price1).toString(),
                    twoHourPrice = toPriceStr(price2).toString(),
                    overTwoHourPrice = toPriceStr(price3).orEmpty(),
                    nightBegin = fmtTime(nightBean?.chargeBegin),
                    nightEnd = fmtTime(nightBean?.chargeEnd),
                    nightDesc = nightBean?.phases?.firstOrNull()?.rateDesc ?: ""
                )
            )
        }
        return result
    }

    // 转成展示文本；null 代表不存在该档位，后续 adapter 控制显示/隐藏
    fun toPriceStr(price: Int?): String? {
        return price?.let { "%.1f元/15分钟".format(it / 100.0) }
    }

    override fun providerVMClass(): Class<FeeRateFragmentViewModel> {
        return FeeRateFragmentViewModel::class.java
    }

    override fun getVbBindingView(): ViewBinding {
        return FragmentFeeRateBinding.inflate(layoutInflater)
    }
}