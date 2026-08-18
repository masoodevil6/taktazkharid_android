package com.gogcompany.taktazkharid.Activities.SearchProduct;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewListProductSearchProduct;
import com.gogcompany.taktazkharid.publicCode.AnimationChangeHeightElement;

public class SearchProductActivity extends AppCompatActivity
        implements SearchProductContract.SearchProductView{

    AnimationChangeHeightElement animFormTool , animLayoutFilter;
    Boolean readyDrawerLayout = false;
    Boolean openDrawerFilterLayout = false;
    InputMethodManager imm;

    SearchProductPresenter searchProductPresenter;


    CardView closeLayoutFilter , btnOpenListComparision;
    LinearLayout layoutSearcher , OffFocusSearcher , btnLayoutFilter , btnSort , formTool;
    EditText searcher;

    ImageView iconBack;
    TextView titleSort , deleteAllFilter , numTotalProductLayoutFilter;
    RelativeLayout layoutFilter , checkNet;
    View viewListNav , layoutBrands , layoutColors , layoutRangePrice , layoutExistFilter;
    RecyclerView listOtherFilter , listProduct;
    LinearLayoutManager linearLayoutManagerListProduct;
    NestedScrollView scrollDataSearch;
    int categoryStep , categoryId;
    boolean loadingMoreData= false;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_product);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }

    private void getIntents() {
        categoryStep = getIntent().getExtras().getInt("categoryStep" , 0);
        categoryId = getIntent().getExtras().getInt("categoryId" , 0);
    }



    private void castViews() {
        imm = (InputMethodManager) this.getSystemService(Context.INPUT_METHOD_SERVICE);

        layoutSearcher = (LinearLayout) findViewById(R.id.layout_searchProductActivity_searcher);
        OffFocusSearcher = (LinearLayout) findViewById(R.id.layout_searchProductActivity_OffFocusSearcher);
        searcher = (EditText) findViewById(R.id.editText_searchProductActivity_searcher);

        iconBack = (ImageView) findViewById(R.id.imageView_searchProductActivity_iconBack);

        layoutFilter = (RelativeLayout) findViewById(R.id.layout_searchProductActivity_filter);
        formTool = (LinearLayout) findViewById(R.id.layout_searchProductActivity_formTool);

        btnLayoutFilter = (LinearLayout) findViewById(R.id.layout_searchProductActivity_btnFilter);
        btnSort = (LinearLayout) findViewById(R.id.layout_searchProductActivity_sort);

        titleSort = (TextView) findViewById(R.id.textView_searchProductActivity_titleSort);
        deleteAllFilter = (TextView) findViewById(R.id.textView_searchProductActivity_deleteAllFilter);
        numTotalProductLayoutFilter = (TextView) findViewById(R.id.textView_searchProductActivity_numTotalProductLayoutFilter);

        closeLayoutFilter = (CardView) findViewById(R.id.cardView_searchProductActivity_closeLayoutFilter);

        checkNet = (RelativeLayout) findViewById(R.id.layout_searchProductActivity_checkNet);
        viewListNav = (View) findViewById(R.id.layout_searchProductActivity_listNav);
        layoutBrands = (View) findViewById(R.id.layout_recyclerView_searchProductActivity_layoutBrands);
        layoutColors = (View) findViewById(R.id.layout_recyclerView_searchProductActivity_layoutColors);
        layoutRangePrice = (View) findViewById(R.id.layout_recyclerView_searchProductActivity_layoutRangePrice);
        layoutExistFilter = (View) findViewById(R.id.layout_searchProductActivity_layoutExistFilter);

        listOtherFilter = (RecyclerView) findViewById(R.id.recyclerView_searchProductActivity_listOtherFilter);

        linearLayoutManagerListProduct = new LinearLayoutManager(this , RecyclerView.VERTICAL , false);
        listProduct = (RecyclerView) findViewById(R.id.recyclerView_searchProductActivity_listProduct);

        btnOpenListComparision = (CardView) findViewById(R.id.cardView_searchProductActivity_btnOpenListComparision);
        scrollDataSearch = (NestedScrollView) findViewById(R.id.nestedScrollVie_searchProductActivity_scrollData);
    }

    private void preparationMVP() {
        searchProductPresenter=new SearchProductPresenter(
                categoryStep , categoryId ,
                SearchProductActivity.this ,
                btnSort , checkNet ,
                viewListNav , layoutBrands , layoutColors , layoutRangePrice , listOtherFilter , layoutExistFilter);
        searchProductPresenter.onAttach(this);
    }



    private void actionPage() {

        FragmentManager fragmentManager = getSupportFragmentManager();

        layoutSearcher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OffFocusSearcher.setVisibility(View.GONE);
                searcher.setVisibility(View.VISIBLE);
                searcher.requestFocus();
                imm.showSoftInput(searcher,InputMethodManager.SHOW_IMPLICIT);
            }
        });

        iconBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        btnLayoutFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setOpenDrawerFilterLayout();
                btnOpenListComparision.setVisibility(View.GONE);
            }
        });
        closeLayoutFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setCloseDrawerFilterLayout();
                btnOpenListComparision.setVisibility(View.VISIBLE);
            }
        });


        btnSort.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchProductPresenter.onClickBtnSort();
            }
        });


        deleteAllFilter.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View v) {
                searchProductPresenter.onClickDeleteAllFilter();
            }
        });


        searcher.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (event.getAction() == KeyEvent.ACTION_DOWN && keyCode == KeyEvent.KEYCODE_ENTER) {
                    searchProductPresenter.doSearchProduct(searcher.getText().toString());
                    return true;
                }
                return false;
            }
        });

        btnOpenListComparision.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchProductPresenter.onClickOpenDialogListComparision(fragmentManager);
            }
        });

    }




    private void setOpenDrawerFilterLayout(){
        setReadyDrawerLayout();
        animFormTool.doActionAnimation(false);
        animLayoutFilter.doActionAnimation(true);
        openDrawerFilterLayout = true;
    }

    private void setCloseDrawerFilterLayout(){
        setReadyDrawerLayout();
        animFormTool.doActionAnimation(true);
        animLayoutFilter.doActionAnimation(false);
        openDrawerFilterLayout = false;
    }

    private void setReadyDrawerLayout(){
        if (!readyDrawerLayout){
            animFormTool = new AnimationChangeHeightElement(formTool);
            animLayoutFilter = new AnimationChangeHeightElement(layoutFilter);
            readyDrawerLayout = true;
        }
    }


    @Override
    public void clearTextSearchProduct() {
        searcher.setText("");
    }


    @Override
    public void onGetTitleClickItemPopupMenuSort(String itemTitle) {
        titleSort.setText(itemTitle);
    }


    @SuppressLint("SetTextI18n")
    @Override
    public void setNumProductGet(int num) {
        numTotalProductLayoutFilter.setText(getString(R.string.searchProductActivity_textView_closeLayoutFilter)+ "( "+ num+" مورد)");
    }

    @Override
    public void readyListProductOnGetServer(RecyclerViewListProductSearchProduct recyclerViewListProductSearchProduct) {
        listProduct.setLayoutManager(linearLayoutManagerListProduct);
        listProduct.setAdapter(recyclerViewListProductSearchProduct);
        scrollGetMoreData();
    }

    @Override
    public void completeLoadingMoreDataProduct() {
        loadingMoreData = false;
        scrollGetMoreData();
    }

    private void scrollGetMoreData(){
        scrollDataSearch.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
            @Override
            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                if (v.getChildAt(v.getChildCount() - 1) != null) {
                    if (!loadingMoreData && (scrollY > oldScrollY ) && (scrollY >= (v.getChildAt(v.getChildCount() - 1).getMeasuredHeight() - v.getMeasuredHeight())))
                    {
                        loadingMoreData = true;
                        searchProductPresenter.onGetMoreProductLoading();
                    }
                }
            }
        });
    }


    @Override
    public void getNumFilterForSearch(int countFilter) {
        if (countFilter > 0){
            deleteAllFilter.setVisibility(View.VISIBLE);
            deleteAllFilter.setText(
                    getString(R.string.searchProductActivity_textView_deleteAllFilterSelected) +
                            " (" +
                            countFilter +
                            " مورد)"
            );
        }
        else {
            deleteAllFilter.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onDestroy() {
        searchProductPresenter.onDetach();
        super.onDestroy();
    }

    @Override
    public void onBackPressed() {
        if (openDrawerFilterLayout){
            setCloseDrawerFilterLayout();
        }
        else {
            super.onBackPressed();
        }
    }
}