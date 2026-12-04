package com.example.myproject1;

// استيراد الأدوات اللازمة
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// صفحة نتائج المنافسة الجماعية
public class BattleResultsFragment extends Fragment {

    // تعريف عناصر عرض الفائز
    private TextView winnerName;
    private TextView winnerScore;

    // تعريف عناصر ترتيب اللاعبين
    private TextView firstPlace;
    private TextView secondPlace;
    private TextView thirdPlace;

    // تعريف الأزرار
    private Button homeButton;
    private Button playAgainButton;

    // إنشاء الصفحة
    public BattleResultsFragment() {
        // مطلوب وجود constructor فارغ
    }

    // استقبال نتائج المنافسة لاحقاً
    public static BattleResultsFragment newInstance(
            String winner,
            int winnerPoints,
            String first,
            int firstPoints,
            String second,
            int secondPoints,
            String third,
            int thirdPoints) {

        BattleResultsFragment fragment = new BattleResultsFragment();

        // تخزين النتائج لإرسالها إلى الصفحة
        Bundle args = new Bundle();

        args.putString("winner", winner);
        args.putInt("winnerPoints", winnerPoints);

        args.putString("first", first);
        args.putInt("firstPoints", firstPoints);

        args.putString("second", second);
        args.putInt("secondPoints", secondPoints);

        args.putString("third", third);
        args.putInt("thirdPoints", thirdPoints);

        fragment.setArguments(args);

        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // فتح تصميم صفحة النتائج
        return inflater.inflate(
                R.layout.fragment_battle_results,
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
        winnerName = view.findViewById(R.id.winnerName);
        winnerScore = view.findViewById(R.id.winnerScore);

        firstPlace = view.findViewById(R.id.firstPlace);
        secondPlace = view.findViewById(R.id.secondPlace);
        thirdPlace = view.findViewById(R.id.thirdPlace);

        homeButton = view.findViewById(R.id.homeButton);
        playAgainButton = view.findViewById(R.id.playAgainButton);

        // استقبال النتائج إذا تم إرسالها
        if (getArguments() != null) {

            Bundle args = getArguments();

            // عرض اسم الفائز ونقاطه
            String winner = args.getString("winner", "—");
            int winnerPoints = args.getInt("winnerPoints", 0);

            winnerName.setText(winner);
            winnerScore.setText(winnerPoints + " POINTS");

            // عرض المركز الأول
            String first = args.getString("first", "—");
            int firstPoints = args.getInt("firstPoints", 0);

            firstPlace.setText(
                    "🥇 1. " + first + "       " + firstPoints
            );

            // عرض المركز الثاني
            String second = args.getString("second", "—");
            int secondPoints = args.getInt("secondPoints", 0);

            secondPlace.setText(
                    "🥈 2. " + second + "       " + secondPoints
            );

            // عرض المركز الثالث
            String third = args.getString("third", "—");
            int thirdPoints = args.getInt("thirdPoints", 0);

            thirdPlace.setText(
                    "🥉 3. " + third + "       " + thirdPoints
            );

        } else {

            // عرض قيم فارغة إلى حين وصول النتائج
            winnerName.setText("Waiting for results");
            winnerScore.setText("0 POINTS");

            firstPlace.setText("🥇 1. —");
            secondPlace.setText("🥈 2. —");
            thirdPlace.setText("🥉 3. —");
        }

        // زر العودة إلى الصفحة الرئيسية
        homeButton.setOnClickListener(v -> {

            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).showHome();
            }
        });

        // زر إعادة اللعب
        playAgainButton.setOnClickListener(v -> {

            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).openFragment(
                        new CreateJoinRoomFragment()
                );
            }
        });
    }
}