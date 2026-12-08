package com.example.trivia.fragments; // يحدد مكان الكلاس داخل حزمة fragments

import android.os.Bundle; // لتمرير وإدارة حالة الـ Fragment
import android.text.TextUtils; // لفحص الحقول الفارغة
import android.util.Patterns; // للتحقق من صحة البريد الإلكتروني
import android.view.LayoutInflater; // لتحويل ملف التصميم XML إلى View
import android.view.View; // يمثل واجهة الـ Fragment
import android.view.ViewGroup; // الحاوية الأب للواجهة
import android.widget.Button; // زر تسجيل الدخول
import android.widget.EditText; // حقول البريد الإلكتروني وكلمة المرور
import android.widget.ProgressBar; // مؤشر التحميل أثناء تسجيل الدخول
import android.widget.TextView; // روابط إنشاء حساب ونسيت كلمة المرور
import android.widget.Toast; // لإظهار رسائل التنبيه للمستخدم

import androidx.annotation.NonNull; // يوضح أن القيمة لا تكون null
import androidx.annotation.Nullable; // يوضح أن القيمة قد تكون null
import androidx.fragment.app.Fragment; // الكلاس الأساسي للـ Fragment

import com.example.trivia.services.FirebaseServices; // الوصول الموحّد لخدمات Firebase
import com.example.trivia.MainActivity; // التنقل بين الصفحات عبر MainActivity فقط
import com.example.trivia.R; // الوصول إلى موارد المشروع (تصميم، نصوص، ألوان)

public class LoginFragment extends Fragment { // تعريف Fragment تسجيل الدخول

    private EditText etEmail, etPassword; // حقلا إدخال البريد وكلمة المرور
    private Button btnLogin; // زر تسجيل الدخول
    private TextView tvGoToSignup, tvForgotPassword; // رابطا الانتقال للتسجيل واستعادة كلمة المرور
    private ProgressBar progressLogin; // مؤشر التحميل
    private FirebaseServices fbs; // النسخة الموحّدة لـ FirebaseServices

    public LoginFragment() { // بانٍ فارغ مطلوب لـ Fragment
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false); // ربط الكلاس بملف التصميم fragment_login.xml
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState); // استدعاء التنفيذ الأساسي من Fragment

        fbs = FirebaseServices.getInstance(); // الحصول على نسخة FirebaseServices الموحّدة

        etEmail = view.findViewById(R.id.etLoginEmail); // ربط حقل البريد الإلكتروني بالواجهة
        etPassword = view.findViewById(R.id.etLoginPassword); // ربط حقل كلمة المرور بالواجهة
        btnLogin = view.findViewById(R.id.btnLogin); // ربط زر تسجيل الدخول بالواجهة
        tvGoToSignup = view.findViewById(R.id.tvGoToSignup); // ربط رابط الانتقال إلى إنشاء حساب
        tvForgotPassword = view.findViewById(R.id.tvForgotPassword); // ربط رابط الانتقال إلى نسيت كلمة المرور
        progressLogin = view.findViewById(R.id.progressLogin); // ربط مؤشر التحميل بالواجهة

        btnLogin.setOnClickListener(v -> loginUser()); // تشغيل عملية تسجيل الدخول عند الضغط على الزر

        tvGoToSignup.setOnClickListener(v -> { // الانتقال إلى شاشة إنشاء حساب جديدة
            if (getActivity() instanceof MainActivity) { // التأكد أن الـ Activity هي MainActivity
                ((MainActivity) getActivity()).showFragment(new SignupFragment(), true); // التنقل عبر MainActivity مع حفظ الرجوع
            }
        });

        tvForgotPassword.setOnClickListener(v -> { // الانتقال إلى شاشة استعادة كلمة المرور
            if (getActivity() instanceof MainActivity) { // التأكد أن الـ Activity هي MainActivity
                ((MainActivity) getActivity()).showFragment(new ForgotPasswordFragment(), true); // التنقل عبر MainActivity مع حفظ الرجوع
            }
        });
    }

    private void loginUser() { // التحقق من المدخلات وتسجيل الدخول عبر FirebaseAuth
        String email = etEmail.getText().toString().trim(); // قراءة البريد الإلكتروني وإزالة المسافات الزائدة
        String password = etPassword.getText().toString().trim(); // قراءة كلمة المرور وإزالة المسافات الزائدة

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) { // التحقق من عدم وجود حقل فارغ
            Toast.makeText(getContext(), getString(R.string.err_empty_fields), Toast.LENGTH_SHORT).show(); // رسالة خطأ من strings.xml
            return; // إيقاف العملية
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) { // التحقق من صحة صيغة البريد الإلكتروني
            Toast.makeText(getContext(), getString(R.string.err_invalid_email), Toast.LENGTH_SHORT).show(); // رسالة خطأ من strings.xml
            return; // إيقاف العملية
        }

        setLoading(true); // إظهار مؤشر التحميل وتعطيل زر الدخول

        fbs.getAuth().signInWithEmailAndPassword(email, password) // تسجيل الدخول باستخدام البريد وكلمة المرور عبر FirebaseServices
                .addOnSuccessListener(authResult -> { // يُنفّذ عند نجاح تسجيل الدخول
                    if (!isAdded()) return; // حماية الواجهة إذا خرج المستخدم من الشاشة
                    setLoading(false); // إيقاف حالة التحميل
                    if (getActivity() instanceof MainActivity) { // التأكد من توفر MainActivity
                        ((MainActivity) getActivity()).showFragment(new HomeFragment(), false); // الانتقال إلى الصفحة الرئيسية
                    }
                })
                .addOnFailureListener(e -> { // يُنفّذ عند فشل تسجيل الدخول
                    if (!isAdded()) return; // حماية الواجهة قبل عرض رسالة
                    setLoading(false); // إيقاف حالة التحميل
                    Toast.makeText(getContext(), e.getMessage(), Toast.LENGTH_SHORT).show(); // إظهار سبب الخطأ للمستخدم
                });
    }

    private void setLoading(boolean loading) { // التحكم بحالة التحميل وتفعيل زر تسجيل الدخول
        progressLogin.setVisibility(loading ? View.VISIBLE : View.GONE); // إظهار أو إخفاء ProgressBar
        btnLogin.setEnabled(!loading); // تعطيل الزر أثناء التحميل لمنع الضغط المتكرر
    }
}