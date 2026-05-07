package test_project.memory

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Test_M4 : AppCompatActivity() {
    companion object {
        var leakedListener: (() -> Unit)? = null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val button = Button(this)
        setContentView(button)

        leakedListener = { title = "Pressed" }
        button.setOnClickListener { leakedListener?.invoke() }
    }
}
