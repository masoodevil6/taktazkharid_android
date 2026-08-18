package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultCommentParams;
import com.gogcompany.taktazkharid.models.Product.ModelResultListParamsComment;

import java.util.List;

public class RecyclerViewListParamsCommentClient extends RecyclerView.Adapter<RecyclerViewListParamsCommentClient.ItemParam> {


    Context context;
    private List<ModelResultCommentParams> params;
    public RecyclerViewListParamsCommentClient(Context context , List<ModelResultCommentParams> params){
        this.context = context;
        this.params = params;
    }


    @NonNull
    @Override
    public ItemParam onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_params_comment , parent , false);
        ItemParam itemParam = new ItemParam(view);
        return itemParam;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemParam holder, int position) {

        ModelResultCommentParams itemParam = params.get(position);
        String paramTitle = itemParam.getCommentParamsTitle();
        int paramWidthScore = itemParam.getCommentParamsWidthScore();

        String[] hexColor = getHexPercentColor(paramWidthScore);
        int color = Color.parseColor(hexColor[0]);
        String paramTitleScore = hexColor[1];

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
        return params.size();
    }



    private String[] getHexPercentColor(int percent){

        String[] hex = new String[]{"" , ""};

        if (percent <=25){
            hex[0] = "#e40e0e";
            hex[1] = "بد";
        }
        else if (percent > 25 && percent <= 50){
            hex[0] = "#e40e0e";
            hex[1] = "معمولی";
        }
        else if (percent > 50 && percent <= 75){
            hex[0] = "#15a600";
            hex[1] = "خوب";
        }
        else if (percent > 75 && percent <= 100){
            hex[0] = "#137105";
            hex[1] = "عالی";
        }

        return hex;
    }


    public class ItemParam extends RecyclerView.ViewHolder{

        TextView titleParamComment , valueParamComment;
        View progressParamComment;

        public ItemParam(@NonNull View itemView) {
            super(itemView);
            titleParamComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListParamsComment_titleParamComment);
            valueParamComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewListParamsComment_valueParamComment);
            progressParamComment = (View) itemView.findViewById(R.id.view_recyclerViewListParamsComment_progressParamComment);
        }
    }
}
