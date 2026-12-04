package com.example.herentzia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.herentzia.ui.`interface`.LiburuInterfazea
import com.example.herentzia.ui.`interface`.ProduktuaEragiketak
import com.example.herentzia.ui.theme.HerentziaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ariketa2()
        }
    }
}
fun Ariekta1(){
    //esto es una instancia
    val liburu1 = Liburu("1984", "George Orwell", 1940)
    println(liburu1.InfoCompleta())
    println(liburu1.esAntiguo())

    val liburuDigitala = LiburuDigital("Kotlin", "Ane", 2020, 15.5)
    //esto es un afuncion scope
    liburuDigitala.apply {
        egile = "Mikel"
        infoResumen()
    }
    println(liburuDigitala.InfoCompleta())
    println(liburuDigitala.esAntiguo())
    liburuDigitala.laburpena()
    liburuDigitala.erreserbatuLiburua()
}
//funcione sudasndo dstaos de una class luzapen-funtzio

fun Liburu.esAntiguo(): Boolean{

    return 2026 - argitaratua > 20
}
    open class Liburu(var izenbura: String,
                      var egile: String,
                      var argitaratua:Int){
        open fun InfoCompleta(){println("$izenbura - $egile - $argitaratua")}

        open fun infoResumen(){
            println("wResuamne $izenbura")
        }


    }
    class LiburuDigital(izenbura: String, egile: String,
                        argitaratua:Int,
        val tamainaFitxategia: Double): Liburu(izenbura, egile, argitaratua), LiburuInterfazea{
        override fun infoResumen(){
            println("resumen $izenbura eta tamein $tamainaFitxategia")
        }
        override fun laburpena() {
            println("Laburpena: $izenbura")
        }

        override fun erreserbatuLiburua() {
            println("Liburua erreserbatu da")
        }
    }

open class Produktua(
    var izena: String,
    var prezioa: Double,
    var kategoria: String
) {

    fun xehatuaOsoa(): String {
        return "$izena - $prezioa € - $kategoria"
    }
}

class ProduktuDigital(
    izena: String,
    prezioa: Double,
    kategoria: String,
    val tamanoArchivo: Double
) : Produktua(izena, prezioa, kategoria), ProduktuaEragiketak {

    override fun erakutsiLaburpena() {
        println("$izena - $prezioa € - $tamanoArchivo MB")
    }

    override fun aplikatuDeskontua(ehunekoa: Double) {
        prezioa = prezioa - (prezioa * ehunekoa / 100)
        println("Prezio berria: $prezioa €")
    }
}
fun Produktua.esCaro(): Boolean {
    return prezioa > 100
}

@Composable
fun Ariketa2() {

    val producto1 = Produktua("Ordenador", 800.0, "Electronica")

    println(producto1.xehatuaOsoa())

    println("Es caro: ${producto1.esCaro()}")

    val productoDigital = ProduktuDigital(
        "Videojuego",
        60.0,
        "Entretenimiento",
        15.5
    ).apply {
        izena = "Videojuego actualizado"
        kategoria = "Juegos"
    }

    productoDigital.let {
        println(it.xehatuaOsoa())
        println("Es caro: ${it.esCaro()}")
    }

    productoDigital.run {
        erakutsiLaburpena()
        aplikatuDeskontua(20.0)
    }

    println(productoDigital.xehatuaOsoa())

    Text("Ejercicio de productos terminado")
}