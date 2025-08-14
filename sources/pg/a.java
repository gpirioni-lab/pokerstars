package pg;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f39429a = "a";

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003d, code lost:
        return null;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized java.util.Map<java.lang.String, java.lang.Object> a(@androidx.annotation.NonNull java.lang.String r7, @androidx.annotation.NonNull android.content.Context r8) {
        /*
            java.lang.Class<pg.a> r0 = pg.a.class
            monitor-enter(r0)
            r1 = 0
            r2 = 0
            r3 = 1
            java.io.File r8 = r8.getFileStreamPath(r7)     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            if (r8 == 0) goto L_0x003c
            boolean r4 = r8.exists()     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            if (r4 != 0) goto L_0x0013
            goto L_0x003c
        L_0x0013:
            java.lang.String r4 = f39429a     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            java.lang.String r5 = "Attempting to retrieve map from: %s"
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            r6[r2] = r7     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            qg.i.a(r4, r5, r6)     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            r7.<init>(r8)     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            java.io.ObjectInputStream r8 = new java.io.ObjectInputStream     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            r8.<init>(r7)     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            java.lang.Object r7 = r8.readObject()     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            java.util.HashMap r7 = (java.util.HashMap) r7     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            r8.close()     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            java.lang.String r8 = " + Retrieved map from file: %s"
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            r5[r2] = r7     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            qg.i.a(r4, r8, r5)     // Catch:{ IOException -> 0x0042, ClassNotFoundException -> 0x0040 }
            monitor-exit(r0)
            return r7
        L_0x003c:
            monitor-exit(r0)
            return r1
        L_0x003e:
            r7 = move-exception
            goto L_0x0054
        L_0x0040:
            r7 = move-exception
            goto L_0x0043
        L_0x0042:
            r7 = move-exception
        L_0x0043:
            java.lang.String r8 = f39429a     // Catch:{ all -> 0x003e }
            java.lang.String r4 = " + Exception getting vars map: %s"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ all -> 0x003e }
            java.lang.String r7 = r7.getMessage()     // Catch:{ all -> 0x003e }
            r3[r2] = r7     // Catch:{ all -> 0x003e }
            qg.i.b(r8, r4, r3)     // Catch:{ all -> 0x003e }
            monitor-exit(r0)
            return r1
        L_0x0054:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: pg.a.a(java.lang.String, android.content.Context):java.util.Map");
    }
}
