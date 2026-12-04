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

// صفحة النتائج
public class ResultsFragment extends Fragment {

    // تعريف عناصر واجهة النتائج
    private TextView resultMessage;
    private TextView finalScore;
    private TextView correctAnswers;
    private TextView wrongAnswers;

    // تعريف الأزرار
    private Button playAgainButton;
    private Button homeButton;

    // متغيرات لتخزين نتيجة اللاعب
    private int score = 0;
    private int correct = 0;
    private int wrong = 0;
    private int total = 0;

    // إنشاء صفحة النتائج
    public ResultsFragment() {
        // مطلوب وجود constructor فارغ
    }

    // استقبال النتائج من صفحة الكويز
    public static ResultsFragment newInstance(
            int score, int correct, int wrong, int total) {

        ResultsFragment fragment = new ResultsFragment();

        // تخزين النتائج لإرسالها إلى الصفحة
        Bundle args = new Bundle();
        args.putInt("score", score);
        args.putInt("correct", correct);
        args.putInt("wrong", wrong);
        args.putInt("total", total);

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
                R.layout.fragment_results,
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
        resultMessage = view.findViewById(R.id.resultMessage);
        finalScore = view.findViewById(R.id.finalScore);
        correctAnswers = view.findViewById(R.id.correctAnswers);
        wrongAnswers = view.findViewById(R.id.wrongAnswers);

        playAgainButton = view.findViewById(R.id.playAgainButton);
        homeButton = view.findViewById(R.id.homeButton);

        // استقبال النتائج المرسلة من صفحة الكويز
        if (getArguments() != null) {

            score = getArguments().getInt("score", 0);
            correct = getArguments().getInt("correct", 0);
            wrong = getArguments().getInt("wrong", 0);
            total = getArguments().getInt("total", 0);
        }

        // عرض النتيجة النهائية
        finalScore.setText(score + " / " + total);

        // عرض عدد الإجابات الصحيحة
        correctAnswers.setText("Correct Answers: " + correct);

        // عرض عدد الإجابات الخاطئة
        wrongAnswers.setText("Wrong Answers: " + wrong);

        // تحديد رسالة مناسبة حسب الأداء
        if (total > 0 && correct == total) {
            resultMessage.setText("Perfect Score!");

        } else if (correct > wrong) {
            resultMessage.setText("Great Job!");

        } else {
            resultMessage.setText("Keep Practicing!");
        }

        // زر إعادة اللعب
        playAgainButton.setOnClickListener(v -> {

            // العودة إلى صفحة التصنيفات لاختيار لعبة جديدة
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).openFragment(
                        new CategoriesFragment()
                );
            }
        });

        // زر العودة إلى الصفحة الرئيسية
        homeButton.setOnClickListener(v -> {

            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).showHome();
            }
        });
    }
}