package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.ListOrderClient;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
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
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListOrderClient;
import com.gogcompany.taktazkharid.models.Login.DataOrderClient.ModelResultDataOrderClient;

public class FragmentListOrderClientView extends Fragment
        implements FragmentListOrderClientContract.FragmentListOrderClientView {

    FragmentListOrderClientPresenter fragmentListOrderClientPresenter;

    View view;

    String resNumOrder = "";


    ImageView btnBack;
    CardView btnTabSearchOrderClient , btnTabListOrderClient;
    TextView titleTabSearchOrderClient , titleTabListOrderClient;
    RelativeLayout tabSearchOrderClient , tabListOrderClient;

    EditText valSearchResOrder;
    View btnSearchResOrder , checkNet;
    RecyclerView listOrderClient;
    LinearLayout notExistOrder;


    OnGetOrderClient onGetOrderClient;
    public FragmentListOrderClientView(OnGetOrderClient onGetOrderClient){
        this.onGetOrderClient = onGetOrderClient;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_list_order_client , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }

    private void getIntents() {

        Intent intentReceived = getActivity().getIntent();
        Bundle data = intentReceived.getExtras();
        if(data != null){
            resNumOrder = data.getString("resOrder" , "");
        }
    }

    private void castViews() {
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentListOrderClient_btnBack);
        btnTabSearchOrderClient = (CardView) view.findViewById(R.id.cardView_fragmentListOrderClient_btnTabSearchOrderClient);
        btnTabListOrderClient = (CardView) view.findViewById(R.id.cardView_fragmentListOrderClient_btnTabListOrderClient);
        titleTabSearchOrderClient = (TextView) view.findViewById(R.id.textView_fragmentListOrderClient_titleTabSearchOrderClient);
        titleTabListOrderClient = (TextView) view.findViewById(R.id.textView_fragmentListOrderClient_titleTabListOrderClient);
        tabSearchOrderClient = (RelativeLayout) view.findViewById(R.id.relativeLayout_fragmentListOrderClient_tabSearchOrderClient);
        tabListOrderClient = (RelativeLayout) view.findViewById(R.id.relativeLayout_fragmentListOrderClient_tabListOrderClient);

        valSearchResOrder = (EditText) view.findViewById(R.id.editText_fragmentProfilePanelOneClient_valSearchResOrder);
        btnSearchResOrder = (View) view.findViewById(R.id.layout_fragmentListOrderClient_btnSearchResOrder);

        listOrderClient = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentListOrderClient_listOrderClient);
        notExistOrder = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentListOrderClient_notExistOrder);
        checkNet = (View) view.findViewById(R.id.layout_fragmentListOrderClient_checkNet);
    }

    private void preparationMVP() {
        fragmentListOrderClientPresenter = new FragmentListOrderClientPresenter(getContext() , resNumOrder , checkNet , btnSearchResOrder);
        fragmentListOrderClientPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
        btnTabSearchOrderClient.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View v) {
                selectTabOrderClient("searchOrder");
            }
        });
        btnTabListOrderClient.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View v) {
                selectTabOrderClient("listOrder");
            }
        });
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    private void selectTabOrderClient(String tabName) {
        int colorSelectedTab = getContext().getColor(R.color.lightBlue_300);
        int colorDisSelectedTab = getContext().getColor(R.color.white);
        int colorDisSelectedText = getContext().getColor(R.color.grey_600);

        btnTabSearchOrderClient.setCardBackgroundColor(colorDisSelectedTab);
        btnTabListOrderClient.setCardBackgroundColor(colorDisSelectedTab);
        titleTabSearchOrderClient.setTextColor(colorDisSelectedText);
        titleTabListOrderClient.setTextColor(colorDisSelectedText);
        tabSearchOrderClient.setVisibility(View.GONE);
        tabListOrderClient.setVisibility(View.GONE);
        if (tabName.equals("searchOrder")){
            btnTabSearchOrderClient.setCardBackgroundColor(colorSelectedTab);
            titleTabSearchOrderClient.setTextColor(colorDisSelectedTab);
            tabSearchOrderClient.setVisibility(View.VISIBLE);
        }
        else if (tabName.equals("listOrder")){
            btnTabListOrderClient.setCardBackgroundColor(colorSelectedTab);
            titleTabListOrderClient.setTextColor(colorDisSelectedTab);
            tabListOrderClient.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public String getInputResOrderSearched() {
        return valSearchResOrder.getText().toString();
    }



    @Override
    public void readyRecyclerViewListOrderClient(int sizeOfList , RecyclerViewListOrderClient recyclerViewListOrderClient) {
        if (sizeOfList > 0){
            listOrderClient.setVisibility(View.VISIBLE);
            notExistOrder.setVisibility(View.GONE);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
            listOrderClient.setLayoutManager(linearLayoutManager);
            listOrderClient.setAdapter(recyclerViewListOrderClient);
            scrollGetMoreData();
        }
        else {
            listOrderClient.setVisibility(View.GONE);
            notExistOrder.setVisibility(View.VISIBLE);
        }

    }

    private void scrollGetMoreData() {
        listOrderClient.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                fragmentListOrderClientPresenter.startGetMoreOrderClient(linearLayoutManager);
            }
        });
    }


    @Override
    public void onGetOrderSelected(ModelResultDataOrderClient orderClient) {
        onGetOrderClient.onGetOrder(orderClient);
    }

    public interface OnGetOrderClient{
        void onGetOrder(ModelResultDataOrderClient orderClient);
    }

    @Override
    public void onDestroy() {
        fragmentListOrderClientPresenter.onDetach();
        super.onDestroy();
    }
}
