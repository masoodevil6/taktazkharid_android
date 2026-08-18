package com.gogcompany.taktazkharid.Activities.Home.FragmentBasket;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Basket.RecyclerViewListBasketInFirstPage;
import com.gogcompany.taktazkharid.models.Basket.ModelResultGetFactorBasket;
import com.gogcompany.taktazkharid.models.Basket.ModelResultGetInfoPriceBasket;

import java.util.List;

public class FragmentBasketView extends Fragment
        implements FragmentBasketContract.FragmentBasketView{

    FragmentBasketPresenter fragmentBasketPresenter;
    View view;

    LinearLayout layoutEmptyBasket;
    RelativeLayout layoutBasket;
    RecyclerView listBasket;
    TextView valNumProduct , valPriceProduct , valOffProduct , valTotalProduct , txtTotalOrder;
    CardView btnGotoBasketActivity;
    View checkNet;

    public FragmentBasketView(){
    }



    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_basket_in_home_activity , container , false);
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
        layoutEmptyBasket = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentBasketInHomeActivity_layoutEmptyBasket);
        layoutBasket = (RelativeLayout) view.findViewById(R.id.relativeLayout_fragmentBasketInHomeActivity_layoutBasket);
        listBasket = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentBasketInHomeActivity_listBasket);
        valNumProduct = (TextView) view.findViewById(R.id.textView_fragmentBasketInHomeActivity_valNumProduct);
        valPriceProduct = (TextView) view.findViewById(R.id.textView_fragmentBasketInHomeActivity_valPriceProduct);
        valOffProduct = (TextView) view.findViewById(R.id.textView_fragmentBasketInHomeActivity_valOffProduct);
        valTotalProduct = (TextView) view.findViewById(R.id.textView_fragmentBasketInHomeActivity_valTotalProduct);
        btnGotoBasketActivity = (CardView) view.findViewById(R.id.cardView_fragmentBasketInHomeActivity_btnGotoBasketActivity);
        checkNet = (View) view.findViewById(R.id.fragmentBasketInHomeActivity_checkNet);
        txtTotalOrder = (TextView) view.findViewById(R.id.textView_fragmentBasketInHomeActivity_txtTotalOrder);
    }

    private void preparationMVP() {
        fragmentBasketPresenter = new FragmentBasketPresenter(getContext() , checkNet);
        fragmentBasketPresenter.onAttach(this);
    }

    private void actionPage() {
        btnGotoBasketActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fragmentBasketPresenter.gotoOrderActivity();
            }
        });
    }


    @Override
    public void onResume() {
        super.onResume();
        fragmentBasketPresenter.refreshGetDataComment();
    }

    @Override
    public void onPause() {
        super.onPause();
        layoutEmptyBasket.setVisibility(View.GONE);
        layoutBasket.setVisibility(View.GONE);
    }

    @Override
    public void readyRecyclerViewListBasketInFirstPage(
            List<ModelResultGetFactorBasket> factor,
            RecyclerViewListBasketInFirstPage recyclerViewListBasketInFirstPage) {

        if (factor.size() > 0){
            layoutEmptyBasket.setVisibility(View.GONE);
            layoutBasket.setVisibility(View.VISIBLE);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
            listBasket.setLayoutManager(linearLayoutManager);
            listBasket.setAdapter(recyclerViewListBasketInFirstPage);

        }
        else {
            layoutEmptyBasket.setVisibility(View.VISIBLE);
            layoutBasket.setVisibility(View.GONE);
        }
    }

    @Override
    public void calculateTotalPriceBasket(ModelResultGetInfoPriceBasket infoPrice) {
        String passPrice = getString(R.string.recyclerViewListBasketInFirstPage_textView_titlePassTotalPriceProduct);
        valNumProduct.setText(infoPrice.getNumInBasket() + " ");
        valPriceProduct.setText(infoPrice.getTotalProduct()  + " "  + passPrice);
        valOffProduct.setText(infoPrice.getTotalOff()  + " " + passPrice);
        valTotalProduct.setText(infoPrice.getTotalOrder()  + " " + passPrice);
        txtTotalOrder.setText(infoPrice.getTotalOrder() + " " + passPrice);
    }






    @Override
    public void onDestroy() {
        fragmentBasketPresenter.onDetach();
        super.onDestroy();
    }
}
