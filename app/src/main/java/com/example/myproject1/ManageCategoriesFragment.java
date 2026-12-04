package com.example.myproject1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ManageCategoriesFragment extends Fragment {

    // حقل إدخال اسم التصنيف
    private EditText categoryNameInput;

    // زر إضافة التصنيف
    private Button addCategoryButton;

    // مكان عرض التصنيفات
    private LinearLayout categoriesContainer;

    // رسالة عند عدم وجود تصنيفات
    private TextView categoriesEmptyMessage;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // عرض واجهة إدارة التصنيفات
        View view = inflater.inflate(
                R.layout.fragment_manage_categories,
                container,
                false
        );

        // ربط عناصر XML
        categoryNameInput =
                view.findViewById(R.id.categoryNameInput);

        addCategoryButton =
                view.findViewById(R.id.addCategoryButton);

        categoriesContainer =
                view.findViewById(R.id.categoriesContainer);

        categoriesEmptyMessage =
                view.findViewById(R.id.categoriesEmptyMessage);

        // تنفيذ الضغط على زر إضافة التصنيف
        addCategoryButton.setOnClickListener(v -> addCategory());

        return view;
    }

    // فحص اسم التصنيف قبل إضافته
    private void addCategory() {

        String categoryName =
                categoryNameInput.getText().toString().trim();

        // التأكد من أن الاسم غير فارغ
        if (categoryName.isEmpty()) {

            Toast.makeText(
                    requireContext(),
                    "Please enter a category name",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // الإضافة الفعلية إلى Firebase ستكون لاحقاً
        Toast.makeText(
                requireContext(),
                "Category is ready to be saved",
                Toast.LENGTH_SHORT
        ).show();
    }
}