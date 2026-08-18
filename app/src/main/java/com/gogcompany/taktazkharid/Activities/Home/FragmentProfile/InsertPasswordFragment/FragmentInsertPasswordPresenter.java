package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.InsertPasswordFragment;

import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.PopUpWindowMassage;

public class FragmentInsertPasswordPresenter implements FragmentInsertPasswordContract.FragmentInsertPasswordPresenter {

    FragmentInsertPasswordModel fragmentInsertPasswordModel;
    FragmentInsertPasswordContract.FragmentInsertPasswordView view;

    ButtonSubmitData buttonSubmitData;

    Context context;
    View viewButtonSubmitPassword;
    public FragmentInsertPasswordPresenter(Context context ,  View viewButtonSubmitPassword){
        this.context = context;
        buttonSubmitData = new ButtonSubmitData(
                viewButtonSubmitPassword,
                context.getString(R.string.fragmentProfile_button_titleSubmitPassword),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        view.onInsertPassword();
                    }
                });
    }


    @Override
    public void onAttach(FragmentInsertPasswordContract.FragmentInsertPasswordView view) {
        this.view = view;
        fragmentInsertPasswordModel = new FragmentInsertPasswordModel(context);
    }


    @Override
    public void submitPasswordClient(String email , String pass) {
        buttonSubmitData.showProgress();
        fragmentInsertPasswordModel.submitPasswordClient(
                email,
                pass,
                new FragmentInsertPasswordModel.OnFinishSubmitLoginClient() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onFinish(String exp) {
                buttonSubmitData.showButton();
                PopUpWindowMassage popUpWindowMassage = new PopUpWindowMassage(context);
                if (exp.equals("InvalidEmailFormat")){
                    popUpWindowMassage.showMassage(context.getString(R.string.errorFormatEmail));
                    view.onFinishGoToInsertEmail();
                }
                else if (exp.equals("InvalidEmailOrPasswordFormat")){
                    popUpWindowMassage.showMassage(context.getString(R.string.errorEmailOrPassword));
                }
                else if (exp.equals("loginInAccount")){
                    view.onFinishGoToClientPanel();
                }
                buttonSubmitData.showButton();
            }
        });
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
