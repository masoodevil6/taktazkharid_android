package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.InsertEmailFragment;

import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.PopUpWindowMassage;

public class FragmentInsertEmailPresenter implements FragmentInsertEmailContract.FragmentProfilePresenter {

    FragmentInsertEmailContract.FragmentProfileView view;
    FragmentInsertEmailModel fragmentProfileModel;

    Context context;
    ButtonSubmitData buttonSubmitData;

    public FragmentInsertEmailPresenter(Context context , View ViewButtonSubmit){
        this.context = context;
        buttonSubmitData = new ButtonSubmitData(ViewButtonSubmit, context.getString(R.string.fragmentProfile_button_titleSubmitEmail), new ButtonSubmitData.OnClickButtonSubmit() {
            @Override
            public void onclick() {
                view.onClickSubmitData();
            }
        });
    }

    @Override
    public void onAttach(FragmentInsertEmailContract.FragmentProfileView view) {
        this.view = view;
        fragmentProfileModel = new FragmentInsertEmailModel();
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void submitEmailClient(String email) {
        buttonSubmitData.showProgress();
        PopUpWindowMassage toastMassage = new PopUpWindowMassage(context);
        if (email.equals("")){
            toastMassage.showMassage(context.getString(R.string.emptyEmail));
            buttonSubmitData.showButton();
        }
        else {
            fragmentProfileModel.submitStateEmailClient(email, new FragmentInsertEmailModel.OnGetStateEmailSend() {
                @Override
                public void getState(String state) {
                    if (state.equals("InvalidEmailFormat")){
                        toastMassage.showMassage(context.getString(R.string.errorFormatEmail));
                        buttonSubmitData.showButton();
                    }
                    else {
                        view.onFinishInsertEmail(email , state);
                        buttonSubmitData.showButton();
                    }
                }
            });
        }

    }

    @Override
    public void onDetach() {
        this.view= null;
    }
}
