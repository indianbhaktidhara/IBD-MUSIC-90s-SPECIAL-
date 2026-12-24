package com.indianbhaktidhara.music

import android.media.audiofx.BassBoost
import android.media.audiofx.Equalizer
import android.media.audiofx.LoudnessEnhancer
import android.media.audiofx.PresetReverb
import android.media.audiofx.Virtualizer

class AudioEnhancer(audioSessionId: Int) {

    enum class Preset { FLAT, DOLBY_SPATIAL, DTS_SURROUND, BASS_BOOST, BHAJAN_HALL, VOCAL_AARTI, NIGHT }

    private val equalizer = Equalizer(0, audioSessionId).apply { enabled = true }
    private val bassBoost = BassBoost(0, audioSessionId).apply { enabled = true }
    private val virtualizer = Virtualizer(0, audioSessionId).apply { enabled = true }
    private val reverb = PresetReverb(0, audioSessionId).apply { enabled = true }
    private val loudness = LoudnessEnhancer(audioSessionId).apply { enabled = true }

    fun applyPreset(preset: Preset) {
        when (preset) {
            Preset.FLAT -> {
                setEqCurve(listOf(0, 0, 0, 0, 0))
                setEffects(0, 0, PresetReverb.PRESET_NONE, 0)
            }
            Preset.DOLBY_SPATIAL -> {
                setEqCurve(listOf(4, 2, 1, 3, 4))
                setEffects(450, 700, PresetReverb.PRESET_MEDIUMROOM, 300)
            }
            Preset.DTS_SURROUND -> {
                setEqCurve(listOf(6, 1, -1, 4, 5))
                setEffects(650, 900, PresetReverb.PRESET_LARGEHALL, 450)
            }
            Preset.BASS_BOOST -> {
                setEqCurve(listOf(9, 5, 0, 1, 1))
                setEffects(950, 200, PresetReverb.PRESET_NONE, 250)
            }
            Preset.BHAJAN_HALL -> {
                setEqCurve(listOf(2, 2, 3, 4, 3))
                setEffects(250, 800, PresetReverb.PRESET_PLATE, 300)
            }
            Preset.VOCAL_AARTI -> {
                setEqCurve(listOf(-3, -1, 4, 6, 3))
                setEffects(100, 300, PresetReverb.PRESET_SMALLROOM, 400)
            }
            Preset.NIGHT -> {
                setEqCurve(listOf(3, 1, 1, 2, 1))
                setEffects(300, 150, PresetReverb.PRESET_NONE, 500)
            }
        }
    }

    private fun setEqCurve(gainsDb: List<Int>) {
        val bands = equalizer.numberOfBands.toInt()
        val (minMb, maxMb) = equalizer.bandLevelRange[0].toInt() to equalizer.bandLevelRange[1].toInt()
        for (i in 0 until bands) {
            val db = gainsDb.getOrElse(i * gainsDb.size / bands.coerceAtLeast(1)) { 0 }
            equalizer.setBandLevel(i.toShort(), (db * 100).coerceIn(minMb, maxMb).toShort())
        }
    }

    private fun setEffects(bass: Int, surround: Int, reverbPreset: Short, gainMb: Int) {
        if (bassBoost.strengthSupported) bassBoost.setStrength(bass.coerceIn(0, 1000).toShort())
        if (virtualizer.strengthSupported) virtualizer.setStrength(surround.coerceIn(0, 1000).toShort())
        reverb.preset = reverbPreset
        loudness.setTargetGain(gainMb)
    }

    fun release() {
        equalizer.release()
        bassBoost.release()
        virtualizer.release()
        reverb.release()
        loudness.release()
    }
}
