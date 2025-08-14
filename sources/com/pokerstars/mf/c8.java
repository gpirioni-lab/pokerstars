package com.pokerstars.mf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class c8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c8 f31045a = new c8();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final Set<t9> f31046b = Collections.newSetFromMap(new WeakHashMap());
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final a f31047c = new a();

    public static final class a implements Runnable {
        a() {
        }

        public void run() {
            ArrayList arrayList;
            synchronized (c8.f31045a) {
                arrayList = new ArrayList(c8.f31046b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((t9) it.next()).F();
            }
            long j10 = (long) 1000;
            f0.M.postDelayed(this, j10 - (System.currentTimeMillis() % j10));
        }
    }

    private c8() {
    }

    public final synchronized void b(@NotNull t9 t9Var) {
        Set<t9> set = f31046b;
        set.add(t9Var);
        if (set.size() == 1) {
            f0.M.post(f31047c);
        }
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void c(@org.jetbrains.annotations.NotNull androidx.fragment.app.Fragment r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            monitor-enter(r4)     // Catch:{ all -> 0x0039 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x0036 }
            java.util.Set<com.pokerstars.mf.t9> r1 = f31046b     // Catch:{ all -> 0x0036 }
            r0.<init>(r1)     // Catch:{ all -> 0x0036 }
            monitor-exit(r4)     // Catch:{ all -> 0x0039 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0039 }
        L_0x000e:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x0034
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0039 }
            com.pokerstars.mf.t9 r1 = (com.pokerstars.mf.t9) r1     // Catch:{ all -> 0x0039 }
            boolean r2 = r1 instanceof cf.n     // Catch:{ all -> 0x0039 }
            r3 = 0
            if (r2 == 0) goto L_0x0023
            r2 = r1
            cf.n r2 = (cf.n) r2     // Catch:{ all -> 0x0039 }
            goto L_0x0024
        L_0x0023:
            r2 = r3
        L_0x0024:
            if (r2 == 0) goto L_0x002a
            androidx.fragment.app.Fragment r3 = r2.u()     // Catch:{ all -> 0x0039 }
        L_0x002a:
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r3, r5)     // Catch:{ all -> 0x0039 }
            if (r2 == 0) goto L_0x000e
            r4.d(r1)     // Catch:{ all -> 0x0039 }
            goto L_0x000e
        L_0x0034:
            monitor-exit(r4)
            return
        L_0x0036:
            r5 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0039 }
            throw r5     // Catch:{ all -> 0x0039 }
        L_0x0039:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.c8.c(androidx.fragment.app.Fragment):void");
    }

    public final synchronized void d(@NotNull t9 t9Var) {
        Set<t9> set = f31046b;
        set.remove(t9Var);
        if (set.isEmpty()) {
            f0.M.removeCallbacks(f31047c);
        }
    }
}
