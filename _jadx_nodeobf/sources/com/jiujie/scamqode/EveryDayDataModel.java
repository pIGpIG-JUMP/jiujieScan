package com.jiujie.scamqode;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class EveryDayDataModel implements Serializable {
    private String clockTimes;
    private String date;
    private String tarTimes;

    public String getClockTimes() {
        return this.clockTimes;
    }

    public String getDate() {
        return this.date;
    }

    public EveryDayDataModel() {
    }

    public void setDate(String date) {
        this.date = date;
    }

    public EveryDayDataModel(String date, String clockTimes, String tarTimes) {
        this.clockTimes = clockTimes;
        this.tarTimes = tarTimes;
        this.date = date;
    }

    public void setClockTimes(String clockTimes) {
        this.clockTimes = clockTimes;
    }

    public String getTarTimes() {
        return this.tarTimes;
    }

    public void setTarTimes(String tarTimes) {
        this.tarTimes = tarTimes;
    }

    public String toString() {
        return "EveryDayData{clockTimes=" + this.clockTimes + ", tarTimes=" + this.tarTimes + ", date='" + this.date + "'}";
    }
}
