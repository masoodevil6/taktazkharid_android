package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.DialogFragmentChangePasswrod;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;

import com.gogcompany.taktazkharid.R;

public class DialogFragmentChangePasswordView extends DialogFragment
        implements DialogFragmentChangePasswordContract.DialogFragmentChangePasswordView {

    DialogFragmentChangePasswordPresenter dialogFragmentChangePasswordPresenter;
    View view;
    CardView btnForgetLastPassword;

    ImageView btnBack;
    EditText clientLastPassword;
    View layoutCheckPassword , layoutSendData;

    public DialogFragmentChangePasswordView(){

    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_fragment_change_password , container , false);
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
        btnBack = (ImageView)view.findViewById(R.id.imageView_dialogFragmentChangePassword_btnBack);
        clientLastPassword = (EditText)view.findViewById(R.id.editText_dialogFragmentChangePassword_clientLastPassword);
        btnForgetLastPassword = (CardView)view.findViewById(R.id.cardView_dialogFragmentChangePassword_btnForgetLastPassword);
        layoutCheckPassword = (View) view.findViewById(R.id.layout_dialogFragmentChangePassword_checkPassword);
        layoutSendData = (View) view.findViewById(R.id.layout_dialogFragmentChangePassword_sendData);
    }

    private void preparationMVP() {
        dialogFragmentChangePasswordPresenter = new DialogFragmentChangePasswordPresenter(getContext() , layoutCheckPassword , layoutSendData);
        dialogFragmentChangePasswordPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        btnForgetLastPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogFragmentChangePasswordPresenter.subForgetLastPasswordClient();
            }
        });
    }

    @Override
    public String getLastPasswordClient() {
        return clientLastPassword.getText().toString();
    }

    @Override
    public void dismissDialogFragmentChangePassword() {
        dismiss();
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }

    @Override
    public void onDestroy() {
        dialogFragmentChangePasswordPresenter.onDetach();
        super.onDestroy();
    }
}
