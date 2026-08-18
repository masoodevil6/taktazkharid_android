package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultAnswerQuestionProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultQuestionProduct;

import java.util.List;

public class RecyclerViewListQuestionProduct extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM = 0;
    private final int VIEW_TYPE_LOADING = 1;

    Context context;
    List<ModelResultQuestionProduct> listQuestion;
    OnClickItemQuestion onClickItemQuestion;
    public RecyclerViewListQuestionProduct(Context context , List<ModelResultQuestionProduct> listQuestion , OnClickItemQuestion onClickItemQuestion){
        this.context = context;
        this.listQuestion = listQuestion;
        this.onClickItemQuestion = onClickItemQuestion;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_question_product , parent ,false);
            return  new ItemQuestion(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_loading_get_more_data , parent ,false);
            return new ItemProgress(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

        if (holder instanceof ItemQuestion) {
            prepareHolderItemQuestion((ItemQuestion) holder, position);
        }

    }


    private void prepareHolderItemQuestion(ItemQuestion holder, int position) {
        ModelResultQuestionProduct itemQuestion = listQuestion.get(position);
        int questionId = itemQuestion.getQuestionId();
        String questionText = itemQuestion.getQuestionText();
        String questionUser = itemQuestion.getQuestionUser();
        String questionDate = itemQuestion.getQuestionDateShamci();
        List<ModelResultAnswerQuestionProduct> listAnswer =  itemQuestion.getAnswers();

        holder.userQuestion.setText(questionUser);
        holder.dateQuestion.setText(questionDate);
        holder.textQuestion.setText(questionText);

        RecyclerViewListAnswerQuestionProduct recyclerViewListAnswerQuestionProduct = new RecyclerViewListAnswerQuestionProduct(context , listAnswer);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        holder.listAnswerQuestion.setLayoutManager(linearLayoutManager);
        holder.listAnswerQuestion.setAdapter(recyclerViewListAnswerQuestionProduct);

        holder.btnAnswerQuestion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickItemQuestion.onClick(questionId , questionText);
            }
        });
    }





    @Override
    public int getItemCount() {
        if (listQuestion == null){
            return 0;
        }
        else {
            return listQuestion.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (listQuestion.get(position) == null){
            return VIEW_TYPE_LOADING;
        }
        else {
            return VIEW_TYPE_ITEM;
        }
    }

    public interface OnClickItemQuestion{
        void onClick(int questionId , String questionText);
    }


    public class ItemQuestion extends RecyclerView.ViewHolder{
        TextView dateQuestion , userQuestion , textQuestion;
        CardView btnAnswerQuestion;
        RecyclerView listAnswerQuestion;
        public ItemQuestion(@NonNull View itemView) {
            super(itemView);
            dateQuestion = (TextView) itemView.findViewById(R.id.textView_recyclerViewListQuestionProduct_dateQuestion);
            userQuestion = (TextView) itemView.findViewById(R.id.textView_recyclerViewListQuestionProduct_userQuestion);
            textQuestion = (TextView) itemView.findViewById(R.id.textView_recyclerViewListQuestionProduct_textQuestion);
            btnAnswerQuestion = (CardView) itemView.findViewById(R.id.cardView_recyclerViewListQuestionProduct_btnAnswerQuestion);
            listAnswerQuestion = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewListQuestionProduct_listAnswerQuestion);
        }
    }

    public class ItemProgress extends RecyclerView.ViewHolder{
        public ItemProgress(@NonNull View itemView) {
            super(itemView);
        }
    }

}
