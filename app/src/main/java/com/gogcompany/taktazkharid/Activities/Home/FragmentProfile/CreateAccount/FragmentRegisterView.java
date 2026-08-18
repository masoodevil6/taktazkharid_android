package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.CreateAccount;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.gogcompany.taktazkharid.R;

public class FragmentRegisterView extends Fragment implements FragmentRegisterContract.FragmentRegisterView {

    ImageView btnBack;
    TextView valueEmail;
    View layoutCheckPassword , layoutSendData;

    View view;
    FragmentRegisterPresenter fragmentRegisterPresenter;

    String email;
    public FragmentRegisterView(String email){
        this.email = email;
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_profile_register, container , false);
        return view;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentRegister_btnBack);
        valueEmail = (TextView) view.findViewById(R.id.textView_fragmentRegister_valueEmail);
        valueEmail.setText(email);
        layoutCheckPassword = view.findViewById(R.id.layout_fragmentRegister_checkPassword);
        layoutSendData = view.findViewById(R.id.layout_fragmentRegister_sendData);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        fragmentRegisterPresenter = new FragmentRegisterPresenter(getContext() , email ,layoutCheckPassword , layoutSendData );
        fragmentRegisterPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
    }

    @Override
    public void onDestroy() {
        fragmentRegisterPresenter.onDetach();
        super.onDestroy();
    }
}
