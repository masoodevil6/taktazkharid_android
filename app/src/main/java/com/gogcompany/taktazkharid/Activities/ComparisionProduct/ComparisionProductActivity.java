package com.gogcompany.taktazkharid.Activities.ComparisionProduct;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListParentProductComparision;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListProductForComparision;
import com.gogcompany.taktazkharid.models.Category.ModelListProductComparision;

import java.util.List;

public class ComparisionProductActivity extends AppCompatActivity
        implements ComparisionProductContract.ComparisionProductView{

    List<ModelListProductComparision> listProductComparision;
    ComparisionProductPresenter comparisionProductPresenter;

    View checkNet , listNav;
    ImageView btnBack , btnListSelectProduct;
    RecyclerView listProduct , listAttrProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comparision_product);

        getIntents();
        castViews();
        preparationMVP();
        actionPage();
    }

    private void getIntents() {
        listProductComparision = getIntent().getExtras().getParcelableArrayList("products");
    }

    private void castViews() {
        checkNet = (View) findViewById(R.id.layout_comparisionProductActivity_checkNet);
        listNav = (View) findViewById(R.id.layout_comparisionProductActivity_listNav);
        btnBack = (ImageView) findViewById(R.id.imageView_comparisionProductActivity_btnBack);
        btnListSelectProduct = (ImageView) findViewById(R.id.imageView_comparisionProductActivity_btnListSelectProduct);
        listProduct = (RecyclerView) findViewById(R.id.recyclerView_comparisionProductActivity_listProduct);
        listAttrProduct = (RecyclerView) findViewById(R.id.recyclerView_comparisionProductActivity_listAttrProduct);
    }

    private void preparationMVP() {
        comparisionProductPresenter = new ComparisionProductPresenter(
                ComparisionProductActivity.this , listProductComparision , getSupportFragmentManager() ,
                checkNet , listNav
        );
        comparisionProductPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        if(listProductComparision.size() >=4){
            btnListSelectProduct.setVisibility(View.GONE);
        }
        else {
            btnListSelectProduct.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    comparisionProductPresenter.showDialogFragmentListProductComparision();
                }
            });
        }
    }

    @Override
    public void readyRecyclerViewListProductForComparision(RecyclerViewListProductForComparision recyclerViewListProductForComparision) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ComparisionProductActivity.this , RecyclerView.HORIZONTAL , false);
        listProduct.setLayoutManager(linearLayoutManager);
        listProduct.setAdapter(recyclerViewListProductForComparision);
    }

    @Override
    public void readyRecyclerViewListParentProductComparision(RecyclerViewListParentProductComparision recyclerViewListParentProductComparision) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ComparisionProductActivity.this , RecyclerView.VERTICAL , false);
        listAttrProduct.setLayoutManager(linearLayoutManager);
        listAttrProduct.setAdapter(recyclerViewListParentProductComparision);
    }

    @Override
    public void getErrorAndGotoLastActivity() {
        onBackPressed();
    }

    @Override
    protected void onDestroy() {
        comparisionProductPresenter.onDetach();
        super.onDestroy();
    }
}