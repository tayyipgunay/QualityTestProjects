package test_project.clean

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class Test_C3 : AppCompatActivity() {
    companion object {
        var appContext: Context? = null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appContext = applicationContext
    }
}
