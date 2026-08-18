package com.gogcompany.taktazkharid.Activities.SearchProduct.LayoutFilters;
import android.view.View;
import android.widget.Switch;

import com.gogcompany.taktazkharid.R;

public class LayoutExistFilter {

    Switch existProduct;

    OnClickSwitchExistProduct onClickSwitchExistProduct;

    public LayoutExistFilter(View view , OnClickSwitchExistProduct onClickSwitchExistProduct){
        existProduct = (Switch) view.findViewById(R.id.switch_searchProductActivity_existProduct);
        this.onClickSwitchExistProduct = onClickSwitchExistProduct;

        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (existProduct.isChecked()){
                    existProduct.setChecked(false);
                    onClickSwitchExistProduct.onClickSwitch();
                }
                else {
                    existProduct.setChecked(true);
                    onClickSwitchExistProduct.onClickSwitch();
                }
            }
        });
    }


    public void clearFilterExist(){
        existProduct.setChecked(false);
    }

    public Boolean getIsFilterExist(){
        return existProduct.isChecked();
    }

    public interface OnClickSwitchExistProduct{
        void onClickSwitch();
    }
}
