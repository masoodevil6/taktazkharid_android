package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultAnswerQuestionProduct;

import java.util.List;

public class RecyclerViewListAnswerQuestionProduct extends RecyclerView.Adapter<RecyclerViewListAnswerQuestionProduct.ItemAnswer> {

    Context context;
    List<ModelResultAnswerQuestionProduct> listAnswer;
    public RecyclerViewListAnswerQuestionProduct(Context context , List<ModelResultAnswerQuestionProduct> listAnswer){
        this.context = context;
        this.listAnswer = listAnswer;
    }

    @NonNull
    @Override
    public ItemAnswer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_answer_question_product , parent , false);
        ItemAnswer itemAnswer = new ItemAnswer(view);
        return itemAnswer;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemAnswer holder, int position) {
        ModelResultAnswerQuestionProduct itemAnswer = listAnswer.get(position);
        String answerUser = itemAnswer.getAnswetUser();
        String answerDate = itemAnswer.getAnswerDateShamci();
        String answerText = itemAnswer.getAnswerText();

        holder.userAnswer.setText(answerUser);
        holder.dateAnswer.setText(answerDate);
        holder.textAnswer.setText(answerText);
    }

    @Override
    public int getItemCount() {
        return listAnswer.size();
    }

    public class ItemAnswer extends RecyclerView.ViewHolder{
        TextView dateAnswer , userAnswer , textAnswer;
        public ItemAnswer(@NonNull View itemView) {
            super(itemView);
            dateAnswer = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAnswerQuestionProduct_dateAnswer);
            userAnswer = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAnswerQuestionProduct_userAnswer);
            textAnswer = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAnswerQuestionProduct_textAnswer);
        }
    }
}
