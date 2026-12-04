package com.example.myproject1; // تحديد اسم الحزمة

// استيراد المكتبات اللازمة
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

// استيراد مكتبات Fragment
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// استيراد Firebase Authentication
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

    // الكلاس المسؤول عن صفحة البروفايل
    public class ProfileFragment extends Fragment {

        // تعريف عناصر واجهة البروفايل
        private TextView profileName;
        private TextView profileEmail;
        private TextView totalGames;
        private TextView totalScore;

        // تعريف زر تسجيل الخروج
        private Button logoutButton;

        // تعريف Firebase Authentication
        private FirebaseAuth mAuth;

        // المُنشئ الفارغ الخاص بالكلاس
        public ProfileFragment() {}

        // إنشاء واجهة البروفايل
        @Nullable
        @Override
        public View onCreateView(
                @NonNull LayoutInflater inflater,
                @Nullable ViewGroup container,
                @Nullable Bundle savedInstanceState) {

            // تحميل واجهة البروفايل من XML
            View view = inflater.inflate(
                    R.layout.fragment_profile,
                    container,
                    false
            );

            // الحصول على نسخة Firebase Authentication
            mAuth = FirebaseAuth.getInstance();

            // ربط عناصر XML مع متغيرات Java
            profileName = view.findViewById(R.id.profileName);
            profileEmail = view.findViewById(R.id.profileEmail);
            totalGames = view.findViewById(R.id.totalGames);
            totalScore = view.findViewById(R.id.totalScore);

            // ربط زر تسجيل الخروج
            logoutButton = view.findViewById(R.id.logoutButton);

            // عرض معلومات المستخدم
            loadUserInformation();

            // تحديد العملية التي تحدث عند الضغط على LOG OUT
            logoutButton.setOnClickListener(v -> logoutUser());

            // إرجاع الواجهة لعرضها
            return view;
        }

        // دالة عرض معلومات المستخدم
        private void loadUserInformation() {

            // الحصول على المستخدم الحالي
            FirebaseUser user = mAuth.getCurrentUser();

            // التأكد من وجود مستخدم مسجل الدخول
            if (user != null) {

                // عرض البريد الإلكتروني للمستخدم
                if (user.getEmail() != null) {
                    profileEmail.setText(user.getEmail());
                }

                // عرض اسم المستخدم إذا كان متوفراً
                if (user.getDisplayName() != null &&
                        !user.getDisplayName().isEmpty()) {

                    profileName.setText(user.getDisplayName());

                } else {

                    // استخدام Player إذا لم يكن الاسم متوفراً
                    profileName.setText("Player");
                }
            }
        }

        // دالة تسجيل الخروج
        private void logoutUser() {

            // تسجيل خروج المستخدم من Firebase
            mAuth.signOut();

            // إظهار رسالة تأكيد تسجيل الخروج
            Toast.makeText(
                    requireContext(),
                    "Logged out successfully!",
                    Toast.LENGTH_SHORT
            ).show();

            // الرجوع إلى صفحة Login عن طريق MainActivity
            if (getActivity() instanceof MainActivity) {

                ((MainActivity) getActivity()).openFragment(
                        new LoginFragment()
                );
            }
        }
    }


