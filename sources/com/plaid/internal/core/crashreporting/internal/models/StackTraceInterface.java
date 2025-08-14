package com.plaid.internal.core.crashreporting.internal.models;

import com.plaid.internal.da;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/StackTraceInterface;", "", "stackTrace", "", "Lcom/plaid/internal/core/crashreporting/internal/models/StackTraceElement;", "([Lcom/plaid/internal/core/crashreporting/internal/models/StackTraceElement;)V", "frames", "[Lcom/plaid/internal/core/crashreporting/internal/models/StackTraceElement;", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StackTraceInterface {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String STACKTRACE_INTERFACE = "sentry.interfaces.Stacktrace";
    @NotNull
    private final StackTraceElement[] frames;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/StackTraceInterface$Companion;", "", "()V", "STACKTRACE_INTERFACE", "", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public StackTraceInterface(@NotNull StackTraceElement[] stackTraceElementArr) {
        this.frames = (StackTraceElement[]) Arrays.copyOf(stackTraceElementArr, stackTraceElementArr.length);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!Intrinsics.a(StackTraceInterface.class, obj.getClass())) {
            return false;
        }
        return Arrays.equals(this.frames, ((StackTraceInterface) obj).frames);
    }

    public int hashCode() {
        return Arrays.hashCode(this.frames);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("StackTraceInterface{frames=");
        a10.append(Arrays.toString(this.frames));
        a10.append('}');
        return a10.toString();
    }
}
