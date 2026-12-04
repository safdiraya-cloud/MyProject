package com.example.myproject1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AddQuestionsFragment extends Fragment {

    // عناصر إدخال السؤال والإجابات
    private EditText questionInput;
    private EditText answerAInput;
    private EditText answerBInput;
    private EditText answerCInput;
    private EditText answerDInput;

    // قوائم اختيار التصنيف والإجابة الصحيحة
    private Spinner questionCategorySpinner;
    private Spinner correctAnswerSpinner;

    // زر حفظ السؤال
    private Button saveQuestionButton;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // عرض واجهة إضافة الأسئلة
        View view = inflater.inflate(
                R.layout.fragment_add_questions,
                container,
                false
        );

        // ربط عناصر XML
        questionInput = view.findViewById(R.id.questionInput);
        answerAInput = view.findViewById(R.id.answerAInput);
        answerBInput = view.findViewById(R.id.answerBInput);
        answerCInput = view.findViewById(R.id.answerCInput);
        answerDInput = view.findViewById(R.id.answerDInput);

        questionCategorySpinner =
                view.findViewById(R.id.questionCategorySpinner);

        correctAnswerSpinner =
                view.findViewById(R.id.correctAnswerSpinner);

        saveQuestionButton =
                view.findViewById(R.id.saveQuestionButton);

        // تجهيز التصنيفات الموجودة في التطبيق
        String[] categories = {
                "Science",
                "Technology",
                "History",
                "Sports",
                "General Knowledge"
        };

        // تجهيز خيارات الإجابة الصحيحة
        String[] answers = {
                "Answer A",
                "Answer B",
                "Answer C",
                "Answer D"
        };

        // إنشاء Adapter لقائمة التصنيفات
        ArrayAdapter<String> categoryAdapter =
                new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_spinner_item,
                        categories
                );

        categoryAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        questionCategorySpinner.setAdapter(categoryAdapter);

        // إنشاء Adapter لقائمة الإجابات الصحيحة
        ArrayAdapter<String> answerAdapter =
                new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_spinner_item,
                        answers
                );

        answerAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        correctAnswerSpinner.setAdapter(answerAdapter);

        // تنفيذ الضغط على زر الحفظ
        saveQuestionButton.setOnClickListener(v -> validateQuestion());

        return view;
    }

    // فحص أن جميع معلومات السؤال قد أُدخلت
    private void validateQuestion() {

        String question = questionInput.getText().toString().trim();
        String answerA = answerAInput.getText().toString().trim();
        String answerB = answerBInput.getText().toString().trim();
        String answerC = answerCInput.getText().toString().trim();
        String answerD = answerDInput.getText().toString().trim();

        // التأكد من عدم ترك أي حقل فارغ
        if (question.isEmpty() ||
                answerA.isEmpty() ||
                answerB.isEmpty() ||
                answerC.isEmpty() ||
                answerD.isEmpty()) {

            Toast.makeText(
                    requireContext(),
                    "Please fill in all fields",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // الحفظ الفعلي سيتم بعد ربط Firebase
        Toast.makeText(
                requireContext(),
                "Question information is ready",
                Toast.LENGTH_SHORT
        ).show();
    }
}