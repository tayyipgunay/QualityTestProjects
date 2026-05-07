package test_project.memory

import android.app.Activity
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class Test_M2 : AppCompatActivity() {
    companion object {
        var managedActivity: Activity? = null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        managedActivity = this
    }
}
