package com.example.cinefast.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.cinefast.fragments.ComingSoonFragment;
import com.example.cinefast.fragments.NowShowingFragment;

public class HomePagerAdapter extends FragmentStateAdapter {

    public HomePagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return new NowShowingFragment();
        }
        return new ComingSoonFragment();
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
