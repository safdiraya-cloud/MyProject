package com.example.myproject1; // تحديد اسم الحزمة التي ينتمي إليها الملف

import android.os.Bundle; // لاستقبال حالة الشاشة
import android.text.TextUtils; // لفحص النصوص الفارغة
import android.view.LayoutInflater; // لإنشاء الواجهة من XML
import android.view.View; // للتعامل مع عناصر الواجهة
import android.view.ViewGroup; // الحاوية التي تحتوي الواجهة
import android.widget.Button; // لاستخدام الأزرار
import android.widget.EditText; // لحقل إدخال البريد الإلكتروني
import android.widget.Toast; // لإظهار رسائل قصيرة

import androidx.annotation.NonNull; // للتأكيد أن القيمة ليست null
import androidx.annotation.Nullable; // للسماح بالقيم null
import androidx.fragment.app.Fragment; // لاستخدام Fragment

import com.google.firebase.auth.FirebaseAuth; // للاتصال بنظام Firebase Authentication

// هذا الكلاس مسؤول عن شاشة استعادة كلمة المرور
public class ForgotPasswordFragment extends Fragment {

    // تعريف حقل إدخال البريد الإلكتروني
    private EditText etResetEmail;

    // تعريف زر إرسال رابط إعادة تعيين كلمة المرور
    private Button btnResetPassword;

    // تعريف متغير Firebase Authentication
    private FirebaseAuth mAuth;

    // المُنشئ الفارغ المطلوب لإنشاء Fragment
    public ForgotPasswordFragment() {}

    // إنشاء واجهة استعادة كلمة المرور
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // تحميل واجهة XML الخاصة باستعادة كلمة المرور
        View view = inflater.inflate(
                R.layout.fragment_forgot_password,
                container,
                false
        );

        // ربط حقل البريد الإلكتروني مع Java
        etResetEmail = view.findViewById(R.id.etResetEmail);

        // ربط زر استعادة كلمة المرور مع Java
        btnResetPassword = view.findViewById(R.id.btnResetPassword);

        // الحصول على نسخة Firebase Authentication
        mAuth = FirebaseAuth.getInstance();

        // تحديد ما يحدث عند الضغط على زر استعادة كلمة المرور
        btnResetPassword.setOnClickListener(v -> {

            // قراءة البريد الإلكتروني وإزالة المسافات الزائدة
            String email = etResetEmail.getText().toString().trim();

            // التأكد من أن البريد الإلكتروني غير فارغ
            if (TextUtils.isEmpty(email)) {
                etResetEmail.setError("Please enter your email");
                return;
            }

            // إرسال طلب إعادة تعيين كلمة المرور إلى Firebase
            mAuth.sendPasswordResetEmail(email)

                    // متابعة نتيجة العملية بعد انتهاء Firebase
                    .addOnCompleteListener(task -> {

                        // فحص نجاح إرسال الطلب
                        if (task.isSuccessful()) {

                            // إظهار رسالة نجاح للمستخدم
                            Toast.makeText(
                                    requireContext(),
                                    "Password reset email sent!",
                                    Toast.LENGTH_LONG
                            ).show();

                        } else {

                            // الحصول على رسالة الخطأ بأمان
                            String errorMessage = task.getException() != null
                                    ? task.getException().getMessage()
                                    : "Unknown error";

                            // إظهار رسالة الخطأ
                            Toast.makeText(
                                    requireContext(),
                                    "Error: " + errorMessage,
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });
        });

        // إرجاع الواجهة لعرضها
        return view;
    }
}