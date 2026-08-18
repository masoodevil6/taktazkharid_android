package com.gogcompany.taktazkharid.models.Login.DataCodeOff;

import com.google.gson.annotations.SerializedName;

public class ModelResultListCodeOffPanel {

    @SerializedName("code_off_id")
    private int CodOffId;
    @SerializedName("code_off_text")
    private String CodOffText;
    @SerializedName("code_off_percent")
    private int CodOffPercent;
    @SerializedName("code_off_active")
    private int CodOffActive;

    public int getCodOffId() {
        return CodOffId;
    }

    public void setCodOffId(int codOffId) {
        CodOffId = codOffId;
    }

    public String getCodOffText() {
        return CodOffText;
    }

    public void setCodOffText(String codOffText) {
        CodOffText = codOffText;
    }

    public int getCodOffPercent() {
        return CodOffPercent;
    }

    public void setCodOffPercent(int codOffPercent) {
        CodOffPercent = codOffPercent;
    }

    public int getCodOffActive() {
        return CodOffActive;
    }

    public void setCodOffActive(int codOffActive) {
        CodOffActive = codOffActive;
    }
}
