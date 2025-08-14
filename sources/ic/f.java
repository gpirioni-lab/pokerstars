package ic;

import org.jetbrains.annotations.NotNull;

public enum f {
    WEB_VIEW_ERRORS("web_view_errors");
    
    @NotNull
    private final String traceTypeName;

    private f(String str) {
        this.traceTypeName = str;
    }

    @NotNull
    public final String getTraceTypeName() {
        return this.traceTypeName;
    }
}
