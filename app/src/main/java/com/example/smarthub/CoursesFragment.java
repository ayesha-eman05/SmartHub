package com.example.smarthub;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.PopupMenu;
import androidx.fragment.app.Fragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;

/**
 * Tab 2: shows the courses stored in SQLite.
 *  - Adapter      : CourseAdapter (custom adapter) on a ListView
 *  - Data source  : DatabaseHelper (SQLite)
 *  - Context menu : long-press a row  -> Edit / Delete
 *  - Popup menu   : three-dot button  -> View details / Toggle status
 */
public class CoursesFragment extends Fragment {

    private DatabaseHelper db;
    private CourseAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_courses, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = new DatabaseHelper(requireContext());
        adapter = new CourseAdapter(requireContext(), new ArrayList<>(), this::showPopupMenu);

        ListView listView = view.findViewById(R.id.list_courses);
        listView.setAdapter(adapter);
        listView.setEmptyView(view.findViewById(R.id.tv_empty));

        // normal click -> details
        listView.setOnItemClickListener((parent, row, position, id) -> {
            Course course = adapter.getItem(position);
            if (course != null) showDetails(course);
        });

        // long press -> context menu
        registerForContextMenu(listView);

        listView.setLongClickable(true);

        listView.setOnItemLongClickListener((parent, row, position, id) -> {
            parent.showContextMenuForChild(row);
            return true;
        });

        FloatingActionButton fab = view.findViewById(R.id.fab_add);
        fab.setOnClickListener(v -> showCourseDialog(null));

        loadCourses();
    }

    /** Reads the data source again and refreshes the adapter. */
    private void loadCourses() {
        adapter.clear();
        adapter.addAll(db.getAllCourses());
        adapter.notifyDataSetChanged();
    }

    // ------------------------------------------------------------------ CONTEXT MENU
    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v,
                                    @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        if (v.getId() != R.id.list_courses || !(menuInfo instanceof AdapterView.AdapterContextMenuInfo)) {
            return;
        }
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
        final Course course = adapter.getItem(info.position);
        if (course == null) return;

        menu.setHeaderTitle(course.getName());
        requireActivity().getMenuInflater().inflate(R.menu.context_course, menu);

        menu.findItem(R.id.ctx_edit).setOnMenuItemClickListener(item -> {
            showCourseDialog(course);
            return true;
        });
        menu.findItem(R.id.ctx_delete).setOnMenuItemClickListener(item -> {
            confirmDelete(course);
            return true;
        });
    }

    // ------------------------------------------------------------------ POPUP MENU
    private void showPopupMenu(View anchor, Course course) {
        PopupMenu popup = new PopupMenu(requireContext(), anchor);
        popup.getMenuInflater().inflate(R.menu.popup_course, popup.getMenu());
        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.popup_details) {
                showDetails(course);
                return true;
            } else if (id == R.id.popup_toggle_done) {
                db.setDone(course.getId(), !course.isDone());
                loadCourses();
                Toast.makeText(requireContext(), R.string.msg_status_changed, Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
        popup.show();
    }

    // ------------------------------------------------------------------ DIALOGS
    private void showDetails(Course course) {
        String teacher = (course.getTeacher() == null || course.getTeacher().isEmpty())
                ? "-" : course.getTeacher();
        String status = getString(course.isDone() ? R.string.status_done : R.string.status_active);
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(course.getName())
                .setMessage(getString(R.string.details_message, teacher, course.getCredits(), status))
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    private void confirmDelete(Course course) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.delete_confirm_title)
                .setMessage(getString(R.string.delete_confirm_msg, course.getName()))
                .setNegativeButton(R.string.btn_cancel, null)
                .setPositiveButton(R.string.ctx_delete, (dialog, which) -> {
                    db.deleteCourse(course.getId());
                    loadCourses();
                    Toast.makeText(requireContext(), R.string.msg_course_deleted, Toast.LENGTH_SHORT).show();
                })
                .show();
    }

    /** Add (existing == null) or edit a course. */
    private void showCourseDialog(@Nullable final Course existing) {
        View form = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_course, null);
        final TextInputLayout tilName = form.findViewById(R.id.til_course_name);
        final TextInputLayout tilCredits = form.findViewById(R.id.til_credits);
        final TextInputEditText etName = form.findViewById(R.id.et_course_name);
        final TextInputEditText etTeacher = form.findViewById(R.id.et_teacher);
        final TextInputEditText etCredits = form.findViewById(R.id.et_credits);

        if (existing != null) {
            etName.setText(existing.getName());
            etTeacher.setText(existing.getTeacher());
            etCredits.setText(String.valueOf(existing.getCredits()));
        }

        final AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(existing == null ? R.string.dialog_add_title : R.string.dialog_edit_title)
                .setView(form)
                .setNegativeButton(R.string.btn_cancel, null)
                .setPositiveButton(R.string.btn_save, null)
                .create();
        dialog.show();

        // overridden so the dialog stays open when validation fails
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            tilName.setError(null);
            tilCredits.setError(null);

            String name = String.valueOf(etName.getText()).trim();
            String teacher = String.valueOf(etTeacher.getText()).trim();
            String creditsText = String.valueOf(etCredits.getText()).trim();

            boolean valid = true;
            if (name.isEmpty()) {
                tilName.setError(getString(R.string.error_course_name));
                valid = false;
            }
            int credits = 0;
            try {
                credits = Integer.parseInt(creditsText);
            } catch (NumberFormatException ignored) {
                // stays 0 and is rejected below
            }
            if (credits < 1 || credits > 6) {
                tilCredits.setError(getString(R.string.error_credits));
                valid = false;
            }
            if (!valid) return;

            if (existing == null) {
                db.insertCourse(name, teacher, credits);
                Toast.makeText(requireContext(), R.string.msg_course_added, Toast.LENGTH_SHORT).show();
            } else {
                db.updateCourse(existing.getId(), name, teacher, credits);
                Toast.makeText(requireContext(), R.string.msg_course_updated, Toast.LENGTH_SHORT).show();
            }
            loadCourses();
            dialog.dismiss();
        });
    }
}
