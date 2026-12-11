package com.kernal.demo.base.arouter

/**
 * Created by huy  on 2022/8/4.
 */
object ARouterMap {
    const val LOG_UPLOAD = "/G0_app/log"

    const val MAIN = "/G0_app/main"

    const val LOGIN = "/G0_app/login"

    const val LOGIN_INFO = "loginInfo"

    const val RESET_PW = "/G0_app/resetPw"
    const val RESET_PW_ACCOUNT = "account"

    const val PARKING_SPACE = "/G0_app/parkingSpace"
    const val ORDER_NO = "orderNo"
    const val CAR_LICENSE = "carLicense"
    const val CAR_COLOR = "carColor"

    const val PREVIEW_IMAGE = "/G0_app/previewImg"
    const val IMG_INDEX = "imgIndex"
    const val IMG_LIST = "imgList"

    const val PIC = "/G0_app/pic"
    const val PIC_ORDER_NO = "orderNo"

    const val PREPAID = "/G0_app/prepaid"
    const val PREPAID_MIN_AMOUNT = "minAmount"
    const val PREPAID_CARLICENSE = "carLicense"
    const val PREPAID_PARKING_NO = "parkingNo"
    const val PREPAID_ORDER_NO = "orderNo"
    const val PREPAID_CAR_COLOR = "carColor"

    const val ORDER_INFO = "/G0_app/orderInfo"
    const val ORDER_INFO_ORDER_NO = "orderNo"
    const val ORDER_INFO_CARLICENSE ="carLicense"

    const val ABNORMAL_REPORT = "/G0_app/abnormalReport"
    const val ABNORMAL_PARKING_NO = "parkingNo"
    const val ABNORMAL_CARLICENSE = "carLicense"
    const val ABNORMAL_CAR_COLOR = "carColor"

    const val ABNORMAL_HELP = "/G0_app/abnormalHelp"

    const val SCAN_PLATE = "/G0_app/scanPlate"

    const val ADMISSION_TAKE_PHOTO = "/G0_app/admissionTakePhoto"
    const val ADMISSION_TAKE_PHOTO_PARKING_NO = "parkingNo"
    const val ADMISSION_TAKE_PHOTO_PARKING_AMOUNT = "parkingAmount"

    const val DATA_PRINT = "/G0_app/dataPrint"
    const val DATA_PRINT_LOGIN_NAME = "loginName"

    const val MINE = "/G0_app/mine"
    const val MINE_BLUE_PRINT = "mineBluePrint"

    const val BASE_INFO = "/G0_app/baseInfo"

    const val FEE_RATE = "/G0_app/feeRate"

    const val INCOME_COUNTING = "/G0_app/incomeCounting"

    const val ORDER_MAIN = "/G0_app/orderMain"

    const val TRANSACTION_INQUIRY = "/G0_app/transactionInquiry"

    const val DEBT_COLLECTION = "/G0_app/debtCollection"
    const val DEBT_CAR_LICENSE = "carLicense"
    const val DEBT_CAR_CARCOLOR = "carColor"

    const val DEBT_ORDER_DETAIL = "/G0_app/debtOrderDetail"
    const val DEBT_ORDER = "debtOrder"

    const val ORDER_INQUIRY = "/G0_app/orderInquiry"

    const val ORDER_DETAIL = "/G0_app/orderDetail"
    const val ORDER = "order"

    const val TRANSACTION_RECORD = "/G0_app/transactionRecord"
    const val TRANSACTION_RECORD_ORDER_NO = "orderNo"
    const val TRANSACTION_RECORD_CARLICENSE = "carLicense"

    const val URGE_LIST = "/ipms_app/urgeList"

    const val URGE_DETAIL = "/ipms_app/urgeDetail"
    const val URGE = "urge"

    const val URGE_RECORD_UPLOAD = "/ipms_app/urgeRecordUpload"

    const val FREE_PARK_DETAIL = "/ipms_app/freeParkDetail"
    const val FREE_PARK_CARLICENSE = "carLicense"
    const val FREE_PARK_BUSINESS_ID = "businessId"
    const val FREE_PARK_CAR_COLOR = "carColor"

    class common {
        companion object {

        }
    }
}