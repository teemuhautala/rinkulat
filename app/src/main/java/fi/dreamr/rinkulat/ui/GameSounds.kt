package fi.dreamr.rinkulat.ui

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import android.os.Handler
import android.os.Looper
import fi.dreamr.rinkulat.R

internal class GameSounds(context: Context) {
    private val pool = SoundPool.Builder()
        .setMaxStreams(10)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build(),
        )
        .build()
    private val handler = Handler(Looper.getMainLooper())
    private val pumps = mutableMapOf<Int, Int>()
    private var drainStream = 0
    private val pump = pool.load(context, R.raw.pump_stream, 1)
    private val drain = pool.load(context, R.raw.water_drain, 1)

    fun setPump(jet: Int, down: Boolean) {
        if (down) {
            pumps.remove(jet)?.let(pool::stop)
            val rate = 0.94f + 0.02f * jet
            pumps[jet] = pool.play(pump, 0.32f, 0.32f, 1, -1, rate)
        } else {
            val stream = pumps[jet] ?: return
            // Let short taps be audible without stopping a subsequent press.
            handler.postDelayed({
                if (pumps[jet] == stream) {
                    pool.stop(stream)
                    pumps.remove(jet)
                }
            }, 90L)
        }
    }

    fun playDrain() {
        stopAll()
        drainStream = pool.play(drain, 0.6f, 0.6f, 1, 0, 1f)
    }

    fun stopAll() {
        handler.removeCallbacksAndMessages(null)
        pumps.values.forEach(pool::stop)
        pumps.clear()
        if (drainStream != 0) pool.stop(drainStream)
        drainStream = 0
    }

    fun release() {
        stopAll()
        pool.release()
    }
}
