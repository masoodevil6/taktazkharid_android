package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultListAnswerSurveyProduct;
import com.gogcompany.taktazkharid.models.Product.ModelResultListQuestionSurveyProduct;

import java.util.List;

public class RecyclerViewListQuestionSurveyProduct extends RecyclerView.Adapter<RecyclerViewListQuestionSurveyProduct.ItemQuestionSurvey> {

    Context context;
    List<ModelResultListQuestionSurveyProduct> listQuestionSurvey;
    int isDisableSurvey;
    OnClickItemAnswerSurvey onClickItemAnswerSurvey;
    public RecyclerViewListQuestionSurveyProduct(
            Context context ,
            List<ModelResultListQuestionSurveyProduct> listQuestionSurvey ,
            int isDisableSurvey,
            OnClickItemAnswerSurvey onClickItemAnswerSurvey){
        this.context = context;
        this.listQuestionSurvey = listQuestionSurvey;
        this.isDisableSurvey = isDisableSurvey;
        this.onClickItemAnswerSurvey = onClickItemAnswerSurvey;
    }

    @NonNull
    @Override
    public ItemQuestionSurvey onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_question_survey_product , parent , false);
        ItemQuestionSurvey itemQuestionSurvey = new ItemQuestionSurvey(view);
        return itemQuestionSurvey;
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ItemQuestionSurvey holder, int position) {
        ModelResultListQuestionSurveyProduct itemQuestionSurvey = listQuestionSurvey.get(position);
        int questionId = itemQuestionSurvey.getSurveyQuestionId();
        String questionText = itemQuestionSurvey.getSurveyQuestionTitle();
        int totalCountAnswer = itemQuestionSurvey.getSurveyCountAnswer();
        List<ModelResultListAnswerSurveyProduct> listAnswerSurvey = itemQuestionSurvey.getAnswers();

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context , RecyclerView.VERTICAL , false);
        RecyclerViewListAnswerSurveyProduct recyclerViewListAnswerSurveyProduct =
                new RecyclerViewListAnswerSurveyProduct(context, totalCountAnswer, listAnswerSurvey, isDisableSurvey,
                        new RecyclerViewListAnswerSurveyProduct.OnClickItemAnswerSurvey() {
                            @Override
                            public void onClickItem(int answerSurveyId) {
                                if (isDisableSurvey == 0){
                                    onClickItemAnswerSurvey.onClickItem(questionId , answerSurveyId);
                                }
                            }
                        });
        holder.listAnswerSurvey.setLayoutManager(linearLayoutManager);
        holder.listAnswerSurvey.setAdapter(recyclerViewListAnswerSurveyProduct);

        holder.textQuestion.setText(questionText);

        if (isDisableSurvey == 0){
            holder.textNumCountAnswer.setVisibility(View.GONE);
        }
        else {
            holder.textNumCountAnswer.setVisibility(View.VISIBLE);
            holder.textNumCountAnswer.setText(
                    context.getString(R.string.productActivity_textView_lastTextNumAnswerQuestionSurveyProduct) + " " +
                    totalCountAnswer + " "+
                    context.getString(R.string.productActivity_textView_passTextNumAnswerQuestionSurveyProduct)
            );
        }
    }

    @Override
    public int getItemCount() {
        return listQuestionSurvey.size();
    }

    public interface OnClickItemAnswerSurvey{
        void onClickItem(int questionSurveyId , int answerSurveyId);
    }

    public class ItemQuestionSurvey extends RecyclerView.ViewHolder{
        TextView textQuestion , textNumCountAnswer;
        RecyclerView listAnswerSurvey;
        public ItemQuestionSurvey(@NonNull View itemView) {
            super(itemView);
            textQuestion = (TextView) itemView.findViewById(R.id.textView_recyclerViewListQuestionSurveyProduct_textQuestion);
            textNumCountAnswer = (TextView) itemView.findViewById(R.id.textView_recyclerViewListQuestionSurveyProduct_textNumCountAnswer);
            listAnswerSurvey = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewListQuestionSurveyProduct_listAnswerSurvey);
        }
    }
}
