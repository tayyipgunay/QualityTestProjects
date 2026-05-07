package test_project.background

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class Test_B2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Thread {
            while (true) {
                Thread.sleep(1000)
            }
        }.start()
    }
}
