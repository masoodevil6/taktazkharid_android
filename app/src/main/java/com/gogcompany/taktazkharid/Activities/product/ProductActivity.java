package com.gogcompany.taktazkharid.Activities.product;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.gogcompany.taktazkharid.Activities.product.Galery.SliderAdapterGalery;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListAttrSelectedProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListColorProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListLikerProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListPropertiesProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListShowFirstComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultInfoProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultPriceInfoProduct;
import com.smarteist.autoimageslider.SliderView;

public class ProductActivity extends AppCompatActivity
        implements ProductContract.ProductView {

    ProductPresenter productPresenter;
    String productNum;

    View checkNet;
    View viewListNav , layoutGallery , btnAddToBasket;
    ImageView btnBack , btnBackGallery , btnGoToBasket , btnFavoriteInfo , btnMoreInfo;
    SliderView galleryMain;
    CoordinatorLayout mainLayout;
    LinearLayout formOffPrice , formListColorProduct , formAddOrNegativeBasket , formListLikerProduct;
    TextView txtTimerDown , txtOffPrice , untilTimerDown ,
            starProduct , countStarProduct , titleFaProduct ,
            titleEnProduct , realPriceProduct , offPriceProduct,
            totalPriceProduct , titleNotExistProduct , addToBasket ,
            numInBasket , negativeToBasket ;
    RecyclerView listProperty , listColors , listLikerProduct , listAttrSelectedProduct , listShowComment;
    FrameLayout formRealPriceProduct;
    CardView btnShowListAttr , btnShowDescriptionProduct , statePostExpress ,
            statePayLocation , stateOrginal , stateBestPrice ,
            showListComment , showListQuestion , showListSurvey;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }

    private void getIntents() {
        productNum = getIntent().getExtras().getString("productNum" , "");
    }

    private void castViews() {
        checkNet = (View) findViewById(R.id.layout_productActivity_checkNet);
        viewListNav = (View) findViewById(R.id.layout_productActivity_listNav);
        layoutGallery = (View) findViewById(R.id.layout_productActivity_layoutGallery);

        btnBack = (ImageView) findViewById(R.id.imageView_productActivity_btnBack);
        btnBackGallery = (ImageView) findViewById(R.id.imageView_fragmentDialogGallery_btnBack);
        btnGoToBasket = (ImageView) findViewById(R.id.imageView_productActivity_btnGoToBasket);
        btnFavoriteInfo = (ImageView) findViewById(R.id.imageView_productActivity_btnFavoriteInfo);
        btnMoreInfo = (ImageView) findViewById(R.id.imageView_productActivity_btnMoreInfo);


        galleryMain = (SliderView) findViewById(R.id.imageSlider_productActivity_galeryMain);
        mainLayout = (CoordinatorLayout) findViewById(R.id.coordinatorLayout_productActivity_mainLayout);

        formOffPrice = (LinearLayout) findViewById(R.id.linearLayout_productActivity_formOffPrice);
        txtTimerDown = (TextView) findViewById(R.id.textView_productActivity_txtTimerDown);
        untilTimerDown = (TextView) findViewById(R.id.textView_productActivity_untilTimerDown);
        txtOffPrice = (TextView) findViewById(R.id.textView_productActivity_txtOffPrice);

        starProduct = (TextView) findViewById(R.id.textView_productActivity_starProduct);
        countStarProduct = (TextView) findViewById(R.id.textView_productActivity_countStarProduct);
        titleFaProduct = (TextView) findViewById(R.id.textView_productActivity_titleFaProduct);
        titleEnProduct = (TextView) findViewById(R.id.textView_productActivity_titleEnProduct);

        listProperty = (RecyclerView) findViewById(R.id.recyclerView_productActivity_listProperty);

        formRealPriceProduct = (FrameLayout) findViewById(R.id.frameLayout_productActivity_formRealPriceProduct);
        realPriceProduct = (TextView) findViewById(R.id.textView_productActivity_realPriceProduct);
        offPriceProduct = (TextView) findViewById(R.id.textView_productActivity_offPriceProduct);
        totalPriceProduct = (TextView) findViewById(R.id.textView_productActivity_totalPriceProduct);
        btnAddToBasket = (View) findViewById(R.id.layout_productActivity_btnAddToBasket);
        titleNotExistProduct = (TextView) findViewById(R.id.textView_productActivity_titleNotExistProduct);

        formAddOrNegativeBasket = (LinearLayout) findViewById(R.id.linearLayout_productActivity_formAddOrNegativeBasket);
        addToBasket = (TextView) findViewById(R.id.textView_productActivity_addToBasket);
        numInBasket = (TextView) findViewById(R.id.textView_productActivity_numInBasket);
        negativeToBasket = (TextView) findViewById(R.id.textView_productActivity_negativeToBasket);

        listColors = (RecyclerView) findViewById(R.id.recyclerView_productActivity_listColors);
        formListColorProduct = (LinearLayout) findViewById(R.id.linearLayout_productActivity_formListColorProduct);

        formListLikerProduct = (LinearLayout) findViewById(R.id.linearLayout_productActivity_formListLikerProduct);
        listLikerProduct = (RecyclerView) findViewById(R.id.recyclerView_productActivity_listLikerProduct);

        listAttrSelectedProduct = (RecyclerView) findViewById(R.id.recyclerView_productActivity_listAttrSelectedProduct);

        btnShowListAttr = (CardView) findViewById(R.id.cardView_productActivity_btnShowListAttr);
        btnShowDescriptionProduct = (CardView) findViewById(R.id.cardView_productActivity_btnShowDescriptionProduct);

        statePostExpress = (CardView) findViewById(R.id.cardView_productActivity_statePostExpress);
        statePayLocation = (CardView) findViewById(R.id.cardView_productActivity_statePayLocation);
        stateOrginal = (CardView) findViewById(R.id.cardView_productActivity_stateOrginal);
        stateBestPrice = (CardView) findViewById(R.id.cardView_productActivity_stateBestPrice);


        listShowComment = (RecyclerView) findViewById(R.id.recyclerView_productActivity_listShowComment);
        showListComment = (CardView) findViewById(R.id.cardView_productActivity_showListComment);
        showListQuestion = (CardView) findViewById(R.id.cardView_productActivity_showListQuestion);
        showListSurvey = (CardView) findViewById(R.id.cardView_productActivity_showListSurvey);


    }

    private void preparationMVP() {
        productPresenter = new ProductPresenter(
                this,
                ProductActivity.this ,productNum , getSupportFragmentManager(),
                checkNet , viewListNav , layoutGallery , txtTimerDown , btnAddToBasket
        );
        productPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        btnGoToBasket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.gotoBasketFragmentHomeActivity();
            }
        });

        btnMoreInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.showDialogMoreDataProduct();
            }
        });



        btnBackGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        btnShowListAttr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.showFormListAttr();
            }
        });

        btnShowDescriptionProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.showFormDescriptionProduct();
            }
        });

        statePostExpress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.gotoStatePostProductPage();
            }
        });

        statePayLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.gotoStatePostProductPage();
            }
        });

        stateOrginal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.gotoStatePostProductPage();
            }
        });

        stateBestPrice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.gotoStatePostProductPage();
            }
        });

        btnFavoriteInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.onSelectFavoriteProduct();
            }
        });

        showListComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.gotoSubmitCommentProduct();
            }
        });

        showListQuestion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.showDialogQuestionsProduct();
            }
        });

        showListSurvey.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.showDialogSurveyProduct();
            }
        });
    }


    @Override
    public void onGetAdapterSliderGalleryMainProduct(int listSize , SliderAdapterGalery adapterGalery) {
        galleryMain.setSliderAdapter(adapterGalery);
        galleryMain.setCurrentPagePosition(listSize-1);
        galleryMain.setAutoCycle(false);
        galleryMain.setIndicatorEnabled(false);
    }

    @Override
    public void showGalleryProduct() {
        layoutGallery.setVisibility(View.VISIBLE);
        mainLayout.setVisibility(View.GONE);
    }

    @Override
    public void hideGalleryProduct() {
        layoutGallery.setVisibility(View.GONE);
        mainLayout.setVisibility(View.VISIBLE);
    }

    @Override
    public void getInfoProduct(ModelResultInfoProduct productInfo , ModelResultPriceInfoProduct infoPrice) {

        if (infoPrice.getTimer() <= 0){
            untilTimerDown.setVisibility(View.GONE);
        }

        if (infoPrice.getNumOffPrice() > 0){
            txtOffPrice.setText(infoPrice.getStringOffPrice() + " " + getString(R.string.productActivity_textView_خffTimerDown));
        }
        else {
            formOffPrice.setVisibility(View.GONE);
        }

        titleFaProduct.setText(productInfo.getProductNameFa());
        titleEnProduct.setText(productInfo.getProductNameEn());
        starProduct.setText(productInfo.getScore()+"");
        countStarProduct.setText(
                getString(R.string.productActivity_textView_fromNumberComment) + " " +
                productInfo.getCountScore() + " " +
                getString(R.string.productActivity_textView_InNumberComment));

    }


    @Override
    public void readyDataPriceProduct(Boolean existProduct, ModelResultPriceInfoProduct infoPrice) {
        if (existProduct){
            if (infoPrice.getNumOffPrice() > 0){
                realPriceProduct.setText(infoPrice.getStringRealPrice());

                if (infoPrice.getSpical() == 1 && !infoPrice.getOffSpical().equals("")){
                    offPriceProduct.setText(infoPrice.getOffSpical() + getString(R.string.productActivity_textView_passOffPriceProduct));
                }
                else if (infoPrice.getSpical() == 0 && !infoPrice.getOffNormal().equals("")){
                    offPriceProduct.setText(infoPrice.getOffNormal() + getString(R.string.productActivity_textView_passOffPriceProduct));
                }

            }
            else {
                formRealPriceProduct.setVisibility(View.GONE);
                offPriceProduct.setVisibility(View.GONE);
            }
            titleNotExistProduct.setVisibility(View.GONE);
            btnAddToBasket.setVisibility(View.VISIBLE);
        }
        else {
            formRealPriceProduct.setVisibility(View.GONE);
            offPriceProduct.setVisibility(View.GONE);
            titleNotExistProduct.setVisibility(View.VISIBLE);
            btnAddToBasket.setVisibility(View.GONE);
        }

        totalPriceProduct.setText(infoPrice.getStringTotalPrice());
    }


    @Override
    public void readyRecyclerViewListPropertiesProduct(RecyclerViewListPropertiesProduct recyclerViewListPropertiesProduct) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this , RecyclerView.VERTICAL , false);
        listProperty.setLayoutManager(linearLayoutManager);
        listProperty.setAdapter(recyclerViewListPropertiesProduct);
    }


    @Override
    public void readyRecyclerViewListColorProduct(RecyclerViewListColorProduct recyclerViewListColorProduct) {

        GridLayoutManager gridLayoutManager = new GridLayoutManager(
                ProductActivity.this ,
                3 ,
                RecyclerView.VERTICAL ,
                false
        );
        listColors.setLayoutManager(gridLayoutManager);
        listColors.setAdapter(recyclerViewListColorProduct);
    }


    @Override
    public void hideListColorProduct() {
        listColors.setVisibility(View.GONE);
        formListColorProduct.setVisibility(View.GONE);
    }


    @Override
    public void showFormAddOrNegProductFromBasket() {
        btnAddToBasket.setVisibility(View.GONE);
        formAddOrNegativeBasket . setVisibility(View.VISIBLE);


        addToBasket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.addToBasket();
            }
        });

        negativeToBasket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                productPresenter.negativeToBasket();
            }
        });

    }

    @Override
    public void updateNumProductInBasket(int num) {
        numInBasket.setText(num+"");
    }


    @Override
    public void readyRecyclerViewListLikerProduct(boolean showList, RecyclerViewListLikerProduct recyclerViewListLikerProduct) {
        if (!showList){
            formListLikerProduct.setVisibility(View.GONE);
        }
        else {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ProductActivity.this , RecyclerView.HORIZONTAL , false);
            listLikerProduct.setLayoutManager(linearLayoutManager);
            listLikerProduct.setAdapter(recyclerViewListLikerProduct);
        }
    }

    @Override
    public void readyRecyclerViewListAttrSelectedProduct(boolean showList, RecyclerViewListAttrSelectedProduct recyclerViewListAttrSelectedProduct) {
        if (!showList){
            listAttrSelectedProduct.setVisibility(View.GONE);
        }
        else {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ProductActivity.this , RecyclerView.VERTICAL , false);
            listAttrSelectedProduct.setLayoutManager(linearLayoutManager);
            listAttrSelectedProduct.setAdapter(recyclerViewListAttrSelectedProduct);
        }
    }


    @Override
    public void showStatePostProduct(int productPostExpress, int productPayLocation) {
        if (productPostExpress == 0){
            statePostExpress.setVisibility(View.GONE);
        }
        if (productPayLocation == 0){
            statePayLocation.setVisibility(View.GONE);
        }
    }


    @Override
    public void showStateFavoriteProduct(boolean selected) {
        Drawable FavoriteSelected = this.getResources().getDrawable(R.drawable.icon_on_favorite_red);
        Drawable FavoriteDisSelected = this.getResources().getDrawable(R.drawable.icon_off_favorite_black);
        if (selected){
            btnFavoriteInfo.setImageDrawable(FavoriteSelected);
        }
        else {
            btnFavoriteInfo.setImageDrawable(FavoriteDisSelected);
        }
    }


    @Override
    public void readyRecyclerViewListShowFirstComment(boolean showListComment , RecyclerViewListShowFirstComment recyclerViewListShowFirstComment) {

        if (showListComment){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ProductActivity.this , RecyclerView.HORIZONTAL , false);
            listShowComment.setLayoutManager(linearLayoutManager);
            listShowComment.setAdapter(recyclerViewListShowFirstComment);
        }
        else {
            listShowComment.setVisibility(View.GONE);
        }

    }

    @Override
    protected void onDestroy() {
        productPresenter.onDetach();
        super.onDestroy();
    }

    @Override
    public void onBackPressed() {

        productPresenter.stateBackStake();
        super.onBackPressed();

    }
}