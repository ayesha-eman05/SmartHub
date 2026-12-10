package com.example.smarthub;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/** Supplies the three tab pages: Home, Courses, Schedule. */
public class MainPagerAdapter extends FragmentStateAdapter {

    public static final int TAB_HOME = 0;
    public static final int TAB_COURSES = 1;
    public static final int TAB_SCHEDULE = 2;

    public MainPagerAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == TAB_COURSES) return new CoursesFragment();
        if (position == TAB_SCHEDULE) return new ScheduleFragment();
        return new HomeFragment();
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
