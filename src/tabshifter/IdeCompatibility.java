package tabshifter;

import com.intellij.openapi.fileEditor.impl.EditorWindow;
import com.intellij.openapi.fileEditor.impl.FileEditorOpenOptions;

/**
 * Use Java because when Kotlin code omits arguments, it compiles to a synthetic {@code $default} method or
 * {@code (..., int, DefaultConstructorMarker)} constructor. Their signatures change whenever
 * IntelliJ adds a parameter, which breaks the plugin with {@code NoSuchMethodError}.
 */
class IdeCompatibility {
    @SuppressWarnings("UnstableApiUsage")
    static FileEditorOpenOptions newFileEditorOpenOptions() {
        // Binds to the no-arg constructor generated for classes whose parameters all have defaults.
        return new FileEditorOpenOptions();
    }

    static EditorWindow splitWindow(EditorWindow window, int orientation, boolean forceSplit, boolean focusNew) {
        // Binds to the split(int, boolean, VirtualFile, boolean) @JvmOverloads overload.
        return window.split(orientation, forceSplit, null, focusNew);
    }
}
