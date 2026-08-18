package com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.CategoryStepTwo;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListSliderProduct;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewParentCategoryStepTwo;

public class FragmentCategoryStepTwoView extends Fragment
        implements FragmentCategoryStepTwoContract.FragmentCategoryStepTwoView {

    View view;
    FragmentCategoryStepTwoPresenter fragmentCategoryStepTwoPresenter;

    View viewListNav;
    RecyclerView listCategory , listSliderProduct;

    View layoutCheckExistNet;

    int categoryId;
    Context context;
    public FragmentCategoryStepTwoView(Context context , int categoryId){
        this.context = context;
        this.categoryId = categoryId;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_category_step_two_in_home_activity , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
    }

    private void castViews() {
        viewListNav = (View) view.findViewById(R.id.layout_fragmentCategoryStepTwo_listNav);
        listCategory = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentCategoryStepTwo_listCategory);
        listSliderProduct = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentCategoryStepTwo_listSliderProduct);
        layoutCheckExistNet = (View) view.findViewById(R.id.layout_fragmentCategoryStepTwo_checkNet);
    }

    private void preparationMVP() {
        fragmentCategoryStepTwoPresenter = new FragmentCategoryStepTwoPresenter(context , categoryId , viewListNav , layoutCheckExistNet);
        fragmentCategoryStepTwoPresenter.onAttach(this);
    }

    @Override
    public void setOnGetAdapterCategory(RecyclerViewParentCategoryStepTwo adapterCategory , RecyclerViewListSliderProduct adapterListSliderProduct) {
        setupRecyclerViewParentCategoryStepTwo(adapterCategory);
        setupRecyclerViewListSliderProduct(adapterListSliderProduct);
    }

    private void setupRecyclerViewParentCategoryStepTwo(RecyclerViewParentCategoryStepTwo adapterCategory){
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(
                getContext() , RecyclerView.VERTICAL , false
        );
        listCategory.setLayoutManager(linearLayoutManager);
        listCategory.setAdapter(adapterCategory);
    }

    private void setupRecyclerViewListSliderProduct(RecyclerViewListSliderProduct adapterListSliderProduct){
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(
                getContext() , RecyclerView.VERTICAL , false
        );
        listSliderProduct.setLayoutManager(linearLayoutManager);
        listSliderProduct.setAdapter(adapterListSliderProduct);
    }



    @Override
    public void onDestroy() {
        fragmentCategoryStepTwoPresenter.onDetach();
        super.onDestroy();
    }
}
