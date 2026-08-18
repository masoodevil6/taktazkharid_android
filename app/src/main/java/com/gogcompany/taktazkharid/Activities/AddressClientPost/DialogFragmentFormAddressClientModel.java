package com.gogcompany.taktazkharid.Activities.AddressClientPost;

import android.content.Context;

import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelDataInputAddressClient;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultCitiesAndCityParts;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultCityParts;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultDataAddressAndCities;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultListAddressClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class DialogFragmentFormAddressClientModel extends BaseModel {

    OnDataCityAndPart onDataCityAndPart;
    OnGetDataAddressClient onGetDataAddressClient;
    OnGetListPartCities onGetListPartCities;
    OnAddOrEditAddressClient onAddOrEditAddressClient;

    ApiLoginService apiLoginService;

    public DialogFragmentFormAddressClientModel(Context context) {
        super(context);

        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }


    ///// ===================================================
    public void setOnGetDataAddressClient(int addressId , OnGetDataAddressClient onGetDataAddressClient){
        this.onGetDataAddressClient = onGetDataAddressClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.getDataAddressClient(addressId , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultDataAddressAndCities>() {
                    @Override
                    public void onResponse(Call<ModelResultDataAddressAndCities> call, Response<ModelResultDataAddressAndCities> response) {
                        onGetDataAddressClient.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultDataAddressAndCities> call, Throwable t) {
                        onGetDataAddressClient.onGetError();
                    }
                });
    }

    public interface OnGetDataAddressClient{
        void onGetData(ModelResultDataAddressAndCities data);
        void onGetError();
    }





    ///// ================================================
    public void setOnDataCityAndPart(int cityId , OnDataCityAndPart onDataCityAndPart){
        this.onDataCityAndPart = onDataCityAndPart;

        apiLoginService.dataCityAndPart(cityId)
                .enqueue(new Callback<ModelResultCitiesAndCityParts>() {
                    @Override
                    public void onResponse(Call<ModelResultCitiesAndCityParts> call, Response<ModelResultCitiesAndCityParts> response) {
                        onDataCityAndPart.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultCitiesAndCityParts> call, Throwable t) {
                        onDataCityAndPart.onGetError();
                    }
                });
    }


    public interface OnDataCityAndPart{
        void onGetData(ModelResultCitiesAndCityParts data);
        void onGetError();
    }




    ///// ===================================================
    public void setOnGetListPartCities(int cityId , OnGetListPartCities onGetListPartCities){
        this.onGetListPartCities = onGetListPartCities;

        apiLoginService.getListPartCities(cityId)
                .enqueue(new Callback<List<ModelResultCityParts>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultCityParts>> call, Response<List<ModelResultCityParts>> response) {
                        onGetListPartCities.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultCityParts>> call, Throwable t) {
                        onGetListPartCities.onGetError();
                    }
                });
    }

    public interface OnGetListPartCities{
        void onGetData(List<ModelResultCityParts> data);
        void onGetError();
    }





    ///// ===================================================

    public void setOnAddOrEditAddressClient(ModelDataInputAddressClient dataAddress , OnAddOrEditAddressClient onAddOrEditAddressClient){
        this.onAddOrEditAddressClient = onAddOrEditAddressClient;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.addOrEditAddressClient(
                dataAddress.getUserAddressId() , dataAddress.getUserAddressFamily() , dataAddress.getUserAddressPhone() ,
                dataAddress.getUserAddressCodePost() , dataAddress.getUserAddress() , dataAddress.getUserAddressCityId() ,
                dataAddress.getUserAddressCityPartId() ,
                dataLogin[0] , dataLogin[1] )
                .enqueue(new Callback<List<ModelResultListAddressClient>>() {
                    @Override
                    public void onResponse(Call<List<ModelResultListAddressClient>> call, Response<List<ModelResultListAddressClient>> response) {
                        onAddOrEditAddressClient.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<List<ModelResultListAddressClient>> call, Throwable t) {
                        onAddOrEditAddressClient.onGetError();
                    }
                });
    }


    public interface OnAddOrEditAddressClient{
        void onGetData(List<ModelResultListAddressClient> data);
        void onGetError();
    }


}
