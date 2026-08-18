package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.CommentPanelFour;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListCommentProductClientPanel;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;

public interface FragmentCommentPanelFourContract {
    interface FragmentCommentPanelFourView extends BaseView{
        void readyRecyclerViewListCommentProductClientPanel(boolean existComment , RecyclerViewListCommentProductClientPanel recyclerViewListCommentProductClientPanel);
    }
    interface FragmentCommentPanelFourPresenter extends BasePresenter<FragmentCommentPanelFourView>{
        void startGetMoreCommentPanel(LinearLayoutManager linearLayoutManager);

    }
}
