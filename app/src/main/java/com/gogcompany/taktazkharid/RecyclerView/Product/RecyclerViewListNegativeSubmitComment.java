package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewListNegativeSubmitComment extends RecyclerView.Adapter<RecyclerViewListNegativeSubmitComment.ItemNegative> {

    List<Integer> listNegativeComment;
    int lastNegativePositive = 0;

    List<ModelItemNegativeComment> listEditTextNegativeComment;


    Context context;
    public RecyclerViewListNegativeSubmitComment(Context context){
        this.context = context;

        listNegativeComment = new ArrayList<>();
        addEditTextInRecyclerView(false);

        listEditTextNegativeComment = new ArrayList<>();
    }

    @NonNull
    @Override
    public ItemNegative onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_negative_submit_comment , parent , false);
        ItemNegative itemNegative = new ItemNegative(view);
        return itemNegative;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemNegative holder, int position) {

        holder.valNegativeComment.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (position == listNegativeComment.size() - 1){
                    addEditTextInRecyclerView(true);
                }

            }
        });

        saveIntoListNegativeComment(holder.valNegativeComment);

    }

    @Override
    public int getItemCount() {
        return listNegativeComment.size();
    }



    private void addEditTextInRecyclerView(boolean notify){
        if (listNegativeComment.size()<5){
            lastNegativePositive ++;
            listNegativeComment.add(lastNegativePositive);
            if (notify){
                notifyItemInserted(lastNegativePositive);
            }
        }
    }

    private void saveIntoListNegativeComment(EditText editText){
        boolean existEditText = false;
        for (int i = 0 ; i< listEditTextNegativeComment.size() ; i++){
            if (listEditTextNegativeComment.get(i).getValNegativeComment() == editText){
                existEditText = true;
                break;
            }
        }
        if (!existEditText){
            ModelItemNegativeComment item = new ModelItemNegativeComment();
            item.setValNegativeComment(editText);
            listEditTextNegativeComment.add(item);
        }
    }

    public List<String> getListNegativeSubmitComment(){

        List<String> listNegativeComment = new ArrayList<>();

        for (int i = 0 ; i< listEditTextNegativeComment.size() ; i++){

            EditText editText = listEditTextNegativeComment.get(i).getValNegativeComment();
            if (!editText.equals("")){
                listNegativeComment.add(editText.getText().toString());
            }
        }

        return listNegativeComment;
    }




    public class ItemNegative extends RecyclerView.ViewHolder{
        EditText valNegativeComment;
        public ItemNegative(@NonNull View itemView) {
            super(itemView);
            valNegativeComment = (EditText) itemView.findViewById(R.id.editView_recyclerViewListNegativeSubmitComment_valNegativeComment);
        }
    }


    private class ModelItemNegativeComment{

        private EditText valNegativeComment;

        public EditText getValNegativeComment() {
            return valNegativeComment;
        }

        public void setValNegativeComment(EditText valNegativeComment) {
            this.valNegativeComment = valNegativeComment;
        }
    }
}
