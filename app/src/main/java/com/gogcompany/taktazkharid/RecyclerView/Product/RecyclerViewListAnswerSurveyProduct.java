package com.gogcompany.taktazkharid.RecyclerView.Product;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.models.Product.ModelResultListAnswerSurveyProduct;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewListAnswerSurveyProduct extends RecyclerView.Adapter<RecyclerViewListAnswerSurveyProduct.ItemAnswer> {

    List<ModelItemSurvey> listItemsSurvey;

    Context context;
    int totalCountAnswer;
    List<ModelResultListAnswerSurveyProduct> listAnswerSurvey;
    int isDisableSurvey;
    OnClickItemAnswerSurvey onClickItemAnswerSurvey;
    public RecyclerViewListAnswerSurveyProduct(
            Context context ,
            int totalCountAnswer,
            List<ModelResultListAnswerSurveyProduct> listAnswerSurvey ,
            int isDisableSurvey,
            OnClickItemAnswerSurvey onClickItemAnswerSurvey){
        this.context = context;
        this.totalCountAnswer = totalCountAnswer;
        this.listAnswerSurvey = listAnswerSurvey;
        this.isDisableSurvey = isDisableSurvey;
        this.onClickItemAnswerSurvey = onClickItemAnswerSurvey;
        listItemsSurvey = new ArrayList<>();
    }


    @NonNull
    @Override
    public ItemAnswer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_view_list_answer_survey_product , parent , false);
        ItemAnswer itemAnswer = new ItemAnswer(view);
        return itemAnswer;
    }


    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull ItemAnswer holder, int position) {
        ModelResultListAnswerSurveyProduct itemAnswer = listAnswerSurvey.get(position);
        int answerId =itemAnswer.getSurveyAnswerId();
        int answerScore = itemAnswer.getSurveyAnswerScore();
        String answerText = itemAnswer.getSurveyAnswerTitle();

        holder.titleAnswerSurvey.setText(context.getString(R.string.productActivity_textView_titleAnswerQuestionSurveyProduct) + (position+1));
        holder.textAnswerQuestion.setText(answerText);

        saveItemAnswerSurvey(answerId , holder.formAnswerSurvey);

        if (isDisableSurvey == 0){
            holder.formScoreItemSurvey.setVisibility(View.GONE);

            holder.formAnswerSurvey.setOnClickListener(new View.OnClickListener() {
                @RequiresApi(api = Build.VERSION_CODES.M)
                @Override
                public void onClick(View v) {
                    markItemSurveySelected(answerId);
                    onClickItemAnswerSurvey.onClickItem(answerId);
                }
            });

        }
        else {
            holder.formScoreItemSurvey.setVisibility(View.VISIBLE);
            int widthScore = 0;
            if (totalCountAnswer > 0){
                widthScore = (int) Math.floor((answerScore/totalCountAnswer)*100);
            }

            holder.textScoreSurvey.setText(
                    context.getString(R.string.productActivity_textView_lastTextNumPercentSurveyProduct) + " " +
                    widthScore + " "+
                    context.getString(R.string.productActivity_textView_passTextNumPercentSurveyProduct)
            );

            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) holder.progressScoreSurvey.getLayoutParams();
            params.weight = widthScore;
            holder.progressScoreSurvey.setLayoutParams(params);
            holder.progressScoreSurvey.requestLayout();
        }

    }


    private void saveItemAnswerSurvey(int answerId, CardView formAnswerSurvey) {
        boolean existItem = false;
        for (int i =0 ; i< listItemsSurvey.size() ; i++){
            if (listItemsSurvey.get(i).getAnswerSurveyId() == answerId){
                existItem = true;
                break;
            }
        }
        if (!existItem){
            ModelItemSurvey itemSurvey = new ModelItemSurvey();
            itemSurvey.setAnswerSurveyId(answerId);
            itemSurvey.setCardViewSurvey(formAnswerSurvey);
            listItemsSurvey.add(itemSurvey);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void markItemSurveySelected(int answerId){
        int colorSelected = context.getColor(R.color.green_200);

        for (int i =0 ; i< listItemsSurvey.size() ; i++){
            if (listItemsSurvey.get(i).getAnswerSurveyId() == answerId){
                listItemsSurvey.get(i).getCardViewSurvey().setCardBackgroundColor(colorSelected);
            }
            else {
                listItemsSurvey.get(i).getCardViewSurvey().setCardBackgroundColor(Color.TRANSPARENT);
            }
        }

    }



    @Override
    public int getItemCount() {
        return listAnswerSurvey.size();
    }

    public interface OnClickItemAnswerSurvey{
        void onClickItem(int answerSurveyId);
    }

    public class ItemAnswer extends RecyclerView.ViewHolder{

        CardView formAnswerSurvey;
        TextView titleAnswerSurvey , textAnswerQuestion , textScoreSurvey;
        LinearLayout formScoreItemSurvey;
        View progressScoreSurvey;
        public ItemAnswer(@NonNull View itemView) {
            super(itemView);
            formAnswerSurvey = (CardView) itemView.findViewById(R.id.CardView_recyclerViewListAnswerQuestionSurveyProduct_formAnswerSurvey);
            titleAnswerSurvey = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAnswerQuestionSurveyProduct_titleAnswerSurvey);
            textAnswerQuestion = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAnswerQuestionSurveyProduct_textAnswerQuestion);
            formScoreItemSurvey = (LinearLayout) itemView.findViewById(R.id.linearLayout_recyclerViewListAnswerQuestionSurveyProduct_formScoreItemSurvey);
            progressScoreSurvey = (View) itemView.findViewById(R.id.view_recyclerViewListAnswerQuestionSurveyProduct_progressScoreSurvey);
            textScoreSurvey = (TextView) itemView.findViewById(R.id.textView_recyclerViewListAnswerQuestionSurveyProduct_textScoreSurvey);
        }
    }

    public class ModelItemSurvey{

        private int answerSurveyId;
        private CardView cardViewSurvey;

        public int getAnswerSurveyId() {
            return answerSurveyId;
        }

        public void setAnswerSurveyId(int answerSurveyId) {
            this.answerSurveyId = answerSurveyId;
        }

        public CardView getCardViewSurvey() {
            return cardViewSurvey;
        }

        public void setCardViewSurvey(CardView cardViewSurvey) {
            this.cardViewSurvey = cardViewSurvey;
        }
    }
}
