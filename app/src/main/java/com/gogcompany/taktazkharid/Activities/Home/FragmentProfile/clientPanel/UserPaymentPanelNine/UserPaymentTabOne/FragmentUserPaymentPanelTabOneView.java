package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.UserPaymentTabOne;

import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListPaymentActive;

public class FragmentUserPaymentPanelTabOneView extends Fragment
        implements FragmentUserPaymentPanelTabOneContract.FragmentUserPaymentPanelTabOneView {

    FragmentUserPaymentPanelTabOnePresenter fragmentUserPaymentPanelPresenter;
    View view;

    EditText valRequestPrice;
    TextView valTextRequestPrice , valTotalPrice;
    RecyclerView listPayment;
    View checkNet;
    View btnUserPayment;
    RelativeLayout formRequestPayment;
    LinearLayout formErrorService;

    OnCallBackFragmentTabOne onCallBackFragmentTabOne;
    public FragmentUserPaymentPanelTabOneView(OnCallBackFragmentTabOne onCallBackFragmentTabOne){
        this.onCallBackFragmentTabOne = onCallBackFragmentTabOne;
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_user_payment_panel_tab_one, container , false);
        return view;
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }


    private void castViews() {
        valRequestPrice = (EditText) view.findViewById(R.id.editText_fragmentUserPaymentPanel_valRequestPrice);
        valTextRequestPrice = (TextView) view.findViewById(R.id.textView_fragmentUserPaymentPanel_valTextRequestPrice);
        valTotalPrice = (TextView) view.findViewById(R.id.textView_fragmentUserPaymentPanel_valTotalPrice);
        listPayment = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentUserPaymentPanel_listPayment);
        checkNet = (View) view.findViewById(R.id.layout_fragmentUserPaymentPanel_checkNet);
        btnUserPayment = (View) view.findViewById(R.id.layout_fragmentUserPaymentPanel_btnUserPayment);
        formRequestPayment = (RelativeLayout) view.findViewById(R.id.relativeLayout_fragmentUserPaymentPanel_formRequestPayment);
        formErrorService = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentUserPaymentPanel_formErrorService);
    }

    private void preparationMVP() {
        fragmentUserPaymentPanelPresenter = new FragmentUserPaymentPanelTabOnePresenter(getContext() , checkNet , btnUserPayment);
        fragmentUserPaymentPanelPresenter.onAttach(this);
    }


    @RequiresApi(api = Build.VERSION_CODES.N)
    private void actionPage() {

        valRequestPrice.setText(1000+"");
        valRequestPrice.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String request = valRequestPrice.getText().toString();
                int requestPrice = 0;
                if (request.length() > 0){
                    requestPrice = Integer.parseInt(request);
                }
                fragmentUserPaymentPanelPresenter.onChangeRequestPriceClient(requestPrice);
            }


        });
    }


    @Override
    public void readyRecyclerViewListPaymentActive(boolean existPaymentActive, RecyclerViewListPaymentActive recyclerViewListPaymentActive) {
        if (existPaymentActive){
            formRequestPayment.setVisibility(View.VISIBLE);
            formErrorService.setVisibility(View.GONE);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
            listPayment.setLayoutManager(linearLayoutManager);
            listPayment.setAdapter(recyclerViewListPaymentActive);
        }
        else {
            formRequestPayment.setVisibility(View.GONE);
            formErrorService.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void getChangeValRequestPaymentClient(String requestPrice, String totalPrice) {
        valTextRequestPrice.setText(requestPrice);
        valTotalPrice.setText(totalPrice);
    }



    @Override
    public void onDetach() {
        super.onDetach();
    }

    public interface OnCallBackFragmentTabOne{

    }


    @Override
    public void onDestroy() {
        fragmentUserPaymentPanelPresenter.onDetach();
        super.onDestroy();
    }
}
