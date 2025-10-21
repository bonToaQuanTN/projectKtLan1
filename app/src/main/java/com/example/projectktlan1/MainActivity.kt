package com.example.projectktlan1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*

class MainActivity : AppCompatActivity() {
    private lateinit var edtToan: EditText
    private lateinit var edtTin: EditText
    private lateinit var edtAnh: EditText
    private lateinit var btnReset: Button
    private lateinit var btnTrungBinh: Button
    private lateinit var txtKetQua: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        edtAnh = findViewById(R.id.edtAnh)
        edtTin = findViewById(R.id.edtTin)
        edtToan = findViewById(R.id.edtToan)
        btnReset = findViewById(R.id.btnReset)
        btnTrungBinh = findViewById(R.id.btnTrungBinh)
        txtKetQua = findViewById(R.id.txtKetQua)

        btnTrungBinh.setOnClickListener {
            TrungBinh()
        }

        btnReset.setOnClickListener {
            Lamlai()
        }
    }
    private  fun TrungBinh(){
        var toan = edtToan.text.toString()
        var tin = edtTin.text.toString()
        var anh= edtAnh.text.toString()
        if ( toan.isEmpty() || tin.isEmpty() || anh.isEmpty()){
            Toast.makeText(this, "Nhập đủ điểm!!!", Toast.LENGTH_SHORT).show()
            return
        }
        try {
            val toan = toan.toFloat()
            val tin = tin.toFloat()
            val anh = anh.toFloat()

            if(toan !in 0.0..10.0 || tin !in 0.0..10.0 || anh !in 0.0..10.0){
                Toast.makeText( this, "điểm thi chỉ từ 0 -> 10!!!", Toast.LENGTH_SHORT).show()
                return
            }
            val tb = ((toan+tin+anh)/3.0).toFloat()
            val tb2 =String.format("%.2f",tb)
            val xeploai= when{
                tb>=8.0->"Giỏi"
                tb>=6.5->"Khá"
                tb>=5->"Trung bình"
                else ->"yếu"
            }
            txtKetQua.text="Điểm trung bình: $tb2 Xếp loại: $xeploai"
        }catch (e: NumberFormatException) {
            Toast.makeText(this, "Vui lòng nhập số!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun Lamlai(){
        edtToan.text.clear()
        edtTin.text.clear()
        edtAnh.text.clear()
        txtKetQua.text = ""
    }
}