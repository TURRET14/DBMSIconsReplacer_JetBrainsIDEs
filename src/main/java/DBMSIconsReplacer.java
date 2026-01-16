import com.intellij.openapi.util.IconLoader;
import com.intellij.openapi.util.IconPathPatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class DBMSIconsReplacer extends IconPathPatcher {
    public DBMSIconsReplacer() {
        super();
        IconLoader.installPathPatcher(this);
    }

    @Override
    public @Nullable ClassLoader getContextClassLoader(@NotNull String Path, @Nullable ClassLoader OriginalClassLoader) {
        return DBMSIconsReplacer.class.getClassLoader();
    }

    @Override
    public @Nullable String patchPath(@NotNull String Path, @Nullable ClassLoader ClassLoader) {
        if (Path.toLowerCase().contains("/providers/")) {
            return "/images/Dbms.svg";
        }
        else {
            return null;
        }
    }
}