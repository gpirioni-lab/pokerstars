package rg;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public class b {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, List<C0694b>> f39665a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static final WeakHashMap<a, C0694b> f39666b = new WeakHashMap<>();

    public static abstract class a {
        public abstract void a(@NonNull Map<String, Object> map);
    }

    /* renamed from: rg.b$b  reason: collision with other inner class name */
    private static class C0694b extends WeakReference<a> {

        /* renamed from: a  reason: collision with root package name */
        private boolean f39667a = true;

        public C0694b(a aVar) {
            super(aVar);
        }

        public synchronized void a() {
            this.f39667a = false;
            clear();
        }

        public synchronized boolean b() {
            return this.f39667a && get() != null;
        }
    }

    public static synchronized void a(@NonNull String str, @NonNull a aVar) {
        synchronized (b.class) {
            C0694b bVar = new C0694b(aVar);
            C0694b put = f39666b.put(aVar, bVar);
            if (put != null) {
                put.a();
            }
            Map<String, List<C0694b>> map = f39665a;
            List list = map.get(str);
            if (list == null) {
                list = new LinkedList();
                map.put(str, list);
            }
            list.add(bVar);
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public static synchronized boolean b(@androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.NonNull java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            java.lang.Class<rg.b> r0 = rg.b.class
            monitor-enter(r0)
            java.util.Map<java.lang.String, java.util.List<rg.b$b>> r1 = f39665a     // Catch:{ all -> 0x004d }
            java.lang.Object r4 = r1.get(r4)     // Catch:{ all -> 0x004d }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x004d }
            if (r4 == 0) goto L_0x004a
            boolean r1 = r4.isEmpty()     // Catch:{ all -> 0x004d }
            if (r1 == 0) goto L_0x0014
            goto L_0x004a
        L_0x0014:
            java.util.Iterator r1 = r4.iterator()     // Catch:{ all -> 0x004d }
        L_0x0018:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x004d }
            if (r2 == 0) goto L_0x0042
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x004d }
            rg.b$b r2 = (rg.b.C0694b) r2     // Catch:{ all -> 0x004d }
            boolean r3 = r2.b()     // Catch:{ all -> 0x004d }
            if (r3 != 0) goto L_0x0033
            monitor-enter(r0)     // Catch:{ all -> 0x004d }
            r1.remove()     // Catch:{ all -> 0x0030 }
            monitor-exit(r0)     // Catch:{ all -> 0x0030 }
            goto L_0x0018
        L_0x0030:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0030 }
            throw r4     // Catch:{ all -> 0x004d }
        L_0x0033:
            java.util.HashMap r3 = new java.util.HashMap     // Catch:{ all -> 0x004d }
            r3.<init>(r5)     // Catch:{ all -> 0x004d }
            java.lang.Object r2 = r2.get()     // Catch:{ all -> 0x004d }
            rg.b$a r2 = (rg.b.a) r2     // Catch:{ all -> 0x004d }
            r2.a(r3)     // Catch:{ all -> 0x004d }
            goto L_0x0018
        L_0x0042:
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x004d }
            r4 = r4 ^ 1
            monitor-exit(r0)
            return r4
        L_0x004a:
            r4 = 0
            monitor-exit(r0)
            return r4
        L_0x004d:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rg.b.b(java.lang.String, java.util.Map):boolean");
    }

    public static synchronized boolean c(@NonNull a aVar) {
        synchronized (b.class) {
            C0694b remove = f39666b.remove(aVar);
            if (remove == null) {
                return false;
            }
            remove.a();
            return true;
        }
    }
}
