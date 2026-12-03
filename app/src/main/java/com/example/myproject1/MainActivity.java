package com.example.myproject1;

// استيراد Bundle لحفظ حالة النشاط
import android.os.Bundle;

// استيراد View للتعامل مع عناصر الواجهة
import android.view.View;

// استيراد TextView للتعامل مع أزرار القائمة
import android.widget.TextView;

// استيراد Toast لإظهار رسائل قصيرة
import android.widget.Toast;

// استيراد OnBackPressedCallback للتحكم بزر الرجوع
import androidx.activity.OnBackPressedCallback;

// استيراد AppCompatActivity لإنشاء النشاط الرئيسي
import androidx.appcompat.app.AppCompatActivity;

// استيراد GravityCompat لتحديد اتجاه القائمة
import androidx.core.view.GravityCompat;

// استيراد Fragment لإدارة صفحات التطبيق
import androidx.fragment.app.Fragment;

// استيراد DrawerLayout للتحكم بالقائمة الجانبية
import androidx.drawerlayout.widget.DrawerLayout;

// استيراد FirebaseAuth للتحقق من تسجيل الدخول
import com.google.firebase.auth.FirebaseAuth;


// الكلاس الرئيسي للتطبيق
public class MainActivity extends AppCompatActivity {

    // تعريف القائمة الجانبية
    DrawerLayout drawerLayout;

    // تعريف زر القائمة
    TextView menuButton;

    // تعريف أزرار صفحات اللاعبين
    TextView navHome;
    TextView navCategories;
    TextView navArena;
    TextView navProfile;

    // تعريف عناصر قسم الإدارة
    TextView navAdminDashboard;
    TextView navAddQuestions;
    TextView navManageQuestions;
    TextView navManageCategories;
    TextView navManagePlayers;

    // تعريف Firebase Authentication
    FirebaseAuth auth;


    // الدالة الرئيسية التي تعمل عند فتح التطبيق
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ربط النشاط بملف التصميم
        setContentView(R.layout.activity_main);

        // الحصول على نسخة Firebase
        auth = FirebaseAuth.getInstance();

        // ربط القائمة الجانبية بعنصر XML
        drawerLayout = findViewById(R.id.drawerLayout);

        // ربط زر فتح القائمة
        menuButton = findViewById(R.id.menuButton);

        // ربط أزرار صفحات اللاعبين
        navHome = findViewById(R.id.navHome);
        navCategories = findViewById(R.id.navCategories);
        navArena = findViewById(R.id.navArena);
        navProfile = findViewById(R.id.navProfile);

        // ربط أزرار صفحات الإدارة
        navAdminDashboard = findViewById(R.id.navAdminDashboard);
        navAddQuestions = findViewById(R.id.navAddQuestions);
        navManageQuestions = findViewById(R.id.navManageQuestions);
        navManageCategories = findViewById(R.id.navManageCategories);
        navManagePlayers = findViewById(R.id.navManagePlayers);

        // إخفاء قسم الإدارة مؤقتاً
        hideAdminMenu();

        // إعداد زر فتح وإغلاق القائمة
        menuButton.setOnClickListener(v -> {

            if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                drawerLayout.closeDrawer(GravityCompat.START);
            } else {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        // إعداد التنقل بين الصفحات
        setupNavigation();

        // التحكم بزر الرجوع الموجود في الهاتف
        getOnBackPressedDispatcher().addCallback(this,
                new OnBackPressedCallback(true) {

                    @Override
                    public void handleOnBackPressed() {

                        // إذا كانت القائمة مفتوحة نغلقها أولاً
                        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {

                            drawerLayout.closeDrawer(GravityCompat.START);
                            return;
                        }

                        // معرفة الصفحة المعروضة حالياً
                        Fragment currentFragment =
                                getSupportFragmentManager()
                                        .findFragmentById(R.id.fragmentContainer);

                        // إذا كان المستخدم في Register أو Forgot Password
                        // نرجعه إلى Login
                        if (currentFragment instanceof RegisterFragment ||
                                currentFragment instanceof ForgotPasswordFragment) {

                            openFragment(new LoginFragment());

                            // إذا كان المستخدم في Categories أو Profile
                            // نرجعه إلى Home
                        } else if (currentFragment instanceof CategoriesFragment ||
                                currentFragment instanceof ProfileFragment) {

                            openFragment(new HomeFragment());

                        } else {

                            // في Login أو Home نستخدم سلوك الرجوع الافتراضي
                            setEnabled(false);
                            getOnBackPressedDispatcher().onBackPressed();
                            setEnabled(true);
                        }
                    }
                });

        // تحديد الصفحة التي تظهر عند فتح التطبيق
        if (savedInstanceState == null) {

            // إذا لم يكن المستخدم مسجل الدخول نعرض Login
            if (auth.getCurrentUser() == null) {

                openFragment(new LoginFragment());

            } else {

                // إذا كان مسجل الدخول نعرض Home
                openFragment(new HomeFragment());
            }
        }
    }


    // دالة إعداد التنقل بين صفحات التطبيق
    private void setupNavigation() {

        // الانتقال إلى الصفحة الرئيسية
        navHome.setOnClickListener(v ->
                openFragment(new HomeFragment()));

        // الانتقال إلى صفحة التصنيفات
        navCategories.setOnClickListener(v ->
                openFragment(new CategoriesFragment()));

        // زر Arena سيتم ربطه لاحقاً بصفحة اللعب
        navArena.setOnClickListener(v ->
                Toast.makeText(this,
                        "Arena will be connected soon",
                        Toast.LENGTH_SHORT).show());

        // الانتقال إلى الملف الشخصي
        navProfile.setOnClickListener(v ->
                openFragment(new ProfileFragment()));
    }


    // دالة مسؤولة عن عرض أي Fragment داخل التطبيق
    public void openFragment(Fragment fragment) {

        // استبدال الصفحة الحالية بالصفحة الجديدة
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();

        // إغلاق القائمة الجانبية
        drawerLayout.closeDrawer(GravityCompat.START);

        // فحص إذا كانت الصفحة من صفحات تسجيل الحساب
        boolean isAuthPage =
                fragment instanceof LoginFragment ||
                        fragment instanceof RegisterFragment ||
                        fragment instanceof ForgotPasswordFragment;

        // إذا كانت صفحة تسجيل أو دخول أو استعادة كلمة المرور
        if (isAuthPage) {

            // إخفاء زر القائمة
            menuButton.setVisibility(View.GONE);

            // منع فتح القائمة بالسحب
            drawerLayout.setDrawerLockMode(
                    DrawerLayout.LOCK_MODE_LOCKED_CLOSED,
                    GravityCompat.START);

        } else {

            // إظهار زر القائمة بعد الدخول إلى التطبيق
            menuButton.setVisibility(View.VISIBLE);

            // السماح بفتح القائمة الجانبية
            drawerLayout.setDrawerLockMode(
                    DrawerLayout.LOCK_MODE_UNLOCKED,
                    GravityCompat.START);
        }
    }


    // دالة الانتقال إلى Home بعد نجاح التسجيل أو تسجيل الدخول
    public void showHome() {

        openFragment(new HomeFragment());
    }


    // دالة إخفاء صفحات الإدارة مؤقتاً
    private void hideAdminMenu() {

        navAdminDashboard.setVisibility(View.GONE);
        navAddQuestions.setVisibility(View.GONE);
        navManageQuestions.setVisibility(View.GONE);
        navManageCategories.setVisibility(View.GONE);
        navManagePlayers.setVisibility(View.GONE);
    }
}
