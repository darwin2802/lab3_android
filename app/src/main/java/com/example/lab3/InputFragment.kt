package com.example.lab3

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class InputFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_input, container, false)

        val etName = view.findViewById<EditText>(R.id.et_dish_name)
        val spDishes = view.findViewById<Spinner>(R.id.spinner_dishes)
        val spPrices = view.findViewById<Spinner>(R.id.spinner_prices)
        val cbBrand = view.findViewById<CheckBox>(R.id.cb_manufacturer)
        val btnOk = view.findViewById<Button>(R.id.btn_ok)
        val btnOpenHistory = view.findViewById<Button>(R.id.btn_open_history)

        val dishes = arrayOf("Не обрано", "Тарілка", "Чашка", "Каструля", "Сервіз")
        val pricesMap = mapOf("Бюджет" to 100.0, "Стандарт" to 250.0, "Люкс" to 600.0)

        spDishes.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, dishes)
        spPrices.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, arrayOf("Бюджет", "Стандарт", "Люкс"))

        btnOk.setOnClickListener {
            val selectedDish = spDishes.selectedItem.toString()
            val manualName = etName.text.toString()
            val finalName = if (manualName.isNotEmpty()) manualName else selectedDish

            if (finalName == "Не обрано") {
                Toast.makeText(context, "Оберіть товар!", Toast.LENGTH_SHORT).show()
            } else {
                val category = spPrices.selectedItem.toString()
                var price = pricesMap[category] ?: 0.0
                if (cbBrand.isChecked) price *= 1.2

                val info = "Товар: $finalName | Категорія: $category | Ціна: $price грн"

                saveToFile(info)

                (activity as MainActivity).showResult(info)
            }
        }

        btnOpenHistory.setOnClickListener {
            val intent = Intent(activity, HistoryActivity::class.java)
            startActivity(intent)
        }

        return view
    }

    private fun saveToFile(info: String) {
        try {
            val fos = requireContext().openFileOutput("history_android.txt", Context.MODE_APPEND)
            val dataToSave = "$info\n----------------\n"
            fos.write(dataToSave.toByteArray())
            fos.close()
            Toast.makeText(context, "Збережено в history_android.txt", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}