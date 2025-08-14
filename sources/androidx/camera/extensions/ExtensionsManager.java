package androidx.camera.extensions;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.u;

@RequiresApi
public final class ExtensionsManager {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f2857c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private static ExtensionsManager f2858d;

    /* renamed from: a  reason: collision with root package name */
    private final ExtensionsAvailability f2859a;

    /* renamed from: b  reason: collision with root package name */
    private final a f2860b;

    enum ExtensionsAvailability {
        LIBRARY_AVAILABLE,
        LIBRARY_UNAVAILABLE_ERROR_LOADING,
        LIBRARY_UNAVAILABLE_MISSING_IMPLEMENTATION,
        NONE
    }

    private ExtensionsManager(@NonNull ExtensionsAvailability extensionsAvailability, @NonNull u uVar) {
        this.f2859a = extensionsAvailability;
        this.f2860b = new a(uVar);
    }

    static ExtensionsManager a(@NonNull ExtensionsAvailability extensionsAvailability, @NonNull u uVar) {
        synchronized (f2857c) {
            ExtensionsManager extensionsManager = f2858d;
            if (extensionsManager != null) {
                return extensionsManager;
            }
            ExtensionsManager extensionsManager2 = new ExtensionsManager(extensionsAvailability, uVar);
            f2858d = extensionsManager2;
            return extensionsManager2;
        }
    }
}
