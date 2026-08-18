package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelItemSubmitParamComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultCommentParams;
import com.google.android.material.slider.RangeSlider;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewSubmitParamComment extends RecyclerView.Adapter<RecyclerViewSubmitParamComment.ItemParams> {

    List<ModelItemSubmitParamComment> listParams;

    Context context;
    List<ModelResultCommentParams> params;
    public RecyclerViewSubmitParamComment(Context context , List<ModelResultCommentParams> params){
        this.context = context;
        this.params = params;
        listParams = new ArrayList<>();
    }


    @NonNull
    @Override
    public ItemParams onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_submit_param_comment , parent,false);
        ItemParams itemParams = new ItemParams(view);
        return itemParams;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemParams holder, int position) {
        ModelResultCommentParams itemParam = params.get(position);
        int paramId = itemParam.getCommentParamsId();
        String paramTitle = itemParam.getCommentParamsTitle();
        int paramValue = itemParam.getCommentParamsValueScore();
        String paramTitleValue = getTitlePercentColor(paramValue);

        holder.titleParam.setText(paramTitle);
        holder.valueParam.setText(paramTitleValue);
        saveAllParamsSelected(paramId);

        holder.rangeParam.addOnChangeListener(new RangeSlider.OnChangeListener() {
            @Override
            public void onValueChange(@NonNull RangeSlider slider, float value, boolean fromUser) {
                holder.valueParam.setText(getTitlePercentColor((int) value));
                setValueParamSelected(paramId , (int) value);
            }
        });
    }

    @Override
    public int getItemCount() {
        return params.size();
    }




    private String getTitlePercentColor(int value){

        int percent = value*20;
        String title = "";

        if (percent>=0 && percent <=25){
            title = "خیلی بد";
        }
        else if (percent > 20 && percent <= 40){
            title = "بد";
        }
        else if (percent > 40 && percent <= 60){
            title = "معمولی";
        }
        else if (percent > 60 && percent <= 80){
            title = "خوب";
        }
        else if (percent > 80 && percent <= 100){
            title = "عالی";
        }

        return title;
    }

    private void saveAllParamsSelected(int paramId){
        boolean existParam = false;
        for (int i=0 ; i<listParams.size() ; i++){
            if (listParams.get(i).getParamId() == paramId){
                existParam = true;
                break;
            }
        }
        if (!existParam){
            ModelItemSubmitParamComment item = new ModelItemSubmitParamComment();
            item.setParamId(paramId);
            listParams.add(item);
        }
    }

    private void setValueParamSelected(int paramId , int paramValue){
        for (int i=0 ; i<listParams.size() ; i++){
            if (listParams.get(i).getParamId() == paramId){
                listParams.get(i).setParamValue(paramValue);
                break;
            }
        }
    }

    public List<ModelItemSubmitParamComment> getListParams(){
        return listParams;
    }


    public class ItemParams extends RecyclerView.ViewHolder{
        TextView titleParam , valueParam;
        RangeSlider rangeParam;
        public ItemParams(@NonNull View itemView) {
            super(itemView);
            titleParam = (TextView) itemView.findViewById(R.id.textView_recyclerViewSubmitParamComment_titleParam);
            valueParam = (TextView) itemView.findViewById(R.id.textView_recyclerViewSubmitParamComment_valueParam);
            rangeParam = (RangeSlider) itemView.findViewById(R.id.rangeSlider_recyclerViewSubmitParamComment_rangeParam);
        }
    }


}
