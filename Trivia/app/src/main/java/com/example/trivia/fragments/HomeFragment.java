package com.example.trivia.fragments; // تحديد حزمة الـ Fragments داخل التطبيق

import android.os.Bundle; // لإدارة حالة الـ Fragment عند الإنشاء أو الاستعادة
import android.view.LayoutInflater; // لتحويل ملف التصميم XML إلى View قابل للعرض
import android.view.View; // يمثل واجهة الـ Fragment
import android.view.ViewGroup; // الحاوية الأب للواجهة
import android.widget.Button; // أزرار اللعب الفردي والمنافسة الجماعية
import android.widget.Toast; // لإظهار رسائل تنبيه مؤقتة لحين ربط شاشات اللعب لاحقًا

import androidx.annotation.NonNull; // توضيح أن القيمة لا تكون null
import androidx.annotation.Nullable; // توضيح أن القيمة قد تكون null
import androidx.fragment.app.Fragment; // الكلاس الأساسي لأي صفحة Fragment

import com.example.trivia.MainActivity; // التنقل بين الصفحات يتم حصريًا عبر MainActivity
import com.example.trivia.R; // الوصول إلى موارد المشروع (layout، strings، colors)

public class HomeFragment extends Fragment { // تعريف الصفحة الرئيسية للـ Trivia

    private Button btnSoloPlay; // زر بدء اللعب الفردي
    private Button btnMultiplayerArena; // زر الانتقال إلى ساحة المنافسة الجماعية

    public HomeFragment() { // بانٍ فارغ مطلوب لـ Fragment
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false); // ربط الكلاس بملف التصميم fragment_home.xml
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState); // استدعاء التنفيذ الأساسي من Fragment

        btnSoloPlay = view.findViewById(R.id.btnSoloPlay); // ربط زر اللعب الفردي بالواجهة
        btnMultiplayerArena = view.findViewById(R.id.btnMultiplayerArena); // ربط زر المنافسة الجماعية بالواجهة

        btnSoloPlay.setOnClickListener(v -> { // معالجة الضغط على زر اللعب الفردي
            if (getActivity() instanceof MainActivity) { // التأكد أن الـ Activity الحالية هي MainActivity
                Toast.makeText(getContext(), getString(R.string.btn_solo_play), Toast.LENGTH_SHORT).show(); // تنبيه مؤقت لحين إضافة شاشة التصنيفات/اللعب الفردي
            }
        });

        btnMultiplayerArena.setOnClickListener(v -> { // معالجة الضغط على زر المنافسة الجماعية
            if (getActivity() instanceof MainActivity) { // التأكد أن الـ Activity الحالية هي MainActivity
                Toast.makeText(getContext(), getString(R.string.btn_multiplayer_arena), Toast.LENGTH_SHORT).show(); // تنبيه مؤقت لحين إضافة شاشة الغرف/المنافسة الجماعية
            }
        });
    }
}