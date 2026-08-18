package com.gogcompany.taktazkharid.Activities.SearchProduct.DialogComparision;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Category.RecyclerViewGotoListComparisionProduct;
import com.gogcompany.taktazkharid.models.Category.ModelListProductComparision;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import static com.gogcompany.taktazkharid.Activities.SearchProduct.SearchProductPresenter.listProductComparision;


public class BottomDialogListComparisionProduct extends BottomSheetDialogFragment {

    View view;
    TextView notExistListComparisionProduct;
    RecyclerView listComparisionProduct;
    Button gotoComparisionProduct;

    Context context;
    OnCallBackDialogComparision OnCallBackDialogComparision;
    public BottomDialogListComparisionProduct(Context context , OnCallBackDialogComparision OnCallBackDialogComparision){
        this.context = context;
        this.OnCallBackDialogComparision = OnCallBackDialogComparision;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_list_comparision_product , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        statusListComparisionProduct();
        readyRecyclerViewListComparisionProduct();
        actionPage();
    }

    private void castViews() {
        notExistListComparisionProduct = (TextView) view.findViewById(R.id.textView_dialogListComparisionProduct_textView_notExistListComparisionProduct);
        listComparisionProduct = (RecyclerView) view.findViewById(R.id.recyclerView_dialogListComparisionProduct_listComparisionProduct);
        gotoComparisionProduct = (Button) view.findViewById(R.id.button_dialogListComparisionProduct_gotoComparisionProduct);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.HORIZONTAL , false);
        listComparisionProduct.setLayoutManager(linearLayoutManager);
    }

    private void readyRecyclerViewListComparisionProduct() {
        RecyclerViewGotoListComparisionProduct recyclerViewGotoListComparisionProduct =
                new RecyclerViewGotoListComparisionProduct(context, listProductComparision, new RecyclerViewGotoListComparisionProduct.OnSetDeleteFromListComparision() {
                    @Override
                    public void onClickForDelete(ModelListProductComparision itemProduct) {
                        deleteFromListProductComparision(itemProduct);
                        statusListComparisionProduct();
                        OnCallBackDialogComparision.checkOffTextViewListComparision(itemProduct.getProductTextView());
                    }
                });
        listComparisionProduct.setAdapter(recyclerViewGotoListComparisionProduct);
    }


    private void actionPage() {
        gotoComparisionProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OnCallBackDialogComparision.gotoComparisionActivity();
            }
        });
    }


    public interface OnCallBackDialogComparision{
        void gotoComparisionActivity();
        void checkOffTextViewListComparision(TextView elementCheck);
    }


    private void statusListComparisionProduct() {
        if (listProductComparision.size()>0){
            notExistListComparisionProduct.setVisibility(View.GONE);
            listComparisionProduct.setVisibility(View.VISIBLE);
            gotoComparisionProduct.setVisibility(View.VISIBLE);
        }
        else {
            notExistListComparisionProduct.setVisibility(View.VISIBLE);
            listComparisionProduct.setVisibility(View.GONE);
            gotoComparisionProduct.setVisibility(View.GONE);
        }
    }

    private void deleteFromListProductComparision(ModelListProductComparision itemProduct){
        for (int i=0; i<listProductComparision.size() ; i++){
            ModelListProductComparision selected = listProductComparision.get(i);
            if (itemProduct == selected){
                listProductComparision.remove(i);
                break;
            }
        }

        readyRecyclerViewListComparisionProduct();
    }

}
