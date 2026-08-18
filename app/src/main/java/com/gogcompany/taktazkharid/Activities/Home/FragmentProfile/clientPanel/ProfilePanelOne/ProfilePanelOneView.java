package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.ProfilePanelOne;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.ModelResultInfoProfileClient;
import com.gogcompany.taktazkharid.models.Login.ModelSendInfoClient;

public class ProfilePanelOneView extends Fragment
        implements ProfilePanelOneContract.ProfilePanelOneView{

    ProfilePanelOnePresenter profilePanelOnePresenter;
    View view;

    View checkNet;
    ImageView btnBack;
    CardView btnTabEmailClient , btnTabInfoClient;
    TextView titleTabEmailClient , titleTabInfoClient;
    RelativeLayout tabInfoClient , tabEmailClient;

    EditText valNameClient , valFamilyClient , valCodeMeliClient , valPhoneClient , valNewEmailClient;
    View sendDataInfoClient , sendSendNewEmailClient;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_profile_panel_one_client , container , false);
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
        checkNet = (View) view.findViewById(R.id.layout_fragmentProfilePanelOneClient_checkNet);

        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentProfilePanelOneClient_btnBack);
        btnTabEmailClient = (CardView) view.findViewById(R.id.cardView_fragmentProfilePanelOneClient_btnTabEmailClient);
        btnTabInfoClient = (CardView) view.findViewById(R.id.cardView_fragmentProfilePanelOneClient_btnTabInfoClient);
        titleTabEmailClient = (TextView) view.findViewById(R.id.textView_fragmentProfilePanelOneClient_titleTabEmailClient);
        titleTabInfoClient = (TextView) view.findViewById(R.id.textView_fragmentProfilePanelOneClient_titleTabInfoClient);
        tabInfoClient = (RelativeLayout) view.findViewById(R.id.relativeLayout_fragmentProfilePanelOneClient_tabInfoClient);
        tabEmailClient = (RelativeLayout) view.findViewById(R.id.relativeLayout_fragmentProfilePanelOneClient_tabEmailClient);

        valNameClient = (EditText) view.findViewById(R.id.editText_fragmentProfilePanelOneClient_valNameClient);
        valFamilyClient = (EditText) view.findViewById(R.id.editText_fragmentProfilePanelOneClient_valFamilyClient);
        valCodeMeliClient = (EditText) view.findViewById(R.id.editText_fragmentProfilePanelOneClient_valCodeMeliClient);
        valPhoneClient = (EditText) view.findViewById(R.id.editText_fragmentProfilePanelOneClient_valPhoneClient);
        sendDataInfoClient = (View) view.findViewById(R.id.layout_fragmentProfilePanelOneClient_sendDataInfoClient);

        valNewEmailClient = (EditText) view.findViewById(R.id.editText_fragmentProfilePanelOneClient_valNewEmailClient);
        sendSendNewEmailClient = (View) view.findViewById(R.id.layout_fragmentProfilePanelOneClient_sendSendNewEmailClient);
    }

    private void preparationMVP() {
        profilePanelOnePresenter = new ProfilePanelOnePresenter(getContext() , checkNet ,  sendDataInfoClient , sendSendNewEmailClient);
        profilePanelOnePresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
        btnTabEmailClient.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View v) {
                selectTabInfoClient("emailClient");
            }
        });
        btnTabInfoClient.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View v) {
                selectTabInfoClient("infoClient");
            }
        });
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    private void selectTabInfoClient(String tabName){
        int colorSelectedTab = getContext().getColor(R.color.lightBlue_300);
        int colorDisSelectedTab = getContext().getColor(R.color.white);
        int colorDisSelectedText = getContext().getColor(R.color.grey_600);

        btnTabEmailClient.setCardBackgroundColor(colorDisSelectedTab);
        btnTabInfoClient.setCardBackgroundColor(colorDisSelectedTab);
        titleTabEmailClient.setTextColor(colorDisSelectedText);
        titleTabInfoClient.setTextColor(colorDisSelectedText);
        tabInfoClient.setVisibility(View.GONE);
        tabEmailClient.setVisibility(View.GONE);
        if (tabName.equals("emailClient")){
            btnTabEmailClient.setCardBackgroundColor(colorSelectedTab);
            titleTabEmailClient.setTextColor(colorDisSelectedTab);
            tabEmailClient.setVisibility(View.VISIBLE);
        }
        else if (tabName.equals("infoClient")){
            btnTabInfoClient.setCardBackgroundColor(colorSelectedTab);
            titleTabInfoClient.setTextColor(colorDisSelectedTab);
            tabInfoClient.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void getInfoClientProfile(ModelResultInfoProfileClient data) {
        valNameClient.setText(data.getUserName());
        valFamilyClient.setText(data.getUserFamily());
        valCodeMeliClient.setText(data.getUserCodeMeli());
        valPhoneClient.setText(data.getUserPhone());
        valNewEmailClient.setText(data.getUserEmail());
    }

    @Override
    public ModelSendInfoClient getInfoClient() {
        ModelSendInfoClient infoClient = new ModelSendInfoClient();
        infoClient.setClientName(valNameClient.getText().toString());
        infoClient.setClientFamily(valFamilyClient.getText().toString());
        infoClient.setClientCodeMeli(valCodeMeliClient.getText().toString());
        infoClient.setClientPhone(valPhoneClient.getText().toString());
        return infoClient;
    }

    @Override
    public String getNewEmailClient() {
        return valNewEmailClient.getText().toString();
    }

    @Override
    public void onDestroy() {
        profilePanelOnePresenter.onDetach();
        super.onDestroy();
    }
}
