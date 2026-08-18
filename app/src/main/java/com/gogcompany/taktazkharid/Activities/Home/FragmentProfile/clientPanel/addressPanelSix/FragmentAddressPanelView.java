package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.addressPanelSix;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListAddressClient;

public class FragmentAddressPanelView extends Fragment
        implements FragmentAddressPanelContract.FragmentAddressPanelView {

    View view;
    FragmentAddressPanelPresenter fragmentAddressPanelPresenter;


    CardView btnAddNewAddress;
    ImageView btnBack;
    RecyclerView listAddress;
    LinearLayout layoutEmptyListAddress , formAddAddress;
    View checkNet;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_address_panel , container , false);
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
        checkNet = (View) view.findViewById(R.id.layout_fragmentAddressPanel_checkNet);

        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentAddressPanel_btnBack);
        btnAddNewAddress = (CardView) view.findViewById(R.id.cardView_fragmentAddressPanel_btnAddNewAddress);
        listAddress = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentAddressPanel_listAddress);
        layoutEmptyListAddress = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentAddressPanel_layoutEmptyListAddress);

        formAddAddress = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentAddressPanel_formAddAddress);
    }

    private void preparationMVP() {
        fragmentAddressPanelPresenter = new FragmentAddressPanelPresenter(getContext() , checkNet , getChildFragmentManager());
        fragmentAddressPanelPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
        btnAddNewAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentAddressPanelPresenter.gotoAddNewAddressClient();
            }
        });
    }

    @Override
    public void readyRecyclerViewListAddressClient(boolean existListAddress , boolean isFullAddress , RecyclerViewListAddressClient recyclerViewListAddressClient) {
        if (existListAddress){
            listAddress.setVisibility(View.VISIBLE);
            layoutEmptyListAddress.setVisibility(View.GONE);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
            listAddress.setLayoutManager(linearLayoutManager);
            listAddress.setAdapter(recyclerViewListAddressClient);
        }
        else {
            layoutEmptyListAddress.setVisibility(View.VISIBLE);
            listAddress.setVisibility(View.GONE);
        }


        if (isFullAddress){
            formAddAddress.setVisibility(View.GONE);
        }
        else {
            formAddAddress.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onDestroy() {
        fragmentAddressPanelPresenter.onDetach();
        super.onDestroy();
    }
}
