package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.DialogFragmentAvartar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.Toast;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewSelectAvatarClient;

public class DialogFragmentAvatarPresenter implements DialogFragmentAvatarContract.DialogFragmentAvatarPresenter{

    DialogFragmentAvatarModel dialogFragmentAvatarModel;
    DialogFragmentAvatarContract.DialogFragmentAvatarView view;

    int avatarIdSelected;
    Context context;
    public DialogFragmentAvatarPresenter(Context context , int avatarIdSelected){
        this.context = context;
        this.avatarIdSelected = avatarIdSelected;
    }

    @Override
    public void onAttach(DialogFragmentAvatarContract.DialogFragmentAvatarView view) {
        this.view = view;
        dialogFragmentAvatarModel = new DialogFragmentAvatarModel(context);
        readyRecyclerViewSelectAvatarClient();
    }

    private void readyRecyclerViewSelectAvatarClient() {
        RecyclerViewSelectAvatarClient recyclerViewSelectAvatarClient =
                new RecyclerViewSelectAvatarClient(context , avatarIdSelected , new RecyclerViewSelectAvatarClient.OnClickItemAvatar() {
                    @Override
                    public void onClickItem(int avatarId, Drawable drawable) {
                        setOnSelectItemAvatarClient(avatarId, drawable);
                    }
                });
        view.readyRecyclerViewSelectAvatarClient(recyclerViewSelectAvatarClient);
    }

    private void setOnSelectItemAvatarClient(int avatarId, Drawable drawable) {
        dialogFragmentAvatarModel.setOnSelectItemAvatarClient(avatarId,
                new DialogFragmentAvatarModel.OnSelectItemAvatarClient() {
                    @Override
                    public void onSuccSelect() {
                        view.selectItemAvatarClient(avatarId , drawable);
                    }

                    @Override
                    public void onGetError() {
                        Toast.makeText(context , context.getString(R.string.errorChooseAvatarClient) , Toast.LENGTH_SHORT).show();
                    }
                });
    }

    @Override
    public void onDetach() {
        view = null;
    }
}
