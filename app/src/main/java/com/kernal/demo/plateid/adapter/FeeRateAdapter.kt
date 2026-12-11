package com.kernal.demo.plateid.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import com.blankj.utilcode.util.ScreenUtils
import com.blankj.utilcode.util.SizeUtils
import com.kernal.demo.base.adapter.BaseBindingAdapter
import com.kernal.demo.base.adapter.VBViewHolder
import com.kernal.demo.base.bean.FeeRateDisplayBean
import com.kernal.demo.base.ext.gone
import com.kernal.demo.base.ext.show
import com.kernal.demo.plateid.databinding.ItemFeeRateBinding

class FeeRateAdapter(data: MutableList<FeeRateDisplayBean>? = null) : BaseBindingAdapter<FeeRateDisplayBean, ItemFeeRateBinding>(data) {
    @SuppressLint("SetTextI18n")
    override fun convert(holder: VBViewHolder<ItemFeeRateBinding>, item: FeeRateDisplayBean) {
        when (item.dateType) {
            1 -> {
                holder.vb.tvTitle.text = "工作日标准"
            }

            2 -> {
                holder.vb.tvTitle.text = "周末标准"
            }

            3 -> {
                holder.vb.tvTitle.text = "节假日标准"
            }
        }
        // 白天时段
        if (item.dayBegin.isNotEmpty()) {
            holder.vb.rtvDay.show()
            holder.vb.llDay1.show()
            holder.vb.llDay2.show()
            holder.vb.viewLiner.show()
            holder.vb.viewLiner2.show()
            holder.vb.viewLinerC.show()
            holder.vb.rtvDayTimeRange.text = "${item.dayBegin} 至 ${item.dayEnd}"
            // 白天三档价格
            holder.vb.tvOneHourPrice.text = item.oneHourPrice
            holder.vb.tvTwoHourPrice.text = item.twoHourPrice
            if (item.overTwoHourPrice.isNullOrEmpty()) {
                holder.vb.viewLiner1.gone()
                holder.vb.viewLiner3.gone()
                holder.vb.tvOverTwoHour.gone()
                holder.vb.tvOverTwoHourPrice.gone()
                holder.vb.tvTwoHour.text = "1小时以上"
            } else {
                holder.vb.viewLiner1.show()
                holder.vb.viewLiner3.show()
                holder.vb.tvOverTwoHour.show()
                holder.vb.tvOverTwoHourPrice.show()
                holder.vb.tvTwoHour.text = "1小时-2小时"
            }
            holder.vb.tvOverTwoHourPrice.text = item.overTwoHourPrice
        } else {
            holder.vb.rtvDay.gone()
            holder.vb.llDay1.gone()
            holder.vb.llDay2.gone()
            holder.vb.viewLiner.gone()
            holder.vb.viewLiner2.gone()
            holder.vb.viewLinerC.gone()
        }
        // 时间格式化
        fun fmtTime(s: String): String {
            if (s.length < 4) return s
            return "${s.take(2)}:${s.takeLast(2)}"
        }

        // 夜间
        if (item.nightBegin.isNotEmpty()) {
            holder.vb.rtvNight.show()
            holder.vb.rtvNightTimeRange.show()
            holder.vb.tvNightPrice.show()
            holder.vb.viewLiner4.show()
            val nightTimeText = if (item.nightBegin > item.nightEnd) {
                "${fmtTime(item.nightBegin)} 至次日 ${fmtTime(item.nightEnd)}"
            } else {
                "${fmtTime(item.nightBegin)} 至 ${fmtTime(item.nightEnd)}"
            }
            holder.vb.rtvNightTimeRange.text = nightTimeText
            holder.vb.tvNightPrice.text = item.nightDesc
        } else {
            holder.vb.rtvNight.gone()
            holder.vb.rtvNightTimeRange.gone()
            holder.vb.tvNightPrice.gone()
            holder.vb.viewLiner4.gone()
        }
    }

    override fun createViewBinding(inflater: LayoutInflater, parent: ViewGroup): ItemFeeRateBinding {
        val binding = ItemFeeRateBinding.inflate(inflater)
        binding.rllFeeRate.layoutParams.width = ScreenUtils.getScreenWidth() - SizeUtils.dp2px(26f)
        binding.rllFeeRate.requestLayout()
        return binding
    }
}