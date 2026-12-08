package com.example.myproject1;

// استيراد المكتبات المطلوبة
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

// الكلاس الرئيسي للتطبيق
public class MainActivity extends AppCompatActivity {

    // عناصر القائمة الجانبية
    DrawerLayout drawerLayout;
    TextView menuButton;

    // صفحات اللاعبين
    TextView navHome;
    TextView navCategories;
    TextView navArena;
    TextView navProfile;

    // صفحات الإدارة
    TextView navAdminDashboard;
    TextView navAddQuestions;
    TextView navManageQuestions;
    TextView navManageCategories;
    TextView navManagePlayers;

    // Firebase
    FirebaseAuth auth;

    // متغير يحدد إذا كان المستخدم Admin
    private boolean isAdmin = false;


    // الدالة الرئيسية
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ربط واجهة النشاط
        setContentView(R.layout.activity_main);
        navAdminDashboard = findViewById(R.id.navAdminDashboard);

        // الحصول على Firebase Authentication
        auth = FirebaseAuth.getInstance();

        // ربط عناصر XML
        drawerLayout = findViewById(R.id.drawerLayout);
        menuButton = findViewById(R.id.menuButton);

        navHome = findViewById(R.id.navHome);
        navCategories = findViewById(R.id.navCategories);
        navArena = findViewById(R.id.navArena);
        navProfile = findViewById(R.id.navProfile);

        navAdminDashboard = findViewById(R.id.navAdminDashboard);
        navAddQuestions = findViewById(R.id.navAddQuestions);
        navManageQuestions = findViewById(R.id.navManageQuestions);
        navManageCategories = findViewById(R.id.navManageCategories);
        navManagePlayers = findViewById(R.id.navManagePlayers);

        // إخفاء صفحات الإدارة في البداية
        hideAdminMenu();

        // إعداد زر القائمة
        menuButton.setOnClickListener(v -> {

            if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                drawerLayout.closeDrawer(GravityCompat.START);
            } else {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        // إعداد التنقل بين الصفحات
        setupNavigation();

        // التحكم بزر الرجوع
        getOnBackPressedDispatcher().addCallback(this,
                new OnBackPressedCallback(true) {

                    @Override
                    public void handleOnBackPressed() {

                        // إغلاق القائمة إذا كانت مفتوحة
                        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                            drawerLayout.closeDrawer(GravityCompat.START);
                            return;
                        }

                        // معرفة الصفحة الحالية
                        Fragment currentFragment =
                                getSupportFragmentManager()
                                        .findFragmentById(R.id.fragmentContainer);

                        // الرجوع من صفحات التسجيل إلى Login
                        if (currentFragment instanceof RegisterFragment ||
                                currentFragment instanceof ForgotPasswordFragment) {

                            openFragment(new LoginFragment());

                            // الرجوع من صفحات Categories و Profile إلى Home
                        } else if (currentFragment instanceof CategoriesFragment ||
                                currentFragment instanceof ProfileFragment) {

                            openFragment(new HomeFragment());

                        } else {

                            // تنفيذ سلوك الرجوع الافتراضي
                            setEnabled(false);
                            getOnBackPressedDispatcher().onBackPressed();
                            setEnabled(true);
                        }
                    }
                });

        // تحديد الصفحة الأولى عند فتح التطبيق
        if (savedInstanceState == null) {

            if (auth.getCurrentUser() == null) {

                // المستخدم غير مسجل الدخول
                openFragment(new LoginFragment());

            } else {

                // المستخدم مسجل الدخول
                openFragment(new HomeFragment());

                // فحص صلاحية المستخدم
                checkAdminRole();
            }
        }
    }


    // إعداد التنقل بين صفحات التطبيق
    private void setupNavigation() {

        // الصفحة الرئيسية
        navHome.setOnClickListener(v ->
                openFragment(new HomeFragment()));

        // صفحة التصنيفات
        navCategories.setOnClickListener(v ->
                openFragment(new CategoriesFragment()));

        // صفحة اللعب الجماعي
        navArena.setOnClickListener(v ->
                openFragment(new CreateJoinRoomFragment()));

        // الملف الشخصي
        navProfile.setOnClickListener(v ->
                openFragment(new ProfileFragment()));

        // لوحة الإدارة
        navAdminDashboard.setOnClickListener(v -> {

            Toast.makeText(
                    MainActivity.this,
                    "Dashboard button clicked!",
                    Toast.LENGTH_SHORT
            ).show();

            openAdminPage(new AdminDashboardFragment());
        });

        // إضافة الأسئلة
        navAddQuestions.setOnClickListener(v ->
                openFragment(new AddQuestionsFragment()));

        // إدارة الأسئلة
        navManageQuestions.setOnClickListener(v ->
                openFragment(new ManageQuestionsFragment()));

        // إدارة التصنيفات
        navManageCategories.setOnClickListener(v ->
                openFragment(new ManageCategoriesFragment()));

        // إدارة اللاعبين
        navManagePlayers.setOnClickListener(v ->
                openFragment(new ManagePlayersFragment()));
    }


