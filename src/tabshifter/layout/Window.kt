package tabshifter.layout

import com.intellij.openapi.vfs.VirtualFile

open class Window(
    val hasOneTab: Boolean,
    val isCurrent: Boolean,
    val currentFile: VirtualFile?,
    val pinnedFiles: List<VirtualFile>
): LayoutElement() {
    override val size = Size(1, 1)

    override fun toString() = "Window-" + Integer.toHexString(hashCode())
}
