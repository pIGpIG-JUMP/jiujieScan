package com.jiujie.scamqode.p003ui.main;

import com.jiujie.scamqode.ClockInModel;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface StudentsDao {
    boolean checkDuplicate(String barcode, String remarks);

    void deleteAll(int m);

    void deleteById(int m);

    void deleteClockInData();

    int deleteDataBeforeTime(long cutoffTime);

    int deleteOldData(int keepCount);

    List<BasicInfo> getAllByOrderNumber(String orderNumber);

    List<ClockInModel> getAllClockInModel();

    List<BasicInfo> getAllUsuallyInfo();

    BasicInfo[] getAllUsuallyInfoByNameLike(String infoName);

    BasicInfo getByBarcode(String barcode);

    BasicInfo getById(int id);

    List<BasicInfo> getByOrderNumber(String orderNumber, int limit, int offset);

    List<BasicInfo> getByOrderNumberAndTimeRange(String orderNumber, String timeRange, int limit, int offset);

    List<BasicInfo> getByReserved1Status(String statusSuffix);

    ClockInModel getClockInModelById(long id);

    int getCountByOrderNumber(String orderNumber);

    int getCountByTimeRange(long startTime, long endTime);

    List<BasicInfo> getDataByTimeRange(long startTime, long endTime, int limit, int offset);

    int getDatabaseSize();

    long getNewestRecordTime();

    long getOldestRecordTime();

    List<BasicInfo> getPagedData(int offset, int limit);

    List<BasicInfo> getRecentData(int limit);

    List<BasicInfo> getRecordsByBarcode(String barcode);

    int getTotalCount();

    BasicInfo[] getUsuallyInfoByName(String infoName);

    BasicInfo[] getUsuallyInfoByNameLike(String infoName, String speciesName);

    List<String> getUsuallySpecies();

    BasicInfo[] getUsuallySpeciesByName(String speciesName);

    void insertBasicInfo(BasicInfo basicInfo);

    void insertClockInModel(ClockInModel clockInModel);

    void insertUsuallyInfoAndMore(BasicInfo basicInfo, List<BasicInfo> basicInfos);

    void updateBasicInfo(BasicInfo... basicInfos);

    void updateMoods(ClockInModel... clockInModel);

    void updateReserved1ById(int id, String reserved1);
}
