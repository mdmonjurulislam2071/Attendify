package com.monjurul.attendanceapp;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import java.text.DateFormat;
import java.util.Calendar;

public class MyCalender extends DialogFragment {

    Calendar calender= Calendar.getInstance();


    public interface OnCalenderOkClickListner{

        void onclick(int year,int month,int day);

    }


    public OnCalenderOkClickListner onCalenderOkClickListner;

    public void setOnCalenderOkClickListner(OnCalenderOkClickListner onCalenderOkClickListner) {
        this.onCalenderOkClickListner = onCalenderOkClickListner;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
       
        return new DatePickerDialog(getActivity(),((view,year,month,dayOfMonth)->{
            onCalenderOkClickListner.onclick(year,month,dayOfMonth);

        }),calender.get(Calendar.YEAR),calender.get(Calendar.MONTH),calender.get(Calendar.DAY_OF_MONTH));

    }


    void  setDate(int year,int month,int day){
       calender.set(Calendar.YEAR,year);
       calender.set(Calendar.MONTH,month);
       calender.set(Calendar.DAY_OF_MONTH,day);

    }


    String getDate(){
        return android.text.format.DateFormat.format("dd.MM.yyyy",calender).toString();
    }


}
