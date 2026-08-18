package com.gogcompany.taktazkharid.Activities.Home;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.widget.ViewPager2;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.adapters.HomeViewPagerAdapter;

public class HomeActivity extends AppCompatActivity implements HomeContract.HomeView , View.OnClickListener {

    HomePresenter homePresenter;
    LinearLayout itemTabProfile, itemTabBasket , itemTabCategory , itemTabHome;
    ImageView imageTabProfile , imageTabBasket , imageTabCategory , imageTabHome;
    TextView textTabProfile , textTabBasket , textTabCategory , textTabHome;

    FragmentManager fragmentManager;

    ViewPager2 viewPager;

    int categoryStep = 0;
    int categoryId = 0;
    boolean gotoBasketFragment;
    boolean gotoLoginFragment;
    Boolean isFirstActivity;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        getIntents();
        castViews();
        preparationMVP();
        pageAction();
    }

    private void getIntents() {

        Bundle bundle= getIntent().getExtras();
        if (bundle!= null) {// to avoid the NullPointerException
            categoryStep = getIntent().getExtras().getInt("categoryStep" , 0);
            categoryId = getIntent().getExtras().getInt("categoryId" , 0);
            gotoBasketFragment = getIntent().getExtras().getBoolean("gotoBasketFragment" , false);
            gotoLoginFragment = getIntent().getExtras().getBoolean("gotoLoginFragment" , false);
            isFirstActivity = false;
        }
        else {
            isFirstActivity = true;
        }

    }


    private void castViews() {
        viewPager = (ViewPager2) findViewById(R.id.viewPager_homeActivity_fragments);

        itemTabProfile = (LinearLayout) findViewById(R.id.linearLayout_HomeActivity_itemTabProfile);
        itemTabBasket = (LinearLayout) findViewById(R.id.linearLayout_HomeActivity_itemTabBasket);
        itemTabCategory = (LinearLayout) findViewById(R.id.linearLayout_HomeActivity_itemTabCategory);
        itemTabHome = (LinearLayout) findViewById(R.id.linearLayout_HomeActivity_itemTabHome);

        imageTabProfile = (ImageView) findViewById(R.id.imageView_HomeActivity_itemTabProfile);
        imageTabBasket = (ImageView) findViewById(R.id.imageView_HomeActivity_itemTabBasket);
        imageTabCategory = (ImageView) findViewById(R.id.imageView_HomeActivity_itemTabCategory);
        imageTabHome = (ImageView) findViewById(R.id.imageView_HomeActivity_itemTabHome);

        textTabProfile = (TextView) findViewById(R.id.textView_HomeActivity_itemTabProfile);
        textTabBasket = (TextView) findViewById(R.id.textView_HomeActivity_itemTabBasket);
        textTabCategory = (TextView) findViewById(R.id.textView_HomeActivity_itemTabCategory);
        textTabHome = (TextView) findViewById(R.id.textView_HomeActivity_itemTabHome);
    }


    private void preparationMVP() {
        fragmentManager = getSupportFragmentManager();
        homePresenter = new HomePresenter(isFirstActivity ,gotoBasketFragment,gotoLoginFragment,  fragmentManager ,HomeActivity.this , getLifecycle() , categoryStep , categoryId);
        homePresenter.onAttach(this);
    }


    @Override
    public void setupTabLayoutAndPagerAdapter(HomeViewPagerAdapter homeViewPagerAdapter) {
        viewPager.setAdapter(homeViewPagerAdapter);
        viewPager.setUserInputEnabled(false);
        if (homePresenter.goToCategoryFragment()){
            selectedTab(1 , false);
        }
        else if (homePresenter.goToBasketFragment()){
            selectedTab(2 , false);
        }
        else if (homePresenter.goToLoginFragment()){
            selectedTab(3 , false);
        }

        /*for (int i = 0 ; i < fragmentTitles.size(); i++){
            TabLayout.Tab tab = tabs.newTab()
                    .setText(fragmentTitles.get(i))
                    .setIcon(fragmentIcons.get(i));
            tabs.addTab(tab);
        }*/

    }






    private void pageAction() {

        /*tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });*/

       /* viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                //tabs.selectTab(tabs.getTabAt(position));

                selectedTab(position , true);
            }
        });*/


        itemTabProfile.setOnClickListener(this);
        itemTabBasket.setOnClickListener(this);
        itemTabCategory.setOnClickListener(this);
        itemTabHome.setOnClickListener(this);
    }



    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.linearLayout_HomeActivity_itemTabHome:
                selectedTab(0 , true);
                break;
            case R.id.linearLayout_HomeActivity_itemTabCategory:
                selectedTab(1 , true);
                break;
            case R.id.linearLayout_HomeActivity_itemTabBasket:
                selectedTab(2 , true);
                break;
            case R.id.linearLayout_HomeActivity_itemTabProfile:
                selectedTab(3 , true);
                break;
        }
    }

    private void selectedTab(int itemId , boolean createBackStack){
        viewPager.setCurrentItem(itemId);
        homePresenter.showTabSelected(itemId , createBackStack);
    }


    @Override
    public void getDataItemTabFragment(int tabNum, int ColorItemNotSelected, int ColorItemSelected) {

        imageTabProfile.setColorFilter(ColorItemNotSelected);
        imageTabBasket.setColorFilter(ColorItemNotSelected);
        imageTabCategory.setColorFilter(ColorItemNotSelected);
        imageTabHome.setColorFilter(ColorItemNotSelected);
        textTabProfile.setTextColor(ColorItemNotSelected);
        textTabBasket.setTextColor(ColorItemNotSelected);
        textTabCategory.setTextColor(ColorItemNotSelected);
        textTabHome.setTextColor(ColorItemNotSelected);

        switch (tabNum){
            case 0:
                textTabHome.setTextColor(ColorItemSelected);
                imageTabHome.setColorFilter(ColorItemSelected);
                break;
            case 1:
                textTabCategory.setTextColor(ColorItemSelected);
                imageTabCategory.setColorFilter(ColorItemSelected);
                break;
            case 2:
                textTabBasket.setTextColor(ColorItemSelected);
                imageTabBasket.setColorFilter(ColorItemSelected);
                break;
            case 3:
                textTabProfile.setTextColor(ColorItemSelected);
                imageTabProfile.setColorFilter(ColorItemSelected);
                break;
        }
    }

    @Override
    public void gotoBackTabFragment(int tab) {
        selectedTab(tab , false);
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onBackPressed() {
        Boolean goBack = homePresenter.setOnBackBtnSelected();
        if (goBack){
            super.onBackPressed();
        }

    }


    @Override
    protected void onDestroy() {
        homePresenter.onDetach();
        super.onDestroy();
    }


}