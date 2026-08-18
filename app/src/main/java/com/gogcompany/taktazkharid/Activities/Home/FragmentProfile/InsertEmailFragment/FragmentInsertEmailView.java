package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.InsertEmailFragment;

import android.os.Build;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.gogcompany.taktazkharid.R;

public class FragmentInsertEmailView extends Fragment implements FragmentInsertEmailContract.FragmentProfileView {

    TextView textStateLogin;
    EditText clientEmail;

    View view;
    FragmentInsertEmailPresenter fragmentProfilePresenter;
    View viewButtonSubmit;

    public FragmentInsertEmailView(){

    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_profile_insert_email, container , false);
        return view;
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
    }


    @RequiresApi(api = Build.VERSION_CODES.N)
    private void castViews() {
        textStateLogin = (TextView) view.findViewById(R.id.TextView_fragmentProfile_textStateLogin);
        textStateLogin.setMovementMethod(LinkMovementMethod.getInstance());
        clientEmail = (EditText) view.findViewById(R.id.editText_fragmentProfile_clientEmail);
        viewButtonSubmit = view.findViewById(R.id.layout_fragmentSendEmail);
    }

    private void preparationMVP() {
        fragmentProfilePresenter = new FragmentInsertEmailPresenter(view.getContext() , viewButtonSubmit);
        fragmentProfilePresenter.onAttach(this);
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onClickSubmitData() {
        fragmentProfilePresenter.submitEmailClient(clientEmail.getText().toString());
    }

    OnFinishInsertEmail onFinishInsertEmail;
    @Override
    public void onFinishInsertEmail(String email , String type) {
        onFinishInsertEmail.onFinish(email , type);
    }

    public void setOnFinishInsertEmail(OnFinishInsertEmail onFinishInsertEmail){
        this.onFinishInsertEmail = onFinishInsertEmail;
    }

    public interface OnFinishInsertEmail{
        void onFinish(String email , String type);
    }

    @Override
    public void onDestroy() {
        fragmentProfilePresenter.onDetach();
        super.onDestroy();
    }
}
