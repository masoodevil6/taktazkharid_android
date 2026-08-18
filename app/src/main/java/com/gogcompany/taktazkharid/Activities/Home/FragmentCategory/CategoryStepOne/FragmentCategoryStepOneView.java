package com.gogcompany.taktazkharid.Activities.Home.FragmentCategory.CategoryStepOne;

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
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewParentCategoryStepOne;

public class FragmentCategoryStepOneView extends Fragment
        implements FragmentCategoryStepOneContract.FragmentCategoryStepOneView {

    View view;
    FragmentCategoryStepOnePresenter fragmentCategoryStepOnePresenter;

    View viewListNav;
    RecyclerView listCategory;

    View layoutCheckExistNet;

    OnFinishCategoryStepOne onFinishCategoryStepOne;
    Context context;
    public FragmentCategoryStepOneView(Context context , OnFinishCategoryStepOne onFinishCategoryStepOne){
        this.onFinishCategoryStepOne = onFinishCategoryStepOne;
        this.context = context;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_category_step_one_in_home_activity , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
    }


    private void castViews() {
        viewListNav = (View) view.findViewById(R.id.layout_fragmentCategoryStepOne_listNav);
        listCategory = (RecyclerView) view.findViewById(R.id.recyclerView_fragmentCategoryStepOne_listCategory);
        layoutCheckExistNet = (View) view.findViewById(R.id.layout_fragmentCategoryStepOne_checkNet);
    }

    private void preparationMVP() {
        fragmentCategoryStepOnePresenter = new FragmentCategoryStepOnePresenter(context , viewListNav ,layoutCheckExistNet);
        fragmentCategoryStepOnePresenter.onAttach(this);
    }

    @Override
    public void setOnGetAdapterCategory(RecyclerViewParentCategoryStepOne adapterCategory) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(
                getContext() , RecyclerView.VERTICAL , false
        );
        listCategory.setLayoutManager(linearLayoutManager);
        listCategory.setAdapter(adapterCategory);
    }

    @Override
    public void setOnClickItemChildCategory(int categoryId) {
        onFinishCategoryStepOne.OnFinish(categoryId);
    }

    public interface OnFinishCategoryStepOne{
        void OnFinish(int categoryId);
    }


    @Override
    public void onPause() {
        super.onPause();
    }

    @Override
    public void onResume() {
        super.onResume();
    }

    @Override
    public void onDestroy() {
        fragmentCategoryStepOnePresenter.onDetach();
        super.onDestroy();
    }
}
