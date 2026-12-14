package com.genesis.ai

import android.app.Activity
import android.app.ActivityManager
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity() {

    private lateinit var ramText: TextView
    private lateinit var ramAdvice: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ramText = findViewById(R.id.ramText)
        ramAdvice = findViewById(R.id.ramAdvice)

        findViewById<TextView>(R.id.agentsText).text = buildTeamDescription()
        findViewById<Button>(R.id.refreshButton).setOnClickListener {
            refreshMemoryInfo()
        }

        refreshMemoryInfo()
    }

    private fun refreshMemoryInfo() {
        val manager = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memory = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(memory)

        val totalMb = memory.totalMem / BYTES_PER_MB
        val availableMb = memory.availMem / BYTES_PER_MB
        val usedMb = (totalMb - availableMb).coerceAtLeast(0L)
        val percent = if (totalMb > 0) {
            (usedMb * 100.0 / totalMb).coerceIn(0.0, 100.0)
        } else {
            0.0
        }

        ramText.text = String.format(
            Locale.FRANCE,
            "Mémoire système estimée : %,d Mo utilisés / %,d Mo (%.0f %%)",
            usedMb,
            totalMb,
            percent
        )

        val lowMemory = memory.lowMemory
        ramAdvice.text = if (lowMemory) {
            "Android signale une mémoire disponible faible. Évite de lancer plusieurs modèles IA simultanément."
        } else {
            String.format(
                Locale.FRANCE,
                "Mémoire disponible : %,d Mo. Cette mesure concerne tout Android, pas GENESIS ni chaque agent séparément.",
                availableMb
            )
        }
    }

    private fun buildTeamDescription(): String = listOf(
        "GENESIS · Direction — organise les tâches et coordonne les modules.",
        "IA PYTHON · Programmation — aide à écrire, relire et tester du code.",
        "IA RECHERCHE · Documentation — collecte des sources et en fait une synthèse en français.",
        "IA FRANÇAIS · Langue — vérifie la clarté et la qualité du français.",
        "IA INNOVATION · Conception — propose de nouveaux outils et agents.",
        "SYSTÈME RAM · Ressources — surveille les ressources globales et signale les coûts élevés."
    ).joinToString(separator = "\n\n")

    companion object {
        private const val BYTES_PER_MB = 1024L * 1024L
    }
}