    // فحص صلاحية المستخدم من Firebase Realtime Database
    private void checkAdminRole() {

        // الحصول على المستخدم الحالي
        if (auth.getCurrentUser() == null) {
            isAdmin = false;
            hideAdminMenu();
            return;
        }

        // الحصول على رقم المستخدم
        String userId = auth.getCurrentUser().getUid();

        // قراءة صلاحية المستخدم من قاعدة البيانات
        FirebaseDatabase.getInstance()
                .getReference("Users")
                .child(userId)
                .child("role")
                .get()
                .addOnSuccessListener(snapshot -> {

                    // التأكد أن الصلاحية هي Admin
                    String role = snapshot.getValue(String.class);

                    isAdmin = "admin".equalsIgnoreCase(role);

                    // إظهار أو إخفاء صفحات الإدارة
                    if (isAdmin) {
                        showAdminMenu();
                    } else {
                        hideAdminMenu();
                    }
                })
                .addOnFailureListener(error -> {

                    // في حال حدوث خطأ نمنع صلاحية الإدارة
                    isAdmin = false;
                    hideAdminMenu();
                });
    }


    // إظهار صفحات الإدارة للمسؤول فقط
    private void showAdminMenu() {

        navAdminDashboard.setVisibility(View.VISIBLE);
        navAddQuestions.setVisibility(View.VISIBLE);
        navManageQuestions.setVisibility(View.VISIBLE);
        navManageCategories.setVisibility(View.VISIBLE);
        navManagePlayers.setVisibility(View.VISIBLE);
    }


    // إخفاء صفحات الإدارة
    private void hideAdminMenu() {

        navAdminDashboard.setVisibility(View.GONE);
        navAddQuestions.setVisibility(View.GONE);
        navManageQuestions.setVisibility(View.GONE);
        navManageCategories.setVisibility(View.GONE);
        navManagePlayers.setVisibility(View.GONE);
    }


    // فحص إذا كانت الصفحة المطلوبة صفحة إدارة
    private boolean isAdminPage(Fragment fragment) {

        return fragment instanceof AdminDashboardFragment ||
                fragment instanceof AddQuestionsFragment ||
                fragment instanceof ManageQuestionsFragment ||
                fragment instanceof ManageCategoriesFragment ||
                fragment instanceof ManagePlayersFragment;
    }


    // دالة فتح الصفحات
    public void openFragment(Fragment fragment) {

        // منع فتح صفحات الإدارة دون صلاحية
        if (isAdminPage(fragment) && !isAdmin) {

            Toast.makeText(
                    this,
                    "Access denied",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // استبدال الصفحة الحالية
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();

        // إغلاق القائمة الجانبية
        drawerLayout.closeDrawer(GravityCompat.START);

        // تحديد إذا كانت الصفحة من صفحات تسجيل الحساب
        boolean isAuthPage =
                fragment instanceof LoginFragment ||
                        fragment instanceof RegisterFragment ||
                        fragment instanceof ForgotPasswordFragment;

        if (isAuthPage) {

            // إخفاء زر القائمة
            menuButton.setVisibility(View.GONE);

            // قفل القائمة الجانبية
            drawerLayout.setDrawerLockMode(
                    DrawerLayout.LOCK_MODE_LOCKED_CLOSED,
                    GravityCompat.START
            );

        } else {

            // إظهار زر القائمة
            menuButton.setVisibility(View.VISIBLE);

            // فتح القائمة الجانبية
            drawerLayout.setDrawerLockMode(
                    DrawerLayout.LOCK_MODE_UNLOCKED,
                    GravityCompat.START
            );
        }
    }


    // الانتقال إلى Home بعد التسجيل أو تسجيل الدخول
    public void showHome() {

        // عرض الصفحة الرئيسية
        openFragment(new HomeFragment());

        // فحص صلاحية المستخدم
        checkAdminRole();
    }
    // فتح صفحات الإدارة بعد التأكد من صلاحية Admin
    private void openAdminPage(Fragment fragment) {

        // التأكد من وجود مستخدم مسجل الدخول
        if (auth.getCurrentUser() == null) {
            Toast.makeText(this, "Please login first", Toast.LENGTH_SHORT).show();
            return;
        }

        // الحصول على رقم المستخدم
        String userId = auth.getCurrentUser().getUid();

        // قراءة صلاحية المستخدم من Firebase
        FirebaseDatabase.getInstance()
                .getReference("Users")
                .child(userId)
                .child("role")
                .get()
                .addOnSuccessListener(snapshot -> {

                    String role = snapshot.getValue(String.class);

                    // إذا كان المستخدم Admin نفتح الصفحة
                    if ("admin".equalsIgnoreCase(role)) {
                        isAdmin = true;
                        showAdminMenu();
                        openFragment(fragment);
                    } else {
                        Toast.makeText(this, "Access denied", Toast.LENGTH_SHORT).show();
                    }

                })
                .addOnFailureListener(error -> {
                    Toast.makeText(this, "Firebase Error: " + error.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
    }
}