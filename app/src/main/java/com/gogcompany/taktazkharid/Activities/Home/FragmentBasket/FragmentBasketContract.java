package com.gogcompany.taktazkharid.Activities.Home.FragmentBasket;

import com.gogcompany.taktazkharid.RecyclerView.Basket.RecyclerViewListBasketInFirstPage;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;
import com.gogcompany.taktazkharid.models.Basket.ModelResultGetFactorBasket;
import com.gogcompany.taktazkharid.models.Basket.ModelResultGetInfoPriceBasket;

import java.util.List;

public interface FragmentBasketContract {

    interface FragmentBasketView extends BaseView {
        void readyRecyclerViewListBasketInFirstPage(List<ModelResultGetFactorBasket> factor , RecyclerViewListBasketInFirstPage recyclerViewListBasketInFirstPage);
        void calculateTotalPriceBasket( ModelResultGetInfoPriceBasket infoPrice);
    }
    interface FragmentBasketPresenter extends BasePresenter<FragmentBasketView> {
        void refreshGetDataComment();
        void gotoOrderActivity();
    }

}
