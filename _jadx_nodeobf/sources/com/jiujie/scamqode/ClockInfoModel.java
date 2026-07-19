package com.jiujie.scamqode;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ClockInfoModel implements Serializable {
    private String accumulatedDays;
    private List<EveryDayDataModel> clockDays;
    private String consecutiveDays;
    private String dailyGoalTimes;

    public ClockInfoModel(String accumulatedDays, String consecutiveDays, String dailyGoalTimes, List<EveryDayDataModel> clockDays) {
        this.accumulatedDays = accumulatedDays;
        this.consecutiveDays = consecutiveDays;
        this.dailyGoalTimes = dailyGoalTimes;
        this.clockDays = clockDays;
    }

    public String getAccumulatedDays() {
        return this.accumulatedDays;
    }

    public void setAccumulatedDays(String accumulatedDays) {
        this.accumulatedDays = accumulatedDays;
    }

    public ClockInfoModel() {
    }

    public String getConsecutiveDays() {
        return this.consecutiveDays;
    }

    public void setConsecutiveDays(String consecutiveDays) {
        this.consecutiveDays = consecutiveDays;
    }

    public String getDailyGoalTimes() {
        return this.dailyGoalTimes;
    }

    public void setDailyGoalTimes(String dailyGoalTimes) {
        this.dailyGoalTimes = dailyGoalTimes;
    }

    public List<EveryDayDataModel> getClockDays() {
        return this.clockDays;
    }

    public void setClockDays(List<EveryDayDataModel> clockDays) {
        this.clockDays = clockDays;
    }

    public String toString() {
        return "ClockInfoModel{accumulatedDays='" + this.accumulatedDays + "', consecutiveDays='" + this.consecutiveDays + "', dailyGoalTimes='" + this.dailyGoalTimes + "', clockDays=" + this.clockDays + '}';
    }
}
