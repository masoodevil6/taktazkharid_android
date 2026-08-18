package com.gogcompany.taktazkharid.publicCode;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ListSearchHistory {

    SharedPreferences sharedPreferences;
    public ListSearchHistory(Context context){
        sharedPreferences = context.getSharedPreferences("dataBaseApp" , Context.MODE_PRIVATE);
    }

    private List<String>  getListSearchHistory(){
        String stringListSearch = sharedPreferences.getString("listSearch" , "");
        List<String> listSearch = new ArrayList<>();
        String[] listWordSearch = stringListSearch.split("~~");
        if (listWordSearch.length > 0 && !listWordSearch[0].equals("")){
            listSearch.addAll(Arrays.asList(listWordSearch));
        }

        return listSearch;
    }

    public List<String> AddWordInListHistory(String search){
        List<String> listSearch = getListSearchHistory();

        Boolean existWord = false;
        int positionWord = 0;
        for (int i=0; i<listSearch.size();i++){
            if (listSearch.get(i).equals(search)){
                existWord = true;
                positionWord = i;
                break;
            }
        }

        if (!existWord){
            if (listSearch.size() >= 10){
                listSearch.remove(0);
            }

            listSearch.add(search);

            ListAddToSharedPreferences(listSearch);
        }
        else {
            listSearch.remove(positionWord);
            listSearch.add(search);
            ListAddToSharedPreferences(listSearch);
        }


        Collections.reverse(listSearch);
        return listSearch;
    }

    public List<String> deleteWordFromListHistory(String deleteString){
        List<String> listSearch = getListSearchHistory();

        if (!deleteString.equals("")){
            Boolean existWord = false;
            for (int i=0; i<listSearch.size();i++){
                if (listSearch.get(i).equals(deleteString)){
                    existWord = true;
                    listSearch.remove(i);
                    break;
                }
            }

            if (existWord){
                ListAddToSharedPreferences(listSearch);
            }
        }
        Collections.reverse(listSearch);
        return listSearch;
    }

    private void ListAddToSharedPreferences(List<String> listSearch){

        StringBuilder resultSearch = new StringBuilder();
        for (int i=0; i<listSearch.size();i++){
            resultSearch.append(listSearch.get(i));
            if (i < listSearch.size() - 1){
                resultSearch.append("~~");
            }
        }

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("listSearch", resultSearch.toString());
        editor.apply();
    }



}
