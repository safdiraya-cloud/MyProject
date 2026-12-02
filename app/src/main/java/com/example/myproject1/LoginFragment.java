package com.example.myproject1; // تحديد اسم الحزمة التي يوجد فيها الملف

import android.os.Bundle; // لاستقبال وحفظ حالة الشاشة
import android.text.TextUtils; // لفحص إذا كان النص فارغاً
import android.view.LayoutInflater; // لتحويل ملف XML إلى واجهة
import android.view.View; // للتعامل مع عناصر الواجهة
import android.view.ViewGroup; // مجموعة العناصر التي تحتوي الواجهة
import android.widget.Button; // لاستخدام الأزرار
import android.widget.EditText; // لاستخدام حقول إدخال النص
import android.widget.TextView; // لاستخدام النصوص القابلة للضغط
import android.widget.Toast; // لإظهار رسائل قصيرة للمستخدم

import androidx.annotation.NonNull; // للتأكيد أن القيمة لا تكون null
import androidx.annotation.Nullable; // للسماح بأن تكون القيمة null
import androidx.fragment.app.Fragment; // لاستخدام Fragment داخل التطبيق

import com.google.firebase.auth.FirebaseAuth; // ربط التطبيق بنظام تسجيل الدخول Firebase

// هذا الكلاس مسؤول عن شاشة تسجيل الدخول
// يرث من Fragment حتى نتمكن من عرض الشاشة داخل التطبيق
public class LoginFragment extends Fragment {

    // تعريف حقول إدخال البريد الإلكتروني وكلمة المرور
    private EditText emailInput, passwordInput;

    // تعريف متغير للتعامل مع Firebase Authentication
    private FirebaseAuth auth;

    // Constructor: المُنشئ الخاص بالكلاس
    public LoginFragment() {}

    // هذه الدالة تنشئ واجهة المستخدم الخاصة بالشاشة
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, // مسؤول عن إنشاء الواجهة من XML
            @Nullable ViewGroup container, // الحاوية التي ستحتوي الشاشة
            @Nullable Bundle savedInstanceState) { // حالة الشاشة المحفوظة إن وجدت

        // ربط ملف XML الخاص بتسجيل الدخول مع كود Java
        View view = inflater.inflate(
                R.layout.fragment_login, container, false);

        // الحصول على نسخة من Firebase Authentication
        auth = FirebaseAuth.getInstance();

        // ربط حقل البريد الإلكتروني الموجود في XML مع Java
        emailInput = view.findViewById(R.id.emailInput);

        // ربط حقل كلمة المرور الموجود في XML مع Java
        passwordInput = view.findViewById(R.id.passwordInput);

        // ربط زر تسجيل الدخول الموجود في XML
        Button loginButton = view.findViewById(R.id.loginButton);

        // ربط رابط إنشاء حساب جديد الموجود في XML
        TextView registerLink = view.findViewById(R.id.registerLink);

        // عند الضغط على زر LOGIN يتم تنفيذ دالة تسجيل الدخول
        loginButton.setOnClickListener(v -> loginUser());

        // عند الضغط على رابط Register يتم تنفيذ الأوامر التالية
        registerLink.setOnClickListener(v -> {

            // الانتقال إلى شاشة إنشاء حساب جديد
            getParentFragmentManager()
                    .beginTransaction() // بدء عملية التنقل بين الشاشات
                    .replace(R.id.fragmentContainer, // تحديد مكان عرض الشاشة الجديدة
                            new RegisterFragment()) // إنشاء شاشة التسجيل
                    .addToBackStack(null) // السماح بالرجوع للشاشة السابقة
                    .commit(); // تنفيذ عملية الانتقال
        });

        // إرجاع الواجهة حتى تظهر للمستخدم
        return view;
    }

    // دالة مسؤولة عن تنفيذ عملية تسجيل الدخول
    private void loginUser() {

        // الحصول على البريد الإلكتروني الذي أدخله المستخدم
        // trim تحذف المسافات الزائدة من البداية والنهاية
        String email = emailInput.getText().toString().trim();

        // الحصول على كلمة المرور التي أدخلها المستخدم
        String password = passwordInput.getText().toString();

        // فحص إذا كان حقل البريد الإلكتروني فارغاً
        if (TextUtils.isEmpty(email)) {

            // إظهار رسالة خطأ تحت حقل البريد الإلكتروني
            emailInput.setError("Enter your email");

            // إيقاف تنفيذ الدالة إذا لم يدخل المستخدم بريده
            return;
        }

        // فحص إذا كان حقل كلمة المرور فارغاً
        if (TextUtils.isEmpty(password)) {

            // إظهار رسالة خطأ تحت حقل كلمة المرور
            passwordInput.setError("Enter your password");

            // إيقاف تنفيذ الدالة إذا لم يدخل المستخدم كلمة المرور
            return;
        }

        // إرسال البريد الإلكتروني وكلمة المرور إلى Firebase للتحقق منهما
        auth.signInWithEmailAndPassword(email, password)

                // تنفيذ هذه الدالة عند انتهاء عملية تسجيل الدخول
                // العملية غير متزامنة ولا توقف عمل التطبيق أثناء انتظار الرد
                .addOnCompleteListener(task -> {

                    // فحص إذا كانت عملية تسجيل الدخول ناجحة
                    if (task.isSuccessful()) {

                        // إظهار رسالة نجاح تسجيل الدخول للمستخدم
                        Toast.makeText(getContext(),
                                "Login successful!",
                                Toast.LENGTH_SHORT).show();

                        // الانتقال إلى الشاشة الرئيسية HomeFragment
                        getParentFragmentManager()
                                .beginTransaction() // بدء عملية الانتقال
                                .replace(R.id.fragmentContainer, // تحديد حاوية الشاشات
                                        new HomeFragment()) // فتح الشاشة الرئيسية
                                .commit(); // تنفيذ الانتقال

                    } else {

                        // إذا فشلت عملية تسجيل الدخول تظهر رسالة الخطأ
                        Toast.makeText(getContext(),
                                "Login failed: " +
                                        task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}