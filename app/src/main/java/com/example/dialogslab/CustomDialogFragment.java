package com.example.dialogslab;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class CustomDialogFragment extends DialogFragment {

    @NonNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        AlertDialog.Builder builder=new AlertDialog.Builder(getActivity());
        return builder
                .setTitle("Кнопка 3")
                .setMessage("Поменять цвет кнопок на красный?")
                .setIcon(R.drawable.test_icon)
                .setPositiveButton("Да", (dialog, which) -> changeButtonsTextColor(Color.RED))
                .setNegativeButton("Отмена", (dialog, which) -> {
                    dialog.dismiss();
                    Toast.makeText(getActivity(), "Диалоговое окно закрыто", Toast.LENGTH_SHORT).show();
                })
                .create();
    }

    private void changeButtonsTextColor(int color) {
            Button button1 = getActivity().findViewById(R.id.button1);
            Button button2 = getActivity().findViewById(R.id.button2);
            Button button3 = getActivity().findViewById(R.id.button3);
            Button buttonTest = getActivity().findViewById(R.id.buttonTest);

            button1.setTextColor(color);
            button2.setTextColor(color);
            button3.setTextColor(color);
            buttonTest.setTextColor(color);
    }
}