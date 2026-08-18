package com.gogcompany.taktazkharid.models.Login.DataAddress;

import retrofit2.http.Field;

public class ModelDataInputAddressClient {

    private int userAddressId;
    private String userAddressFamily;
    private String userAddressPhone;
    private String userAddressCodePost;
    private String userAddress;
    private int userAddressCityId;
    private int userAddressCityPartId;

    public int getUserAddressId() {
        return userAddressId;
    }

    public void setUserAddressId(int userAddressId) {
        this.userAddressId = userAddressId;
    }

    public String getUserAddressFamily() {
        return userAddressFamily;
    }

    public void setUserAddressFamily(String userAddressFamily) {
        this.userAddressFamily = userAddressFamily;
    }

    public String getUserAddressPhone() {
        return userAddressPhone;
    }

    public void setUserAddressPhone(String userAddressPhone) {
        this.userAddressPhone = userAddressPhone;
    }

    public String getUserAddressCodePost() {
        return userAddressCodePost;
    }

    public void setUserAddressCodePost(String userAddressCodePost) {
        this.userAddressCodePost = userAddressCodePost;
    }

    public String getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress;
    }

    public int getUserAddressCityId() {
        return userAddressCityId;
    }

    public void setUserAddressCityId(int userAddressCityId) {
        this.userAddressCityId = userAddressCityId;
    }

    public int getUserAddressCityPartId() {
        return userAddressCityPartId;
    }

    public void setUserAddressCityPartId(int userAddressCityPartId) {
        this.userAddressCityPartId = userAddressCityPartId;
    }
}
