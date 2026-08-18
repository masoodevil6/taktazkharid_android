package com.gogcompany.taktazkharid.Activities.Home.FragmentHome;

import com.gogcompany.taktazkharid.RecyclerView.Public.RecyclerViewLastArticle;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewListNavStepSelection;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListSliderProduct;
import com.gogcompany.taktazkharid.RecyclerView.Public.RecyclerViewListSocial;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentHomeContract {
    interface FragmentHomeView extends BaseView{
        void setupRecyclerViewNavStepThree(RecyclerViewListNavStepSelection recyclerViewListNavStepThree);
        void setupRecyclerViewNavStepTwo(RecyclerViewListNavStepSelection recyclerViewListNavStepTwo);
        void setupRecyclerViewListProduct(RecyclerViewListSliderProduct recyclerViewListSliderProduct);
        void setupRecyclerViewListSocial(RecyclerViewListSocial recyclerViewListSocial);
        void setupRecyclerViewLastArticle(RecyclerViewLastArticle recyclerViewLastArticle);
    }
    interface FragmentHomePresenter extends BasePresenter<FragmentHomeView>{

    }
}
