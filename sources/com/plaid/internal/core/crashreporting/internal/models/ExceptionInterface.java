package com.plaid.internal.core.crashreporting.internal.models;

import com.plaid.internal.da;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\b\u0012\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/ExceptionInterface;", "", "throwable", "", "(Ljava/lang/Throwable;)V", "exceptions", "Ljava/util/Queue;", "Lcom/plaid/internal/core/crashreporting/internal/models/ExceptionModel;", "(Ljava/util/Queue;)V", "interfaceName", "", "getInterfaceName", "()Ljava/lang/String;", "values", "equals", "", "other", "hashCode", "", "toString", "Companion", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ExceptionInterface {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String EXCEPTION_INTERFACE = "sentry.interfaces.Exception";
    @NotNull
    private final Queue<ExceptionModel> values;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/ExceptionInterface$Companion;", "", "()V", "EXCEPTION_INTERFACE", "", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ExceptionInterface(@NotNull Throwable th2) {
        this(ExceptionModel.Companion.extractExceptionQueue(th2));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!Intrinsics.a(ExceptionInterface.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.a(this.values, ((ExceptionInterface) obj).values);
    }

    @NotNull
    public final String getInterfaceName() {
        return EXCEPTION_INTERFACE;
    }

    public int hashCode() {
        return this.values.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("ExceptionInterface{exceptions=");
        a10.append(this.values);
        a10.append('}');
        return a10.toString();
    }

    private ExceptionInterface(Queue<ExceptionModel> queue) {
        List<ExceptionModel> F0 = z.F0(queue);
        LinkedList linkedList = new LinkedList();
        for (ExceptionModel add : F0) {
            linkedList.add(add);
        }
        this.values = linkedList;
    }
}
