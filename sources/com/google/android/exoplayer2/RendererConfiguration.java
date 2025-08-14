package com.google.android.exoplayer2;

import androidx.annotation.Nullable;

@Deprecated
public final class RendererConfiguration {
    public static final RendererConfiguration DEFAULT = new RendererConfiguration(false);
    public final boolean tunneling;

    public RendererConfiguration(boolean z10) {
        this.tunneling = z10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && RendererConfiguration.class == obj.getClass() && this.tunneling == ((RendererConfiguration) obj).tunneling) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.tunneling ^ true ? 1 : 0;
    }
}
