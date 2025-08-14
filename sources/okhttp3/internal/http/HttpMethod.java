package okhttp3.internal.http;

import com.google.firebase.perf.FirebasePerformance;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class HttpMethod {
    @NotNull
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    public static final boolean permitsRequestBody(@NotNull String str) {
        return !Intrinsics.a(str, FirebasePerformance.HttpMethod.GET) && !Intrinsics.a(str, FirebasePerformance.HttpMethod.HEAD);
    }

    public static final boolean requiresRequestBody(@NotNull String str) {
        if (Intrinsics.a(str, FirebasePerformance.HttpMethod.POST) || Intrinsics.a(str, FirebasePerformance.HttpMethod.PUT) || Intrinsics.a(str, FirebasePerformance.HttpMethod.PATCH) || Intrinsics.a(str, "PROPPATCH") || Intrinsics.a(str, "REPORT")) {
            return true;
        }
        return false;
    }

    public final boolean invalidatesCache(@NotNull String str) {
        if (Intrinsics.a(str, FirebasePerformance.HttpMethod.POST) || Intrinsics.a(str, FirebasePerformance.HttpMethod.PATCH) || Intrinsics.a(str, FirebasePerformance.HttpMethod.PUT) || Intrinsics.a(str, FirebasePerformance.HttpMethod.DELETE) || Intrinsics.a(str, "MOVE")) {
            return true;
        }
        return false;
    }

    public final boolean redirectsToGet(@NotNull String str) {
        return !Intrinsics.a(str, "PROPFIND");
    }

    public final boolean redirectsWithBody(@NotNull String str) {
        return Intrinsics.a(str, "PROPFIND");
    }
}
