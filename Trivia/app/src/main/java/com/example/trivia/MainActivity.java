package com.example.trivia; // تحديد حزمة التطبيق الرئيسية

import android.os.Bundle; // لإدارة دورة حياة الـ Activity وحفظ الحالة

import androidx.appcompat.app.AppCompatActivity; // الكلاس الأساسي لأي Activity حديثة في Android
import androidx.fragment.app.Fragment; // لتمثيل أي شاشة Fragment يتم عرضها داخل MainActivity
import androidx.fragment.app.FragmentTransaction; // لإجراء عمليات تبديل وعرض الـ Fragments

import com.example.trivia.fragments.HomeFragment; // شاشة الصفحة الرئيسية بعد تسجيل الدخول
import com.example.trivia.fragments.LoginFragment; // شاشة تسجيل الدخول للزوار أو غير المسجلين
import com.example.trivia.services.FirebaseServices; // الوصول المركزي لخدمات Firebase عبر Singleton

public class MainActivity extends AppCompatActivity { // الـ Activity الوحيدة المسؤولة عن استضافة وتبديل الـ Fragments

    private FirebaseServices fbs; // مرجع النسخة الموحّدة لـ FirebaseServices

    @Override
    protected void onCreate(Bundle savedInstanceState) { // نقطة البداية عند إنشاء MainActivity
        super.onCreate(savedInstanceState); // استدعاء التنفيذ الأساسي من AppCompatActivity
        setContentView(R.layout.activity_main); // ربط MainActivity بملف التصميم activity_main.xml

        fbs = FirebaseServices.getInstance(); // الحصول على النسخة الوحيدة من FirebaseServices

        if (savedInstanceState == null) { // منع إعادة إنشاء الـ Fragment الابتدائي عند تدوير الشاشة مثلًا
            if (fbs.getAuth().getCurrentUser() != null) { // التحقق هل يوجد مستخدم مسجّل دخول حاليًا
                showFragment(new HomeFragment(), false); // فتح الصفحة الرئيسية مباشرة بدون إضافتها لـ BackStack
            } else { // إذا لم يكن هناك مستخدم مسجّل دخول
                showFragment(new LoginFragment(), false); // فتح شاشة تسجيل الدخول كشاشة بداية
            }
        }
    }

    public void showFragment(Fragment fragment, boolean addToBack) { // دالة التنقل الموحّدة بين كل الـ Fragments
        FragmentTransaction ft = getSupportFragmentManager() // الحصول على مدير الـ Fragments لبدء معاملة جديدة
                .beginTransaction() // بدء عملية تبديل الـ Fragment
                .replace(R.id.fragmentContainer, fragment); // استبدال محتوى الحاوية بالـ Fragment المطلوب

        if (addToBack) { // التحقق هل نريد حفظ الشاشة السابقة في سجل الرجوع
            ft.addToBackStack(null); // إضافة العملية إلى BackStack ليعمل زر الرجوع بشكل طبيعي
        }

        ft.commit(); // تثبيت وتنفيذ عملية التبديل
    }
}