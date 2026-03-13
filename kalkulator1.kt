class Kalkulator {

    fun tambahNilai(a: Double, b: Double): Double {
        return a + b
    }

    fun kurangNilai(a: Double, b: Double): Double {
        return a - b
    }

    fun kaliNilai(a: Double, b: Double): Double {
        return a * b
    }

    fun bagiNilai(a: Double, b: Double): Double {
        return a / b
    }
}

fun main() {

    val k = Kalkulator()

    println("Masukkan angka pertama:")
    var hasil = readLine()!!.toDouble()

    while (true) {

        println("Masukkan operator (+ - * /) atau = untuk hasil:")
        val op = readLine()!!

        if (op == "=") {
            println("Hasil = $hasil")
            break
        }

        println("Masukkan angka berikutnya:")
        val angka = readLine()!!.toDouble()

        hasil = when (op) {
            "+" -> k.tambahNilai(hasil, angka)
            "-" -> k.kurangNilai(hasil, angka)
            "*" -> k.kaliNilai(hasil, angka)
            "/" -> k.bagiNilai(hasil, angka)
            else -> hasil
        }

        println("Proses sementara = $hasil")
    }
}