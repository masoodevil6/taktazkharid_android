package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FavoritesArticlePanelSeven;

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
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListArticleFavorites;

public class FragmentFavoritesArticlePanelView extends Fragment
        implements FragmentFavoritesArticlePanelContract.FragmentFavoritesArticlePanelView{

    View view;
    FragmentFavoritesArticlePanelPresenter fragmentFavoritesArticlePanelPresenter;

    ImageView btnBack;
    RecyclerView listArticles;
    LinearLayout layoutEmptyListArticle;
    View checkNet;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragement_favorites_article_panel , container , false);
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
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentFavoritesArticlePanel_btnBack);
        listArticles = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentFavoritesArticlePanel_listArticles);
        layoutEmptyListArticle = (LinearLayout) view.findViewById(R.id.linearLayout_fragmentFavoritesArticlePanel_layoutEmptyListArticle);
        checkNet = (View) view.findViewById(R.id.layout_fragmentFavoritesArticlePanel_checkNet);
    }

    private void preparationMVP() {
        fragmentFavoritesArticlePanelPresenter = new FragmentFavoritesArticlePanelPresenter(getContext() , checkNet);
        fragmentFavoritesArticlePanelPresenter.onAttach(this);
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
    public void readyRecyclerViewListArticleFavorites(boolean existArticleFavorites, RecyclerViewListArticleFavorites recyclerViewListArticleFavorites) {
        if (existArticleFavorites){
            layoutEmptyListArticle.setVisibility(View.GONE);
            listArticles.setVisibility(View.VISIBLE);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
            listArticles.setLayoutManager(linearLayoutManager);
            listArticles.setAdapter(recyclerViewListArticleFavorites);
            scrollGetMoreData();
        }
        else {
            layoutEmptyListArticle.setVisibility(View.VISIBLE);
            listArticles.setVisibility(View.GONE);
        }
    }

    private void scrollGetMoreData() {
        listArticles.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                fragmentFavoritesArticlePanelPresenter.startGetMoreListArticleFavoritesPanel(linearLayoutManager);
            }
        });
    }

    @Override
    public void onDestroy() {
        fragmentFavoritesArticlePanelPresenter.onDetach();
        super.onDestroy();
    }
}
