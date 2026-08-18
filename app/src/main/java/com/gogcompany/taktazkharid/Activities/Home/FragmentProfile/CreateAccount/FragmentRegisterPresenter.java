package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.CreateAccount;

import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.CheckPasswordCreated;
import com.gogcompany.taktazkharid.publicCode.PopUpWindowMassage;

public class FragmentRegisterPresenter implements FragmentRegisterContract.FragmentRegisterPresenter {

    FragmentRegisterContract.FragmentRegisterView view;
    FragmentRegisterModel fragmentRegisterModel;
    ButtonSubmitData buttonSubmitData;
    CheckPasswordCreated checkPasswordCreated;

    Context context;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public FragmentRegisterPresenter(Context context , String email , View layoutCheckPassword , View layoutSendData){

        this.context = context;

        checkPasswordCreated = new CheckPasswordCreated(context , layoutCheckPassword);

        buttonSubmitData = new ButtonSubmitData(
                layoutSendData,
                context.getString(R.string.fragmentRegister_button_titleSubmitData),
                new ButtonSubmitData.OnClickButtonSubmit() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onclick() {
                String password = checkPasswordCreated.checkPasswordInserted();
                if (!password.equals("")){
                    sendDataRegister(email , password);
                }
            }
        });
    }


    private void sendDataRegister(String email , String password){
        buttonSubmitData.showProgress();
        fragmentRegisterModel.sendDataRegisterForClient(email, password, new FragmentRegisterModel.OnSendDataRegister() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onSend(String status) {
                PopUpWindowMassage popUpWindowMassage = new PopUpWindowMassage(context);
                if (status.equals("")){
                    popUpWindowMassage.showMassage(context.getString(R.string.succSendEmailNewClient));
                }
                else if (status.equals("exist_request_send_email")){
                    popUpWindowMassage.showMassage(context.getString(R.string.errorLastSendEmailNewClient));
                }
                else if (status.equals("exist_account_other_user")){
                    popUpWindowMassage.showMassage(context.getString(R.string.errorSendEmailNewClientExistLastClient));
                }
                else {
                    popUpWindowMassage.showMassage(context.getString(R.string.errorServerSendEmailNewClientExist));
                }
                buttonSubmitData.showButton();
            }
        });
    }



    @Override
    public void onAttach(FragmentRegisterContract.FragmentRegisterView view) {
        this.view = view;
        fragmentRegisterModel = new FragmentRegisterModel();
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
