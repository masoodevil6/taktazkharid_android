package com.gogcompany.taktazkharid.RecyclerView.Category;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Category.ModelResultValueParamsSearchProduct;

import java.util.List;

public class RecyclerViewValueOtherFilterSearchProduct extends RecyclerView.Adapter<RecyclerViewValueOtherFilterSearchProduct.ItemValueOtherFilter> {

    Context context;
    List<ModelResultValueParamsSearchProduct> listValues;
    OnClickItemOtherFilter onClickItemOtherFilter;
    public RecyclerViewValueOtherFilterSearchProduct(
            Context context ,
            List<ModelResultValueParamsSearchProduct> listValues,
            OnClickItemOtherFilter onClickItemOtherFilter){

        this.context = context;
        this.listValues = listValues;
        this.onClickItemOtherFilter = onClickItemOtherFilter;
    }



    @NonNull
    @Override
    public ItemValueOtherFilter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_value_filter, parent , false);
        ItemValueOtherFilter itemValueOtherFilter = new ItemValueOtherFilter(view);
        return itemValueOtherFilter;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemValueOtherFilter holder, int position) {
        ModelResultValueParamsSearchProduct itemValue = listValues.get(position);
        int attrValueId = itemValue.getAttrValueId();
        String attrValueTitle = itemValue.getAttrValueTitle();

        holder.checkBoxOtherFilter.setText(attrValueTitle);
        holder.itemOtherFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!holder.checkBoxOtherFilter.isChecked()){
                    onClickItemOtherFilter.addItemOther(attrValueId , attrValueTitle);
                    holder.checkBoxOtherFilter.setChecked(true);
                }
                else {
                    onClickItemOtherFilter.removeItemOther(attrValueId , attrValueTitle);
                    holder.checkBoxOtherFilter.setChecked(false);
                }
            }
        });

        if (position == listValues.size()-1){
            holder.lineCheckBoxOtherFilter.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return listValues.size();
    }

    public interface OnClickItemOtherFilter{
        void addItemOther(int attrValueId , String attrValueTitle);
        void removeItemOther(int attrValueId , String attrValueTitle);
    }

    class ItemValueOtherFilter extends RecyclerView.ViewHolder{
        RelativeLayout itemOtherFilter;
        CheckBox checkBoxOtherFilter;
        View lineCheckBoxOtherFilter;
        public ItemValueOtherFilter(@NonNull View itemView) {
            super(itemView);
            itemOtherFilter = (RelativeLayout) itemView.findViewById(R.id.relativeLayout_recyclerViewListValueFilter_itemValue);
            checkBoxOtherFilter = (CheckBox) itemView.findViewById(R.id.checkBox_recyclerViewListValueFilter_checkBoxValue);
            lineCheckBoxOtherFilter = (View) itemView.findViewById(R.id.view_recyclerViewListValueFilter_lineCheckBoxValue);
        }
    }
}
