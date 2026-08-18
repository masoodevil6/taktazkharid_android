package com.gogcompany.taktazkharid.Activities.product;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.gogcompany.taktazkharid.Activities.SelectComprisionProduct.ComparisionProductView;
import com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentChartPriceProduct;
import com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentComents.DialogFragmentCommentsView;
import com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentDescriptionProduct;
import com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentListAttr;
import com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentMoreDataProduct;
import com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentQuestion.DialogFragmentShowQuestion.DialogFragmentShowQuestionView;
import com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentQuestions.DialogFragmentSurvey.DialogFragmentSurveyView;
import com.gogcompany.taktazkharid.Activities.product.DialogFragment.DialogFragmentShareProduct;
import com.gogcompany.taktazkharid.Activities.product.Galery.LayoutGalleryProduct;
import com.gogcompany.taktazkharid.Activities.product.Galery.SliderAdapterGalery;
import com.gogcompany.taktazkharid.Activities.product.Other.CalculateTimerDown;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListAttrSelectedProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListColorProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListLikerProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListPropertiesProduct;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListShowFirstComment;
import com.gogcompany.taktazkharid.models.Category.ModelListProductComparision;
import com.gogcompany.taktazkharid.models.Product.ModelResultAddToBasket;
import com.gogcompany.taktazkharid.models.Product.ModelResultChartChangePriceProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultColorInfoProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultDataComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultListInfoProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultListParamsComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultMainGaleryInfoProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultParentAttrInfoProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultPriceInfoProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultPropertyInfoProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultSlideLikerProduct;
import com.gogcompany.taktazkharid.models.Public.ModelResultAttrParentProduct;
import com.gogcompany.taktazkharid.publicCode.ButtonSubmitData;
import com.gogcompany.taktazkharid.publicCode.IntentBetweenActivity;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;
import com.gogcompany.taktazkharid.publicCode.NavLayout.LayoutListNav;

import java.util.ArrayList;
import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;
import static com.gogcompany.taktazkharid.core.G.clientIsLogin;

public class ProductPresenter implements ProductContract.ProductPresenter{

    private final String BACK_STACK_GALLERY_PRODUCT = "GALLERY_PRODUCT";
    private final String BACK_STACK_ATTR_PRODUCT = "ATTR_PRODUCT";
    private final String BACK_STACK_DESCRIPTION_PRODUCT = "DESCRIPTION_PRODUCT";
    private final String BACK_STACK_MORE_DATA_PRODUCT = "MORE_DATA_PRODUCT";
    private final String BACK_STACK_CHART_PRICE_PRODUCT = "CHART_PRICE_PRODUCT";
    private final String BACK_STACK_LIST_COMPARISION_PRODUCT = "LIST_PORODUCT_COMPARISION";
    private final String BACK_STACK_SHARE_LINK_PRODUCT = "SHARE_LINK_COMPARISION";
    private final String BACK_STACK_LIST_COMMENT_PRODUCT = "LIST_COMMENT_PRODUCT";
    public final String BACK_STACK_SHOW_LISt_QUESTION_DIALOG_FRAGMENT = "List_QUESTION_PRODUCT";
    public final String BACK_STACK_SHOW_LIST_SURVEY_DIALOG_FRAGMENT = "LIST_SURVEY_PRODUCT";

    Boolean visibleGallery = false;
    int colorIdSelected = 0;
    int categoryId = 0;
    String productTitle = "";
    List<ModelResultListParamsComment> commentParams;

    ProductContract.ProductView view;
    ProductModel productModel;
    LoadingDataLayout loadingDataLayout;
    LayoutGalleryProduct layoutGalleryProduct;
    CalculateTimerDown calculateTimerDown;
    ButtonSubmitData buttonSubmitData;
    IntentBetweenActivity intentBetweenActivity;

    List<ModelResultMainGaleryInfoProduct> mainGallery;
    List<ModelResultMainGaleryInfoProduct> commentGallery;
    DialogFragmentDescriptionProduct dialogFragmentDescriptionProduct;
    DialogFragmentListAttr dialogFragmentListAttr;

    DialogFragmentSurveyView dialogFragmentSurveyView;

