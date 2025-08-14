package com.google.firebase.analytics.ktx;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class FirebaseAnalyticsLegacyRegistrar implements ComponentRegistrar {
    @NotNull
    public final List<Component<?>> getComponents() {
        return q.e(LibraryVersionComponent.create(LoggingKt.LIBRARY_NAME, "21.5.0"));
    }
}
