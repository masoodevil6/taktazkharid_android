package com.gogcompany.taktazkharid.Activities.Home.FragmentProfile.clientPanel.MenuProfile.DialogFragmentAvartar;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Login.RecyclerViewSelectAvatarClient;

public class DialogFragmentAvatarView extends DialogFragment
        implements DialogFragmentAvatarContract.DialogFragmentAvatarView{

    DialogFragmentAvatarPresenter dialogFragmentAvatarPresenter;
    View view;

    ImageView btnBack;
    RecyclerView listAvatar;

    int avatarIdSelected;
    OnSelectAvatarClient onSelectAvatarClient;
    public DialogFragmentAvatarView(int avatarIdSelected , OnSelectAvatarClient onSelectAvatarClient){
        this.avatarIdSelected = avatarIdSelected;
        this.onSelectAvatarClient = onSelectAvatarClient;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_fragment_select_avatar_client , container , false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        btnBack = (ImageView) view.findViewById(R.id.imageView_dialogFragmentSelectAvatarClient_btnBack);
        listAvatar = (RecyclerView) view.findViewById(R.id.recyclerView_dialogFragmentSelectAvatarClient_listAvatar);
    }

    private void preparationMVP() {
        dialogFragmentAvatarPresenter = new DialogFragmentAvatarPresenter(getContext(), avatarIdSelected);
        dialogFragmentAvatarPresenter.onAttach(this);
    }

    private void actionPage() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }

    @Override
    public void readyRecyclerViewSelectAvatarClient(RecyclerViewSelectAvatarClient recyclerViewSelectAvatarClient) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext() , 2 , RecyclerView.VERTICAL , false);
        listAvatar.setLayoutManager(gridLayoutManager);
        listAvatar.setAdapter(recyclerViewSelectAvatarClient);
    }

    @Override
    public void selectItemAvatarClient(int avatarId , Drawable drawable) {
        onSelectAvatarClient.onClickItem(avatarId , drawable);
    }




    public interface OnSelectAvatarClient{
        void onClickItem(int avatarId , Drawable drawable);
    }

    @Override
    public int getTheme() {
        return R.style.FullScreenDialog;
    }

    @Override
    public void onDestroy() {
        dialogFragmentAvatarPresenter.onDetach();
        super.onDestroy();
    }
}
