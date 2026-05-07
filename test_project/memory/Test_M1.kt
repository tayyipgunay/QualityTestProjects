package test_project.memory

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class Test_M1 : AppCompatActivity() {
    companion object {
        var heldContext: Context? = null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        heldContext = this
    }
}
