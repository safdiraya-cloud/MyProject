package com.example.myproject1;

// استيراد الأدوات اللازمة
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// صفحة انتظار اللاعبين في الغرفة
public class MultiplayerLobbyFragment extends Fragment {

    // تعريف عناصر الصفحة
    private TextView roomName;
    private TextView roomCode;
    private TextView playerCount;

    // تعريف أماكن عرض اللاعبين
    private TextView playerOne;
    private TextView playerTwo;
    private TextView playerThree;
    private TextView playerFour;

    // تعريف الأزرار
    private Button readyButton;
    private Button startGameButton;

    // إنشاء الصفحة
    public MultiplayerLobbyFragment() {
        // مطلوب وجود constructor فارغ
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // فتح تصميم صفحة غرفة المنافسة
        return inflater.inflate(
                R.layout.fragment_multiplayer_lobby,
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
        roomName = view.findViewById(R.id.roomName);
        roomCode = view.findViewById(R.id.roomCode);
        playerCount = view.findViewById(R.id.playerCount);

        // ربط أماكن اللاعبين
        playerOne = view.findViewById(R.id.playerOne);
        playerTwo = view.findViewById(R.id.playerTwo);
        playerThree = view.findViewById(R.id.playerThree);
        playerFour = view.findViewById(R.id.playerFour);

        // ربط الأزرار
        readyButton = view.findViewById(R.id.readyButton);
        startGameButton = view.findViewById(R.id.startGameButton);

        // زر تأكيد الاستعداد
        readyButton.setOnClickListener(v -> {

            // رسالة مؤقتة لحين ربط نظام اللاعبين
            Toast.makeText(
                    getContext(),
                    "You are ready!",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // زر بدء المنافسة
        startGameButton.setOnClickListener(v -> {

            // رسالة مؤقتة لحين ربط نظام الغرف
            Toast.makeText(
                    getContext(),
                    "The game will start after database connection",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}