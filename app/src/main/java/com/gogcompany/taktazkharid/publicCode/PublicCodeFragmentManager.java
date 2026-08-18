package com.gogcompany.taktazkharid.publicCode;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.gogcompany.taktazkharid.R;

public class PublicCodeFragmentManager {

    FragmentManager fragmentManager;
    int ViewFragmentId;
    public PublicCodeFragmentManager(FragmentManager fragmentManager , int ViewFragmentId){
        this.ViewFragmentId = ViewFragmentId;
        this.fragmentManager = fragmentManager;
    }


    public void commitFragment(Fragment fragment , String titleBackStack){
        goCommitFragment(fragment , titleBackStack , true);
    }
    public void commitFragment(Fragment fragment , String titleBackStack , boolean replace){
        goCommitFragment(fragment , titleBackStack , replace);
    }


    protected void goCommitFragment(Fragment fragment , String titleBackStack , boolean replace){
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        if (!titleBackStack.equals("")){
            fragmentTransaction.addToBackStack(titleBackStack);
        }
        fragmentTransaction.replace(ViewFragmentId , fragment);
        fragmentTransaction.commit();
    }


    public void deleteBackStackFragment(String titleBackStack){
        for(int i = 0; i < fragmentManager.getBackStackEntryCount(); ++i) {
            FragmentManager.BackStackEntry backEntry = fragmentManager.getBackStackEntryAt(i);
            String tag = backEntry.getName();
            if (tag.equals(titleBackStack)){
                fragmentManager.popBackStack();
            }
        }
    }

}
