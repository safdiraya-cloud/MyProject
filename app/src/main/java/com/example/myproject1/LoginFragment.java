package com.example.myproject1; // تحديد اسم الحزمة التي يوجد فيها الملف

import android.os.Bundle; // لاستقبال حالة الشاشة
import android.text.TextUtils; // لفحص النصوص الفارغة
import android.view.LayoutInflater; // لإنشاء الواجهة من XML
import android.view.View; // للتعامل مع عناصر الواجهة
import android.view.ViewGroup; // الحاوية التي تحتوي الواجهة
import android.widget.Button; // لاستخدام الأزرار
import android.widget.EditText; // لحقول إدخال النص
import android.widget.TextView; // للنصوص القابلة للضغط
import android.widget.Toast; // لإظهار الرسائل القصيرة

import androidx.annotation.NonNull; // للتأكيد أن القيمة ليست null
import androidx.annotation.Nullable; // للسماح بالقيم null
import androidx.fragment.app.Fragment; // لاستخدام Fragment

import com.google.firebase.auth.FirebaseAuth; // للاتصال بنظام Firebase Authentication

// هذا الكلاس مسؤول عن شاشة تسجيل الدخول
public class LoginFragment extends Fragment {

    // تعريف حقول البريد الإلكتروني وكلمة المرور
    private EditText emailInput, passwordInput;

    // تعريف متغير Firebase Authentication
    private FirebaseAuth auth;

    // المُنشئ الخاص بالكلاس
    public LoginFragment() {}

    // إنشاء واجهة تسجيل الدخول
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // ربط واجهة XML مع Java
        View view = inflater.inflate(
                R.layout.fragment_login, container, false);

        // الحصول على نسخة Firebase Authentication
        auth = FirebaseAuth.getInstance();

        // ربط حقول الإدخال مع عناصر XML
        emailInput = view.findViewById(R.id.emailInput);
        passwordInput = view.findViewById(R.id.passwordInput);

        // ربط زر تسجيل الدخول
        Button loginButton = view.findViewById(R.id.loginButton);

        // ربط رابط إنشاء حساب جديد
        TextView registerLink = view.findViewById(R.id.registerLink);
        // ربط رابط استعادة كلمة المرور الموجود في XML
        TextView forgotPasswordLink = view.findViewById(R.id.forgotPasswordLink);

// عند الضغط على الرابط ننتقل إلى صفحة استعادة كلمة المرور
        forgotPasswordLink.setOnClickListener(v -> {

            // فتح صفحة استعادة كلمة المرور
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).openFragment(
                        new ForgotPasswordFragment());
            }
        });

        // عند الضغط على زر تسجيل الدخول
        loginButton.setOnClickListener(v -> loginUser());

        // عند الضغط على رابط Register
        registerLink.setOnClickListener(v -> {

            // الانتقال إلى صفحة التسجيل عن طريق MainActivity
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).openFragment(
                        new RegisterFragment());
            }
        });

        // إرجاع الواجهة لعرضها
        return view;
    }

    // دالة تنفيذ تسجيل الدخول
    private void loginUser() {

        // الحصول على البريد الإلكتروني وإزالة المسافات الزائدة
        String email = emailInput.getText().toString().trim();

        // الحصول على كلمة المرور
        String password = passwordInput.getText().toString();

        // التأكد من أن البريد الإلكتروني غير فارغ
        if (TextUtils.isEmpty(email)) {
            emailInput.setError("Enter your email");
            return;
        }

        // التأكد من أن كلمة المرور غير فارغة
        if (TextUtils.isEmpty(password)) {
            passwordInput.setError("Enter your password");
            return;
        }

        // إرسال بيانات تسجيل الدخول إلى Firebase
        auth.signInWithEmailAndPassword(email, password)

                // تنفيذ الأوامر بعد انتهاء عملية تسجيل الدخول
                .addOnCompleteListener(task -> {

                    // فحص نجاح تسجيل الدخول
                    if (task.isSuccessful()) {

                        // إظهار رسالة نجاح
                        Toast.makeText(getContext(),
                                "Login successful!",
                                Toast.LENGTH_SHORT).show();

                        // الانتقال إلى الصفحة الرئيسية عن طريق MainActivity
                        if (getActivity() instanceof MainActivity) {
                            ((MainActivity) getActivity()).showHome();
                        }

                    } else {

                        // الحصول على رسالة الخطأ بأمان
                        String errorMessage = task.getException() != null
                                ? task.getException().getMessage()
                                : "Unknown error";

                        // إظهار رسالة فشل تسجيل الدخول
                        Toast.makeText(getContext(),
                                "Login failed: " + errorMessage,
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}