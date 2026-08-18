package com.gogcompany.taktazkharid.models.Product;

import com.google.gson.annotations.SerializedName;

public class ModelResultCheckLickCommentProduct {

    private int login;
    //// 0 not action  1 update   2 insert
    @SerializedName("result_check")
    private int stateCheck;
    @SerializedName("postive")
    private int countPostive;
    @SerializedName("negative")
    private int countNegative;

    public int getLogin() {
        return login;
    }

    public void setLogin(int login) {
        this.login = login;
    }

    public int getStateCheck() {
        return stateCheck;
    }

    public void setStateCheck(int stateCheck) {
        this.stateCheck = stateCheck;
    }

    public int getCountPostive() {
        return countPostive;
    }

    public void setCountPostive(int countPostive) {
        this.countPostive = countPostive;
    }

    public int getCountNegative() {
        return countNegative;
    }

    public void setCountNegative(int countNegative) {
        this.countNegative = countNegative;
    }
}
