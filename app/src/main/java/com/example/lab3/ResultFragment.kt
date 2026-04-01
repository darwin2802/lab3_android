package com.example.lab3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_result, container, false)
        val tvResult = view.findViewById<TextView>(R.id.tv_result_text)
        val btnAction = view.findViewById<Button>(R.id.btn_cancel)

        val data = arguments?.getString("data") ?: ""
        tvResult.text = data
        btnAction.text = "Оплатити"

        var isPaid = false

        btnAction.setOnClickListener {
            if (!isPaid) {
                tvResult.text = "$data\n\nСтатус: ОПЛАЧЕНО"
                btnAction.text = "Закрити"
                isPaid = true
            } else {
                (activity as MainActivity).resetAll()
            }
        }
        return view
    }

    companion object {
        fun newInstance(data: String) = ResultFragment().apply {
            arguments = Bundle().apply { putString("data", data) }
        }
    }
}