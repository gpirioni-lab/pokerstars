package com.sumsub.sentry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fJ:\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000f2\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sentry/l0;", "", "", "crashed", "", "Ljava/lang/StackTraceElement;", "stackFramesElements", "Ljava/lang/Thread;", "thread", "Lcom/sumsub/sentry/k0;", "a", "(Z[Ljava/lang/StackTraceElement;Ljava/lang/Thread;)Lcom/sumsub/sentry/k0;", "", "", "mechanismThreadIds", "", "threads", "Lcom/sumsub/sentry/j0;", "Lcom/sumsub/sentry/j0;", "sentryStackTraceFactory", "()Ljava/util/List;", "currentThread", "<init>", "(Lcom/sumsub/sentry/j0;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class l0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j0 f32909a;

    public l0(@NotNull j0 j0Var) {
        this.f32909a = j0Var;
    }

    public final List<k0> a() {
        HashMap hashMap = new HashMap();
        Thread currentThread = Thread.currentThread();
        hashMap.put(currentThread, currentThread.getStackTrace());
        return a(hashMap, (List<Long>) null);
    }

    public final List<k0> a(List<Long> list) {
        return a(Thread.getAllStackTraces(), list);
    }

    public final List<k0> a(@NotNull Map<Thread, StackTraceElement[]> map, List<Long> list) {
        Thread currentThread = Thread.currentThread();
        if (map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!map.containsKey(currentThread)) {
            map.put(currentThread, currentThread.getStackTrace());
        }
        for (Map.Entry next : map.entrySet()) {
            Thread thread = (Thread) next.getKey();
            arrayList.add(a(thread == currentThread || (list != null && list.contains(Long.valueOf(thread.getId()))), (StackTraceElement[]) next.getValue(), thread));
        }
        return arrayList;
    }

    private final k0 a(boolean z10, StackTraceElement[] stackTraceElementArr, Thread thread) {
        i0 i0Var;
        List<h0> a10 = this.f32909a.a(stackTraceElementArr);
        String name = thread.getName();
        int priority = thread.getPriority();
        long id2 = thread.getId();
        boolean isDaemon = thread.isDaemon();
        String name2 = thread.getState().name();
        if (a10 != null) {
            List<h0> list = a10.isEmpty() ^ true ? a10 : null;
            if (list != null) {
                i0Var = new i0((List) list, (Map) null, Boolean.TRUE, 2, (DefaultConstructorMarker) null);
                return new k0(Long.valueOf(id2), Integer.valueOf(priority), name, name2, Boolean.valueOf(z10), (Boolean) null, Boolean.valueOf(isDaemon), i0Var, 32, (DefaultConstructorMarker) null);
            }
        }
        i0Var = null;
        return new k0(Long.valueOf(id2), Integer.valueOf(priority), name, name2, Boolean.valueOf(z10), (Boolean) null, Boolean.valueOf(isDaemon), i0Var, 32, (DefaultConstructorMarker) null);
    }
}
