package com.gogcompany.taktazkharid.publicCode;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;

import com.gogcompany.taktazkharid.Activities.CommentProduct.CommentProductActivity;
import com.gogcompany.taktazkharid.Activities.ComparisionProduct.ComparisionProductActivity;
import com.gogcompany.taktazkharid.Activities.Home.HomeActivity;
import com.gogcompany.taktazkharid.Activities.Order.OrderActivity;
import com.gogcompany.taktazkharid.Activities.SearchProduct.SearchProductActivity;
import com.gogcompany.taktazkharid.models.Category.ModelListProductComparision;
import com.gogcompany.taktazkharid.Activities.product.ProductActivity;

import java.util.ArrayList;
import java.util.List;

public class IntentBetweenActivity {

    private static IntentBetweenActivity intentBetweenActivity;
    Context context;
    private IntentBetweenActivity(Context context){
        this.context = context;
    }

    public static IntentBetweenActivity getInstance(Context context){
        if (intentBetweenActivity == null){
            intentBetweenActivity = new IntentBetweenActivity(context);
        }
        return intentBetweenActivity;
    }


    public void goHomeActivity(int itemStep, int itemId , boolean gotoBasketFragment , boolean gotoLoginFragment){
        Intent intent = new Intent(context , HomeActivity.class);
        intent.putExtra("categoryStep" , itemStep);
        intent.putExtra("categoryId" , itemId);
        intent.putExtra("gotoBasketFragment" , gotoBasketFragment);
        intent.putExtra("gotoLoginFragment" , gotoLoginFragment);
        goToActivity(intent);
    }

    public void goSearchProductActivity(int itemStep, int itemId){
        Intent intent = new Intent(context , SearchProductActivity.class);
        intent.putExtra("categoryStep" , itemStep);
        intent.putExtra("categoryId" , itemId);
        goToActivity(intent);
    }

    public void goProductActivity(String productNum){
        Intent intent = new Intent(context , ProductActivity.class);
        intent.putExtra("productNum" , productNum);
        goToActivity(intent);
    }

    public void goComparisonProductActivity(List<ModelListProductComparision> listProductComparision){
        Intent intent = new Intent(context , ComparisionProductActivity.class);
        intent.putParcelableArrayListExtra("products" , (ArrayList<? extends Parcelable>) listProductComparision);
        goToActivity(intent);
    }

    public void goSubmitNewCommentProduct(String productNum){
        Intent intent = new Intent(context , CommentProductActivity.class);
        intent.putExtra("productNum" , productNum);
        goToActivity(intent);
    }

    public void goToUrl(String url){
        Uri uri = Uri.parse(url); // missing 'http://' will cause crashed
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        goToActivity(intent);
    }

    public void goToOrderActivity(){
        Intent intent = new Intent(context , OrderActivity.class);
        goToActivity(intent);
    }

    public void resetActivity(Activity activity){
        Intent intent=new Intent();
        intent.setClass(context, activity.getClass());
        activity.finish();
        goToActivity(intent);
    }


    public void goToPanelShowOrder(String resOrder){
        goHomeActivity(0 , 0 , false , true);
        /// =====
    }

    public void goToOrderForPayment(String resOrder){
        Intent intent = new Intent(context , OrderActivity.class);
        intent.putExtra("resOrder" , resOrder);
        goToActivity(intent);
    }


    private void goToActivity(Intent intent){
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }


}
