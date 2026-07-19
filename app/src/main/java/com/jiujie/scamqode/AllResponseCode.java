package com.jiujie.scamqode;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AllResponseCode {

    public @interface GetResResponseCode {
        public static final int GET_DOWNLOAD_FILE_URL_FAIL = 10093;
        public static final int GET_DOWNLOAD_FILE_URL_SUCCESS = 10094;
        public static final int GET_DOWNLOAD_URL_FAIL = 10090;
        public static final int GET_DOWNLOAD_URL_SUCCESS = 10099;
    }

    public @interface GetTodayFeedResponseCode {
        public static final int GET_TODAY_FEED_FAIL = 10103;
        public static final int GET_TODAY_FEED_SUCCESS = 10101;
    }

    public @interface InAppPurchaseCode {
        public static final int GET_PRICE_SUCCESS = 20009;
        public static final int PURCHASE_API_ERROR = 20005;
        public static final int PURCHASE_CANCEL = 20004;
        public static final int PURCHASE_NOTHING = 20006;
        public static final int PURCHASE_NO_BELONGTO = 20007;
        public static final int PURCHASE_NULL = 20003;
        public static final int PURCHASE_PENDING = 20001;
        public static final int PURCHASE_SIGNED_ERROR = 20000;
        public static final int PURCHASE_SUCCESS = 20002;
    }

    public @interface IsMemberCode {
        public static final int ISM = 10006;
        public static final int NOTM = 0;
    }

    public @interface LoginResponseCode {
        public static final int AUTH_ERROR = 10100;
        public static final int DELETE_ACCOUNT_FAIL = 20300;
        public static final int DELETE_ACCOUNT_SUCCESS = 20301;
        public static final int FORGOT_PASSWORD_REQUEST_AUTH_FAIL = 10088;
        public static final int FORGOT_PASSWORD_REQUEST_CODE_EXPIRED = 10082;
        public static final int FORGOT_PASSWORD_REQUEST_FAIL = 10080;
        public static final int FORGOT_PASSWORD_REQUEST_SUCCESS = 10089;
        public static final int GET_VERIFIED_CODE_EMAIL_NOT_EXIST = 10072;
        public static final int GET_VERIFIED_CODE_FAIL = 10070;
        public static final int GET_VERIFIED_CODE_SUCCESS = 10073;
        public static final int LOGIN_FAIL = 10002;
        public static final int LOGIN_SUCCESS = 10007;
        public static final int LOGOUT_FAIL = 10031;
        public static final int LOGOUT_SUCCESS = 10033;
        public static final int MODIFY_CLOCKINDATA_FAIL = 10090;
        public static final int MODIFY_CLOCKINDATA_SUCCESS = 10091;
        public static final int MODIFY_EMAIL_EXIST = 10057;
        public static final int MODIFY_EMAIL_FAIL = 10051;
        public static final int MODIFY_EMAIL_SUCCESS = 10055;
        public static final int MODIFY_PASSWORD_ERROR = 10062;
        public static final int MODIFY_PASSWORD_FAIL = 10064;
        public static final int MODIFY_PASSWORD_SUCCESS = 10061;
        public static final int MODIFY_USERNAME_FAIL = 10040;
        public static final int MODIFY_USERNAME_SUCCESS = 10041;
        public static final int POST_SYSTEM_INFO_FAIL = 20200;
        public static final int POST_SYSTEM_INFO_SUCCESS = 20201;
        public static final int QUERY_CLOCKINDATA_FAIL = 10110;
        public static final int QUERY_CLOCKINDATA_SUCCESS = 10111;
        public static final int RECONNECT_ERROR = 10003;
        public static final int RECONNECT_SUCCESS = 10008;
        public static final int REGISTER_EMAIL_EXIST = 10021;
        public static final int REGISTER_FAIL = 10020;
        public static final int REGISTER_SUCCESS = 10023;
    }
}