    Activity activity;
    Context context;
    String productNum;
    FragmentManager fragmentManager;
    View layoutCheckExistNet;
    View viewListNav;
    View viewGallery;
    TextView txtTimerDown;
    View btnAddToBasket;
    public ProductPresenter(
            Activity activity, Context context , String productNum, FragmentManager fragmentManager ,
            View layoutCheckExistNet , View viewListNav , View viewGallery , TextView txtTimerDown,
            View btnAddToBasket){

        this.activity = activity;
        this.context = context;
        this.productNum = productNum;
        this.fragmentManager = fragmentManager;
        this.layoutCheckExistNet = layoutCheckExistNet;
        this.viewListNav = viewListNav;
        this.viewGallery = viewGallery;
        this.txtTimerDown = txtTimerDown;
        this.btnAddToBasket = btnAddToBasket;
        intentBetweenActivity = IntentBetweenActivity.getInstance(context);
    }

    @Override
    public void onAttach(ProductContract.ProductView view) {
        this.view = view;
        productModel = new ProductModel(context , productNum);
        loadingDataLayout=new LoadingDataLayout(context , layoutCheckExistNet);
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetDataFirstLoad();
            }
        });
    }

    private void setOnGetDataFirstLoad() {
        productModel.setOnGetDataProductOnServer(productNum, new ProductModel.OnGetDataProductOnServer() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onGetData(ModelResultListInfoProduct dataProduct) {
                categoryId = dataProduct.getProductInfo().getCategoryParent();
                productTitle = dataProduct.getProductInfo().getProductNameFa();

                commentGallery= dataProduct.getCommentGalery();

                mainGallery = new ArrayList<>();
                ModelResultMainGaleryInfoProduct itemGalery = new ModelResultMainGaleryInfoProduct();
                String srcMainPic = "public/picture/products/"+productNum+"/product-600.jpg";
                itemGalery.setSrcMainGalery(srcMainPic);
                itemGalery.setItemIsPic(1);
                mainGallery.add(itemGalery);
                mainGallery.addAll(1  , dataProduct.getMainGalery());

                new LayoutListNav(context , viewListNav , dataProduct.getNav());
                readySliderGaleryMainProduct(mainGallery);

                calculateTimerDown = new CalculateTimerDown(activity  , txtTimerDown , dataProduct.getInfoPrice().getTimer());
                view.getInfoProduct(dataProduct.getProductInfo() , dataProduct.getInfoPrice());

                readyRecyclerViewListPropertiesProduct(dataProduct.getProperties());

                Boolean enableBtnAddToBasket = false;
                if (dataProduct.getColors().size() > 0){
                    enableBtnAddToBasket = true;
                }
                readyBtnAddToBasketProduct(enableBtnAddToBasket , dataProduct.getInfoPrice());

                readyRecyclerViewListColorProduct(dataProduct.getColors());

                readyRecyclerViewListLikerProduct(dataProduct.getSliderLikerProduct());

                readyRecyclerViewListAttrSelectedProduct(dataProduct.getAttr());

                readyDialogFragmentDescriptionProduct(dataProduct.getProductInfo().getProductDescription());

                readyDialogFragmentListAttr(dataProduct.getAttrProduct());

                view.showStatePostProduct(dataProduct.getProductInfo().getProductPostExpress() , dataProduct.getProductInfo().getProductPayLocation());

                boolean selectedFavorite= false;
                if (dataProduct.getUserProductLiked() == 1){
                    selectedFavorite = true;
                }
                view.showStateFavoriteProduct(selectedFavorite);


                readyRecyclerViewListShowFirstComment(dataProduct.getDataComments());


                loadingDataLayout.finishLoadingData();
            }

            @Override
            public void onGetError() {
                loadingDataLayout.showErrorLayout();
            }
        });
    }



    private void readySliderGaleryMainProduct(List<ModelResultMainGaleryInfoProduct> mainGalery) {

        List<ModelResultMainGaleryInfoProduct> newList = new ArrayList<>();
        for (int i=mainGalery.size(); i>0; i--){
            newList.add(mainGalery.get(i-1));
        }

        SliderAdapterGalery sliderAdapterGalery =
                new SliderAdapterGalery(context, newList , new SliderAdapterGalery.OnClickItemGaleryProduct() {
                    @Override
                    public void onClickItem(int position) {
                        showGalleryProduct(mainGalery.size() - position - 1);
                    }
                });
        view.onGetAdapterSliderGalleryMainProduct(mainGalery.size() , sliderAdapterGalery);

        layoutGalleryProduct = new LayoutGalleryProduct(viewGallery ,context , mainGallery , commentGallery);
    }

    private void showGalleryProduct(int position){

        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.addToBackStack(BACK_STACK_GALLERY_PRODUCT);
        fragmentTransaction.commit();
        visibleGallery = true;
        view.showGalleryProduct();
        layoutGalleryProduct.readyGalleryProduct(position);

    }

    private void hideGalleryProduct(){
        visibleGallery = false;
        view.hideGalleryProduct();
        layoutGalleryProduct.hideGalleryProduct();
    }






    private void readyRecyclerViewListPropertiesProduct(List<ModelResultPropertyInfoProduct> properties) {
        RecyclerViewListPropertiesProduct recyclerViewListPropertiesProduct =
                new RecyclerViewListPropertiesProduct(context, properties);
        view.readyRecyclerViewListPropertiesProduct(recyclerViewListPropertiesProduct);
    }






    private void readyBtnAddToBasketProduct(Boolean enable , ModelResultPriceInfoProduct infoPrice) {
        if (enable){
            buttonSubmitData = new ButtonSubmitData(
                    btnAddToBasket, context.getString(R.string.productActivity_textView_addToBasket),
                    new ButtonSubmitData.OnClickButtonSubmit() {
                        @Override
                        public void onclick() {
                            setOnAddToBasketProduct(1);
                            buttonSubmitData.showProgress();
                        }
                    });
        }

        view.readyDataPriceProduct(enable , infoPrice);

    }

    @Override
    public void addToBasket() {
        setOnAddToBasketProduct(1);
    }

    @Override
    public void negativeToBasket() {
        setOnAddToBasketProduct(0);
    }


    private void setOnAddToBasketProduct(int addToBasket) {


        productModel.setOnAddToBasketProduct(colorIdSelected, addToBasket, new ProductModel.OnOnAddToBasketProduct() {
            @Override
            public void onGetData(ModelResultAddToBasket result) {

                String msg = "";
                if (Integer.parseInt(result.getErrorAdd()) == 0 && Integer.parseInt(result.getErrorLow()) == 0){

                    if (addToBasket == 0){
                        msg = context.getString(R.string.succNegativeToBasketProduct);
                    }
                    else {
                        msg = context.getString(R.string.succAddToBasketProduct);
                    }

                }
                else  if (Integer.parseInt(result.getErrorAdd()) == 1){
                    msg = context.getString(R.string.errorMaxAddToBasketPorduct);
                }
                else  if (Integer.parseInt(result.getErrorLow()) == 1){
                    msg = context.getString(R.string.errorMinAddToBasketPorduct);
                }

                Toast.makeText(context , msg , Toast.LENGTH_SHORT).show();
                view.showFormAddOrNegProductFromBasket();
                view.updateNumProductInBasket(result.getNum());

                buttonSubmitData.showButton();
            }

            @Override
            public void onGetError() {
                Toast.makeText(context , context.getString(R.string.errorAddToBasketPorduct) , Toast.LENGTH_SHORT).show();
                buttonSubmitData.showButton();
            }
        });


    }







    @RequiresApi(api = Build.VERSION_CODES.M)
    private void readyRecyclerViewListColorProduct(List<ModelResultColorInfoProduct> colors) {

        if (colors.size()>0){
            colorIdSelected = colors.get(0).getColorId();

            RecyclerViewListColorProduct recyclerViewListColorProduct =
                    new RecyclerViewListColorProduct(context, colors, new RecyclerViewListColorProduct.OnClickColorProduct() {
                        @Override
                        public void onClickColor(int colorId) {
                            colorIdSelected = colorId;
                        }
                    });
            view.readyRecyclerViewListColorProduct(recyclerViewListColorProduct);
        }
        else {
            view.hideListColorProduct();
        }

    }






    private void readyRecyclerViewListLikerProduct(List<ModelResultSlideLikerProduct> sliderLikerProduct) {

        boolean showList = false;
        RecyclerViewListLikerProduct recyclerViewListLikerProduct= null;
        if (sliderLikerProduct.size() > 0){
            showList = true;

            recyclerViewListLikerProduct =
                    new RecyclerViewListLikerProduct(context, sliderLikerProduct, new RecyclerViewListLikerProduct.OnClickProductLiker() {
                        @Override
                        public void onclickItem(String productNum) {
                            intentBetweenActivity.goProductActivity(productNum);
                        }
                    });
        }

        view.readyRecyclerViewListLikerProduct(showList , recyclerViewListLikerProduct);

    }


    private void readyRecyclerViewListAttrSelectedProduct(List<ModelResultParentAttrInfoProduct> attr) {

        boolean showList = false;
        RecyclerViewListAttrSelectedProduct recyclerViewListAttrSelectedProduct= null;
        if (attr.size() > 0){
            showList = true;

            recyclerViewListAttrSelectedProduct = new RecyclerViewListAttrSelectedProduct(context , attr);
        }

        view.readyRecyclerViewListAttrSelectedProduct(showList , recyclerViewListAttrSelectedProduct);

    }





    private void readyDialogFragmentListAttr(List<ModelResultAttrParentProduct> attrProduct) {
        dialogFragmentListAttr = new DialogFragmentListAttr(context , attrProduct);
    }

    private void readyDialogFragmentDescriptionProduct(String descriptionProduct) {
        dialogFragmentDescriptionProduct = new DialogFragmentDescriptionProduct(context , descriptionProduct);
    }

    @Override
    public void showFormListAttr() {
        dialogFragmentListAttr.show(fragmentManager , BACK_STACK_ATTR_PRODUCT);
    }

    @Override
    public void showFormDescriptionProduct() {
        dialogFragmentDescriptionProduct.show(fragmentManager , BACK_STACK_DESCRIPTION_PRODUCT);
    }





    @Override
    public void gotoStatePostProductPage() {
        String urlArticle = URL_SITE + "about-us";
        intentBetweenActivity.goToUrl(urlArticle);
    }






    @Override
    public void gotoBasketFragmentHomeActivity() {
        intentBetweenActivity.goHomeActivity(0 , 0 , true , false);
    }






    @Override
    public void onSelectFavoriteProduct() {
        productModel.setOnFavoritesProductUser(new ProductModel.OnFavoritesProductUser() {
            @Override
            public void onGetData(int resultData) {
                boolean selectedFavorite= false;
                if (resultData == 1){
                    selectedFavorite = true;
                }
                view.showStateFavoriteProduct(selectedFavorite);
            }

            @Override
            public void onGetError() {
                Toast.makeText(context , context.getString(R.string.errAddFavoriteProductUser) , Toast.LENGTH_SHORT).show();
                intentBetweenActivity.goHomeActivity(0 , 0 , false , true);
            }
        });
    }







    @Override
    public void showDialogMoreDataProduct() {

        DialogFragmentMoreDataProduct dialogFragmentMoreDataProduct =
                new DialogFragmentMoreDataProduct(new DialogFragmentMoreDataProduct.OnClickItemMoreDataProduct() {
                    @Override
                    public void onClickItemChart() {
                        showFragmentChartChangePrice();
                    }

                    @Override
                    public void onClickItemComparision() {

                        String productSelected = productNum;

                        ComparisionProductView comparisionProductView =
                                new ComparisionProductView(categoryId,productSelected, new ComparisionProductView.OnClickItemProductComparision() {
                            @Override
                            public void onClickItem(String productNum, String productTitle) {
                                gotoComparisionProducts(productNum , productTitle);
                            }
                        });
                        comparisionProductView.show(fragmentManager , BACK_STACK_LIST_COMPARISION_PRODUCT);

                    }

                    @Override
                    public void onClickItemShare() {

                        String urlProduct = URL_SITE + "product/info/"+productNum;

                        DialogFragmentShareProduct dialogFragmentShareProduct
                                = new DialogFragmentShareProduct(context , urlProduct);
                        dialogFragmentShareProduct.show(fragmentManager , BACK_STACK_SHARE_LINK_PRODUCT);
                    }
                });

        dialogFragmentMoreDataProduct.show(fragmentManager , BACK_STACK_MORE_DATA_PRODUCT);
    }


    private void showFragmentChartChangePrice(){

        DialogFragmentChartPriceProduct dialogFragmentChartPriceProduct = new DialogFragmentChartPriceProduct(context);
        dialogFragmentChartPriceProduct.show(fragmentManager , BACK_STACK_CHART_PRICE_PRODUCT);

        productModel.getOnListChartPriceProduct(new ProductModel.OnListChartPriceProduct() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onGetData(ModelResultChartChangePriceProduct resultData) {
                dialogFragmentChartPriceProduct.setupChart(resultData);
            }

            @Override
            public void onGetError() {
                Toast.makeText(context , context.getString(R.string.errGetListChartPrice) , Toast.LENGTH_SHORT).show();
                dialogFragmentChartPriceProduct.dismiss();
            }
        });
    }

    private void gotoComparisionProducts(String productNum, String productTitle){
        List<ModelListProductComparision> listProductComparision = new ArrayList<>();

        ModelListProductComparision mainProduct = new ModelListProductComparision();
        mainProduct.setProductNum(this.productNum);
        mainProduct.setProductTitle(this.productTitle);
        listProductComparision.add(mainProduct);

        ModelListProductComparision secondProduct = new ModelListProductComparision();
        secondProduct.setProductNum(productNum);
        secondProduct.setProductTitle(productTitle);
        listProductComparision.add(secondProduct);

        intentBetweenActivity.goComparisonProductActivity(listProductComparision);
    }






    private void readyRecyclerViewListShowFirstComment(ModelResultDataComment dataComments) {

        commentParams = dataComments.getParams();

        boolean showListComment = false;
        if (dataComments.getComments().size() > 0){
            showListComment = true;
        }

        RecyclerViewListShowFirstComment recyclerViewListShowFirstComment =
                new RecyclerViewListShowFirstComment(context, dataComments.getComments(), new RecyclerViewListShowFirstComment.OnClickItemComment() {
                    @Override
                    public void onClick() {
                        showDialogFragmentComments();
                    }
                });

        view.readyRecyclerViewListShowFirstComment(showListComment , recyclerViewListShowFirstComment);
    }

    public void showDialogFragmentComments() {
        DialogFragmentCommentsView dialogFragmentCommentsView = new DialogFragmentCommentsView(productNum , commentParams);
        dialogFragmentCommentsView.show(fragmentManager , BACK_STACK_LIST_COMMENT_PRODUCT);
    }




    @Override
    public void gotoSubmitCommentProduct() {
        if (clientIsLogin){
            intentBetweenActivity.goSubmitNewCommentProduct(productNum);
        }
        else {
            Toast.makeText(context , context.getString(R.string.errorNotLoginForGoToSubmitNewCommentProduct) , Toast.LENGTH_SHORT).show();
            intentBetweenActivity.goHomeActivity(0 , 0 , false , true);
        }
    }



    @Override
    public void showDialogQuestionsProduct() {
        DialogFragmentShowQuestionView dialogFragmentShowQuestionView = new DialogFragmentShowQuestionView(productNum , productTitle);
        dialogFragmentShowQuestionView.show(fragmentManager , BACK_STACK_SHOW_LISt_QUESTION_DIALOG_FRAGMENT);
    }


    @Override
    public void showDialogSurveyProduct() {
        dialogFragmentSurveyView =
                new DialogFragmentSurveyView(categoryId,
                        new DialogFragmentSurveyView.OnResetDialogFragmentSurveyProduct() {
                    @Override
                    public void onResetDialog() {
                        showFragmentDialogSurvey();
                    }
                });

        showFragmentDialogSurvey();
    }

    private void showFragmentDialogSurvey(){
        dialogFragmentSurveyView.show(fragmentManager , BACK_STACK_SHOW_LIST_SURVEY_DIALOG_FRAGMENT);
    }




    @Override
    public void stateBackStake() {
        int index = fragmentManager.getBackStackEntryCount() - 1;
        if (index >= 0 ){
            FragmentManager.BackStackEntry backEntry = fragmentManager.getBackStackEntryAt(index);
            String tag = backEntry.getName();
            if (tag.equals(BACK_STACK_GALLERY_PRODUCT)){
                hideGalleryProduct();
            }
        }

    }

    @Override
    public void onDetach() {
        calculateTimerDown.cancelTimerDown();
        view = null;
    }
}
