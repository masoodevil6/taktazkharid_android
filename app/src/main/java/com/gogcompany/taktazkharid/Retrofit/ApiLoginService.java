package com.gogcompany.taktazkharid.Retrofit;

import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultCitiesAndCityParts;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultCityParts;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultDataAddressAndCities;
import com.gogcompany.taktazkharid.models.Login.DataCodeOff.ModelResultListCodeOffPanel;
import com.gogcompany.taktazkharid.models.Login.DataCodeOff.ModelResultStatusCodeOffPanel;
import com.gogcompany.taktazkharid.models.Login.DataFavoritesProduct.ModelResultListFavoriteProduct;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultDataOrderClient;
import com.gogcompany.taktazkharid.models.Login.DataPaymentClient.ModelResultDataPaymentClient;
import com.gogcompany.taktazkharid.models.Login.ModelResultArticleFavorites;
import com.gogcompany.taktazkharid.models.Login.ModelResultEmailAndPassword;
import com.gogcompany.taktazkharid.models.Login.ModelResultInfoProfileClient;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultListAddressClient;
import com.gogcompany.taktazkharid.models.Login.ModelResultListCommentProductClient;
import com.gogcompany.taktazkharid.models.Login.ModelResultListMessageClient;
import com.gogcompany.taktazkharid.models.Login.DataPaymentClient.ModelResultListPaymentClient;
import com.gogcompany.taktazkharid.models.Login.ModelResultSearchListOrderClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface ApiLoginService {

    @FormUrlEncoded
    @POST("model_login/checkEmailUser")
    Call<String> submitEmailClient(@Field("clientEmail") String Email);

    @FormUrlEncoded
    @POST("model_login/checkEmailAndPasswordUser")
    Call<ModelResultEmailAndPassword> submitPasswordClient(@Field("clientEmail") String Email , @Field("clientPass") String Password);

    @FormUrlEncoded
    @POST("model_login/checkEmailAndTokenUser")
    Call<String> submitDataLoginClient(@Field("clientEmail") String Email , @Header("clientToken") String Token);

    @FormUrlEncoded
    @POST("register_subNewUser/subInfoNewUser")
    Call<String> submitDataNewClient(@Field("clientEmail") String Email , @Field("clientPass") String password);



    @FormUrlEncoded
    @POST("panel_infoClient/APIgetInfoPanelClient")
    Call<ModelResultInfoProfileClient> getInfoClientProfile(@Field("clientEmail") String Email , @Header("clientToken") String Token);

    @FormUrlEncoded
    @POST("panel_publicSetting/APIchooseAvatarPanelClient")
    Call<String> chooseAvatarPanelClient(@Field("faceId") int faceId , @Field("clientEmail") String Email , @Header("clientToken") String Token);









    @FormUrlEncoded
    @POST("panel_changePassword/APIsubNewPasswordClient")
    Call<Integer> subNewPasswordClient(
            @Field("lastPassword") String lastPassword ,
            @Field("newPassword") String newPassword ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );


    @FormUrlEncoded
    @POST("panel_changePassword/APIsubForgetLastPasswordClient")
    Call<Integer> subForgetLastPasswordClient(
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );








    @FormUrlEncoded
    @POST("panel_tabNine_userInfo/APIsubmitInfoClient")
    Call<Integer> submitInfoClient(
            @Field("nameClient") String nameClient ,
            @Field("familyClient") String familyClient ,
            @Field("codeMeliClient") String codeMeliClient ,
            @Field("phoneClient") String phoneClient ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("panel_tabNine_userInfo/APIsubmitChangeEmailClient")
    Call<Integer> submitChangeEmailClient(
            @Field("newEmailClient") String newEmailClient ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );







    @FormUrlEncoded
    @POST("panel_tabTwo_orderUser/APIsearchOrderClient")
    Call<ModelResultDataOrderClient> searchOrderClient(
            @Field("resOrder") String resOrder ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("panel_tabTwo_orderUser/APIgetListOrderClient")
    Call<List<ModelResultSearchListOrderClient>> getListOrderClient(
            @Field("pageOrder") int pageOrder ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("panel_tabTwo_orderUser/APIsetCancelOrderClient")
    Call<Integer> setCancelOrderClient(
            @Field("resOrder") String resOrder ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("panel_tabTwo_orderUser/APIsubmitUserCommentOrder")
    Call<String> submitUserCommentOrder(
            @Field("userComment") String userComment ,
            @Field("resOrder") String resOrder ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );








    @FormUrlEncoded
    @POST("panel_tabThree_favoritesProduct/APIgetListFavoritesProduct")
    Call<ModelResultListFavoriteProduct> getListFavoritesProduct(
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("panel_tabThree_favoritesProduct/APIdeleteProductFromFavoritesProducts")
    Call<ModelResultListFavoriteProduct> deleteProductFromFavoritesProducts(
            @Field("productNum") String productNum ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );






    @FormUrlEncoded
    @POST("panel_tabFour_comments/APIgetListCommentProductClient")
    Call<List<ModelResultListCommentProductClient>> getListCommentProductClient(
            @Field("pageComment") int pageComment ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );







    @FormUrlEncoded
    @POST("panel_tabFive_codeOff/APIgetListCodeOffClient")
    Call<List<ModelResultListCodeOffPanel>> getListCodeOffClient(
            @Field("pageCodeOff") int pageCodeOff ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("panel_tabFive_codeOff/APIsearchCodeOff")
    Call<ModelResultStatusCodeOffPanel> searchCodeOff(
            @Field("codeOff") String codeOff ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );








    @FormUrlEncoded
    @POST("model_address/APIgetAllAddressClient")
    Call<List<ModelResultListAddressClient>> getAllAddressClient(
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("model_address/APIgetDataAddressClient")
    Call<ModelResultDataAddressAndCities> getDataAddressClient(
            @Field("addressId") int addressId ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("model_address/APIaddOrEditAddressClient")
    Call<List<ModelResultListAddressClient>> addOrEditAddressClient(
            @Field("userAddressId") int userAddressId ,
            @Field("userAddressFamily") String userAddressFamily ,
            @Field("userAddressPhone") String userAddressPhone ,
            @Field("userAddressCodePost") String userAddressCodePost ,
            @Field("userAddress") String userAddress ,
            @Field("userAddressCityId") int userAddressCity ,
            @Field("userAddressCityPartId") int userAddressCityPart ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );


    @FormUrlEncoded
    @POST("model_address/APIdeleteAddressClient")
    Call<List<ModelResultListAddressClient>> deleteAddressClient(
            @Field("userAddressId") int userAddressId ,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );


    @FormUrlEncoded
    @POST("model_address/APIdataCityAndPart")
    Call<ModelResultCitiesAndCityParts> dataCityAndPart(
            @Field("city_id") int city_id
    );


    @FormUrlEncoded
    @POST("model_address/APIgetListPartCities")
    Call<List<ModelResultCityParts>> getListPartCities(
            @Field("city_id") int city_id
    );








    @FormUrlEncoded
    @POST("panel_tabSeven_favoritesArticles/APIgetListArticleFavorites")
    Call<List<ModelResultArticleFavorites>> getListArticleFavorites(
            @Field("pageArticle") int pageArticle,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );

    @FormUrlEncoded
    @POST("panel_tabSeven_favoritesArticles/APIdeleteArticleFavorites")
    Call<List<ModelResultArticleFavorites>> deleteArticleFavorites(
            @Field("articleFavoriteId") int articleFavoriteId,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );








    @FormUrlEncoded
    @POST("panel_tabEight_messages/APIgetListMessageClient")
    Call<List<ModelResultListMessageClient>> getListMessageClient(
            @Field("pageMassage") int pageMassage,
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );








    @FormUrlEncoded
    @POST("panel_tabTeen_userPayment/APIgetListPaymentActive")
    Call<ModelResultDataPaymentClient> getListPaymentActive(
            @Field("clientEmail") String Email ,
            @Header("clientToken") String Token
    );



}
