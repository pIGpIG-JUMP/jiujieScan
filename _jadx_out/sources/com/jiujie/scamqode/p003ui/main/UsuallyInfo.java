package com.jiujie.scamqode.p003ui.main;

/* JADX INFO: loaded from: classes4.dex */
public class UsuallyInfo {
    public String commonlyUsed;
    public int infoId;
    public String remarks;
    public String species;
    public String value;

    public int getInfoId() {
        return this.infoId;
    }

    public void setInfoId(int infoId) {
        this.infoId = infoId;
    }

    public String getCommonlyUsed() {
        return this.commonlyUsed;
    }

    public void setCommonlyUsed(String commonlyUsed) {
        this.commonlyUsed = commonlyUsed;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getSpecies() {
        return this.species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getRemarks() {
        return this.remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String toString() {
        return "UsuallyInfo{infoId=" + this.infoId + ", commonlyUsed='" + this.commonlyUsed + "', value='" + this.value + "', species='" + this.species + "', remarks='" + this.remarks + "'}";
    }
}
