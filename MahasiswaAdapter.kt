package com.example.registerlogindashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast // Import Toast
import androidx.recyclerview.widget.RecyclerView
// Hapus import com.example.registerlogindashboard.MahasiswaAdapter yang berlebihan

class MahasiswaAdapter(private val dataList: List<Mahasiswa>) :
    RecyclerView.Adapter<MahasiswaAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // Perbaikan: Gunakan R.id.id_yang_sebenarnya.
        // Saya asumsikan Anda ingin menggunakan ID yang umum (tv_nama_mahasiswa dan tv_nim_mahasiswa)
        // Jika Anda benar-benar menggunakan textView4/6 di XML, ganti ke R.id.textView4/6
        val tvNama: TextView = itemView.findViewById(R.id.tv_nama_mahasiswa) // Contoh ID yang benar
        val tvNim: TextView = itemView.findViewById(R.id.tv_nim_mahasiswa)   // Contoh ID yang benar
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.itemmahasiswa, // Pastikan layout ini ada dan benar
            parent,
            false
        )
        return ViewHolder(view)
    }

    // 3. onBindViewHolder: Menghubungkan data, sekaligus menambahkan click listener
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = dataList[position]

        // Perbaikan: data.Nama dan data.NIM diubah menjadi data.name dan data.nim (huruf kecil)
        holder.tvNama.text = data.name
        holder.tvNim.text = data.nim

        // IMPLEMENTASI TANTANGAN 2: Menambahkan setOnClickListener
        holder.itemView.setOnClickListener {
            // Tampilkan Toast yang berisi nama mahasiswa yang diklik
            Toast.makeText(
                holder.itemView.context,
                "Anda mengklik: ${data.name}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int {
        return dataList.size
    }
}