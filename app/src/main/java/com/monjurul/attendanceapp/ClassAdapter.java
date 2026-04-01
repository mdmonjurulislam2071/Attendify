package com.monjurul.attendanceapp;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ClassAdapter extends RecyclerView.Adapter<ClassAdapter.classViewHolder> {

ArrayList<classitem>classitems;
Context context;




    private  OnItemClickListner onItemClickListner;
public  interface OnItemClickListner{
    void onclick(int position);
}
    public void setOnItemClickListner(OnItemClickListner onItemClickListner) {
        this.onItemClickListner = onItemClickListner;
    }





    public ClassAdapter(Context context,ArrayList<classitem> classitems) {
        this.classitems = classitems;
        this.context=context;
    }

    public static class classViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener{

TextView classname;
TextView subjectname;
        public classViewHolder(@NonNull View itemView,OnItemClickListner onItemClickListner) {
            super(itemView);

            classname=itemView.findViewById(R.id.class_tv);
            subjectname=itemView.findViewById(R.id.subject_tv);
            itemView.setOnClickListener(v->onItemClickListner.onclick(getAdapterPosition()));
            itemView.setOnCreateContextMenuListener(this);

        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {

            menu.add(getAdapterPosition(),0,0,"EDIT");
            menu.add(getAdapterPosition(),1,0,"DELETE");


        }
    }


    @NonNull
    @Override
    public classViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View itemview= LayoutInflater.from(parent.getContext()).inflate(R.layout.class_item,parent,false);
        return new classViewHolder(itemview,onItemClickListner);
    }

    @Override
    public void onBindViewHolder(@NonNull classViewHolder holder, int position) {

        holder.classname.setText(classitems.get(position).getClassname());
        holder.subjectname.setText(classitems.get(position).getSubjectname());

    }

    @Override
    public int getItemCount() {
        return classitems.size();
    }
}
