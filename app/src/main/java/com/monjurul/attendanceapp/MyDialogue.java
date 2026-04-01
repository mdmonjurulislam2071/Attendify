package com.monjurul.attendanceapp;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class MyDialogue extends DialogFragment {


    public  static  final  String CLASS_ADD_DIALOG="addclass";
    public  static  final  String STUDENT_ADD_DIALOG="addstudent";
    public  static  final  String CLASS_UPDATE_DIALOG="updateclass";
    public static final String STUDENT_UPDATE_DIALOG = "updatestudent";
    private int roll;
    private  String name;


    private  OnClicListner listner;

    public MyDialogue(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

    public MyDialogue() {

    }


    public interface  OnClicListner{
        void onclick(String text1,String text2);
    }


    public void setListner(OnClicListner listner) {
        this.listner = listner;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialog=null;

        if(getTag().equals(CLASS_ADD_DIALOG))dialog=getAddClassDialog();
        if(getTag().equals(STUDENT_ADD_DIALOG))dialog=getAddStudentDialog();
        if(getTag().equals(CLASS_UPDATE_DIALOG))dialog=getUpdateClassDiolog();
        if(getTag().equals(STUDENT_UPDATE_DIALOG))dialog=getUpdateStudentDiolog();

        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));

        return dialog;
    }

    private Dialog getUpdateStudentDiolog() {


        AlertDialog.Builder builder=new AlertDialog.Builder(getActivity());
        View view1= LayoutInflater.from(getActivity()).inflate(R.layout.dialogue,null);
        builder.setView(view1);


        TextView title=view1.findViewById(R.id.titleDialogue);
        title.setText("Update Student");



        EditText roll_edt=view1.findViewById(R.id.edit01);
        EditText name_edt=view1.findViewById(R.id.edit02);
        roll_edt.setHint("Roll");
        name_edt.setHint("Name");

        Button cancel=view1.findViewById(R.id.cancel_btn);
        Button add=view1.findViewById(R.id.add_btn);
        add.setText("Update");

        roll_edt.setText(roll+"");
        name_edt.setText(name);
        roll_edt.setEnabled(false);

        cancel.setOnClickListener(v-> dismiss());

        add.setOnClickListener(v->{
            String roll=roll_edt.getText().toString();
            String name=name_edt.getText().toString();


            listner.onclick(roll,name);
            dismiss();

        });






        return builder.create();


    }

    private Dialog getUpdateClassDiolog() {



        AlertDialog.Builder builder=new AlertDialog.Builder(getActivity());
        View view1= LayoutInflater.from(getActivity()).inflate(R.layout.dialogue,null);
        builder.setView(view1);


        TextView title=view1.findViewById(R.id.titleDialogue);
        title.setText("Update Class");



        EditText class_edt=view1.findViewById(R.id.edit01);
        EditText subject_edt=view1.findViewById(R.id.edit02);
        class_edt.setHint("Class Name");
        subject_edt.setHint("Subject Name");

        Button cancel=view1.findViewById(R.id.cancel_btn);
        Button add=view1.findViewById(R.id.add_btn);
        add.setText("Update");

        cancel.setOnClickListener(v-> dismiss());

        add.setOnClickListener(v->{
            String classname=class_edt.getText().toString();
            String subjectname=subject_edt.getText().toString();

            listner.onclick(classname,subjectname);
            dismiss();
        });






        return builder.create();





    }

    private Dialog getAddStudentDialog() {



        AlertDialog.Builder builder=new AlertDialog.Builder(getActivity());
        View view1= LayoutInflater.from(getActivity()).inflate(R.layout.dialogue,null);
        builder.setView(view1);


        TextView title=view1.findViewById(R.id.titleDialogue);
        title.setText("Add New Student");



        EditText roll_edt=view1.findViewById(R.id.edit01);
        EditText name_edt=view1.findViewById(R.id.edit02);
        roll_edt.setHint("Roll");
        name_edt.setHint("Name");

        Button cancel=view1.findViewById(R.id.cancel_btn);
        Button add=view1.findViewById(R.id.add_btn);

        cancel.setOnClickListener(v-> dismiss());

        add.setOnClickListener(v->{
            String roll=roll_edt.getText().toString();
            String name=name_edt.getText().toString();
            roll_edt.setText(String.valueOf(Integer.parseInt(roll)+1));
            name_edt.setText("");

            listner.onclick(roll,name);

        });






        return builder.create();




    }









    private Dialog getAddClassDialog() {


        AlertDialog.Builder builder=new AlertDialog.Builder(getActivity());
        View view1= LayoutInflater.from(getActivity()).inflate(R.layout.dialogue,null);
        builder.setView(view1);


        TextView title=view1.findViewById(R.id.titleDialogue);
        title.setText("Add New Class");



       EditText class_edt=view1.findViewById(R.id.edit01);
       EditText subject_edt=view1.findViewById(R.id.edit02);
       class_edt.setHint("Class Name");
       subject_edt.setHint("Subject Name");

        Button cancel=view1.findViewById(R.id.cancel_btn);
        Button add=view1.findViewById(R.id.add_btn);

        cancel.setOnClickListener(v-> dismiss());

        add.setOnClickListener(v->{
            String classname=class_edt.getText().toString();
              String subjectname=subject_edt.getText().toString();

          listner.onclick(classname,subjectname);
            dismiss();
        });






        return builder.create();
    }
}
