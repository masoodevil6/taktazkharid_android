package com.gogcompany.taktazkharid.Activities.CommentProduct.StepersNavigitionTwo;

import android.Manifest;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.view.View;
import android.widget.Toast;

import com.gogcompany.taktazkharid.R;
import com.gogcompany.taktazkharid.RecyclerView.Product.RecyclerViewListPicUploadComment;
import com.gogcompany.taktazkharid.models.Product.ModelListDataComment;
import com.gogcompany.taktazkharid.models.Product.ModelResultGetDataCommentProduct;
import com.gogcompany.taktazkharid.publicCode.LoadingDataLayout;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class FragmentSteppersNavigationTwoPresenter implements FragmentSteppersNavigationTwoContract.FragmentSteppersNavigationTwoPresenter {

    public final int RequestPermissionCodeForStorage = 405;

    FragmentSteppersNavigationTwoContract.FragmentSteppersNavigationTwoView view;
    FragmentSteppersNavigationTwoModel fragmentSteppersNavigationTwoModel;

    String[] permissions = new String[]{
            Manifest.permission.CAMERA,
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
    };
    LoadingDataLayout loadingDataLayout;

    List<Uri> listUriImageSelected;
    RecyclerViewListPicUploadComment recyclerViewListPicUploadComment;

    Context context;
    ModelListDataComment modelListDataComment;
    View checkNet;
    public FragmentSteppersNavigationTwoPresenter(
            Context context,
            ModelListDataComment modelListDataComment ,
            View checkNet){
        this.context = context;
        this.modelListDataComment = modelListDataComment;
        this.checkNet = checkNet;

        listUriImageSelected = new ArrayList<>();
    }


    @Override
    public void onAttach(FragmentSteppersNavigationTwoContract.FragmentSteppersNavigationTwoView view) {
        this.view = view;
        fragmentSteppersNavigationTwoModel = new FragmentSteppersNavigationTwoModel(context);
        readyRecyclerViewListPicUploadComment();

        loadingDataLayout=new LoadingDataLayout(context , checkNet);
    }

    private void readyRecyclerViewListPicUploadComment(){

        recyclerViewListPicUploadComment = new RecyclerViewListPicUploadComment(context, listUriImageSelected,
                new RecyclerViewListPicUploadComment.OnClickDeleteListUploadImageComment() {
                    @Override
                    public void onclickDeleteItem(Uri uri) {
                        deleteListUriImage(uri);
                    }
                });

        view.readyRecyclerViewListPicUploadComment(recyclerViewListPicUploadComment);

    }





    @Override
    public void chooseAndAddPicToListForComment() {
        boolean checkPermission = checkPermissionChooseForGallery();
        if (checkPermission){
            view.getPicFromGallery();
        }
        else {
            view.getPermissionChooseForGallery(permissions , RequestPermissionCodeForStorage);
        }
    }


    private boolean checkPermissionChooseForGallery() {

        boolean resultPermission = true;

        if (Build.VERSION.SDK_INT >= 23){

            for (String permission : permissions) {
                int permision = context.checkSelfPermission(permission);
                if (permision != PackageManager.PERMISSION_GRANTED) {
                    resultPermission = false;
                    break;
                }
            }
        }

        return resultPermission;
    }

    @Override
    public void getListPicFormGallery(Intent data) {


        /* //Uri uri = data.getData();
        String[] info = { MediaStore.Images.Media.DATA };*/

        if(data.getData()!=null){

            Uri mImageUri=data.getData();
            addToListUriImage(mImageUri);
            /*// Get the cursor
            Cursor cursor = context.getContentResolver().query(mImageUri, info, null, null, null);
            // Move to first row
            cursor.moveToFirst();

            int columnIndex = cursor.getColumnIndex(info[0]);
            String imageEncoded  = cursor.getString(columnIndex);
            imagesEncodedList.add(imageEncoded);
            cursor.close();*/

        }
        else {
            if (data.getClipData() != null) {
                ClipData mClipData = data.getClipData();
                for (int i = 0; i < mClipData.getItemCount(); i++) {

                    ClipData.Item item = mClipData.getItemAt(i);
                    Uri uri = item.getUri();
                    addToListUriImage(uri);

                    /*// Get the cursor
                    Cursor cursor = context.getContentResolver().query(uri, info, null, null, null);
                    // Move to first row
                    cursor.moveToFirst();
                    int columnIndex = cursor.getColumnIndex(info[0]);
                    String imageEncoded  = cursor.getString(columnIndex);
                    imagesEncodedList.add(imageEncoded);
                    cursor.close();*/

                }
            }
        }


        /*try {
            InputStream inputStream = context.getContentResolver().openInputStream(mImageUri);
            Bitmap imgBitmap = BitmapFactory.decodeStream(inputStream);
            imageUpload.setImageBitmap(imgBitmap);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }*/

        //Log.d("log", "getListPicFormGallery: " + listUriImageSelected);

        /*Cursor cursor = context.getContentResolver().query(uri , info , null , null , null);
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex(info[0]);
        final String filePath = cursor.getString(columnIndex);
        Bitmap bitmapImageUpload = BitmapFactory.decodeFile(filePath);
        if (bitmapImageUpload != null) {
            imgForUpload.setImageBitmap(bitmapImageUpload);
        }*/

    }


    private void addToListUriImage(Uri uri){
        if (listUriImageSelected.size() < 4){
            boolean existUri = false;
            for (int i=0 ; i< listUriImageSelected.size() ; i++){
                if (listUriImageSelected.get(i).equals(uri)){
                    existUri = true;
                    break;
                }
            }
            if (!existUri){
                listUriImageSelected.add(uri);
                changeRecyclerViewListPicUploadComment();
            }
            else {
                Toast.makeText(context , context.getString(R.string.errorLastSelectUploadPicForComment) , Toast.LENGTH_SHORT).show();
            }
        }
        else {
            Toast.makeText(context , context.getString(R.string.errorCantUploadPicMoreFiveForComment) , Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteListUriImage(Uri uri){
        for (int i=0 ; i< listUriImageSelected.size() ; i++){
            if (listUriImageSelected.get(i).equals(uri)){
                listUriImageSelected.remove(i);
                changeRecyclerViewListPicUploadComment();
                break;
            }
        }
    }

    public void changeRecyclerViewListPicUploadComment() {
        recyclerViewListPicUploadComment.notifyDataSetChanged();
        view.changeRecyclerViewListPicUploadComment(listUriImageSelected);
    }




    @Override
    public void submitDataCommentProduct() {
        List<String> listEncodeImage = ConvertUriToStringBase64();
        modelListDataComment.setListImages(listEncodeImage);

        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                sendAllDataCommentProduct();
            }
        });
    }

    private void sendAllDataCommentProduct() {
        fragmentSteppersNavigationTwoModel.setOnSubmitDataCommentProduct(
                modelListDataComment,
                new FragmentSteppersNavigationTwoModel.OnSubmitDataCommentProduct() {
                    @Override
                    public void onSendData(ModelResultGetDataCommentProduct data) {
                        view.onFinishProcessSendData(data);
                        Toast.makeText(context , context.getString(R.string.succSubmitTextComment) , Toast.LENGTH_SHORT).show();
                        loadingDataLayout.finishLoadingData();
                    }

                    @Override
                    public void onGetError() {
                        Toast.makeText(context , context.getString(R.string.errSubmitTextComment) , Toast.LENGTH_SHORT).show();
                        loadingDataLayout.finishLoadingData();
                    }
                }
        );
    }

    private List<String> ConvertUriToStringBase64(){
        List<String> listEncodeImage = new ArrayList<>();
        try {
            for (int i=0; i< listUriImageSelected.size() ; i++){
                Uri itemUri = listUriImageSelected.get(i);
                InputStream inputStream = context.getContentResolver().openInputStream(itemUri);
                Bitmap imgBitmap = BitmapFactory.decodeStream(inputStream);

                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                imgBitmap.compress(Bitmap.CompressFormat.JPEG , 100 , outputStream);
                byte[] imageByte = outputStream.toByteArray();
                String encodedImage = Base64.encodeToString(imageByte , Base64.DEFAULT);

                listEncodeImage.add(encodedImage);
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return listEncodeImage;
    }




    @Override
    public void onDetach() {
        view = null;
    }
}
