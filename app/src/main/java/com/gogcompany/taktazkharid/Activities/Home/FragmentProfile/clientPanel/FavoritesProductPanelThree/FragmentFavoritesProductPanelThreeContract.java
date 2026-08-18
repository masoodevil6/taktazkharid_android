package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FavoritesProductPanelThree;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewFormListProductFavoritesProduct;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListCategoryFavoritesProduct;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentFavoritesProductPanelThreeContract {
    interface FragmentFavoritesProductPanelThreeView extends BaseView{
        void readyRecyclerViewListCategoryFavoritesProduct(RecyclerViewListCategoryFavoritesProduct recyclerViewListCategoryFavoritesProduct);
        void readyRecyclerViewFormListProductFavoritesProduct(RecyclerViewFormListProductFavoritesProduct recyclerViewFormListProductFavoritesProduct);
    }
    interface FragmentFavoritesProductPanelThreePresenter extends BasePresenter<FragmentFavoritesProductPanelThreeView>{

    }
}
