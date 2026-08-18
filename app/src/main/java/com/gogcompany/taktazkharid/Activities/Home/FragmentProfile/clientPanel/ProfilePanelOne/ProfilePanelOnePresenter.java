package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.ProfilePanelOne;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.ModelResultInfoProfileClient;
import com.gogcompany.taktazkharid.models.Login.ModelSendInfoClient;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

public class ProfilePanelOnePresenter implements ProfilePanelOneContract.ProfilePanelOnePresenter {

    ProfilePanelOneContract.ProfilePanelOneView view;
    ProfilePanelOneModel profilePanelOneModel;

    LoadingDataLayout loadingDataLayout;

    ButtonSubmitData buttonSubmitInfoClient , buttonSubmitEmailClient;

    Context context;
    View checkNet;
    public ProfilePanelOnePresenter(Context context ,
                                    View checkNet,  View sendDataInfoClient , View sendSendNewEmailClient){
        this.context = context;
        this.checkNet = checkNet;

        buttonSubmitInfoClient = new ButtonSubmitData(
                sendDataInfoClient,
                context.getString(R.string.fragmentProfilePanelOneClient_view_btnSubmitInfoClient),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        submitInfoClient();
                    }
                });


        buttonSubmitEmailClient = new ButtonSubmitData(
                sendSendNewEmailClient,
                context.getString(R.string.fragmentProfilePanelOneClient_view_btnSubmitNewEmailClient),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        submitNewEmailClient();
                    }
                });

    }



    @Override
    public void onAttach(ProfilePanelOneContract.ProfilePanelOneView view) {
        this.view = view;
        profilePanelOneModel = new ProfilePanelOneModel(context);

        loadingDataLayout=new LoadingDataLayout(context , checkNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getInfoClientProfile();
            }
        });
    }


    private void getInfoClientProfile() {
        profilePanelOneModel.setOnGetInfoClientProfile(
                new ProfilePanelOneModel.OnGetInfoClientProfile() {
                    @Override
                    public void onGetData(ModelResultInfoProfileClient data) {
                        view.getInfoClientProfile(data);
                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        loadingDataLayout.showErrorLayout();
                    }
                }
        );
    }


    private void submitInfoClient() {
        ModelSendInfoClient infoClient = view.getInfoClient();
        profilePanelOneModel.setOnSubmitInfoClient(infoClient,
                new ProfilePanelOneModel.OnSubmitInfoClient() {
                    @Override
                    public void onGetData(int data, String msg) {
                        Toast.makeText(context , msg , Toast.LENGTH_SHORT).show();
                        buttonSubmitInfoClient.showButton();
                    }

                    @Override
                    public void onGetError(String err) {
                        Toast.makeText(context , err , Toast.LENGTH_SHORT).show();
                        buttonSubmitInfoClient.showButton();
                    }
                });
    }


    private void submitNewEmailClient() {

        String newEmail = view.getNewEmailClient();
        profilePanelOneModel.setOnSubmitChangeEmailClient(
                newEmail,
                new ProfilePanelOneModel.OnSubmitChangeEmailClient() {
                    @Override
                    public void onGetData(int data, String msg) {
                        Toast.makeText(context , msg , Toast.LENGTH_SHORT).show();
                        buttonSubmitInfoClient.showButton();
                    }

                    @Override
                    public void onGetError(String err) {
                        Toast.makeText(context , err , Toast.LENGTH_SHORT).show();
                        buttonSubmitInfoClient.showButton();
                    }
                }
        );
    }


    @Override
    public void onDetach() {
        view = null;
    }
}
