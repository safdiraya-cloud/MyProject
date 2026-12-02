package com.example.myproject1;

// استيراد الأدوات اللازمة لإنشاء Fragment
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

// استيراد Fragment
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// كلاس صفحة الملف الشخصي
public class ProfileFragment extends Fragment {

    // إنشاء الصفحة وربطها بملف XML
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // عرض تصميم صفحة البروفايل
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }
}

