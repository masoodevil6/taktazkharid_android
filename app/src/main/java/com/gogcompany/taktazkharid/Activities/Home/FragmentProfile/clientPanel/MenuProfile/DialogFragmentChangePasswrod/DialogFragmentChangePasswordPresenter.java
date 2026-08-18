package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.DialogFragmentChangePasswrod;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.RequiresApi;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.CheckPasswordCreated;

public class DialogFragmentChangePasswordPresenter implements DialogFragmentChangePasswordContract.DialogFragmentChangePasswordPresenter{

    DialogFragmentChangePasswordModel dialogFragmentChangePasswordModel;
    DialogFragmentChangePasswordContract.DialogFragmentChangePasswordView view;

    ButtonSubmitData buttonSubmitData;
    CheckPasswordCreated checkPasswordCreated;

    Context context;
    View layoutCheckPassword , layoutSendData;
    public DialogFragmentChangePasswordPresenter(Context context , View layoutCheckPassword , View layoutSendData){
        this.context = context;
        this.layoutCheckPassword = layoutCheckPassword;
        this.layoutSendData = layoutSendData;

        checkPasswordCreated = new CheckPasswordCreated(context , layoutCheckPassword);
        buttonSubmitData = new ButtonSubmitData(
                layoutSendData,
                context.getString(R.string.dialogFragmentChangePassword_textView_titleBtnSubNewPassword),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @RequiresApi(api = Build.VERSION_CODES.M)
                    @Override
                    public void onclick() {
                        String password = checkPasswordCreated.checkPasswordInserted();
                        if (!password.equals("")){
                            subNewPasswordClient(password);
                        }
                    }
                });
    }


    @Override
    public void onAttach(DialogFragmentChangePasswordContract.DialogFragmentChangePasswordView view) {
        this.view = view;
        dialogFragmentChangePasswordModel = new DialogFragmentChangePasswordModel(context);
    }


    public void subNewPasswordClient(String newPassword){
        String lastPassword = view.getLastPasswordClient();

        dialogFragmentChangePasswordModel.setOnSubNewPasswordClient(
                lastPassword,
                newPassword,
                new DialogFragmentChangePasswordModel.OnSubNewPasswordClient() {
                    @Override
                    public void onGetData(int data) {
                        if (data == 1){
                            Toast.makeText(context , context.getString(R.string.succSubNewPasswordClient) , Toast.LENGTH_SHORT).show();
                            view.dismissDialogFragmentChangePassword();
                        }
                        else {
                            Toast.makeText(context , context.getString(R.string.errorInvalidDataSubNewPasswordClient) , Toast.LENGTH_SHORT).show();
                        }
                    }
                    @Override
                    public void onGetError() {
                        Toast.makeText(context , context.getString(R.string.errorSubNewPasswordClient) , Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    @Override
    public void subForgetLastPasswordClient() {
        dialogFragmentChangePasswordModel.setOnSubForgetLastPasswordClient(
                new DialogFragmentChangePasswordModel.OnSubForgetLastPasswordClient() {
                    @Override
                    public void onGetData(int data) {
                        if (data == 1){
                            Toast.makeText(context , context.getString(R.string.succEmailSubNewPasswordClient) , Toast.LENGTH_SHORT).show();
                            view.dismissDialogFragmentChangePassword();
                        }
                        else if (data == 2){
                            Toast.makeText(context , context.getString(R.string.errorExistEmailSubNewPasswordClient) , Toast.LENGTH_SHORT).show();
                        }
                        else {
                            Toast.makeText(context , context.getString(R.string.errorSubNewPasswordClient) , Toast.LENGTH_SHORT).show();
                        }
                    }
                    @Override
                    public void onGetError() {
                        Toast.makeText(context , context.getString(R.string.errorSubNewPasswordClient) , Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
