package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.CommentPanelFour;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListCommentProductClientPanel;

public class FragmentCommentPanelFourView extends Fragment
        implements FragmentCommentPanelFourContract.FragmentCommentPanelFourView{

    FragmentCommentPanelFourPresenter fragmentCommentPanelFourPresenter;
    View view;

    ImageView btnBack;
    View checkNet;
    RecyclerView listComment;
    LinearLayout layoutEmptyComment;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_comment_product_panel_four , container , false);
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
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentCommentProductPanelFour_btnBack);
        checkNet = (View) view.findViewById(R.id.layout_fragmentCommentProductPanelFour_checkNet);
        listComment = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentCommentProductPanelFour_listComment);
        layoutEmptyComment = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentCommentProductPanelFour_layoutEmptyComment);
    }

    private void preparationMVP() {
        fragmentCommentPanelFourPresenter = new FragmentCommentPanelFourPresenter(getContext() , checkNet);
        fragmentCommentPanelFourPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().onBackPressed();
            }
        });
    }


    @Override
    public void readyRecyclerViewListCommentProductClientPanel(boolean existComment ,
                                                               RecyclerViewListCommentProductClientPanel recyclerViewListCommentProductClientPanel) {

        if (existComment){
            layoutEmptyComment.setVisibility(View.GONE);
            listComment.setVisibility(View.VISIBLE);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
            listComment.setLayoutManager(linearLayoutManager);
            listComment.setAdapter(recyclerViewListCommentProductClientPanel);
            scrollGetMoreData();
        }
        else {
            layoutEmptyComment.setVisibility(View.VISIBLE);
            listComment.setVisibility(View.GONE);
        }


    }

    private void scrollGetMoreData() {
        listComment.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                fragmentCommentPanelFourPresenter.startGetMoreCommentPanel(linearLayoutManager);
            }
        });
    }


    @Override
    public void onDestroy() {
        fragmentCommentPanelFourPresenter.onDetach();
        super.onDestroy();
    }


}
