package com.example.cinemabookingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.cinemabookingapp.api.ResponseModel
import com.example.cinemabookingapp.api.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class VerificationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verification)

        val etCode = findViewById<EditText>(R.id.et_otp_code)
        val btnVerify = findViewById<Button>(R.id.btn_verify)

        // Ambil email yang dikirim dari halaman Login
        val emailUser = intent.getStringExtra("EXTRA_EMAIL")

        btnVerify.setOnClickListener {
            val code = etCode.text.toString()

            if (code.isEmpty()) {
                Toast.makeText(this, "Masukkan Kode!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Panggil API Verify
            RetrofitClient.instance.verifyOtp(emailUser!!, code).enqueue(object : Callback<ResponseModel> {
                override fun onResponse(call: Call<ResponseModel>, response: Response<ResponseModel>) {
                    val respon = response.body()
                    if (respon != null && respon.success) {
                        Toast.makeText(this@VerificationActivity, "Login Sukses!", Toast.LENGTH_SHORT).show()

                        // Masuk ke Home
                        val intent = Intent(this@VerificationActivity, HomeActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                    } else {
                        Toast.makeText(this@VerificationActivity, "Kode Salah!", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<ResponseModel>, t: Throwable) {
                    Toast.makeText(this@VerificationActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }
    }
}