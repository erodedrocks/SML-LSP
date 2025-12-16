package erodedrocks.smlsp

import com.intellij.execution.configurations.GeneralCommandLine
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.platform.lsp.api.LspServerSupportProvider
import com.intellij.platform.lsp.api.ProjectWideLspServerDescriptor
import erodedrocks.smlsp.settings.AppSettings

internal class SMLspServerSupportProvider : LspServerSupportProvider {
    override fun fileOpened(project: Project, file: VirtualFile, serverStarter: LspServerSupportProvider.LspServerStarter) {
        if (file.extension == "sml" || file.extension == "sig") {
            serverStarter.ensureServerStarted(SMLspServerDescriptor(project))
        }
    }
}

private class SMLspServerDescriptor(project: Project) : ProjectWideLspServerDescriptor(project, "SML") {
    override fun isSupportedFile(file: VirtualFile) = file.extension == "sml" || file.extension == "sig"
    override fun createCommandLine() : GeneralCommandLine {
        return GeneralCommandLine(mutableListOf("millet-ls"))
    }
}