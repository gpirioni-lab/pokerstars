package com.plaid.internal.core.crashreporting.internal.models;

import com.plaid.internal.da;
import com.plaid.internal.xd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0013\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/StackTraceElement;", "", "module", "", "function", "filename", "lineno", "", "in_app", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;)V", "Ljava/lang/Boolean;", "equals", "other", "hashCode", "toString", "Companion", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StackTraceElement {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private final String filename;
    @NotNull
    private final String function;
    private final Boolean in_app;
    private final int lineno;
    @NotNull
    private final String module;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/models/StackTraceElement$Companion;", "", "()V", "fromStackTraceElement", "Lcom/plaid/internal/core/crashreporting/internal/models/StackTraceElement;", "stackTraceElement", "Ljava/lang/StackTraceElement;", "fromStackTraceElements", "", "stackTraceElements", "([Ljava/lang/StackTraceElement;)[Lcom/plaid/internal/core/crashreporting/internal/models/StackTraceElement;", "crash-reporting_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final StackTraceElement fromStackTraceElement(StackTraceElement stackTraceElement) {
            return new StackTraceElement(stackTraceElement.getClassName(), stackTraceElement.getMethodName(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), Boolean.valueOf(s.W(stackTraceElement.getClassName(), "com.plaid", false, 2, (Object) null)));
        }

        @NotNull
        public final StackTraceElement[] fromStackTraceElements(@NotNull StackTraceElement[] stackTraceElementArr) {
            ArrayList arrayList = new ArrayList(stackTraceElementArr.length);
            xd.a aVar = xd.f23627a;
            xd.f23628b.d(Intrinsics.i("Sentry stack trace elements size:  ", Integer.valueOf(arrayList.size())), Arrays.copyOf(new Object[0], 0), true);
            int length = stackTraceElementArr.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 + 1;
                StackTraceElement stackTraceElement = stackTraceElementArr[i10];
                if (stackTraceElement != null) {
                    arrayList.add(fromStackTraceElement(stackTraceElement));
                }
                i10 = i11;
            }
            Object[] array = arrayList.toArray(new StackTraceElement[0]);
            if (array != null) {
                return (StackTraceElement[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
    }

    public StackTraceElement(@NotNull String str, @NotNull String str2, String str3, int i10, Boolean bool) {
        this.module = str;
        this.function = str2;
        this.filename = str3;
        this.lineno = i10;
        this.in_app = bool;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (Intrinsics.a(StackTraceElement.class, obj.getClass())) {
                StackTraceElement stackTraceElement = (StackTraceElement) obj;
                if (this.lineno != stackTraceElement.lineno || !Intrinsics.a(this.module, stackTraceElement.module) || !Intrinsics.a(this.function, stackTraceElement.function) || !Intrinsics.a(this.filename, stackTraceElement.filename) || !Intrinsics.a(this.in_app, stackTraceElement.in_app)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.module, this.function, this.filename, Integer.valueOf(this.lineno)});
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("SentryStackTraceElement{module='");
        a10.append(this.module);
        a10.append("', function='");
        a10.append(this.function);
        a10.append("', filename='");
        a10.append(this.filename);
        a10.append("', lineno=");
        a10.append(this.lineno);
        a10.append(", in_app=");
        a10.append(this.in_app);
        a10.append('}');
        return a10.toString();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StackTraceElement(String str, String str2, String str3, int i10, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i10, (i11 & 16) != 0 ? Boolean.FALSE : bool);
    }
}
