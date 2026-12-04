class StandbyActivity : AppCompatActivity() {
    private val countdownSeconds = 3 * 60L
    private var countDownTimer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_standby)

        countDownTimer = object : CountDownTimer(countdownSeconds * 1000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = (millisUntilFinished / 1000).coerceAtLeast(0)
                findViewById<TextView>(R.id.countdown).text = String.format("%02d:%02d", seconds / 60, seconds % 60)
            }

            override fun onFinish() {
                tryStandbyOrFinish()
            }
        }.start()
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            countDownTimer?.cancel()
            finish()
            return true
        }
        return super.dispatchKeyEvent(event)
    }

    private fun tryStandbyOrFinish() {
        val devicePolicyManager = getSystemService(DEVICE_POLICY_SERVICE) as DevicePolicyManager
        val adminComponent = ComponentName(this, StandbyDeviceAdminReceiver::class.java)

        if (devicePolicyManager.isAdminActive(adminComponent)) {
            try {
                devicePolicyManager.lockNow()
            } catch (_: SecurityException) {
            }
        }

        finish()
    }

    override fun onDestroy() {
        countDownTimer?.cancel()
        super.onDestroy()
    }
}
