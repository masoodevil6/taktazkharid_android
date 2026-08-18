package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel;

import android.content.Context;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.CodeOffPanelFive.FragmentCodeOffClientPanelView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.CommentPanelFour.FragmentCommentPanelFourView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FavoritesArticlePanelSeven.FragmentFavoritesArticlePanelView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.FavoritesProductPanelThree.FragmentFavoritesProductPanelThreeView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.FragmentMenuProfileView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MessageClientPanelEight.FragmentMessageClientPanelView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.OrderPanelTwo.FragmentOrderPanelTwoView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.ProfilePanelOne.ProfilePanelOneView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.FragmentUserPaymentPanelView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.UserPaymentPanelNine.UserPaymentTabOne.FragmentUserPaymentPanelTabOneView;
import com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.addressPanelSix.FragmentAddressPanelView;
import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.publicCode.PublicCodeFragmentManager;

public class FragmentPanelPresenter implements FragmentPanelContract.FragmentPanelPresenter {

    public static final String BACK_STACK_PANEL_FRAGMENT  = "FormPanelClient";
    FragmentPanelContract.FragmentPanelView view;
    FragmentPanelModel fragmentPanelModel;

    PublicCodeFragmentManager publicCodeFragmentManager;
    int viewFragmentId;

    Context context;
    FragmentManager fragmentManager;
    public FragmentPanelPresenter(Context context , FragmentManager fragmentManager){
        this.context = context;
        this.fragmentManager = fragmentManager;
        viewFragmentId = R.id.frameLayout_fragmentProfile_formFragment;
    }

    @Override
    public void onAttach(FragmentPanelContract.FragmentPanelView view) {
        this.view = view;
        fragmentPanelModel = new FragmentPanelModel();
        publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , viewFragmentId);

        readyFragmentProfile("");
    }


    private void readyFragmentProfile(String panel) {
        Fragment fragmentPanel = null;
        if (panel.equals("")){
            fragmentPanel = fragmentMenuProfile();
        }
        else if (panel.equals("panelProfileClient")){
            fragmentPanel = fragmentPanelOneProfile();
        }
        else if (panel.equals("panelListOrderClient")){
            fragmentPanel = fragmentPanelTwoOrder();
        }
        else if (panel.equals("ListFavoritesProductClient")){
            fragmentPanel = fragmentPanelThreeFavoritesProduct();
        }
        else if (panel.equals("ListCommentClient")){
            fragmentPanel = fragmentPanelFourCommentProduct();
        }
        else if (panel.equals("ListCodeOffClient")){
            fragmentPanel = fragmentPanelFiveCodeOffClient();
        }
        else if (panel.equals("ListAddressClient")){
            fragmentPanel = fragmentPanelSixAddressClient();
        }
        else if (panel.equals("ListFavoriteArticleClient")){
            fragmentPanel = fragmentPanelSevenFavoritesArticleClient();
        }
        else if (panel.equals("ListMyMessageClient")){
            fragmentPanel = fragmentPanelEightMessageClient();
        }
        else if (panel.equals("upgradeMyPriceClient")){
            fragmentPanel = fragmentPanelNineUserPaymentClient();
        }


        if (fragmentPanel != null){
            publicCodeFragmentManager.commitFragment(fragmentPanel , panel);
        }
    }





    public FragmentMenuProfileView fragmentMenuProfile(){
        FragmentMenuProfileView fragmentMenuProfileView = new FragmentMenuProfileView(new FragmentMenuProfileView.OnClickItemPanelClient() {
            @Override
            public void onClickPanel(String panelTitle) {
                readyFragmentProfile(panelTitle);
            }
        });
        return fragmentMenuProfileView;
    }

    public ProfilePanelOneView fragmentPanelOneProfile(){
        ProfilePanelOneView profilePanelOneView = new ProfilePanelOneView();
        return profilePanelOneView;
    }

    public FragmentOrderPanelTwoView fragmentPanelTwoOrder(){
        FragmentOrderPanelTwoView orderPanelTwoView = new FragmentOrderPanelTwoView(fragmentManager);
        return orderPanelTwoView;
    }

    public FragmentFavoritesProductPanelThreeView fragmentPanelThreeFavoritesProduct(){
        FragmentFavoritesProductPanelThreeView favoritesProductPanelThreeView = new FragmentFavoritesProductPanelThreeView();
        return favoritesProductPanelThreeView;
    }

    public FragmentCommentPanelFourView fragmentPanelFourCommentProduct(){
        FragmentCommentPanelFourView fragmentCommentPanelFourView = new FragmentCommentPanelFourView();
        return fragmentCommentPanelFourView;
    }

    public FragmentCodeOffClientPanelView fragmentPanelFiveCodeOffClient(){
        FragmentCodeOffClientPanelView fragmentCodeOffClientPanelView = new FragmentCodeOffClientPanelView();
        return fragmentCodeOffClientPanelView;
    }

    public FragmentAddressPanelView fragmentPanelSixAddressClient(){
        FragmentAddressPanelView fragmentAddressPanelView = new FragmentAddressPanelView();
        return fragmentAddressPanelView;
    }

    public FragmentFavoritesArticlePanelView fragmentPanelSevenFavoritesArticleClient(){
        FragmentFavoritesArticlePanelView fragmentFavoritesArticlePanelView = new FragmentFavoritesArticlePanelView();
        return fragmentFavoritesArticlePanelView;
    }

    public FragmentMessageClientPanelView fragmentPanelEightMessageClient(){
        FragmentMessageClientPanelView fragmentMessageClientPanelView = new FragmentMessageClientPanelView();
        return fragmentMessageClientPanelView;
    }

    public FragmentUserPaymentPanelView fragmentPanelNineUserPaymentClient(){
        FragmentUserPaymentPanelView fragmentUserPaymentPanelView = new FragmentUserPaymentPanelView();
        return fragmentUserPaymentPanelView;
    }





    @Override
    public void onDetach() {
        view = null;
    }
}
