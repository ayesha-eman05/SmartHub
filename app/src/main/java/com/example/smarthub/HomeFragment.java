package com.example.smarthub;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/** Tab 1: the Assignment 2 dashboard (user info + GridLayout of module cards). */
public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String name = requireActivity().getIntent().getStringExtra(Constants.EXTRA_NAME);
        String email = requireActivity().getIntent().getStringExtra(Constants.EXTRA_EMAIL);
        ((TextView) view.findViewById(R.id.tv_welcome)).setText(getString(R.string.welcome_user, name));
        ((TextView) view.findViewById(R.id.tv_user_email)).setText(getString(R.string.label_email, email));

        // Courses and Schedule cards jump to their tabs, the others show a message
        setupCard(view, R.id.card_courses, R.string.module_courses, MainPagerAdapter.TAB_COURSES);
        setupCard(view, R.id.card_schedule, R.string.module_schedule, MainPagerAdapter.TAB_SCHEDULE);
        setupCard(view, R.id.card_notifications, R.string.module_notifications, -1);
        setupCard(view, R.id.card_profile, R.string.module_profile, -1);
        setupCard(view, R.id.card_settings, R.string.module_settings, -1);
        setupCard(view, R.id.card_help, R.string.module_help, -1);
    }

    private void setupCard(View root, int cardId, int titleRes, int tabIndex) {
        root.findViewById(cardId).setOnClickListener(v -> {
            if (tabIndex >= 0 && getActivity() instanceof DashboardActivity) {
                ((DashboardActivity) getActivity()).selectTab(tabIndex);
            } else {
                Toast.makeText(requireContext(),
                        getString(R.string.msg_module_opened, getString(titleRes)),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
