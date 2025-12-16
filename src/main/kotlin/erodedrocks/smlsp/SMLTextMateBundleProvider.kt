package erodedrocks.smlsp

import com.intellij.openapi.application.PathManager
import org.jetbrains.plugins.textmate.api.TextMateBundleProvider
import java.net.URL
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.nio.file.StandardCopyOption
import java.util.Collections.singletonList


class SMLTextMateBundleProvider : TextMateBundleProvider {
    override fun getBundles(): List<TextMateBundleProvider.PluginBundle> {
        val tmp: Path = Files.createTempDirectory(
            Paths.get(PathManager.getTempPath()), "textmate"
        )

        val tmBundleFiles: MutableList<String> = mutableListOf(
            "Syntaxes/SML.tmLanguage",
            "info.plist"
        )

        val classLoader = SMLTextMateBundleProvider::class.java.getClassLoader()

        for (file in tmBundleFiles) {
            val resource: URL = classLoader.getResource("textmatebundle/sml/" + file)!!

            resource.openStream().use { resourceStream ->
                val target: Path = tmp.resolve(file)
                Files.createDirectories(target.parent)
                Files.copy(resourceStream, target, StandardCopyOption.REPLACE_EXISTING)
            }
        }

        return singletonList(TextMateBundleProvider.PluginBundle("sml", tmp))
    }
}