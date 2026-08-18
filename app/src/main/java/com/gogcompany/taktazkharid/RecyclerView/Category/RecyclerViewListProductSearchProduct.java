package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelListProductComparision;
import com.gogcompany.taktazkharid.models.Category.ModelResultInfoPriceListProduct;
import com.gogcompany.taktazkharid.models.Category.ModelResultListProduct;
import com.gogcompany.taktazkharid.publicCode.PopUpWindowMassage;
import com.squareup.picasso.Picasso;
import java.util.List;

import static com.gogcompany.taktazkharid.Activities.SearchProduct.SearchProductPresenter.listProductComparision;
import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListProductSearchProduct extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM = 0;
    private final int VIEW_TYPE_LOADING = 1;

    PopUpWindowMassage toastMassage;
    Context context;
    List<ModelResultListProduct> listProducts;
    OnclickProductList onclickProductList;

    @RequiresApi(api = Build.VERSION_CODES.M)
    public RecyclerViewListProductSearchProduct(Context context , List<ModelResultListProduct> listProducts , OnclickProductList onclickProductList){
        this.context = context;
        this.listProducts = listProducts;
        toastMassage = new PopUpWindowMassage(context);
        this.onclickProductList = onclickProductList;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        if (viewType == VIEW_TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_product_search_product , parent ,false);
            return  new ItemProductHolder(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_loading_get_more_data , parent ,false);
            return new  ItemProgressHolder(view);
        }

    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

        if (holder instanceof ItemProductHolder) {
            prepareHolderItemProduct((ItemProductHolder) holder, position);
        }
        else {
            prepareHolderLoadingMoreData((ItemProgressHolder) holder);
        }

    }

    public void prepareHolderItemProduct(ItemProductHolder holder, int position) {
        ModelResultListProduct itemProduct = listProducts.get(position);
        String productNum = itemProduct.getProductNum();
        String productTitle = itemProduct.getProductNameFa();
        String productScore = itemProduct.getScore();
        String productCountScore = itemProduct.getCount();
        ModelResultInfoPriceListProduct infoPrice = itemProduct.getInfoPrice();
        int spical = infoPrice.getSpical();
        String offSpical = infoPrice.getOffSpical();
        String offNormal = infoPrice.getOffNormal();
        int numExist = itemProduct.getNumExist();

        holder.productNum = productNum;
        holder.checkProductInListComparision();

        holder.productTitle = productTitle;
        String srcImgProduct = URL_SITE + "public/picture/products/"+productNum+"/product-350.jpg";
        Picasso.with(context).load(srcImgProduct).into(holder.imgProduct);
        holder.titleProduct.setText(productTitle);
        holder.starProduct.setText(productScore);
        holder.countStarProduct.setText(productCountScore);



        if (numExist > 0){

            holder.totalPriceProduct.setText(infoPrice.getTextTotalPrice());
            holder.realPriceProduct.setText(infoPrice.getTextRealPrice());
            holder.notExistProduct.setVisibility(View.GONE);
            if ((spical==1 && Integer.parseInt(offSpical)>0)){
                holder.offProduct.setText(offSpical + "%");
            }
            else if (Integer.parseInt(offNormal)>0){
                holder.offProduct.setText(offNormal + "%");
            }
            else {
                holder.offProduct.setVisibility(View.GONE);
            }

        }
        else {
            holder.totalPriceProduct.setVisibility(View.GONE);
            holder.realPriceProduct.setVisibility(View.GONE);
            holder.passPriceProduct.setVisibility(View.GONE);
            holder.offProduct.setVisibility(View.GONE);
        }


        holder.itemProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onclickProductList.onClickProduct(productNum);
            }
        });


        

    }

    public void prepareHolderLoadingMoreData(ItemProgressHolder holder){

    }


    @Override
    public int getItemCount() {
        if (listProducts == null){
            return 0;
        }
        else {
            return listProducts.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (listProducts.get(position) == null){
            return VIEW_TYPE_LOADING;
        }
        else {
            return VIEW_TYPE_ITEM;
        }
    }

    public interface OnclickProductList{
        void onClickProduct(String productNum);
    }

    public void setOffCheckProductComparision(TextView checkProductComparision){
        checkProductComparision.setText(context.getString(R.string.searchProductActivity_textView_addToComparisionProduct));
        checkProductComparision.setBackgroundColor(context.getResources().getColor(R.color.grey_100));
        checkProductComparision.setTextColor(context.getResources().getColor(R.color.grey_600));
    }

    private void setOnCheckProductComparision(TextView checkProductComparision){
        checkProductComparision.setText(context.getString(R.string.searchProductActivity_textView_removeFromComparisionProduct));
        checkProductComparision.setBackgroundColor(context.getResources().getColor(R.color.red_400));
        checkProductComparision.setTextColor(context.getResources().getColor(R.color.white));
    }

    public class ItemProductHolder extends RecyclerView.ViewHolder{

        String productNum;
        String productTitle;
        RelativeLayout itemProduct;
        ImageView imgProduct;
        TextView titleProduct , starProduct , countStarProduct , offProduct , totalPriceProduct , realPriceProduct , passPriceProduct , notExistProduct;
        TextView checkProductComparision;
        public ItemProductHolder(@NonNull View itemView) {
            super(itemView);
            itemProduct = (RelativeLayout) itemView.findViewById(R.id.relativeLayout_recyclerViewListProductSearchProduct_itemProduct);
            imgProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListProductSearchProduct_imgProduct);
            titleProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductSearchProduct_titleProduct);
            starProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductSearchProduct_starProduct);
            countStarProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductSearchProduct_countStarProduct);
            offProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductSearchProduct_offProduct);
            totalPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductSearchProduct_totalPriceProduct);
            realPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductSearchProduct_realPriceProduct);
            checkProductComparision = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductSearchProduct_checkProductComparision);
            passPriceProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductSearchProduct_passPriceProduct);
            notExistProduct = (TextView) itemView.findViewById(R.id.textView_recyclerViewListProductSearchProduct_notExistProduct);


            checkProductComparision.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    Boolean existInList = checkExistInListComparision(productNum);

                    if (!existInList){
                        if (listProductComparision.size() < 4){
                            ModelListProductComparision itemComparision = new ModelListProductComparision();
                            itemComparision.setProductNum(productNum);
                            itemComparision.setProductTitle(productTitle);
                            itemComparision.setProductTextView(checkProductComparision);
                            listProductComparision.add(itemComparision);

                            setOnCheckProductComparision(checkProductComparision);
                        }
                        else {
                            toastMassage.showMassage(context.getString(R.string.errorMaxComparisionListProduct));
                        }
                    }
                    else {
                        setOffCheckProductComparision(checkProductComparision);
                    }
                }
            });
        }

        private void checkProductInListComparision(){
            Boolean existInList = refreshListComparision(productNum , checkProductComparision);
            if (existInList){
                setOnCheckProductComparision(checkProductComparision);
            }
        }

        private Boolean checkExistInListComparision(String productNum){
            Boolean existInList = false;
            for (int i=0; i< listProductComparision.size(); i++){
                if (listProductComparision.get(i).getProductNum().equals(productNum)){
                    listProductComparision.remove(i);
                    existInList = true;
                    break;
                }
            }
            return existInList;
        }


        private Boolean refreshListComparision(String productNum , TextView checkProductComparision){
            Boolean existInList = false;
            for (int i=0; i< listProductComparision.size(); i++){
                ModelListProductComparision itemSelected = listProductComparision.get(i);
                if (itemSelected.getProductNum().equals(productNum)){
                    itemSelected.setProductTextView(checkProductComparision);
                    existInList = true;
                    break;
                }
            }
            return existInList;
        }
    }

    public class ItemProgressHolder extends RecyclerView.ViewHolder{

        public ItemProgressHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
