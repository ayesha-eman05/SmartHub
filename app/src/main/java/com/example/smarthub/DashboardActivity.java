package com.example.smarthub;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * Screen 6 (extended in Assignment 3).
 *  - Navigation drawer : DrawerLayout + NavigationView
 *  - Tab navigation    : TabLayout + ViewPager2 (Home / Courses / Schedule)
 *  - Options menu      : Help / About / Logout (toolbar overflow)
 */
public class DashboardActivity extends AppCompatActivity {

    private static final int[] TAB_TITLES = {
            R.string.tab_home, R.string.tab_courses, R.string.tab_schedule
    };

    private DrawerLayout drawer;
    private NavigationView navigationView;
    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        String name = getIntent().getStringExtra(Constants.EXTRA_NAME);
        String email = getIntent().getStringExtra(Constants.EXTRA_EMAIL);

        // ----- toolbar (hosts the options menu) -----
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // ----- navigation drawer -----
        drawer = findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar,
                R.string.drawer_open, R.string.drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        navigationView = findViewById(R.id.nav_view);
        View header = navigationView.getHeaderView(0);
        ((TextView) header.findViewById(R.id.nav_name)).setText(name);
        ((TextView) header.findViewById(R.id.nav_email)).setText(email);
        navigationView.setNavigationItemSelectedListener(this::onDrawerItemSelected);

        // ----- tab navigation -----
        viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(new MainPagerAdapter(this));
        TabLayout tabLayout = findViewById(R.id.tab_layout);
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(TAB_TITLES[position])).attach();

        // keep the highlighted drawer item in sync with the visible tab
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                if (position == MainPagerAdapter.TAB_COURSES) {
                    navigationView.setCheckedItem(R.id.nav_courses);
                } else if (position == MainPagerAdapter.TAB_SCHEDULE) {
                    navigationView.setCheckedItem(R.id.nav_schedule);
                } else {
                    navigationView.setCheckedItem(R.id.nav_home);
                }
            }
        });
        navigationView.setCheckedItem(R.id.nav_home);

        // Back button closes the drawer first
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    /** Called by HomeFragment cards to jump to a tab. */
    public void selectTab(int index) {
        viewPager.setCurrentItem(index, true);
    }

    // ------------------------------------------------------------------ OPTIONS MENU
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_help) {
            Toast.makeText(this, R.string.msg_help, Toast.LENGTH_LONG).show();
            return true;
        } else if (id == R.id.action_about) {
            showAbout();
            return true;
        } else if (id == R.id.action_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ------------------------------------------------------------------ DRAWER
    private boolean onDrawerItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_home) {
            selectTab(MainPagerAdapter.TAB_HOME);
        } else if (id == R.id.nav_courses) {
            selectTab(MainPagerAdapter.TAB_COURSES);
        } else if (id == R.id.nav_schedule) {
            selectTab(MainPagerAdapter.TAB_SCHEDULE);
        } else if (id == R.id.nav_about) {
            showAbout();
        } else if (id == R.id.nav_logout) {
            logout();
        }
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

    private void showAbout() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.about_title)
                .setMessage(R.string.about_message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    /** Goes straight back to the Login screen. */
    private void logout() {
        Toast.makeText(this, R.string.msg_logged_out, Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}
