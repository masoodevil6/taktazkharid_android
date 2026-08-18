package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.InsertPasswordFragment;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.gogcompany.taktazkharid.R;

public class FragmentInsertPasswordView extends Fragment implements FragmentInsertPasswordContract.FragmentInsertPasswordView {

    View view;
    FragmentInsertPasswordPresenter fragmentInsertPasswordPresenter;

    ImageView btnBack , visitPassword;
    TextView titleEmail , valueEmail;
    EditText clientPassword;
    View viewButtonSubmitPassword;
    Boolean visitablePassword = false;

    String email;
    OnFinishLogin onFinishLogin;
    public FragmentInsertPasswordView(String email , OnFinishLogin onFinishLogin){
        this.email = email;
        this.onFinishLogin = onFinishLogin;
    }



    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_profile_insert_password, container , false);
        return view;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentInsertPassword_btnBack);
        titleEmail = (TextView) view.findViewById(R.id.textView_fragmentInsertPassword_titleEmail);
        valueEmail = (TextView) view.findViewById(R.id.textView_fragmentInsertPassword_valueEmail);
        viewButtonSubmitPassword =  view.findViewById(R.id.layout_fragmentSendPassword);
        valueEmail.setText(email);
        clientPassword = (EditText) view.findViewById(R.id.editText_fragmentInsertPassword_clientPassword);
        visitPassword = (ImageView) view.findViewById(R.id.iamgeView_fragmentInsertPassword_visitPassword);
    }

    private void preparationMVP() {
        fragmentInsertPasswordPresenter = new FragmentInsertPasswordPresenter(view.getContext() , viewButtonSubmitPassword);
        fragmentInsertPasswordPresenter.onAttach(this);
    }

    private void actionPage() {

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });

        visitPassword.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void onClick(View v) {
                Drawable drawableVisitablePassword = getContext().getDrawable(R.drawable.icon_eye_black);
                Drawable drawableNotVisitablePassword = getContext().getDrawable(R.drawable.icon_not_eye_black);
                if (visitablePassword) {
                    visitPassword.setImageDrawable(drawableVisitablePassword);
                    clientPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    visitablePassword= false;
                }
                else{
                    visitPassword.setImageDrawable(drawableNotVisitablePassword);
                    clientPassword.setTransformationMethod(null);
                    visitablePassword = true;
                }

            }
        });

    }

    @Override
    public void onInsertPassword() {
        fragmentInsertPasswordPresenter.submitPasswordClient(email , clientPassword.getText().toString());
    }


    @Override
    public void onFinishGoToClientPanel() {
        onFinishLogin.gotoClientPanel();
    }

    @Override
    public void onFinishGoToInsertEmail() {
        onFinishLogin.gotoInsertEmail();
    }

    public interface OnFinishLogin{
        void gotoInsertEmail();
        void gotoClientPanel();
    }

    @Override
    public void onDestroy() {
        fragmentInsertPasswordPresenter.onDetach();
        super.onDestroy();
    }
}
