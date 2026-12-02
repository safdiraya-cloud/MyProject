package com.example.myproject1; // تحديد اسم الحزمة التي ينتمي إليها الملف

// استيراد المكتبات اللازمة
import android.os.Bundle;
import android.text.TextUtils; // للتحقق من النصوص الفارغة
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast; // لعرض رسائل قصيرة للمستخدم

// استيراد مكتبات Fragment
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// استيراد Firebase Authentication لإدارة حسابات المستخدمين
import com.google.firebase.auth.FirebaseAuth;

// الكلاس ForgotPasswordFragment يرث من Fragment
// الوراثة تسمح له باستخدام وظائف الكلاس الأب Fragment
public class ForgotPasswordFragment extends Fragment {

    // تعريف متغيرات خاصة بعناصر الشاشة
    private EditText etResetEmail; // حقل إدخال البريد الإلكتروني
    private Button btnResetPassword; // زر إرسال رابط إعادة تعيين كلمة المرور
    private FirebaseAuth mAuth; // متغير للتعامل مع Firebase

    // المنشئ الخاص بالكلاس
    public ForgotPasswordFragment() {
        // Required empty public constructor
        // منشئ فارغ مطلوب لإنشاء Fragment
    }

    // Override تعني إعادة تعريف دالة موروثة من Fragment
    // onCreateView مسؤولة عن إنشاء واجهة المستخدم
    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        // تحميل واجهة استعادة كلمة المرور من ملف XML
        View view = inflater.inflate(
                R.layout.fragment_forgot_password,
                container,
                false
        );

        // ربط حقل البريد الإلكتروني الموجود في XML بمتغير Java
        etResetEmail = view.findViewById(R.id.etResetEmail);

        // ربط زر استعادة كلمة المرور الموجود في XML بمتغير Java
        btnResetPassword = view.findViewById(R.id.btnResetPassword);

        // الحصول على نسخة من Firebase Authentication
        mAuth = FirebaseAuth.getInstance();

        // تحديد العملية التي تحدث عند الضغط على زر استعادة كلمة المرور
        btnResetPassword.setOnClickListener(v -> {

            // قراءة البريد الإلكتروني وتحويله إلى نص
            // trim تحذف الفراغات من بداية النص ونهايته
            String email = etResetEmail.getText().toString().trim();

            // فحص إذا كان حقل البريد الإلكتروني فارغاً
            if (TextUtils.isEmpty(email)) {

                // عرض رسالة خطأ أسفل حقل البريد الإلكتروني
                etResetEmail.setError("Please enter your email");

                // إيقاف تنفيذ العملية إذا كان الحقل فارغاً
                return;
            }

            // إرسال طلب إلى Firebase لإرسال رابط إعادة تعيين كلمة المرور
            // addOnCompleteListener لمتابعة نتيجة العملية بشكل غير متزامن
            mAuth.sendPasswordResetEmail(email)
                    .addOnCompleteListener(task -> {

                        // التحقق إذا كانت عملية إرسال البريد الإلكتروني ناجحة
                        if (task.isSuccessful()) {

                            // عرض رسالة نجاح للمستخدم
                            Toast.makeText(
                                    requireContext(),
                                    "Password reset email sent!",
                                    Toast.LENGTH_LONG
                            ).show();

                        } else {

                            // إذا فشلت العملية، عرض رسالة تحتوي على سبب الخطأ
                            Toast.makeText(
                                    requireContext(),
                                    "Error: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });
        });

        // إرجاع الواجهة حتى تظهر على الشاشة
        return view;
    }
}