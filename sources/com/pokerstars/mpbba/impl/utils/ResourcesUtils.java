package com.pokerstars.mpbba.impl.utils;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.c1;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;

public final class ResourcesUtils {
    @NotNull
    public static final ResourcesUtils INSTANCE = new ResourcesUtils();

    public static final class FileReaderData {
        private Exception exception;
        private String value;

        public FileReaderData() {
            this((String) null, (Exception) null, 3, (DefaultConstructorMarker) null);
        }

        public FileReaderData(String str, Exception exc) {
            this.value = str;
            this.exception = exc;
        }

        public static /* synthetic */ FileReaderData copy$default(FileReaderData fileReaderData, String str, Exception exc, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = fileReaderData.value;
            }
            if ((i10 & 2) != 0) {
                exc = fileReaderData.exception;
            }
            return fileReaderData.copy(str, exc);
        }

        public final String component1() {
            return this.value;
        }

        public final Exception component2() {
            return this.exception;
        }

        @NotNull
        public final FileReaderData copy(String str, Exception exc) {
            return new FileReaderData(str, exc);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FileReaderData)) {
                return false;
            }
            FileReaderData fileReaderData = (FileReaderData) obj;
            return Intrinsics.a(this.value, fileReaderData.value) && Intrinsics.a(this.exception, fileReaderData.exception);
        }

        public final Exception getException() {
            return this.exception;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            String str = this.value;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            Exception exc = this.exception;
            if (exc != null) {
                i10 = exc.hashCode();
            }
            return hashCode + i10;
        }

        public final void setException(Exception exc) {
            this.exception = exc;
        }

        public final void setValue(String str) {
            this.value = str;
        }

        @NotNull
        public String toString() {
            String str = this.value;
            Exception exc = this.exception;
            return "FileReaderData(value=" + str + ", exception=" + exc + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ FileReaderData(String str, Exception exc, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : exc);
        }
    }

    public interface FileReaderListener {
        void onError(Exception exc);

        void onResult(String str);
    }

    private ResourcesUtils() {
    }

    public static final void readAssetFile(@NotNull Context context, @NotNull String str, @NotNull FileReaderListener fileReaderListener) {
        y1 unused = k.d(n0.a(c1.c()), (CoroutineContext) null, (o0) null, new ResourcesUtils$readAssetFile$1(new WeakReference(fileReaderListener), new WeakReference(context), str, (d<? super ResourcesUtils$readAssetFile$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0050 A[SYNTHETIC, Splitter:B:24:0x0050] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0056 A[SYNTHETIC, Splitter:B:27:0x0056] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.pokerstars.mpbba.impl.utils.ResourcesUtils.FileReaderData readDataFromAssets(java.lang.ref.WeakReference<android.content.Context> r6, java.lang.String r7) {
        /*
            r5 = this;
            com.pokerstars.mpbba.impl.utils.ResourcesUtils$FileReaderData r0 = new com.pokerstars.mpbba.impl.utils.ResourcesUtils$FileReaderData
            r1 = 0
            r2 = 3
            r0.<init>(r1, r1, r2, r1)
            java.lang.Object r6 = r6.get()
            android.content.Context r6 = (android.content.Context) r6
            if (r6 != 0) goto L_0x0010
            return r0
        L_0x0010:
            android.content.res.Resources r6 = r6.getResources()
            android.content.res.AssetManager r6 = r6.getAssets()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            if (r6 == 0) goto L_0x005f
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ IOException -> 0x004a }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x004a }
            java.io.InputStream r6 = r6.open(r7)     // Catch:{ IOException -> 0x004a }
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ IOException -> 0x004a }
            r4.<init>(r6, r7)     // Catch:{ IOException -> 0x004a }
            r3.<init>(r4)     // Catch:{ IOException -> 0x004a }
        L_0x002f:
            java.lang.String r6 = r3.readLine()     // Catch:{ IOException -> 0x0045, all -> 0x0042 }
            if (r6 == 0) goto L_0x0039
            r2.append(r6)     // Catch:{ IOException -> 0x0045, all -> 0x0042 }
            goto L_0x002f
        L_0x0039:
            r3.close()     // Catch:{ IOException -> 0x003d }
            goto L_0x005f
        L_0x003d:
            r6 = move-exception
            r0.setException(r6)
            goto L_0x005f
        L_0x0042:
            r6 = move-exception
            r1 = r3
            goto L_0x0054
        L_0x0045:
            r6 = move-exception
            r1 = r3
            goto L_0x004b
        L_0x0048:
            r6 = move-exception
            goto L_0x0054
        L_0x004a:
            r6 = move-exception
        L_0x004b:
            r0.setException(r6)     // Catch:{ all -> 0x0048 }
            if (r1 == 0) goto L_0x005f
            r1.close()     // Catch:{ IOException -> 0x003d }
            goto L_0x005f
        L_0x0054:
            if (r1 == 0) goto L_0x005e
            r1.close()     // Catch:{ IOException -> 0x005a }
            goto L_0x005e
        L_0x005a:
            r7 = move-exception
            r0.setException(r7)
        L_0x005e:
            throw r6
        L_0x005f:
            java.lang.String r6 = r2.toString()
            r0.setValue(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.utils.ResourcesUtils.readDataFromAssets(java.lang.ref.WeakReference, java.lang.String):com.pokerstars.mpbba.impl.utils.ResourcesUtils$FileReaderData");
    }
}
