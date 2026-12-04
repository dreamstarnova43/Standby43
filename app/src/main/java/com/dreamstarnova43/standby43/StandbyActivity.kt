package com.dreamstarnova43.standby43

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.os.Bundle
import android.os.CountDownTimer
import android.view.KeyEvent
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class StandbyActivity : AppCompatActivity() {
    private val countdownMillis = 3 * 60 * 1000L
    private var countDownTimer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_standby)

        countDownTimer = object : CountDownTimer(countdownMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = (millisUntilFinished / 1000).coerceAtLeast(0)
                findViewById<TextView>(R.id.countdown).text =
                    String.format("%02d:%02d", seconds / 60, seconds % 60)
            }

            override fun onFinish() {
                tryStandby()
            }
        }.start()
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            countDownTimer?.cancel()
            finishAndRemoveTask()
            return true
        }
        return super.dispatchKeyEvent(event)
    }

    private fun tryStandby() {
        val policy = getSystemService(DEVICE_POLICY_SERVICE) as DevicePolicyManager
        val admin = ComponentName(this, StandbyDeviceAdminReceiver::class.java)

        try {
            if (policy.isAdminActive(admin)) {
                policy.lockNow()
            }
        } catch (_: SecurityException) {
        }

        finishAndRemoveTask()
    }

    override fun onDestroy() {
        countDownTimer?.cancel()
        super.onDestroy()
    }
}
