package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataPaymentClient.ModelResultListPaymentClient;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

import static com.gogcompany.taktazkharid.core.G.URL_SITE;

public class RecyclerViewListPaymentActive  extends RecyclerView.Adapter<RecyclerViewListPaymentActive.ItemPayment> {

    boolean forFirstTime = false;
    List<ModelItemPayment> listItemPayments;

    Context context;
    List<ModelResultListPaymentClient> listPayments;
    OnClickItemPayment onClickItemPayment;
    public RecyclerViewListPaymentActive(Context context , List<ModelResultListPaymentClient> listPayments , OnClickItemPayment onClickItemPayment){
        this.context = context;
        this.listPayments = listPayments;
        this.onClickItemPayment = onClickItemPayment;

        listItemPayments= new ArrayList<>();
    }


    @NonNull
    @Override
    public ItemPayment onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_payment_active , parent , false);
        ItemPayment itemPayment = new ItemPayment(view);
        return itemPayment;
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onBindViewHolder(@NonNull ItemPayment holder, int position) {
        ModelResultListPaymentClient itemPayment = listPayments.get(position);
        int bankId = itemPayment.getBankId();
        String bankIdName = itemPayment.getBankIdName();

        String paymentImg = URL_SITE + "public/picture/banks/"+bankId+"/logo_bank.PNG";
        Picasso.with(context).load(paymentImg).into(holder.imgPayment);

        saveItemFormPayment(bankIdName , holder.itemPayment);

        holder.itemPayment.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View v) {
                selectItemFormPayment(bankIdName);
                onClickItemPayment.onClickItemPayment(bankIdName);
            }
        });

        if (position==0 && !forFirstTime){
            selectItemFormPayment(bankIdName);
            onClickItemPayment.onClickItemPayment(bankIdName);
            forFirstTime = true;
        }
    }

    @Override
    public int getItemCount() {
        return listPayments.size();
    }


    private void saveItemFormPayment(String bankIdName , CardView itemPayment){
        boolean existPayment = false;
        for (int i=0 ; i<listItemPayments.size() ; i++){
            if (bankIdName.equals(listItemPayments.get(i).getBankIdName())){
                existPayment = true;
                break;
            }
        }
        if (!existPayment){
            ModelItemPayment itemFormPayment = new ModelItemPayment();
            itemFormPayment.setBankIdName(bankIdName);
            itemFormPayment.setItemPayment(itemPayment);
            listItemPayments.add(itemFormPayment);
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    private void selectItemFormPayment(String bankIdName){
        int colorSelected = context.getColor(R.color.lightBlue_500);
        int colorDisSelected = context.getColor(R.color.lightBlue_500);

        for (int i=0 ; i<listItemPayments.size() ; i++){
            ModelItemPayment itemFormPayment = listItemPayments.get(i);
            CardView itemPayment = itemFormPayment.getItemPayment();

            if (bankIdName.equals(itemFormPayment.getBankIdName())){
                itemPayment.setCardBackgroundColor(colorSelected);
            }
            else {
                itemPayment.setCardBackgroundColor(colorDisSelected);
            }
        }
    }





    public interface OnClickItemPayment{
        void onClickItemPayment(String bankIdName);
    }

    class ItemPayment extends RecyclerView.ViewHolder{
        CardView itemPayment;
        ImageView imgPayment;
        public ItemPayment(@NonNull View itemView) {
            super(itemView);
            itemPayment = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListPaymentActive_itemPayment);
            imgPayment = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewListPaymentActive_imgPayment);
        }
    }

    class ModelItemPayment{

        private CardView itemPayment;
        private String bankIdName;

        public CardView getItemPayment() {
            return itemPayment;
        }

        public void setItemPayment(CardView itemPayment) {
            this.itemPayment = itemPayment;
        }

        public String getBankIdName() {
            return bankIdName;
        }

        public void setBankIdName(String bankIdName) {
            this.bankIdName = bankIdName;
        }
    }
}
