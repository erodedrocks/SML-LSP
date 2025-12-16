package erodedrocks.smlsp.settings

import com.intellij.ui.components.JBLabel
import com.intellij.ui.components.JBTextField
import com.intellij.util.ui.FormBuilder
import javax.swing.JComponent
import javax.swing.JPanel

class AppSettingsComponent {
    val panel: JPanel?
    private val serverjsPath = JBTextField()

    init {
        this.panel = FormBuilder.createFormBuilder()
            .addComponentFillVertically(JPanel(), 0)
            .getPanel()
    }

    val preferredFocusedComponent: JComponent
        get() = serverjsPath

    fun getServerjsPath(): String {
        return serverjsPath.getText()
    }

    fun setServerjsPath(newText: String) {
        serverjsPath.setText(newText)
    }
}
