package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultListParamsComment;

import java.util.List;

public class RecyclerViewListParamsComments extends RecyclerView.Adapter<RecyclerViewListParamsComments.ItemParams> {

    Context context;
    List<ModelResultListParamsComment> commentParams;
    public RecyclerViewListParamsComments(Context context , List<ModelResultListParamsComment> commentParams){
        this.context = context;
        this.commentParams = commentParams;
    }


    @NonNull
    @Override
    public ItemParams onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_params_comment , parent , false);
        ItemParams itemParams = new ItemParams(view);
        return itemParams;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemParams holder, int position) {

        ModelResultListParamsComment itemParams = commentParams.get(position);
        String paramTitle = itemParams.getCommentParamsTitle();
        String paramTitleScore = itemParams.getCommentParamsTitleScore();
        String paramValueScore = itemParams.getCommentParamsValueScore();
        int paramWidthScore = itemParams.getCommentParamsWidthScore();
        String hexColor = getHexPercentColor(paramWidthScore);
        int color = Color.parseColor(hexColor);

        holder.titleParamComment.setText(paramTitle);
        holder.valueParamComment.setText(paramTitleScore);
        holder.valueParamComment.setTextColor(color);

        holder.progressParamComment.setBackgroundColor(color);

        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) holder.progressParamComment.getLayoutParams();
        params.weight = paramWidthScore;
        holder.progressParamComment.setLayoutParams(params);
        holder.progressParamComment.requestLayout();

    }

    @Override
    public int getItemCount() {
        return commentParams.size();
    }

    private String getHexPercentColor(int percent){

        String hex = "";
        if (percent <=25){
            hex = "#e40e0e";
        }
        else if (percent > 25 && percent <= 50){
            hex = "#e40e0e";
        }
        else if (percent > 50 && percent <= 75){
            hex = "#15a600";
        }
        else if (percent > 75 && percent <= 100){
            hex = "#137105";
        }

        return hex;
    }

    public class ItemParams extends RecyclerView.ViewHolder{

        TextView titleParamComment , valueParamComment;
        View progressParamComment;

        public ItemParams(@NonNull View itemView) {
            super(itemView);
            titleParamComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListParamsComment_titleParamComment);
            valueParamComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListParamsComment_valueParamComment);
            progressParamComment = (View) itemView.findViewById(R.id.view_recyclerViewListParamsComment_progressParamComment);
        }
    }
}
