package com.example.studentfromapi.helpers

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.studentfromapi.R
import com.example.studentfromapi.apisupport.Student

class RecyclerviewAdapterStudent(private val students: List<Student>,
//                                 private val onItemClick: ((Student) -> Unit)? = null
) : RecyclerView.Adapter<RecyclerviewAdapterStudent.StudentViewHolder>()
{
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.student_list_rv_item, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        holder.bind(students[position])
    }

    override fun getItemCount(): Int = students.size

    class StudentViewHolder(view: View): RecyclerView.ViewHolder(view) {
        private val tvName = itemView.findViewById<TextView>(R.id.name_tv)
        private val tvReg = itemView.findViewById<TextView>(R.id.reg_tv)
        private val tvDOB = itemView.findViewById<TextView>(R.id.dob_tv)
        private val tvDiscipline = itemView.findViewById<TextView>(R.id.discipline_tv)
        private val tvSection = itemView.findViewById<TextView>(R.id.section_tv)

        fun bind(student: Student) {
            tvName.text = student.Name
            tvReg.text = student.reg
            tvDOB.text = student.DOB
            tvDiscipline.text = student.discipline
            tvSection.text = student.section

//            itemView.setOnClickListener {
//                onItemClick?.invoke(student)
//            }
        }
    }
}