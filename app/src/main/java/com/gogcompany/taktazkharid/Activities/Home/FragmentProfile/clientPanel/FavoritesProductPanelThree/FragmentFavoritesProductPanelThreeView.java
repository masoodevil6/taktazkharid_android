package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FavoritesProductPanelThree;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewFormListProductFavoritesProduct;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewListCategoryFavoritesProduct;

public class FragmentFavoritesProductPanelThreeView extends Fragment
        implements FragmentFavoritesProductPanelThreeContract.FragmentFavoritesProductPanelThreeView {

    FragmentFavoritesProductPanelThreePresenter fragmentFavoritesProductPanelThreePresenter;

    View view;
    ImageView btnBack;
    RecyclerView listCategory , listProduct;
    View checkNet;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_favorites_product_panel_three , container , false);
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
        btnBack = (ImageView) view.findViewById(R.id.imageView_fragmentFavoritesProductClient_btnBack);
        listCategory = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentFavoritesProductClient_listCategory);
        listProduct = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentFavoritesProductClient_listProduct);
        checkNet = (View) view.findViewById(R.id.layout_fragmentFavoritesProductClient_checkNet);
    }

    private void preparationMVP() {
        fragmentFavoritesProductPanelThreePresenter = new FragmentFavoritesProductPanelThreePresenter(getContext() , checkNet);
        fragmentFavoritesProductPanelThreePresenter.onAttach(this);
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
    public void readyRecyclerViewListCategoryFavoritesProduct(RecyclerViewListCategoryFavoritesProduct recyclerViewListCategoryFavoritesProduct) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listCategory.setLayoutManager(linearLayoutManager);
        listCategory.setAdapter(recyclerViewListCategoryFavoritesProduct);
    }

    @Override
    public void readyRecyclerViewFormListProductFavoritesProduct(RecyclerViewFormListProductFavoritesProduct recyclerViewFormListProductFavoritesProduct) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext() , RecyclerView.VERTICAL , false);
        listProduct.setLayoutManager(linearLayoutManager);
        listProduct.setAdapter(recyclerViewFormListProductFavoritesProduct);
    }

    @Override
    public void onDestroy() {
        fragmentFavoritesProductPanelThreePresenter.onDetach();
        super.onDestroy();
    }


}
