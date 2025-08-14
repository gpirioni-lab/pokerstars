package al;

import java.io.BufferedReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

public final class m {

    static final class a extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ ArrayList<String> f29254l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ArrayList<String> arrayList) {
            super(1);
            this.f29254l = arrayList;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            this.f29254l.add(str);
        }
    }

    public static final long a(@NotNull Reader reader, @NotNull Writer writer, int i10) {
        char[] cArr = new char[i10];
        int read = reader.read(cArr);
        long j10 = 0;
        while (read >= 0) {
            writer.write(cArr, 0, read);
            j10 += (long) read;
            read = reader.read(cArr);
        }
        return j10;
    }

    public static /* synthetic */ long b(Reader reader, Writer writer, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        return a(reader, writer, i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002f, code lost:
        al.c.a(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0032, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void c(@org.jetbrains.annotations.NotNull java.io.Reader r3, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r4) {
        /*
            boolean r0 = r3 instanceof java.io.BufferedReader
            if (r0 == 0) goto L_0x0007
            java.io.BufferedReader r3 = (java.io.BufferedReader) r3
            goto L_0x000f
        L_0x0007:
            java.io.BufferedReader r0 = new java.io.BufferedReader
            r1 = 8192(0x2000, float:1.14794E-41)
            r0.<init>(r3, r1)
            r3 = r0
        L_0x000f:
            r0 = 0
            kotlin.sequences.Sequence r1 = d(r3)     // Catch:{ all -> 0x002c }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x002c }
        L_0x0018:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x002c }
            if (r2 == 0) goto L_0x0026
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x002c }
            r4.invoke(r2)     // Catch:{ all -> 0x002c }
            goto L_0x0018
        L_0x0026:
            kotlin.Unit r4 = kotlin.Unit.f39065a     // Catch:{ all -> 0x002c }
            al.c.a(r3, r0)
            return
        L_0x002c:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x002e }
        L_0x002e:
            r0 = move-exception
            al.c.a(r3, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: al.m.c(java.io.Reader, kotlin.jvm.functions.Function1):void");
    }

    @NotNull
    public static final Sequence<String> d(@NotNull BufferedReader bufferedReader) {
        return o.d(new l(bufferedReader));
    }

    @NotNull
    public static final List<String> e(@NotNull Reader reader) {
        ArrayList arrayList = new ArrayList();
        c(reader, new a(arrayList));
        return arrayList;
    }

    @NotNull
    public static final String f(@NotNull Reader reader) {
        StringWriter stringWriter = new StringWriter();
        b(reader, stringWriter, 0, 2, (Object) null);
        return stringWriter.toString();
    }
}
