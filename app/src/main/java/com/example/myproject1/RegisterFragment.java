package com.example.myproject1; // تحديد اسم الحزمة التي ينتمي إليها الملف

// استيراد المكتبات اللازمة للعمل مع الشاشة والعناصر
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

// استيراد مكتبات التعامل مع Fragment
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// استيراد Firebase Authentication للتعامل مع تسجيل المستخدمين
import com.google.firebase.auth.FirebaseAuth;

// RegisterFragment يرث من Fragment
// الوراثة تسمح له باستخدام الخصائص والوظائف الموجودة في Fragment
public class RegisterFragment extends Fragment {

    // تعريف متغير خاص للتعامل مع Firebase Authentication
    private FirebaseAuth mAuth;

    // Constructor: المنشئ الخاص بالكلاس
    public RegisterFragment() {
        // Required empty public constructor
        // منشئ فارغ مطلوب لإنشاء Fragment
    }

    // onCreateView مسؤولة عن إنشاء واجهة المستخدم
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        // تحميل واجهة التسجيل من ملف XML وإرجاعها
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    // onViewCreated تُنفذ بعد إنشاء واجهة المستخدم
    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        // استدعاء الدالة الأصلية من الكلاس الأب Fragment
        super.onViewCreated(view, savedInstanceState);

        // الحصول على نسخة من Firebase Authentication
        mAuth = FirebaseAuth.getInstance();

        // ربط حقول XML بمتغيرات Java باستخدام ID
        EditText emailInput = view.findViewById(R.id.emailInput);
        EditText passwordInput = view.findViewById(R.id.passwordInput);

        // ربط زر إنشاء الحساب بمتغير Java
        Button registerButton = view.findViewById(R.id.registerButton);

        // تحديد العملية التي تحدث عند الضغط على زر التسجيل
        registerButton.setOnClickListener(v -> {

            // قراءة البريد الإلكتروني وتحويله إلى String
            String email = emailInput.getText().toString().trim();

            // قراءة كلمة المرور وتحويلها إلى String
            String password = passwordInput.getText().toString().trim();

            // التحقق إذا كان البريد أو كلمة المرور فارغين
            if (email.isEmpty() || password.isEmpty()) {

                Toast.makeText(getContext(),
                        "Please fill in all fields",
                        Toast.LENGTH_SHORT).show();

                // إيقاف تنفيذ العملية إذا كانت الحقول فارغة
                return;
            }

            // التحقق أن كلمة المرور تتكون من 6 أحرف على الأقل
            if (password.length() < 6) {

                Toast.makeText(getContext(),
                        "Password must be at least 6 characters",
                        Toast.LENGTH_SHORT).show();

                // إيقاف عملية التسجيل
                return;
            }

            // إرسال البريد الإلكتروني وكلمة المرور إلى Firebase
            // لإنشاء حساب مستخدم جديد
            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {

                        // فحص إذا كانت عملية إنشاء الحساب ناجحة
                        if (task.isSuccessful()) {

                            // عرض رسالة نجاح التسجيل
                            Toast.makeText(getContext(),
                                    "Registration successful!",
                                    Toast.LENGTH_SHORT).show();

                            // الانتقال إلى الصفحة الرئيسية عن طريق MainActivity
                            // استخدام showHome يحافظ على مسؤولية التنقل داخل MainActivity
                            if (getActivity() instanceof MainActivity) {

                                ((MainActivity) getActivity()).showHome();
                            }

                        } else {

                            // إذا فشل التسجيل، عرض سبب الخطأ
                            String errorMessage = task.getException() != null
                                    ? task.getException().getMessage()
                                    : "Unknown error";

                            Toast.makeText(getContext(),
                                    "Registration failed: " + errorMessage,
                                    Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}