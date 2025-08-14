package com.plaid.internal.core.crashreporting.internal.models;

import com.plaid.internal.b0;
import com.plaid.internal.da;
import java.io.Serializable;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/ExceptionModel;", "Ljava/io/Serializable;", "throwable", "", "(Ljava/lang/Throwable;)V", "module", "", "stacktrace", "Lcom/plaid/internal/core/crashreporting/internal/models/StackTraceInterface;", "type", "value", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ExceptionModel implements Serializable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String DEFAULT_PACKAGE_NAME = "(default)";
    private final String module;
    @NotNull
    private final StackTraceInterface stacktrace;
    @NotNull
    private final String type;
    private final String value;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/ExceptionModel$Companion;", "", "()V", "DEFAULT_PACKAGE_NAME", "", "extractExceptionQueue", "Ljava/util/Queue;", "Lcom/plaid/internal/core/crashreporting/internal/models/ExceptionModel;", "throwable", "", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Queue<ExceptionModel> extractExceptionQueue(Throwable th2) {
            LinkedList linkedList = new LinkedList();
            HashSet hashSet = new HashSet();
            Throwable th3 = th2;
            while (th3 != null && hashSet.add(th3)) {
                linkedList.add(new ExceptionModel(th3));
                if (th2 == null) {
                    th3 = null;
                } else {
                    th3 = th2.getCause();
                }
            }
            return linkedList;
        }
    }

    public ExceptionModel(@NotNull Throwable th2) {
        String str;
        StackTraceElement[] stackTraceElementArr;
        Package packageR = th2.getClass().getPackage();
        String name = th2.getClass().getName();
        this.value = th2.getMessage();
        this.type = packageR != null ? r.L(name, Intrinsics.i(packageR.getName(), "."), "", false, 4, (Object) null) : name;
        String canonicalName = th2.getClass().getCanonicalName();
        if (canonicalName == null) {
            str = null;
        } else {
            str = s.E0(canonicalName, Intrinsics.i(".", th2.getClass().getSimpleName()));
        }
        this.module = str;
        try {
            stackTraceElementArr = th2.getStackTrace();
            m.d0(stackTraceElementArr);
        } catch (NullPointerException e10) {
            stackTraceElementArr = e10.getStackTrace();
        }
        this.stacktrace = new StackTraceInterface(StackTraceElement.Companion.fromStackTraceElements(stackTraceElementArr));
    }

    public boolean equals(Object obj) {
        boolean z10;
        boolean z11 = true;
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!Intrinsics.a(ExceptionModel.class, obj.getClass())) {
            return false;
        }
        ExceptionModel exceptionModel = (ExceptionModel) obj;
        if (!Intrinsics.a(this.type, exceptionModel.type)) {
            return false;
        }
        String str = this.value;
        if (str == null ? exceptionModel.value == null : Intrinsics.a(str, exceptionModel.value)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return false;
        }
        String str2 = this.module;
        if (str2 == null ? exceptionModel.module == null : Intrinsics.a(str2, exceptionModel.module)) {
            z11 = false;
        }
        if (z11) {
            return false;
        }
        return Intrinsics.a(this.stacktrace, exceptionModel.stacktrace);
    }

    public int hashCode() {
        int i10;
        String str = this.value;
        int i11 = 0;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        int a10 = b0.a(this.type, i10 * 31, 31);
        String str2 = this.module;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return a10 + i11;
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("SentryException{value='");
        a10.append(this.value);
        a10.append("', type='");
        a10.append(this.type);
        a10.append("', module='");
        a10.append(this.module);
        a10.append("', stackTraceInterface=");
        a10.append(this.stacktrace);
        a10.append('}');
        return a10.toString();
    }
}
