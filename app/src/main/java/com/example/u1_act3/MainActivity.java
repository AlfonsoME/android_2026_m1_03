package com.example.u1_act3;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import java.util.Random;
import java.util.Arrays;

public class MainActivity extends Activity {

    private static final String TAG = "U1_Act3";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.d(TAG, "=== INICIANDO PROCESO ===");
        procesarDatos();
    }

    private void procesarDatos() {
        long inicio = System.currentTimeMillis();

        try {
            // Arreglo de 1 millon de elementos
            int tamaño = 1000000;
            int[] numeros = new int[tamaño];
            Random random = new Random();

            Log.d(TAG, "Creando " + tamaño + " elementos...");
            for (int i = 0; i < tamaño; i++) {
                numeros[i] = random.nextInt(1000000);
            }

            Log.d(TAG, "Ordenando...");
            Arrays.sort(numeros);

            long fin = System.currentTimeMillis();
            long duracion = fin - inicio;

            Log.d(TAG, "✅ PROCESO COMPLETADO");
            Log.d(TAG, "Tiempo: " + duracion + " ms");
            Log.d(TAG, "Segundos: " + (duracion / 1000.0) + " s");
            Log.d(TAG, "Elementos: " + tamaño);

        } catch (OutOfMemoryError e) {
            Log.e(TAG, "❌ Error de memoria: " + e.getMessage());
            probarConMenosElementos();
        } catch (Exception e) {
            Log.e(TAG, "❌ Error: " + e.getMessage());
        }
    }

    private void probarConMenosElementos() {
        Log.d(TAG, "🔄 Probando con 10,000 elementos...");
        long inicio = System.currentTimeMillis();

        try {
            int[] numeros = new int[10000];
            Random random = new Random();

            for (int i = 0; i < 10000; i++) {
                numeros[i] = random.nextInt(1000000);
            }

            Arrays.sort(numeros);
            long fin = System.currentTimeMillis();

            Log.d(TAG, "Tiempo con 10,000: " + (fin - inicio) + " ms");

        } catch (Exception e) {
            Log.e(TAG, "Error con menos elementos: " + e.getMessage());
        }
    }
}