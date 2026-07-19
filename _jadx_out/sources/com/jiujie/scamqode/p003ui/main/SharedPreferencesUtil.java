package com.jiujie.scamqode.p003ui.main;

import android.content.Context;
import android.util.Log;
import com.jiujie.scamqode.aesrsautil.Base64;
import devliving.online.securedpreferencestore.DefaultRecoveryHandler;
import devliving.online.securedpreferencestore.SecuredPreferenceStore;
import java.io.UnsupportedEncodingException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SharedPreferencesUtil {
    private static final String ACU_POSITION = "ACU_POSITION";
    private static final String BACKGROUND_ID = "BACKGROUND_ID";
    private static final String CREATE_FIRST_DAY = "CREATE_FIRST_DAY";
    private static final String CREATE_FIRST_MONTH = "CREATE_FIRST_MONTH";
    private static final String CREATE_FIRST_YEAR = "CREATE_FIRST_YEAR";
    public static final String CURRENT_REPEAT_POSITION = "CURRENT_REPEAT_POSITION";
    private static final String CY_DB = "CY_DB";
    private static final String CY_QT = "CY_QT";
    private static final String CY_SALE = "CY_SALE";
    private static final String EV_DAY_PL_TIME = "EV_DAY_PL_TIME";
    private static final String FONTS_POSTION = "FONTS_POSTION";
    private static final String FONTS_SET = "FONTS_SET";
    private static final String FONTS_STYLE = "FONTS_STYLE";
    private static final String INIT_DATE = "INIT_DATE";
    public static final String INIT_IMG = "INIT_IMG";
    private static final String KEY_CATALOGUE_REWARDED = "KEY_CATALOGUE_REWARDED_";
    private static final String KEY_CLICK_LETTER_TIME = "KEY_CLICK_LETTER_TIME";
    private static final String KEY_CURRENT_SKU = "KEY_CURRENT_SKU";
    private static final String KEY_DONOT_SHOW_TRANSLATE = "KEY_DONOT_SHOW_TRANSLATE";
    private static final String KEY_DONOT_SHOW_TRANSLITERATE = "KEY_DONOT_SHOW_TRANSLITERATE";
    private static final String KEY_DONOT_SPEAK_TRANSLATE = "KEY_DONOT_SPEAK_TRANSLATE";
    private static final String KEY_EMAIL = "KEY_EMAIL";
    private static final String KEY_FIRST_IN_APP = "KEY_FIRST_IN_APP";
    private static final String KEY_ISDOWNLOAD_RES = "KEY_ISDOWNLOAD_RES_";
    private static final String KEY_IS_AGREE_PRIVACY = "KEY_IS_AGREE_PRIVACY";
    public static final String KEY_LANGUAGE = "KEY_LANGUAGE";
    private static final String KEY_LIFE_COUNT = "KEY_LIFE_COUNT";
    private static final String KEY_LIFE_LEFT_TIME = "KEY_LIFE_LEFT_TIME";
    private static final String KEY_LOGIN = "KEY_LOGIN";
    private static final String KEY_MEMBER = "KEY_MEMBER";
    private static final String KEY_MEMBER_EXPIRED_DATE = "KEY_MEMBER_EXPIRED_DATE";
    private static final String KEY_PDF_COUNT = "KEY_STROKE_SEARCH_COUNT";
    private static final String KEY_PERSONAL_RECORD = "KEY_PERSONAL_RECORD_";
    private static final String KEY_PLAYER_SPEED = "KEY_PLAYER_SPEED";
    private static final String KEY_PL_COUNT = "KEY_PL_COUNT";
    private static final String KEY_RATE = "KEY_RATE";
    private static final String KEY_RATE_TIME = "KEY_RATE_TIME";
    private static final String KEY_SEARCH_BTW_LEFT_TIME = "KEY_SEARCH_BTW_LEFT_TIME";
    private static final String KEY_SEARCH_LEFT_TIME = "KEY_SEARCH_LEFT_TIME";
    private static final String KEY_TOKEN = "KEY_TOKEN";
    private static final String KEY_USERID = "KEY_USERID";
    private static final String KEY_USERNAME = "KEY_USERNAME";
    private static final String KEY_UUID = "KEY_UUID";
    private static final String KEY_WRITING_PROCESS = "KEY_WRITING_PROCESS_";
    private static final String LAST_OFFSET = "LAST_OFFSET";
    private static final String LAST_POSITION = "LAST_POSITION";
    private static final String LEIJIXUEXI = "LEIJIXUEXI";
    private static final String LIANXUXUEXI = "LIANXUXUEXI";
    public static final String MONTH_REPEAT_CONTENT = "MONTH_REPEAT_CONTENT";
    private static final String MOOD_IMG_ID = "MOOD_IMG_ID";
    private static final String MT_DR = "MT_DR";
    private static final String MT_QT = "MT_QT";
    private static final String MY_DB = "MY_DB";
    private static final String MY_SALE = "MY_SALE";
    private static final String RATE_APP_EVERYDAY = "RATE_APP_EVERYDAY";
    public static final String REPEAT_CONTENT = "REPEAT_CONTENT";
    private static final String SELECT_DATE = "SELECT_DATE";
    private static final String SELECT_MONTH = "SELECT_MONTH";
    public static final String SP_PARAM_LAST_LAUNCH = "SP_PARAM_LAST_LAUNCH";
    private static final String TAG = "TAG";
    private static final String TAG_GROUP = "TAG_GROUP";
    private static final String THEME_STYLE = "THEME_STYLE";
    private static final String VIEW_POSITION = "VIEW_POSITION";
    public static final String WEEK_REPEAT_CONTENT = "WEEK_REPEAT_CONTENT";
    private static final String WEEK_SETTING_LAST_POSITION = "WEEK_SETTING_LAST_POSITION";
    private static final String WEEK_SETTING_POSITION = "WEEK_SETTING_POSITION";
    private static final String WIDGET_FONT = "WIDGET_FONT";
    private static SecuredPreferenceStore.Editor mEditor;
    private static SecuredPreferenceStore mPreferences;
    private static SharedPreferencesUtil mSharedPreferencesUtil;
    private static SecuredPreferenceStore prefStore;
    private final Context context;

    public SharedPreferencesUtil(Context context) {
        this.context = context.getApplicationContext();
        byte[] seedKey = new byte[0];
        try {
            seedKey = Base64.decode("esfas09f8as90f8").getBytes();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        try {
            SecuredPreferenceStore.init(context, "securedStore", "vss", seedKey, new DefaultRecoveryHandler());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        SecuredPreferenceStore sharedInstance = SecuredPreferenceStore.getSharedInstance();
        mPreferences = sharedInstance;
        mEditor = sharedInstance.edit();
    }

    public void clearAllData() {
    }

    public static SharedPreferencesUtil getInstance(Context context) {
        if (mSharedPreferencesUtil == null) {
            mSharedPreferencesUtil = new SharedPreferencesUtil(context);
        }
        return mSharedPreferencesUtil;
    }

    public boolean isAgreePrivacy() {
        return getBoolean(KEY_IS_AGREE_PRIVACY, false);
    }

    public void setAgreePrivacy(boolean value) {
        putBoolean(KEY_IS_AGREE_PRIVACY, value);
    }

    public void setRateCount(int lifeCount) {
        putInt(KEY_RATE_TIME, lifeCount);
    }

    public int getRateCount() {
        return getInt(KEY_RATE_TIME, 0);
    }

    public void setLetterClickCount(int lifeCount) {
        putInt(KEY_CLICK_LETTER_TIME, lifeCount);
    }

    public int getLetterClickCount() {
        return getInt(KEY_CLICK_LETTER_TIME, 0);
    }

    public void setKeyPersonalRecord(int second, int phrasesType, int index) {
        putInt(KEY_PERSONAL_RECORD + phrasesType + index, second);
    }

    public int getKeyPersonalRecord(int phrasesType, int index) {
        return getInt(KEY_PERSONAL_RECORD + phrasesType + index, 0);
    }

    public void setPlayerSpeed(float speed) {
        putFloat(KEY_PLAYER_SPEED, speed);
    }

    public float getPlayerSpeed() {
        return getFloat(KEY_PLAYER_SPEED, 1.0f);
    }

    public boolean isDontSpeakTranslate() {
        return getBoolean(KEY_DONOT_SPEAK_TRANSLATE, false);
    }

    public void setDontSpeakTranslate(boolean value) {
        putBoolean(KEY_DONOT_SPEAK_TRANSLATE, value);
    }

    public boolean isDontShowTranslate() {
        return getBoolean(KEY_DONOT_SHOW_TRANSLATE, false);
    }

    public void setDontShowTranslate(boolean value) {
        putBoolean(KEY_DONOT_SHOW_TRANSLATE, value);
    }

    public boolean isDontShowTransliterate() {
        return getBoolean(KEY_DONOT_SHOW_TRANSLITERATE, false);
    }

    public void setDontShowTransliterate(boolean value) {
        putBoolean(KEY_DONOT_SHOW_TRANSLITERATE, value);
    }

    public boolean isCatalogueRewarded(int index) {
        return getBoolean(KEY_CATALOGUE_REWARDED + index, false);
    }

    public void setCatalogueRewarded(boolean value, int index) {
        putBoolean(KEY_CATALOGUE_REWARDED + index, value);
    }

    public boolean isOriDownloaded(int index) {
        return getBoolean(KEY_ISDOWNLOAD_RES + index, false);
    }

    public void setOriDownloaded(boolean value, int index) {
        putBoolean(KEY_ISDOWNLOAD_RES + index, value);
    }

    public boolean isDownloaded(int index, String languageCode) {
        return getBoolean(KEY_ISDOWNLOAD_RES + languageCode + index, false);
    }

    public void setDownloaded(boolean value, int index, String languageCode) {
        putBoolean(KEY_ISDOWNLOAD_RES + languageCode + index, value);
    }

    public boolean isRate() {
        return getBoolean(KEY_RATE, false);
    }

    public void setRate(boolean value) {
        putBoolean(KEY_RATE, value);
    }

    public boolean isLogin() {
        return getBoolean(KEY_LOGIN, false);
    }

    public void setLogin(boolean value) {
        putBoolean(KEY_LOGIN, value);
    }

    public void setKeyWritingProcess(int phrasesType, int index, int process) {
        putInt(KEY_WRITING_PROCESS + phrasesType + index, process);
    }

    public int getKeyWritingProcess(int phrasesType, int index) {
        return getInt(KEY_WRITING_PROCESS + phrasesType + index, 0);
    }

    public boolean isMember() {
        return getBoolean(KEY_MEMBER, false);
    }

    public void setMember(boolean value) {
        putBoolean(KEY_MEMBER, value);
    }

    public String getExpiredDate() {
        return get(KEY_MEMBER_EXPIRED_DATE);
    }

    public void setExpiredDate(String date) {
        put(KEY_MEMBER_EXPIRED_DATE, date);
    }

    public String getCurrentSku() {
        return get(KEY_CURRENT_SKU);
    }

    public void setCurrentSku(String sku) {
        put(KEY_CURRENT_SKU, sku);
    }

    public String getUsername() {
        return get(KEY_USERNAME);
    }

    public void setUsername(String username) {
        put(KEY_USERNAME, username);
    }

    public void setUserId(String userId) {
        put(KEY_USERID, userId);
    }

    public String getUserId() {
        return get(KEY_USERID);
    }

    public void setEmail(String email) {
        put(KEY_EMAIL, email);
    }

    public String getEmail() {
        return get(KEY_EMAIL);
    }

    public void setWidgetFont(String email) {
        put(WIDGET_FONT, email);
    }

    public String getWidgetFont() {
        return get(WIDGET_FONT);
    }

    public void setFontPosition(int acuPosition) {
        putInt(FONTS_POSTION, acuPosition);
    }

    public int getFontPosition() {
        return getInt(FONTS_POSTION, 0);
    }

    public void setAcuPosition(int acuPosition) {
        putInt(ACU_POSITION, acuPosition);
    }

    public int getAcuPosition() {
        return getInt(ACU_POSITION, 0);
    }

    public void setBackgroundId(int acuPosition) {
        putInt(BACKGROUND_ID, acuPosition);
    }

    public int getBackgroundId() {
        return getInt(BACKGROUND_ID, 0);
    }

    public void setToken(String token) {
        put(KEY_TOKEN, token);
    }

    public String getToken() {
        return get(KEY_TOKEN);
    }

    public void setUUID(String uuid) {
        put(KEY_UUID, uuid);
    }

    public String getUUID() {
        return get(KEY_UUID);
    }

    public void setLanguage(int language) {
        putInt(KEY_LANGUAGE, language);
    }

    public int getLanguage() {
        return getInt(KEY_LANGUAGE, -1);
    }

    public void setLifeCount(int lifeCount) {
        putInt(KEY_LIFE_COUNT, lifeCount);
    }

    public int getLifeCount() {
        return getInt(KEY_LIFE_COUNT, -5);
    }

    public void setFontsStylePosition(int position) {
        putInt(FONTS_STYLE, position);
    }

    public int getFontsStylePosition() {
        return getInt(FONTS_STYLE, 0);
    }

    public void setFonts(int position) {
        putInt(FONTS_SET, position);
    }

    public int getFonts() {
        return getInt(FONTS_SET, -5);
    }

    public void setThemeStyle(int position) {
        putInt(THEME_STYLE, position);
    }

    public int getThemeStyle() {
        return getInt(THEME_STYLE, 0);
    }

    public void setMoodImgId(int position) {
        putInt(MOOD_IMG_ID, position);
    }

    public int getMoodImgId() {
        return getInt(MOOD_IMG_ID, 0);
    }

    public void setLastOffset(int position) {
        putInt(LAST_OFFSET, position);
    }

    public int getLastOffset() {
        return getInt(LAST_OFFSET, 0);
    }

    public void setViewPosition(int position) {
        putInt(VIEW_POSITION, position);
    }

    public int getViewPosition() {
        return getInt(VIEW_POSITION, 0);
    }

    public void setLastPosition(int position) {
        putInt(LAST_POSITION, position);
    }

    public int getLastPosition() {
        return getInt(LAST_POSITION, 0);
    }

    public String getLifeLeftTime() {
        return get(KEY_LIFE_LEFT_TIME);
    }

    public void setLifeLeftTime(String time) {
        put(KEY_LIFE_LEFT_TIME, time);
    }

    public void setPDFCount(int count) {
        Log.i(TAG, "Is count!-----------" + count);
        putInt(KEY_PDF_COUNT, count);
    }

    public int getPDFCount() {
        return getInt(KEY_PDF_COUNT, 1);
    }

    public void setCurrentRepeatPosition(int count) {
        Log.i(TAG, "Is count!-----------" + count);
        putInt(CURRENT_REPEAT_POSITION, count);
    }

    public int getCurrentRepeatPosition() {
        return getInt(CURRENT_REPEAT_POSITION, 0);
    }

    public void setSpParamLastLaunch(long count) {
        Log.i(TAG, "Is count!-----------" + count);
        putLong(SP_PARAM_LAST_LAUNCH, count);
    }

    public long getSpParamLastLaunch() {
        return getLong(SP_PARAM_LAST_LAUNCH, 0);
    }

    public String getSearchLeftTime() {
        return get(KEY_SEARCH_LEFT_TIME);
    }

    public void setSearchLeftTime(String time) {
        put(KEY_SEARCH_LEFT_TIME, time);
    }

    public String getNowPageDate() {
        return get(KEY_SEARCH_BTW_LEFT_TIME);
    }

    public void setNowPageDate(String time) {
        put(KEY_SEARCH_BTW_LEFT_TIME, time);
    }

    public void setLEIJIxuxuexi(long lifeCount) {
        putLong(LEIJIXUEXI, lifeCount);
    }

    public long getLEIJIxuxuexi() {
        return getLong(LEIJIXUEXI, 0);
    }

    public boolean isFirstInApp() {
        return getBoolean(KEY_FIRST_IN_APP, false);
    }

    public void setFirstInApp(boolean value) {
        putBoolean(KEY_FIRST_IN_APP, value);
    }

    public boolean isFirstInitIMG() {
        return getBoolean(INIT_IMG, true);
    }

    public void setFirstInitIMG(boolean value) {
        putBoolean(INIT_IMG, value);
    }

    public boolean isFirstInitDate() {
        return getBoolean(INIT_DATE, true);
    }

    public void setFirstInitDate(boolean value) {
        putBoolean(INIT_DATE, value);
    }

    public void setSelectMonth(String selectMonth) {
        put(SELECT_MONTH, selectMonth);
    }

    public String getSelectMonth() {
        return get(SELECT_MONTH);
    }

    public void setRepeatContent(String selectMonth) {
        put(REPEAT_CONTENT, selectMonth);
    }

    public String getRepeatContent() {
        return get(REPEAT_CONTENT);
    }

    public void setWeekRepeatContent(String selectMonth) {
        put(WEEK_REPEAT_CONTENT, selectMonth);
    }

    public String getWeekRepeatContent() {
        return get(WEEK_REPEAT_CONTENT);
    }

    public void setMYSaleContent(String selectMonth) {
        put(MY_SALE, selectMonth);
    }

    public String getMYSaleContent() {
        return get(MY_SALE);
    }

    public void setMYQTContent(String selectMonth) {
        put(MT_QT, selectMonth);
    }

    public String getMYQTContent() {
        return get(MT_QT);
    }

    public void setMYDBContent(String selectMonth) {
        put(MY_DB, selectMonth);
    }

    public String getMYDBContent() {
        return get(MY_DB);
    }

    public void setCYDBContent(String selectMonth) {
        put(CY_DB, selectMonth);
    }

    public String getCYDBContent() {
        return get(CY_DB);
    }

    public void setCYSaleContent(String selectMonth) {
        put(CY_SALE, selectMonth);
    }

    public String getCYSaleContent() {
        return get(CY_SALE);
    }

    public void setCYQTContent(String selectMonth) {
        put(CY_QT, selectMonth);
    }

    public String getCYQTContent() {
        return get(CY_QT);
    }

    public void setMTDRContent(String selectMonth) {
        put(MT_DR, selectMonth);
    }

    public String getMTDRContent() {
        return get(MT_DR);
    }

    public void setMonthRepeatContent(String selectMonth) {
        put(MONTH_REPEAT_CONTENT, selectMonth);
    }

    public String getMonthRepeatContent() {
        return get(MONTH_REPEAT_CONTENT);
    }

    public void setSelectDate(String selectMonth) {
        put(SELECT_DATE, selectMonth);
    }

    public String getSelectDate() {
        return get(SELECT_DATE);
    }

    public void setCreateFirstYear(int lifeCount) {
        putInt(CREATE_FIRST_YEAR, lifeCount);
    }

    public int getCreateFirstYear() {
        return getInt(CREATE_FIRST_YEAR, 2021);
    }

    public void setCreateFirstMonth(int lifeCount) {
        putInt(CREATE_FIRST_MONTH, lifeCount);
    }

    public int getCreateFirstMonth() {
        return getInt(CREATE_FIRST_MONTH, 9);
    }

    public void setCreateFirstDay(int lifeCount) {
        putInt(CREATE_FIRST_DAY, lifeCount);
    }

    public int getCreateFirstDay() {
        return getInt(CREATE_FIRST_DAY, 1);
    }

    public String getTagGroupList() {
        return get(TAG_GROUP);
    }

    public void setTagGroupList(String date) {
        put(TAG_GROUP, date);
    }

    public String getRateAppEveryDay() {
        return get(RATE_APP_EVERYDAY);
    }

    public void setRateAppEveryDay(String date) {
        put(RATE_APP_EVERYDAY, date);
    }

    public void setWeekSettingPosition(int lifeCount) {
        putInt(WEEK_SETTING_POSITION, lifeCount);
    }

    public int getWeekSettingPosition() {
        return getInt(WEEK_SETTING_POSITION, 0);
    }

    public void setWeekSettingLastPosition(int lifeCount) {
        putInt(WEEK_SETTING_LAST_POSITION, lifeCount);
    }

    public void setPLCount(long lifeCount) {
        putLong(KEY_PL_COUNT, lifeCount);
    }

    public long getPLCount() {
        return getLong(KEY_PL_COUNT, 0);
    }

    public void setEveryDayPLTime(long plTime) {
        putLong(EV_DAY_PL_TIME, plTime);
    }

    public long getEveryDayPLTime() {
        return getLong(EV_DAY_PL_TIME, 900000);
    }

    public int getWeekSettingLastPosition() {
        return getInt(WEEK_SETTING_LAST_POSITION, 1);
    }

    public void setLianxuxuexi(long lifeCount) {
        putLong(LIANXUXUEXI, lifeCount);
    }

    public long getLianxuxuexi() {
        return getLong(LIANXUXUEXI, 0);
    }

    private void put(String key, String value) {
        mEditor.putString(key, value).apply();
    }

    private String get(String key) {
        return mPreferences.getString(key, "");
    }

    private void putSet(String key, Set<String> values) {
        mEditor.putStringSet(key, values).apply();
    }

    private Set<String> getSet(String key) {
        return mPreferences.getStringSet(key, null);
    }

    private void putBoolean(String key, boolean value) {
        mEditor.putBoolean(key, value).apply();
    }

    private boolean getBoolean(String key, boolean defaultValue) {
        return mPreferences.getBoolean(key, defaultValue);
    }

    private void putInt(String key, int value) {
        mEditor.putInt(key, value);
        mEditor.apply();
    }

    private int getInt(String key, int defaultValue) {
        return mPreferences.getInt(key, defaultValue);
    }

    private void putFloat(String key, float value) {
        mEditor.putFloat(key, value);
        mEditor.apply();
    }

    private float getFloat(String key, float defaultValue) {
        return mPreferences.getFloat(key, defaultValue);
    }

    private void putLong(String key, long value) {
        mEditor.putLong(key, value);
        mEditor.apply();
    }

    private long getLong(String key, int i) {
        return mPreferences.getLong(key, 1L);
    }
}
