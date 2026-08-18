package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FavoritesArticlePanelSeven;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListArticleFavorites;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentFavoritesArticlePanelContract {
    interface FragmentFavoritesArticlePanelView extends BaseView{
        void readyRecyclerViewListArticleFavorites(boolean existArticleFavorites , RecyclerViewListArticleFavorites recyclerViewListArticleFavorites);
    }
    interface FragmentFavoritesArticlePanelPresenter extends BasePresenter<FragmentFavoritesArticlePanelView>{
        void startGetMoreListArticleFavoritesPanel(LinearLayoutManager linearLayoutManager);
    }
}
