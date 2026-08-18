package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListCommentProduct;
import com.gogcompany.taktazkharid.models.Login.ModelResultListCommentProductClient;
import com.squareup.picasso.Picasso;

import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListCommentProductClientPanel extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM = 0;
    private final int VIEW_TYPE_LOADING = 1;

    Context context;
    List<ModelResultListCommentProductClient> listComments;
    OnCLickItemCommentProduct onCLickItemCommentProduct;
    public RecyclerViewListCommentProductClientPanel(Context context ,
                                                     List<ModelResultListCommentProductClient> listComments,
                                                     OnCLickItemCommentProduct onCLickItemCommentProduct){
        this.context = context;
        this.listComments = listComments;
        this.onCLickItemCommentProduct = onCLickItemCommentProduct;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_comment_product_client_panel , parent ,false);
            return  new ItemCommentProduct(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_loading_get_more_data , parent ,false);
            return new ItemProgress(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

        if (holder instanceof ItemCommentProduct) {
            prepareHolderItemCommentProduct((ItemCommentProduct) holder, position);
        }
    }

    private void prepareHolderItemCommentProduct(ItemCommentProduct holder, int position) {
        ModelResultListCommentProductClient itemComment = listComments.get(position);
        String commentStateTitle = itemComment.getCommentStateTitle();
        String commentDate = itemComment.getCommentDate();
        int numDisLick =itemComment.getCommentNumDisLick();
        int numLick =itemComment.getCommentNumLick();
        String commentTitle =itemComment.getCommentTitle();
        String commentText =itemComment.getCommentText();
        String productNameFa =itemComment.getProductNameFa();
        String productNum =itemComment.getProductNum();

        String srcImgProduct = URL_SITE + "public/picture/products/"+productNum+"/product-350.jpg";
        Picasso.with(context).load(srcImgProduct).into(holder.imgProduct);

        holder.statusComment.setText(commentStateTitle);
        holder.titleProductFa.setText(productNameFa);
        holder.dateComment.setText(commentDate);
        holder.titleComment.setText(commentTitle);
        holder.textComment.setText(commentText);
        holder.numLickComment.setText(numLick+"");
        holder.numDisLickComment.setText(numDisLick+"");

        holder.itemComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onCLickItemCommentProduct.onClickItem(productNum);
            }
        });
    }

    @Override
    public int getItemCount() {
        if (listComments == null){
            return 0;
        }
        else {
            return listComments.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (listComments.get(position) == null){
            return VIEW_TYPE_LOADING;
        }
        else {
            return VIEW_TYPE_ITEM;
        }
    }



    public interface OnCLickItemCommentProduct{
        void onClickItem(String productNum);
    }



    public class ItemCommentProduct extends RecyclerView.ViewHolder{
        CardView itemComment;
        ImageView imgProduct;
        TextView statusComment ,titleProductFa , dateComment , titleComment , numLickComment , numDisLickComment , textComment;
        public ItemCommentProduct(@NonNull View itemView) {
            super(itemView);
            itemComment = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListCommentProductClientPanel_itemComment);
            imgProduct = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListCommentProductClientPanel_imgProduct);
            statusComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProductClientPanel_statusComment);
            titleProductFa = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProductClientPanel_titleProductFa);
            dateComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProductClientPanel_dateComment);
            titleComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProductClientPanel_titleComment);
            numLickComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProductClientPanel_numLickComment);
            numDisLickComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProductClientPanel_numDisLickComment);
            textComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListCommentProductClientPanel_textComment);
        }
    }

    public class ItemProgress extends RecyclerView.ViewHolder{
        public ItemProgress(@NonNull View itemView) {
            super(itemView);
        }
    }

}
