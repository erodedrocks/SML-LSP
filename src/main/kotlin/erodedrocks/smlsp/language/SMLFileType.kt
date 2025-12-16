package erodedrocks.smlsp.language

import com.intellij.openapi.fileTypes.LanguageFileType
import javax.swing.Icon

class SMLFileType : LanguageFileType(SMLanguage.INSTANCE) {
    companion object {
        val INSTANCE = SMLFileType()
    }

    override fun getName(): String = "SML"

    override fun getIcon(): Icon = SMLIcon.FILE

    override fun getDefaultExtension(): String = "sml"

    override fun getDescription(): String = "SML files"
}