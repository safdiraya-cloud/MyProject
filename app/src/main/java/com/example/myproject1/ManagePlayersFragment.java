package com.example.myproject1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ManagePlayersFragment extends Fragment {

    // حقل البحث عن اللاعبين
    private EditText searchPlayerInput;

    // مكان عرض قائمة اللاعبين
    private LinearLayout playersContainer;

    // رسالة عند عدم وجود لاعبين
    private TextView playersEmptyMessage;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // عرض واجهة إدارة اللاعبين
        View view = inflater.inflate(
                R.layout.fragment_manage_players,
                container,
                false
        );

        // ربط عناصر XML
        searchPlayerInput =
                view.findViewById(R.id.searchPlayerInput);

        playersContainer =
                view.findViewById(R.id.playersContainer);

        playersEmptyMessage =
                view.findViewById(R.id.playersEmptyMessage);

        // البحث عند تغيير النص
        searchPlayerInput.addTextChangedListener(
                new android.text.TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s, int start, int count, int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s, int start, int before, int count) {

                        // البحث الفعلي سيتم بعد ربط بيانات اللاعبين
                        if (playersContainer.getChildCount() == 0) {
                            playersEmptyMessage.setText(
                                    "No players to display"
                            );
                        }
                    }

                    @Override
                    public void afterTextChanged(
                            android.text.Editable s) {
                    }
                });

        // لا توجد بيانات لاعبين معروضة حالياً
        playersEmptyMessage.setVisibility(View.VISIBLE);

        return view;
    }
}