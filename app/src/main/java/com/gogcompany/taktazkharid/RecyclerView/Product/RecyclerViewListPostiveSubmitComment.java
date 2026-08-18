package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultCommentPostive;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewListPostiveSubmitComment extends RecyclerView.Adapter<RecyclerViewListPostiveSubmitComment.ItemPostive> {

    List<Integer> listPostiveComment;
    int lastPositionPostive = 0;

    List<ModelItemPostiveComment> listEditTextPostiveComment;


    Context context;
    public RecyclerViewListPostiveSubmitComment(Context context){
        this.context = context;

        listPostiveComment = new ArrayList<>();
        addEditTextInRecyclerView(false);

        listEditTextPostiveComment = new ArrayList<>();
    }


    @NonNull
    @Override
    public ItemPostive onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_postive_submit_comment , parent , false);
        ItemPostive itemPostive = new ItemPostive(view);
        return itemPostive;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemPostive holder, int position) {

        saveIntoListPostiveComment(holder.valPostiveComment);


        holder.valPostiveComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        holder.valPostiveComment.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                //holder.valPostiveComment.requestFocus();
                if (position == listPostiveComment.size() - 1){
                    addEditTextInRecyclerView(true);
                }

            }
        });


    }

    @Override
    public int getItemCount() {
        return listPostiveComment.size();
    }




    private void addEditTextInRecyclerView(boolean notify){
        if (listPostiveComment.size()<5){
            lastPositionPostive ++;
            listPostiveComment.add(lastPositionPostive);

            if (notify){
                notifyItemInserted(lastPositionPostive);
            }
        }
    }


    private void saveIntoListPostiveComment(EditText editText){
        boolean existEditText = false;
        for (int i = 0 ; i< listEditTextPostiveComment.size() ; i++){
            if (listEditTextPostiveComment.get(i).getValPostiveComment() == editText){
                existEditText = true;
                break;
            }
        }
        if (!existEditText){
            ModelItemPostiveComment item = new ModelItemPostiveComment();
            item.setValPostiveComment(editText);
            listEditTextPostiveComment.add(item);
        }
    }




    public List<String> getListPostiveSubmitComment(){

        List<String> listPostiveComment = new ArrayList<>();

        for (int i = 0 ; i< listEditTextPostiveComment.size() ; i++){

            EditText editText = listEditTextPostiveComment.get(i).getValPostiveComment();
            if (!editText.equals("")){
                listPostiveComment.add(editText.getText().toString());
            }
        }

        return listPostiveComment;
    }






    public class ItemPostive extends RecyclerView.ViewHolder{
        EditText valPostiveComment;
        public ItemPostive(@NonNull View itemView) {
            super(itemView);
            valPostiveComment = (EditText) itemView.findViewById(R.id.editView_recyclerViewListPostiveSubmitComment_valPostiveComment);
        }
    }

    private class ModelItemPostiveComment{

        private EditText valPostiveComment;

        public EditText getValPostiveComment() {
            return valPostiveComment;
        }

        public void setValPostiveComment(EditText valPostiveComment) {
            this.valPostiveComment = valPostiveComment;
        }
    }
}
