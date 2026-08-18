package com.gogcompany.taktazkharid.Activities.Home;

import android.graphics.drawable.Drawable;

import com.gogcompany.taktazkharid.adapters.HomeViewPagerAdapter;
import com.gogcompany.taktazkharid.core.BasePresenter;
import com.gogcompany.taktazkharid.core.BaseView;
import com.google.android.material.tabs.TabLayout;

import java.util.List;

public interface HomeContract {
    interface HomeView extends BaseView {

        void setupTabLayoutAndPagerAdapter(HomeViewPagerAdapter homeViewPagerAdapter);
        void gotoBackTabFragment(int tab);
        void getDataItemTabFragment(int tabNum , int ColorItemNotSelected , int ColorItemSelected);

    }
    interface HomePresenter extends BasePresenter<HomeView>{
        boolean goToCategoryFragment();
        boolean goToBasketFragment();
        boolean goToLoginFragment();
        void showTabSelected(int tabNum , boolean createBackStack);
        Boolean setOnBackBtnSelected();
    }
}
