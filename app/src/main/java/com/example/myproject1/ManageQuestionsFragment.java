package com.example.myproject1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ManageQuestionsFragment extends Fragment {

    // قائمة اختيار التصنيف
    private Spinner filterCategorySpinner;

    // مكان عرض الأسئلة
    private LinearLayout questionsContainer;

    // رسالة تظهر عندما لا توجد أسئلة
    private TextView questionsEmptyMessage;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // عرض واجهة إدارة الأسئلة
        View view = inflater.inflate(
                R.layout.fragment_manage_questions,
                container,
                false
        );

        // ربط عناصر XML
        filterCategorySpinner =
                view.findViewById(R.id.filterCategorySpinner);

        questionsContainer =
                view.findViewById(R.id.questionsContainer);

        questionsEmptyMessage =
                view.findViewById(R.id.questionsEmptyMessage);

        // تجهيز التصنيفات
        String[] categories = {
                "All Categories",
                "Science",
                "Technology",
                "History",
                "Sports",
                "General Knowledge"
        };

        // إنشاء Adapter للتصنيفات
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                categories
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        // وضع التصنيفات داخل القائمة
        filterCategorySpinner.setAdapter(adapter);

        // إظهار رسالة عدم وجود أسئلة حالياً
        questionsContainer.removeAllViews();
        questionsEmptyMessage.setVisibility(View.VISIBLE);

        return view;
    }
}