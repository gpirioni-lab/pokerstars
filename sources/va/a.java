package va;

import androidx.annotation.Nullable;
import com.liveperson.infra.i;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import s9.v0;
import u7.c;
import ua.e;
import ua.g;

public class a extends com.liveperson.messaging.background.a {

    /* renamed from: i  reason: collision with root package name */
    private static String f28523i = "documents/";

    /* renamed from: f  reason: collision with root package name */
    private g f28524f;

    /* renamed from: g  reason: collision with root package name */
    private File f28525g = i.instance.getApplicationContext().getFilesDir();

    /* renamed from: h  reason: collision with root package name */
    private String f28526h;

    /* renamed from: va.a$a  reason: collision with other inner class name */
    static /* synthetic */ class C0432a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f28527a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                ua.g[] r0 = ua.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f28527a = r0
                ua.g r1 = ua.g.DOCX     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f28527a     // Catch:{ NoSuchFieldError -> 0x001d }
                ua.g r1 = ua.g.PPTX     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f28527a     // Catch:{ NoSuchFieldError -> 0x0028 }
                ua.g r1 = ua.g.XLSX     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: va.a.C0432a.<clinit>():void");
        }
    }

    public a(e eVar, g gVar) {
        super(eVar);
        this.f28524f = gVar;
        this.f28526h = eVar.e();
    }

    private String w(g gVar) {
        int i10 = C0432a.f28527a[gVar.ordinal()];
        if (i10 == 1) {
            return v0.a() + ".docx";
        } else if (i10 == 2) {
            return v0.a() + ".pptx";
        } else if (i10 != 3) {
            return v0.a() + ".pdf";
        } else {
            return v0.a() + ".xlsx";
        }
    }

    @Nullable
    private String x() {
        File file = new File(this.f28525g + "/" + f28523i + "/" + this.f28526h);
        if (file.exists() || file.mkdirs()) {
            return file.getPath();
        }
        c.f17176a.d("DownloadDocumentTask", r7.a.ERR_000000B5, "getDocumentsFolder: /documents folder could not be created");
        return null;
    }

    private String y(byte[] bArr) {
        FileOutputStream fileOutputStream;
        File file = new File(x(), w(this.f28524f));
        c cVar = c.f17176a;
        cVar.a("DownloadDocumentTask", "saveByteArrayToDisk: filePath: " + file.getAbsolutePath());
        try {
            fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (FileNotFoundException e10) {
            c.f17176a.e("DownloadDocumentTask", r7.a.ERR_000000B3, "saveByteArrayToDisk: File not found", e10);
            return null;
        } catch (IOException e11) {
            c.f17176a.e("DownloadDocumentTask", r7.a.ERR_000000B4, "saveByteArrayToDisk: IOException", e11);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        c cVar2 = c.f17176a;
        cVar2.a("DownloadDocumentTask", "saveByteArrayToDisk: file absolute path: " + file.getAbsolutePath());
        return file.getAbsolutePath();
        throw th;
    }

    /* access modifiers changed from: protected */
    public String s(byte[] bArr) {
        return y(bArr);
    }
}
