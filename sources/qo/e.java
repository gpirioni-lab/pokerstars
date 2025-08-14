package qo;

class e {

    /* renamed from: a  reason: collision with root package name */
    private final c[] f45918a;

    /* renamed from: b  reason: collision with root package name */
    private a[] f45919b = new a[16];

    static class a {

        /* renamed from: a  reason: collision with root package name */
        final Class<?> f45920a;

        /* renamed from: b  reason: collision with root package name */
        final c f45921b;

        a(Class<?> cls, c cVar) {
            this.f45920a = cls;
            this.f45921b = cVar;
        }
    }

    e(c[] cVarArr) {
        this.f45918a = cVarArr;
    }

    private static c c(e eVar, Class<?> cls) {
        String str;
        c[] cVarArr = eVar.f45918a;
        int length = cVarArr.length;
        int i10 = length;
        while (true) {
            length--;
            if (length >= 0) {
                c cVar = cVarArr[length];
                Class<?> c10 = cVar.c();
                if (c10 == cls) {
                    return cVar;
                }
                if (c10 == null || (cls != null && !c10.isAssignableFrom(cls))) {
                    eVar = eVar.a(length, (c[]) null);
                    cVarArr = eVar.f45918a;
                    i10 = cVarArr.length;
                }
            } else if (cls == null || i10 == 0) {
                return null;
            } else {
                if (i10 == 1) {
                    return cVarArr[0];
                }
                int i11 = i10;
                while (true) {
                    i10--;
                    if (i10 < 0) {
                        break;
                    }
                    Class<?> c11 = cVarArr[i10].c();
                    int i12 = i11;
                    while (true) {
                        i11--;
                        if (i11 < 0) {
                            break;
                        } else if (i11 != i10 && cVarArr[i11].c().isAssignableFrom(c11)) {
                            eVar = eVar.a(i11, (c[]) null);
                            cVarArr = eVar.f45918a;
                            i12 = cVarArr.length;
                            i10 = i12 - 1;
                        }
                    }
                    i11 = i12;
                }
                if (i11 == 1) {
                    return cVarArr[0];
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unable to find best converter for type \"");
                sb2.append(cls.getName());
                sb2.append("\" from remaining set: ");
                for (int i13 = 0; i13 < i11; i13++) {
                    c cVar2 = cVarArr[i13];
                    Class<?> c12 = cVar2.c();
                    sb2.append(cVar2.getClass().getName());
                    sb2.append('[');
                    if (c12 == null) {
                        str = null;
                    } else {
                        str = c12.getName();
                    }
                    sb2.append(str);
                    sb2.append("], ");
                }
                throw new IllegalStateException(sb2.toString());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public e a(int i10, c[] cVarArr) {
        c[] cVarArr2 = this.f45918a;
        int length = cVarArr2.length;
        if (i10 < length) {
            if (cVarArr != null) {
                cVarArr[0] = cVarArr2[i10];
            }
            c[] cVarArr3 = new c[(length - 1)];
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                if (i12 != i10) {
                    cVarArr3[i11] = cVarArr2[i12];
                    i11++;
                }
            }
            return new e(cVarArr3);
        }
        throw new IndexOutOfBoundsException();
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x005c A[EDGE_INSN: B:39:0x005c->B:29:0x005c ?: BREAK  , SYNTHETIC] */
    qo.c b(java.lang.Class<?> r10) throws java.lang.IllegalStateException {
        /*
            r9 = this;
            qo.e$a[] r0 = r9.f45919b
            int r1 = r0.length
            r2 = 0
            if (r10 != 0) goto L_0x0007
            goto L_0x001d
        L_0x0007:
            int r3 = r10.hashCode()
            int r4 = r1 + -1
            r3 = r3 & r4
        L_0x000e:
            r4 = r0[r3]
            if (r4 == 0) goto L_0x001f
            java.lang.Class<?> r5 = r4.f45920a
            if (r5 != r10) goto L_0x0019
            qo.c r10 = r4.f45921b
            return r10
        L_0x0019:
            int r3 = r3 + 1
            if (r3 < r1) goto L_0x000e
        L_0x001d:
            r3 = 0
            goto L_0x000e
        L_0x001f:
            qo.c r4 = c(r9, r10)
            qo.e$a r5 = new qo.e$a
            r5.<init>(r10, r4)
            java.lang.Object r10 = r0.clone()
            qo.e$a[] r10 = (qo.e.a[]) r10
            r10[r3] = r5
            r0 = 0
        L_0x0031:
            if (r0 >= r1) goto L_0x003d
            r3 = r10[r0]
            if (r3 != 0) goto L_0x003a
            r9.f45919b = r10
            return r4
        L_0x003a:
            int r0 = r0 + 1
            goto L_0x0031
        L_0x003d:
            int r0 = r1 << 1
            qo.e$a[] r3 = new qo.e.a[r0]
            r5 = 0
        L_0x0042:
            if (r5 >= r1) goto L_0x0061
            r6 = r10[r5]
            java.lang.Class<?> r7 = r6.f45920a
            if (r7 != 0) goto L_0x004b
            goto L_0x005a
        L_0x004b:
            int r7 = r7.hashCode()
            int r8 = r0 + -1
            r7 = r7 & r8
        L_0x0052:
            r8 = r3[r7]
            if (r8 == 0) goto L_0x005c
            int r7 = r7 + 1
            if (r7 < r0) goto L_0x0052
        L_0x005a:
            r7 = 0
            goto L_0x0052
        L_0x005c:
            r3[r7] = r6
            int r5 = r5 + 1
            goto L_0x0042
        L_0x0061:
            r9.f45919b = r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: qo.e.b(java.lang.Class):qo.c");
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f45918a.length;
    }
}
