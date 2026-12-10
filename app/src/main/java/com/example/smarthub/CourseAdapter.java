package com.example.smarthub;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

/**
 * CUSTOM ADAPTER: turns each Course object into a row (item_course.xml) of the ListView.
 * The three-dot button in every row opens the popup menu through the listener.
 */
public class CourseAdapter extends ArrayAdapter<Course> {

    public interface OnMoreClickListener {
        void onMoreClick(View anchor, Course course);
    }

    private final OnMoreClickListener listener;

    public CourseAdapter(@NonNull Context context, @NonNull List<Course> data,
                         @NonNull OnMoreClickListener listener) {
        super(context, 0, data);
        this.listener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(getContext()).inflate(R.layout.item_course, parent, false);
        }

        final Course course = getItem(position);
        TextView tvName = row.findViewById(R.id.tv_course_name);
        TextView tvInfo = row.findViewById(R.id.tv_course_info);
        TextView tvStatus = row.findViewById(R.id.tv_course_status);
        ImageButton btnMore = row.findViewById(R.id.btn_more);

        tvName.setText(course.getName());

        String info = getContext().getString(R.string.credit_hours_fmt, course.getCredits());
        if (course.getTeacher() != null && !course.getTeacher().isEmpty()) {
            info = info + "  \u2022  " + course.getTeacher();
        }
        tvInfo.setText(info);
        tvStatus.setText(course.isDone() ? R.string.status_done : R.string.status_active);

        btnMore.setOnClickListener(v -> listener.onMoreClick(v, course));
        return row;
    }
}
