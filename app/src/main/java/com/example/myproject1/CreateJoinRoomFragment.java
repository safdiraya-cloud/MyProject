package com.example.myproject1;

// استيراد الأدوات اللازمة
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// صفحة إنشاء غرفة أو الانضمام إلى غرفة
public class CreateJoinRoomFragment extends Fragment {

    // تعريف عناصر الصفحة
    private Button createRoomButton;
    private Button joinRoomButton;
    private EditText roomCodeInput;

    // إنشاء الصفحة
    public CreateJoinRoomFragment() {
        // مطلوب وجود constructor فارغ
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // فتح تصميم الصفحة
        return inflater.inflate(
                R.layout.fragment_create_join_room,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        // ربط عناصر XML مع Java
        createRoomButton = view.findViewById(R.id.createRoomButton);
        joinRoomButton = view.findViewById(R.id.joinRoomButton);
        roomCodeInput = view.findViewById(R.id.roomCodeInput);

        // عند الضغط على زر إنشاء غرفة
        createRoomButton.setOnClickListener(v -> {

            // رسالة مؤقتة لحين ربط إنشاء الغرف
            Toast.makeText(
                    getContext(),
                    "Room creation will be available after database connection",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // عند الضغط على زر الانضمام
        joinRoomButton.setOnClickListener(v -> {

            // قراءة كود الغرفة
            String roomCode = roomCodeInput.getText()
                    .toString()
                    .trim();

            // التأكد من أن المستخدم أدخل كوداً
            if (TextUtils.isEmpty(roomCode)) {

                roomCodeInput.setError("Please enter the room code");
                return;
            }

            // رسالة مؤقتة لحين ربط الغرف
            Toast.makeText(
                    getContext(),
                    "Room joining will be available after database connection",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}