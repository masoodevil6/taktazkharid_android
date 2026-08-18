package com.gogcompany.taktazkharid.Activities.product.DialogFragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewParentListAttrProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultPropertyInfoProduct;
import com.gogcompany.taktazkharid.models.Public.ModelResultAttrParentProduct;

import java.util.List;

public class DialogFragmentListAttr extends DialogFragment {

    View view;
    ImageView btnExitFromAttr;
    RecyclerView listAttrProduct;

    Context context;
    List<ModelResultAttrParentProduct> listAttr;
    public DialogFragmentListAttr(Context context , List<ModelResultAttrParentProduct> listAttr){
        this.context = context;
        this.listAttr = listAttr;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_form_list_attr , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        readyRecyclerViewProductAtt();
        actionPage();
    }

    private void castViews() {
        btnExitFromAttr = (ImageView) view.findViewById(R.id.imageView_dialogFragmentListAttrProduct_btnExitFromAttr);
        listAttrProduct = (RecyclerView) view.findViewById(R.id.recyclerView_dialogFragmentListAttrProduct_listAttrProduct);
    }


    private void readyRecyclerViewProductAtt() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        RecyclerViewParentListAttrProduct recyclerViewParentListAttrProduct = new RecyclerViewParentListAttrProduct(context , listAttr);
        listAttrProduct.setLayoutManager(linearLayoutManager);
        listAttrProduct.setAdapter(recyclerViewParentListAttrProduct);
    }

    private void actionPage() {
        btnExitFromAttr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }
}
