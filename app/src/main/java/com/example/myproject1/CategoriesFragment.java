package com.example.myproject1; // تحديد اسم الحزمة

// استيراد المكتبات اللازمة
import android.os.Bundle; // لحفظ حالة الشاشة
import android.view.LayoutInflater; // لإنشاء الواجهة من XML
import android.view.View; // للتعامل مع عناصر الواجهة
import android.view.ViewGroup; // الحاوية التي تحتوي الواجهة
import android.widget.TextView; // للتعامل مع عناصر التصنيفات
import android.widget.Toast; // لإظهار رسائل قصيرة

import androidx.annotation.NonNull; // للتأكيد أن القيمة ليست null
import androidx.annotation.Nullable; // للسماح بالقيم null
import androidx.fragment.app.Fragment; // لاستخدام Fragment

// الكلاس المسؤول عن صفحة التصنيفات
public class CategoriesFragment extends Fragment {

    // تعريف عناصر التصنيفات الخمسة
    private TextView scienceCategory;
    private TextView technologyCategory;
    private TextView historyCategory;
    private TextView sportsCategory;
    private TextView generalCategory;

    // المُنشئ الفارغ الخاص بالكلاس
    public CategoriesFragment() {}

    // إنشاء واجهة صفحة التصنيفات
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // تحميل واجهة XML الخاصة بالتصنيفات
        View view = inflater.inflate(
                R.layout.fragment_categories,
                container,
                false
        );

        // ربط عناصر XML مع متغيرات Java
        scienceCategory = view.findViewById(R.id.scienceCategory);
        technologyCategory = view.findViewById(R.id.technologyCategory);
        historyCategory = view.findViewById(R.id.historyCategory);
        sportsCategory = view.findViewById(R.id.sportsCategory);
        generalCategory = view.findViewById(R.id.generalCategory);

        // تحديد ما يحدث عند الضغط على تصنيف Science
        scienceCategory.setOnClickListener(v ->
                showCategoryMessage("SCIENCE"));

        // تحديد ما يحدث عند الضغط على تصنيف Technology
        technologyCategory.setOnClickListener(v ->
                showCategoryMessage("TECHNOLOGY"));

        // تحديد ما يحدث عند الضغط على تصنيف History
        historyCategory.setOnClickListener(v ->
                showCategoryMessage("HISTORY"));

        // تحديد ما يحدث عند الضغط على تصنيف Sports
        sportsCategory.setOnClickListener(v ->
                showCategoryMessage("SPORTS"));

        // تحديد ما يحدث عند الضغط على تصنيف General Knowledge
        generalCategory.setOnClickListener(v ->
                showCategoryMessage("GENERAL KNOWLEDGE"));

        // إرجاع الواجهة حتى تظهر للمستخدم
        return view;
    }

    // دالة لإظهار اسم التصنيف الذي اختاره المستخدم
    private void showCategoryMessage(String categoryName) {

        Toast.makeText(
                requireContext(),
                "You selected: " + categoryName,
                Toast.LENGTH_SHORT
        ).show();
    }
}