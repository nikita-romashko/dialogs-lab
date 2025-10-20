package com.example.dialogslab;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class TestDialogFragment extends DialogFragment {
    private CheckBox checkLion, checkCow, checkRabbit, checkWolf, checkHorse;
    @NonNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.test_dialog_xml, null);

        findCheckBoxes(dialogView);
        AlertDialog.Builder builder=new AlertDialog.Builder(getActivity());
        return builder
                .setTitle("Тест")
                .setIcon(R.drawable.test_icon)
                .setView(dialogView)
                .setPositiveButton("Проверить", (dialogInterface, which) -> {
                    checkAnswers();
                })
                .setNegativeButton("Отмена", (dialog, which) -> {
                    dialog.dismiss();
                    Toast.makeText(getActivity(), "Диалоговое окно закрыто", Toast.LENGTH_SHORT).show();
                })
                .create();
    }

    private void findCheckBoxes(View view) {
        checkLion = view.findViewById(R.id.checkLion);
        checkCow = view.findViewById(R.id.checkCow);
        checkRabbit = view.findViewById(R.id.checkRabbit);
        checkWolf = view.findViewById(R.id.checkWolf);
        checkHorse = view.findViewById(R.id.checkHorse);
    }

    private void checkAnswers() {
        boolean isCorrect = !checkLion.isChecked() &&
                checkCow.isChecked() &&
                checkRabbit.isChecked() &&
                !checkWolf.isChecked() &&
                checkHorse.isChecked();

        if (isCorrect) {
            Toast.makeText(getActivity(), "Поздравляем! Все ответы верные!", Toast.LENGTH_LONG).show();
        } else {
            hideAllButtons();
            Toast.makeText(getActivity(), "Неверный ответ! Кнопки скрыты.", Toast.LENGTH_LONG).show();
        }
    }

    private void hideAllButtons() {
            Button button1 = getActivity().findViewById(R.id.button1);
            Button button2 = getActivity().findViewById(R.id.button2);
            Button button3 = getActivity().findViewById(R.id.button3);
            Button buttonTest = getActivity().findViewById(R.id.buttonTest);

            button1.setVisibility(View.GONE);
            button2.setVisibility(View.GONE);
            button3.setVisibility(View.GONE);
            buttonTest.setVisibility(View.GONE);

    }

}
