package com.gogcompany.taktazkharid.RecyclerView.Login;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Login.DataAddress.ModelResultListAddressClient;

import java.util.List;

public class RecyclerViewListAddressClient extends RecyclerView.Adapter<RecyclerViewListAddressClient.ItemAddress> {

    Context context;
    List<ModelResultListAddressClient> listAddresses;
    OnClickItemAddressClient onClickItemAddressClient;
    public RecyclerViewListAddressClient(Context context , List<ModelResultListAddressClient> listAddresses , OnClickItemAddressClient onClickItemAddressClient){
        this.context = context;
        this.listAddresses = listAddresses;
        this.onClickItemAddressClient = onClickItemAddressClient;
    }

    @NonNull
    @Override
    public ItemAddress onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_address_client , parent,false);
        ItemAddress itemAddress = new ItemAddress(view);
        return itemAddress;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemAddress holder, int position) {
        ModelResultListAddressClient itemAddress = listAddresses.get(position);
        int userAddressId = itemAddress.getUserAddressId();
        String userAddressFamily = itemAddress.getUserAddressFamily();
        String userAddress =itemAddress.getUserAddress();
        String userAddressCodePost = itemAddress.getUserAddressCodePost();
        String userAddressPhone = itemAddress.getUserAddressPhone();

        holder.valAddressFamily.setText(userAddressFamily);
        holder.valAddress.setText(userAddress);
        holder.valAddressCodePost.setText(userAddressCodePost);
        holder.valAddressPhone.setText(userAddressPhone);

        holder.btnEditAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemAddressClient.onClickGoEditAddress(userAddressId);
            }
        });
        holder.btnDeleteAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemAddressClient.onClickDeleteAddress(userAddressId);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listAddresses.size();
    }


    public interface OnClickItemAddressClient{
        void onClickGoEditAddress(int addressId);
        void onClickDeleteAddress(int addressId);
    }

    class ItemAddress extends RecyclerView.ViewHolder{
        TextView valAddressFamily , valAddress , valAddressCodePost , valAddressPhone;
        CardView btnEditAddress , btnDeleteAddress;
        public ItemAddress(@NonNull View itemView) {
            super(itemView);

            valAddressFamily = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAddressClient_valAddressFamily);
            valAddress = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAddressClient_valAddress);
            valAddressCodePost = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAddressClient_valAddressCodePost);
            valAddressPhone = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAddressClient_valAddressPhone);

            btnEditAddress = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListAddressClient_btnEditAddress);
            btnDeleteAddress = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListAddressClient_btnDeleteAddress);
        }
    }
}
