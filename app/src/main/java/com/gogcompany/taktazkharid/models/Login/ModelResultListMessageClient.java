package com.gogcompany.taktazkharid.models.Login;

import com.google.gson.annotations.SerializedName;

public class ModelResultListMessageClient {

    @SerializedName("user_message_title")
    private String userMessageTitle = "";
    @SerializedName("user_message_text")
    private String userMessageText = "";
    @SerializedName("date_text")
    private String userMessageDate = "";
    @SerializedName("user_message_visit")
    private int userMessageVisit = 0;

    public String getUserMessageTitle() {
        return userMessageTitle;
    }

    public void setUserMessageTitle(String userMessageTitle) {
        this.userMessageTitle = userMessageTitle;
    }

    public String getUserMessageText() {
        return userMessageText;
    }

    public void setUserMessageText(String userMessageText) {
        this.userMessageText = userMessageText;
    }

    public String getUserMessageDate() {
        return userMessageDate;
    }

    public void setUserMessageDate(String userMessageDate) {
        this.userMessageDate = userMessageDate;
    }

    public int getUserMessageVisit() {
        return userMessageVisit;
    }

    public void setUserMessageVisit(int userMessageVisit) {
        this.userMessageVisit = userMessageVisit;
    }
}
