package com.example.myproject1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AdminDashboardFragment extends Fragment {

    // أزرار الانتقال إلى صفحات الإدارة
    private Button addQuestionsButton;
    private Button manageQuestionsButton;
    private Button manageCategoriesButton;
    private Button managePlayersButton;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // عرض واجهة لوحة الإدارة
        View view = inflater.inflate(
                R.layout.fragment_admin_dashboard,
                container,
                false
        );

        // ربط الأزرار بعناصر XML
        addQuestionsButton = view.findViewById(R.id.adminAddQuestions);
        manageQuestionsButton = view.findViewById(R.id.adminManageQuestions);
        manageCategoriesButton = view.findViewById(R.id.adminManageCategories);
        managePlayersButton = view.findViewById(R.id.adminManagePlayers);

        // الانتقال إلى صفحة إضافة الأسئلة
        addQuestionsButton.setOnClickListener(v -> {
            ((MainActivity) requireActivity())
                    .openFragment(new AddQuestionsFragment());
        });

        // الانتقال إلى صفحة إدارة الأسئلة
        manageQuestionsButton.setOnClickListener(v -> {
            ((MainActivity) requireActivity())
                    .openFragment(new ManageQuestionsFragment());
        });

        // الانتقال إلى صفحة إدارة التصنيفات
        manageCategoriesButton.setOnClickListener(v -> {
            ((MainActivity) requireActivity())
                    .openFragment(new ManageCategoriesFragment());
        });

        // الانتقال إلى صفحة إدارة اللاعبين
        managePlayersButton.setOnClickListener(v -> {
            ((MainActivity) requireActivity())
                    .openFragment(new ManagePlayersFragment());
        });

        return view;
    }
}