package erodedrocks.smlsp.language

import com.intellij.lang.Language

class SMLanguage : Language("sml") {
    companion object {
        val INSTANCE = SMLanguage()
    }
}