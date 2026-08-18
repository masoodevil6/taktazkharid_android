package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.ProfilePanelOne;

import android.content.Context;

import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.fragmentMenuProfileModel;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.Retrofit.ApiClient;
import com.gogcompany.taktazkharid.Retrofit.ApiLoginService;
import com.gogcompany.taktazkharid.core.BaseModel;
import com.gogcompany.taktazkharid.models.Login.ModelResultInfoProfileClient;
import com.gogcompany.taktazkharid.models.Login.ModelSendInfoClient;
import com.gogcompany.taktazkharid.publicCode.PublicCode;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class ProfilePanelOneModel extends BaseModel {

    OnGetInfoClientProfile onGetInfoClientProfile;
    OnSubmitInfoClient onSubmitInfoClient;
    OnSubmitChangeEmailClient onSubmitChangeEmailClient;

    Context context;
    ApiLoginService apiLoginService;
    public ProfilePanelOneModel(Context context) {
        super(context);
        this.context = context;
        Retrofit retrofit = ApiClient.getApiClient();
        apiLoginService = retrofit.create(ApiLoginService.class);
    }



    ///// ========================================
    public void setOnGetInfoClientProfile(OnGetInfoClientProfile onGetInfoClientProfile){
        this.onGetInfoClientProfile = onGetInfoClientProfile;

        String[] dataLogin = getDataLastLogin();
        apiLoginService.getInfoClientProfile(dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<ModelResultInfoProfileClient>() {
                    @Override
                    public void onResponse(Call<ModelResultInfoProfileClient> call, Response<ModelResultInfoProfileClient> response) {
                        onGetInfoClientProfile.onGetData(response.body());
                    }

                    @Override
                    public void onFailure(Call<ModelResultInfoProfileClient> call, Throwable t) {
                        onGetInfoClientProfile.onGetError();
                    }
                });
    }

    public interface OnGetInfoClientProfile{
        void onGetData(ModelResultInfoProfileClient data);
        void onGetError();
    }







    /////=========================================
    public void setOnSubmitInfoClient(ModelSendInfoClient infoClient , OnSubmitInfoClient onSubmitInfoClient){
        this.onSubmitInfoClient = onSubmitInfoClient;

        String nameClient = infoClient.getClientName();
        String familyClient = infoClient.getClientFamily();
        String codeMeliClient = infoClient.getClientCodeMeli();
        String phoneClient = infoClient.getClientPhone();

        if (!nameClient.equals("")  &&  !familyClient.equals("") && !codeMeliClient.equals("") && !phoneClient.equals("")){

            PublicCode publicCode = PublicCode.getInstance();
            boolean nameClientIsFa = publicCode.checkLanguageStringFa(nameClient);
            boolean familyClientIsFa = publicCode.checkLanguageStringFa(familyClient);
            if (nameClientIsFa && familyClientIsFa){

                String[] dataLogin = getDataLastLogin();
                apiLoginService.submitInfoClient(nameClient , familyClient , codeMeliClient , phoneClient , dataLogin[0] , dataLogin[1])
                        .enqueue(new Callback<Integer>() {
                            @Override
                            public void onResponse(Call<Integer> call, Response<Integer> response) {
                                int result = 0;
                                String msg = "";
                                if (response.body() != null){
                                    result = response.body();
                                }

                                if (result == 0){
                                    msg = context.getString(R.string.errSubInfoClient);
                                }
                                else {
                                    msg = context.getString(R.string.succSubInfoClient);
                                }


                                onSubmitInfoClient.onGetData(result , msg);
                            }

                            @Override
                            public void onFailure(Call<Integer> call, Throwable t) {
                                onSubmitInfoClient.onGetError(context.getString(R.string.errSubInfoClient));
                            }
                        });

            }
            else {
                onSubmitInfoClient.onGetError(context.getString(R.string.errSubInfoClientIsNotFa));
            }

        }
        else {
            onSubmitInfoClient.onGetError(context.getString(R.string.errSubInfoClientIsEmpty));
        }

    }

    public interface OnSubmitInfoClient{
        void onGetData(int data , String msg);
        void onGetError(String err);
    }










    /////===============================================
    public void setOnSubmitChangeEmailClient(String newEmailClient , OnSubmitChangeEmailClient onSubmitChangeEmailClient){
        this.onSubmitChangeEmailClient = onSubmitChangeEmailClient;


        String[] dataLogin = getDataLastLogin();
        apiLoginService.submitChangeEmailClient(newEmailClient , dataLogin[0] , dataLogin[1])
                .enqueue(new Callback<Integer>() {
                    @Override
                    public void onResponse(Call<Integer> call, Response<Integer> response) {
                        int result = 0;
                        String msg = "";
                        if (response.body() != null){
                            result = response.body();
                        }

                        if (result == 0){
                            msg = context.getString(R.string.errSibChangeEmailOtherError);
                        }
                        else if (result == 1){
                            msg = context.getString(R.string.errSibChangeEmailInvalidLogin);
                        }
                        else if (result == 2){
                            msg = context.getString(R.string.errSibChangeEmailSameLastAndNewEmail);
                        }
                        else if (result == 3){
                            msg = context.getString(R.string.errSibChangeEmailExistOtherClient);
                        }
                        else if (result == 4){
                            msg = context.getString(R.string.errSibChangeEmailExistRequest);
                        }
                        else if (result == 5){
                            msg = context.getString(R.string.succSibChangeEmail);
                        }
                        else if (result == 6){
                            msg = context.getString(R.string.errSibChangeEmailOtherError);
                        }
                        else if (result == 7){
                            msg = context.getString(R.string.errSibChangeEmailErrorFormatEmail);
                        }


                        onSubmitChangeEmailClient.onGetData(result , msg);
                    }

                    @Override
                    public void onFailure(Call<Integer> call, Throwable t) {
                        onSubmitChangeEmailClient.onGetError(context.getString(R.string.errSibChangeEmailOtherError));
                    }
                });


    }

    public interface OnSubmitChangeEmailClient{
        void onGetData(int data , String msg);
        void onGetError(String err);
    }
}
