package com.example.testgemma

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
//import com.example.scamembedding.EmbeddingGemma   // <-- FROM YOUR AAR
import com.example.scamembedding.EmbeddingMe5   // <-- FROM YOUR AAR

class MainActivity : ComponentActivity() {

    private val TAG = "Me5AARTest"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Run ONNX inference in a background thread
        Thread {
            try {
                // Initialize your embedder (loads tokenizer + ONNX)
                val embedder = EmbeddingMe5(this)

                // Test input
                val text = "Em cần stk của chị"

                // Single-string embed() version (FloatArray)
                val embedding: FloatArray = embedder.embed(text)

                // Log embedding dimension
                Log.d(TAG, "Embedding created. Dimension = ${embedding.size}")

                // Log first few values for sanity check
                val firstFew = embedding.take(5).joinToString()
                Log.d(TAG, "Embedding [0..4] = $firstFew")

            } catch (e: Exception) {
                Log.e(TAG, "Embedding failed", e)
            }
        }.start()
    }
}


//class MainActivity : ComponentActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        Thread {
//            try {
//                // Load your ONNX model from the AAR assets
//                val embedder = EmbeddingMe5(this)
//
//                // Simple test string
//                val text = "Em cần stk của chị"
//
//                // Run embedding
//                val embeddings = embedder.embed(listOf(text))
//                val emb = embeddings[0]
//
//                // Print result to Logcat
//                Log.d("GemmaAARTest", "Embedding dimension = ${emb.size}")
//
//            } catch (e: Exception) {
//                Log.e("GemmaAARTest", "Embedding failed", e)
//            }
//        }.start()
//    }
//}
