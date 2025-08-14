package com.liveperson.messaging.background;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liveperson.infra.l;
import com.liveperson.infra.o;
import com.liveperson.messaging.background.BackgroundActionsService;
import com.liveperson.messaging.background.a;
import gb.e3;
import gb.i1;
import gb.u3;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import s9.a0;
import s9.k;
import sa.j0;
import sa.n0;
import ta.j;
import ta.m;
import ta.n;
import ua.g;
import w7.a;
import x8.p;

public class d extends k implements BackgroundActionsService.c {

    /* renamed from: s  reason: collision with root package name */
    private static int f21107s;

    /* renamed from: f  reason: collision with root package name */
    private final Context f21108f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final j0 f21109g;

    /* renamed from: h  reason: collision with root package name */
    private String f21110h;

    /* renamed from: i  reason: collision with root package name */
    private ib.k f21111i = new ib.k();

    /* renamed from: j  reason: collision with root package name */
    private final int f21112j;

    /* renamed from: k  reason: collision with root package name */
    private final int f21113k;

    /* renamed from: l  reason: collision with root package name */
    private final int f21114l;

    /* renamed from: m  reason: collision with root package name */
    private final int f21115m;

    /* renamed from: n  reason: collision with root package name */
    private o f21116n = null;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final androidx.collection.d<h> f21117o = new androidx.collection.d<>();
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final SparseArray<i> f21118p = new SparseArray<>();
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final CopyOnWriteArrayList<ua.d> f21119q = new CopyOnWriteArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final CopyOnWriteArrayList<a> f21120r = new CopyOnWriteArrayList<>();

    class a implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ua.d f21121a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f21122b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f21123c;

        a(ua.d dVar, int i10, String str) {
            this.f21121a = dVar;
            this.f21122b = i10;
            this.f21123c = str;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(String str, ua.d dVar) {
            if (!l.a() || !d.this.T(str)) {
                Iterator it = d.this.f21119q.iterator();
                while (it.hasNext()) {
                    ua.d dVar2 = (ua.d) it.next();
                    if (dVar2.q()) {
                        u7.c cVar = u7.c.f17176a;
                        cVar.a("FileSharingManager", "onUploadFinishedSuccessfully: isUploadCompleted, sending message " + dVar2.k());
                        dVar2.y(false);
                        d.this.f21119q.remove(dVar2);
                        int n10 = dVar2.n();
                        cVar.a("FileSharingManager", "sending message " + dVar2.k() + " currentTaskId = " + n10);
                        ((i) d.this.f21118p.get(n10)).a();
                        d.this.f21118p.remove(n10);
                    } else {
                        u7.c cVar2 = u7.c.f17176a;
                        cVar2.a("FileSharingManager", "onUploadFinishedSuccessfully: isUploadCompleted, waiting for earlier messages... " + dVar2.k());
                        return;
                    }
                }
                d.this.K();
                return;
            }
            u7.c cVar3 = u7.c.f17176a;
            cVar3.p("FileSharingManager", "onUploadFinishedSuccessfully: Socket is closed, Failing Message. " + dVar.k());
            c(dVar, new Exception("No open socket"));
        }

        public void a(ua.d dVar) {
            d.this.j(new c(this, this.f21123c, dVar));
        }

        public void b(boolean z10) {
            if (z10) {
                u7.c.f17176a.a("FileSharingManager", "Message was sent in offline mode. Skipping upload.");
                d.this.f21119q.remove(this.f21121a);
                d.this.f21118p.remove(this.f21122b);
                d.this.K();
                return;
            }
            d.this.t0(this.f21123c);
        }

        public void c(ua.d dVar, Throwable th2) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("FileSharingManager", "get: " + this.f21122b);
            d.this.f21119q.remove(dVar);
            if (d.this.f21118p.get(this.f21122b) != null) {
                ((i) d.this.f21118p.get(this.f21122b)).b(th2);
                d.this.f21118p.remove(this.f21122b);
            }
            d.this.J();
            cVar.p("FileSharingManager", "onUploadFailed: Upload Failed!. exception = " + th2.getMessage() + dVar.k());
        }
    }

    class b implements ta.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f21125a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f21126b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a f21127c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ long f21128d;

        b(String str, String str2, a aVar, long j10) {
            this.f21125a = str;
            this.f21126b = str2;
            this.f21127c = aVar;
            this.f21128d = j10;
        }

        public void a() {
            boolean z10;
            boolean z11 = true;
            if (!l.a() || !d.this.T(this.f21125a)) {
                z10 = false;
            } else {
                u7.c.f17176a.p("FileSharingManager", "onReadyToGetUrl: Socket is closed, running via rest");
                z10 = true;
            }
            u7.c cVar = u7.c.f17176a;
            cVar.p("FileSharingManager", "onReadyToGetUrl: running via rest = " + z10);
            e3 d10 = d.this.f21109g.f28013d.C0(this.f21125a, this.f21126b).d();
            if (d10.i() != f7.c.CLOSE || s9.g.h(d10.e())) {
                z11 = false;
            }
            this.f21127c.v(z11);
        }

        public void b(String str) {
            d.this.f21120r.remove(this.f21127c);
            ((h) d.this.f21117o.h(this.f21128d)).b();
            d.this.f21117o.n(this.f21128d);
            u7.c cVar = u7.c.f17176a;
            cVar.a("FileSharingManager", "onDownloadFinishedSuccessfully: Download Completed. fullImageLocalPath = " + str);
            d.this.J();
        }

        public void c(a aVar, Throwable th2) {
            if (th2 instanceof a.d) {
                a.d dVar = (a.d) th2;
                if (s8.d.b(dVar.getCause())) {
                    d.this.g0(dVar, d.this.f21109g.f28013d.C0(this.f21125a, this.f21126b).d(), aVar);
                }
            } else if (s8.d.b(th2)) {
                d.this.g0((s8.a) th2, d.this.f21109g.f28013d.C0(this.f21125a, this.f21126b).d(), aVar);
            } else {
                d.this.f21120r.remove(aVar);
                ((h) d.this.f21117o.h(this.f21128d)).a(th2);
                d.this.f21117o.n(this.f21128d);
                d.this.J();
            }
            u7.c.f17176a.q("FileSharingManager", "onDownloadFailed: Download Failed!. exception = ", th2);
        }
    }

    class c implements l7.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f21130a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f21131b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ w7.a f21132c;

        c(a aVar, boolean z10, w7.a aVar2) {
            this.f21130a = aVar;
            this.f21131b = z10;
            this.f21132c = aVar2;
        }

        public void a(@NonNull a.C0243a aVar, @NonNull a.C0243a aVar2, @Nullable n8.a aVar3, @Nullable n8.a aVar4) {
            boolean z10;
            boolean equals = aVar.equals(a.C0243a.AUTH_IN_PROGRESS) & aVar2.equals(a.C0243a.AUTHENTICATED);
            if (w7.a.g(aVar3) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = equals & z10 & (!TextUtils.equals(w7.a.g(aVar3), w7.a.g(aVar4)));
            boolean equals2 = aVar2.equals(a.C0243a.AUTH_FAILED);
            if (z11) {
                this.f21130a.v(this.f21131b);
                this.f21132c.t(this);
            } else if (equals2) {
                this.f21132c.t(this);
            }
        }
    }

    /* renamed from: com.liveperson.messaging.background.d$d  reason: collision with other inner class name */
    class C0289d implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BackgroundActionsService.b f21134a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f21135b;

        C0289d(BackgroundActionsService.b bVar, String str) {
            this.f21134a = bVar;
            this.f21135b = str;
        }

        public void a(Throwable th2) {
            u7.c.f17176a.e("FileSharingManager", r7.a.ERR_00000099, "onFailedDownload", th2);
            d.this.l0(x7.g.lp_failed_download_toast_message);
            this.f21134a.a(this.f21135b);
        }

        public void b() {
            this.f21134a.onSuccess(this.f21135b);
        }
    }

    class e implements i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BackgroundActionsService.b f21137a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f21138b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ua.g f21139c;

        e(BackgroundActionsService.b bVar, String str, ua.g gVar) {
            this.f21137a = bVar;
            this.f21138b = str;
            this.f21139c = gVar;
        }

        public void a() {
            this.f21137a.onSuccess(this.f21138b);
            u7.c cVar = u7.c.f17176a;
            cVar.i("FileSharingManager", "Consumer successfully sent file. Type: " + this.f21139c);
            com.liveperson.infra.i iVar = com.liveperson.infra.i.instance;
            if (iVar.isInitialized()) {
                iVar.getLoggos().e();
            }
        }

        public void b(Throwable th2) {
            u7.c cVar = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_0000009B;
            cVar.e("FileSharingManager", aVar, "Failed to send file. Type: " + this.f21139c + ". Reason: ", th2);
            if (th2.getMessage().equals("This file type is not supported")) {
                d.this.l0(x7.g.f18889e);
            } else {
                d.this.l0(x7.g.lp_failed_upload_toast_message);
            }
            this.f21137a.a(this.f21138b);
        }
    }

    class f implements i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BackgroundActionsService.b f21141a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f21142b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ua.g f21143c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f21144d;

        f(BackgroundActionsService.b bVar, String str, ua.g gVar, String str2) {
            this.f21141a = bVar;
            this.f21142b = str;
            this.f21143c = gVar;
            this.f21144d = str2;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(String str, String str2) {
            mb.i P = d.this.f21109g.P();
            if (P != null) {
                P.D(str, str2);
            }
        }

        public void a() {
            this.f21141a.onSuccess(this.f21142b);
            u7.c cVar = u7.c.f17176a;
            cVar.i("FileSharingManager", "Consumer successfully sent file. Type: " + this.f21143c);
            com.liveperson.infra.i iVar = com.liveperson.infra.i.instance;
            if (iVar.isInitialized()) {
                iVar.getLoggos().e();
            }
        }

        public void b(Throwable th2) {
            u7.c cVar = u7.c.f17176a;
            r7.a aVar = r7.a.ERR_0000009C;
            cVar.e("FileSharingManager", aVar, "Failed to send file. Type: " + this.f21143c + ". Reason: ", th2);
            d.this.l0(x7.g.lp_failed_upload_toast_message);
            o7.g.b(new e(this, this.f21142b, this.f21144d));
            this.f21141a.a(this.f21142b);
        }
    }

    static /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f21146a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f21147b;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x001d */
        static {
            /*
                ua.g$a[] r0 = ua.g.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f21147b = r0
                r1 = 1
                ua.g$a r2 = ua.g.a.IMAGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f21147b     // Catch:{ NoSuchFieldError -> 0x001d }
                ua.g$a r3 = ua.g.a.AUDIO     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r2 = f21147b     // Catch:{ NoSuchFieldError -> 0x0028 }
                ua.g$a r3 = ua.g.a.DOCUMENT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r4 = 3
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                x8.p[] r2 = x8.p.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f21146a = r2
                x8.p r3 = x8.p.CONNECTING     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r1 = f21146a     // Catch:{ NoSuchFieldError -> 0x0043 }
                x8.p r2 = x8.p.OPEN     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.liveperson.messaging.background.d.g.<clinit>():void");
        }
    }

    public interface h {
        void a(Throwable th2);

        void b();
    }

    public interface i {
        void a();

        void b(Throwable th2);
    }

    public d(j0 j0Var, Context context) {
        super("FileSharingManager");
        this.f21108f = context;
        this.f21109g = j0Var;
        this.f21112j = m7.b.g(x7.e.download_file_timeout_ms);
        this.f21113k = m7.b.g(x7.e.image_upload_timeout_ms);
        this.f21114l = m7.b.g(x7.e.voice_upload_timeout_ms);
        this.f21115m = m7.b.g(x7.e.document_upload_timeout_ms);
        p(new ta.g(this));
    }

    /* access modifiers changed from: private */
    public void J() {
        if (this.f21120r.isEmpty()) {
            u7.c.f17176a.a("FileSharingManager", "Finished handling all the messages");
            f0();
            m0();
        }
    }

    /* access modifiers changed from: private */
    public void K() {
        if (this.f21119q.isEmpty()) {
            u7.c.f17176a.a("FileSharingManager", "Finished handling all the messages");
            f0();
            m0();
        }
    }

    @NonNull
    private a L(ua.g gVar, ua.e eVar) throws fb.a {
        int i10 = g.f21147b[gVar.getCommonFileType().ordinal()];
        if (i10 == 1) {
            return new wa.a(eVar);
        }
        if (i10 == 2) {
            return new xa.a(eVar);
        }
        if (i10 == 3) {
            return new va.a(eVar, gVar);
        }
        String str = "createDownloadFileTask: cannot create DownloadFileTask. Received unknown file type: " + gVar;
        u7.c.f17176a.d("FileSharingManager", r7.a.ERR_00000096, str);
        throw new fb.a(str);
    }

    private void N(ua.g gVar, Intent intent, BackgroundActionsService.b bVar) {
        String stringExtra = intent.getStringExtra("service_extra_brand_id");
        String stringExtra2 = intent.getStringExtra("service_extra_target_id");
        String stringExtra3 = intent.getStringExtra("service_extra_file_uri");
        long longExtra = intent.getLongExtra("service_extra_file_row_id", -1);
        long longExtra2 = intent.getLongExtra("service_extra_message_row_id", -1);
        String stringExtra4 = intent.getStringExtra("extra_conversation_id");
        if (TextUtils.isEmpty(stringExtra3)) {
            u7.c.f17176a.d("FileSharingManager", r7.a.ERR_00000098, "downloadFile: Error getting one of the required params for uploading a file");
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("FileSharingManager", "downloadFile: starting a thread from the service. Download Params: swiftUri=" + stringExtra3);
        M(gVar, stringExtra, stringExtra2, stringExtra3, longExtra2, longExtra, stringExtra4, new C0289d(bVar, stringExtra));
    }

    private void P(ua.g gVar, Message message) {
        Bundle data = message.getData();
        String string = data.getString("brandId");
        String string2 = data.getString("targetId");
        String string3 = data.getString("relativePath");
        long j10 = data.getLong("fileRowId");
        long j11 = data.getLong("messageRowId");
        String string4 = data.getString("ORIGINAL_CONVERSATION_ID");
        u7.c cVar = u7.c.f17176a;
        cVar.a("FileSharingManager", "runNewDownloadFileTask: data.getString(RELATIVE_PATH) = " + string3 + " fileRowId = " + j10 + " messageRowId = " + j11 + " conversationId = " + string4);
        p0(string);
        k0(this.f21112j);
        h0(gVar, string, string2, string3, j11, j10, j10, string4);
    }

    private void Q(ua.g gVar, Message message) {
        ua.d dVar;
        Bundle data = message.getData();
        String string = data.getString("brandId");
        String string2 = data.getString("targetId");
        Uri parse = Uri.parse(data.getString("uri"));
        String string3 = data.getString("caption");
        boolean z10 = data.getBoolean("fileFromCamera", false);
        u7.c cVar = u7.c.f17176a;
        cVar.a("FileSharingManager", "runNewUploadFileTask: data.getString(FILE_URI) = " + data.getString("uri"));
        p0(string);
        int i10 = message.arg2;
        try {
            if (gVar.getCommonFileType() == g.a.IMAGE) {
                wa.c cVar2 = new wa.c();
                cVar2.i(this.f21109g.M(string, string3)).g(string).l(string2).h(parse).k(this.f21110h).j(this.f21111i).z(z10).w(this.f21109g.X0()).m(i10, this.f21108f);
                dVar = new ta.o(cVar2, Integer.valueOf(this.f21113k));
                k0(this.f21113k);
            } else if (gVar.getCommonFileType() == g.a.AUDIO) {
                ua.i iVar = new ua.i();
                iVar.i(this.f21109g.M(string, string3)).g(string).l(string2).h(parse).k(this.f21110h).j(this.f21111i).m(i10, this.f21108f);
                dVar = new xa.c(iVar, Integer.valueOf(this.f21114l));
                k0(this.f21114l);
            } else if (gVar.getCommonFileType() == g.a.DOCUMENT) {
                va.c cVar3 = new va.c();
                cVar3.i(this.f21109g.M(string, string3)).g(string).l(string2).h(parse).k(this.f21110h).j(this.f21111i).m(i10, this.f21108f);
                dVar = new va.b(this.f21108f, cVar3, Integer.valueOf(this.f21115m), false);
                k0(this.f21115m);
            } else {
                dVar = null;
            }
            if (dVar == null) {
                cVar.d("FileSharingManager", r7.a.ERR_00000091, "handleNewUploadRequest: cannot crate UploadTask");
            } else {
                i0(dVar, string, i10);
            }
        } catch (fb.a e10) {
            u7.c.f17176a.e("FileSharingManager", r7.a.ERR_00000092, "Exception while handling new upload request.", e10);
            j0(e10);
            this.f21118p.get(i10).b(e10);
            this.f21118p.remove(i10);
            J();
        }
    }

    private void R(ua.g gVar, Message message) {
        int i10;
        ua.d dVar;
        Bundle data = message.getData();
        String string = data.getString("EVENT_ID");
        int i11 = message.arg2;
        Iterator<ua.d> it = this.f21119q.iterator();
        while (it.hasNext()) {
            String k10 = it.next().k();
            u7.c cVar = u7.c.f17176a;
            cVar.a("FileSharingManager", "createNewReUploadImageTask: event id: " + string + " taskEventId =" + k10);
            if (TextUtils.equals(k10, string)) {
                cVar.a("FileSharingManager", "createNewReUploadImageTask: event id: " + string + " is already in progress. no need to resend.");
                return;
            }
        }
        String string2 = data.getString("brandId");
        String string3 = data.getString("targetId");
        String string4 = data.getString("caption");
        String string5 = data.getString("ORIGINAL_LOCAL_URI_PATH");
        String string6 = data.getString("THUMBNAIL_LOCAL_URI_PATH");
        long j10 = data.getLong("ORIGINAL_MESSAGE_TIME");
        long j11 = data.getLong("fileRowId");
        boolean z10 = data.getBoolean("fileFromCamera", false);
        u7.c cVar2 = u7.c.f17176a;
        StringBuilder sb2 = new StringBuilder();
        int i12 = i11;
        sb2.append("createNewReUploadImageTask: thumbnailLocalUriPath = ");
        sb2.append(string6);
        cVar2.a("FileSharingManager", sb2.toString());
        p0(string2);
        try {
            if (gVar.getCommonFileType() == g.a.IMAGE) {
                wa.b bVar = new wa.b();
                wa.c w10 = bVar.I(j11).J(string5).L(string6).H(string).K(j10).g(string2).l(string3).h(Uri.parse(string5)).k(this.f21110h).j(this.f21111i).i(this.f21109g.M(string2, string4)).z(z10).w(this.f21109g.X0());
                i10 = i12;
                try {
                    w10.m(i10, this.f21108f);
                    m mVar = new m(bVar, Integer.valueOf(this.f21113k));
                    k0(this.f21113k);
                    dVar = mVar;
                } catch (fb.a e10) {
                    e = e10;
                    u7.c.f17176a.e("FileSharingManager", r7.a.ERR_00000094, "Exception while handling upload request.", e);
                    this.f21118p.get(i10).b(e);
                    this.f21118p.remove(i10);
                    J();
                }
            } else {
                i10 = i12;
                if (gVar.getCommonFileType() == g.a.DOCUMENT) {
                    va.c cVar3 = new va.c();
                    cVar3.i(this.f21109g.M(string2, string4)).g(string2).l(string3).h(Uri.parse(string5)).k(this.f21110h).j(this.f21111i).x(string).y(j11).B(j10).m(i10, this.f21108f);
                    dVar = new va.b(this.f21108f, cVar3, Integer.valueOf(this.f21115m), true);
                    k0(this.f21115m);
                } else if (gVar.getCommonFileType() == g.a.AUDIO) {
                    ua.h hVar = new ua.h();
                    hVar.x(j11).w(string).y(j10).i(this.f21109g.M(string2, string4)).g(string2).l(string3).h(Uri.parse(string5)).k(this.f21110h).j(this.f21111i).m(i10, this.f21108f);
                    dVar = new xa.b(hVar, Integer.valueOf(this.f21114l));
                    k0(this.f21114l);
                } else {
                    dVar = null;
                }
            }
            if (dVar == null) {
                cVar2.d("FileSharingManager", r7.a.ERR_00000093, "handleNewUploadRequest: uploadFileTask is null");
            } else {
                i0(dVar, string2, i10);
            }
        } catch (fb.a e11) {
            e = e11;
            i10 = i12;
            u7.c.f17176a.e("FileSharingManager", r7.a.ERR_00000094, "Exception while handling upload request.", e);
            this.f21118p.get(i10).b(e);
            this.f21118p.remove(i10);
            J();
        }
    }

    private boolean S() {
        return this.f21119q.size() > 0 || this.f21120r.size() > 0;
    }

    /* access modifiers changed from: private */
    public boolean T(String str) {
        p e10 = x8.o.c().e(this.f21109g.f28011b.g(str));
        u7.c cVar = u7.c.f17176a;
        cVar.i("FileSharingManager", "Current socket state: " + e10);
        int i10 = g.f21146a[e10.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Message message) {
        ua.g gVar;
        u7.c cVar = u7.c.f17176a;
        cVar.a("FileSharingManager", "onHandleMessage");
        if (message.what != 4) {
            int i10 = message.getData().getInt("fileSharingType", -1);
            if (i10 != -1) {
                gVar = ua.g.values()[i10];
            } else {
                gVar = ua.g.UNKNOWN;
            }
            int i11 = message.arg1;
            if (i11 == 1) {
                Q(gVar, message);
            } else if (i11 == 2) {
                R(gVar, message);
            } else if (i11 == 3) {
                P(gVar, message);
            } else if (i11 != 5) {
                r7.a aVar = r7.a.ERR_00000090;
                cVar.d("FileSharingManager", aVar, "Unknown message type " + message.arg1 + " found");
            } else {
                ArrayList<String> stringArrayList = message.getData().getStringArrayList("uriList");
                if (stringArrayList != null) {
                    d0(stringArrayList);
                }
            }
        } else if (!this.f21119q.isEmpty() || !this.f21120r.isEmpty()) {
            cVar.a("FileSharingManager", "Timeout for sending files. aborting.");
            x();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(String str, String str2, String str3, long j10, long j11, ua.g gVar, String str4, i iVar, u3 u3Var) {
        Message obtain = Message.obtain();
        Bundle bundle = new Bundle();
        obtain.arg1 = 2;
        bundle.putString("brandId", str);
        bundle.putString("targetId", str2);
        bundle.putString("EVENT_ID", str3);
        bundle.putLong("ORIGINAL_MESSAGE_TIME", j10);
        bundle.putLong("fileRowId", j11);
        bundle.putString("ORIGINAL_LOCAL_URI_PATH", u3Var.f());
        bundle.putString("THUMBNAIL_LOCAL_URI_PATH", u3Var.g());
        bundle.putInt("fileSharingType", gVar.ordinal());
        bundle.putString("caption", str4);
        obtain.setData(bundle);
        int i10 = f21107s;
        f21107s = i10 + 1;
        obtain.arg2 = i10;
        this.f21118p.put(i10, iVar);
        n(obtain);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void W(String str, Integer num) {
        if (num.intValue() == 1) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("FileSharingManager", "onResult: Image LocalUrl " + str + " was removed from DB");
        } else if (num.intValue() == 0) {
            u7.c.f17176a.p("FileSharingManager", "onResult: no localUrl was removed");
        } else {
            u7.c cVar2 = u7.c.f17176a;
            cVar2.p("FileSharingManager", "onResult: number of rows removed: " + num);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(List list, int i10, i1 i1Var, String str, Integer num) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("FileSharingManager", "removeMultipleOlderFiles: number of localUrl exist in DB: " + num + " (fileTypeString = " + list + ")");
        if (num.intValue() > i10) {
            ArrayList d10 = i1Var.Y(str, num.intValue() - i10, list).d();
            if (d10 != null) {
                cVar.a("FileSharingManager", "removeMultipleOlderFiles: going to remove older files: " + d10);
                Message obtain = Message.obtain();
                Bundle bundle = new Bundle();
                obtain.arg1 = 5;
                bundle.putStringArrayList("uriList", d10);
                bundle.putString("targetId", str);
                obtain.setData(bundle);
                n(obtain);
                return;
            }
            cVar.p("FileSharingManager", "onResult: received empty localUrl");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit Y() {
        this.f21109g.f28021l.onTokenExpired();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(int i10) {
        Toast.makeText(this.f21108f, i10, 1).show();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(String str, Context context, Intent intent) {
        if (Objects.equals(intent.getAction(), "BROADCAST_KEY_SOCKET_READY_ACTION")) {
            if (str.equals(intent.getStringExtra("BROADCAST_KEY_BRAND_ID")) && !intent.getBooleanExtra("BROADCAST_KEY_SOCKET_READY_EXTRA", false) && !l.a()) {
                x();
            }
        } else if (Objects.equals(intent.getAction(), "BROADCAST_AMS_CONNECTION_UPDATE_ACTION")) {
            boolean booleanExtra = intent.getBooleanExtra("BROADCAST_AMS_CONNECTION_UPDATE_EXTRA", false);
            u7.c cVar = u7.c.f17176a;
            cVar.a("FileSharingManager", "waiting for connection - got update, connected = " + booleanExtra);
            if (booleanExtra) {
                n0();
            } else if (!l.a()) {
                x();
            }
        }
    }

    private void c0(ua.g gVar, Intent intent, BackgroundActionsService.b bVar) {
        Intent intent2 = intent;
        String stringExtra = intent2.getStringExtra("service_extra_brand_id");
        String stringExtra2 = intent2.getStringExtra("service_extra_target_id");
        String stringExtra3 = intent2.getStringExtra("service_extra_message");
        String stringExtra4 = intent2.getStringExtra("service_extra_event_id");
        long longExtra = intent2.getLongExtra("extra_original_message_time", -1);
        long longExtra2 = intent2.getLongExtra("service_extra_file_row_id", -1);
        u7.c cVar = u7.c.f17176a;
        cVar.a("FileSharingManager", "reUploadImage: starting a thread from the service. Upload Params: eventId = " + stringExtra4 + ", fileRowId = " + longExtra2 + ", message = " + cVar.m(stringExtra3));
        String str = stringExtra4;
        b0(gVar, stringExtra, stringExtra2, stringExtra3, str, longExtra, longExtra2, new f(bVar, stringExtra, gVar, str));
    }

    private void d0(ArrayList<String> arrayList) {
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            File file = new File(next);
            if (file.isFile()) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("FileSharingManager", "removeLocalFilesFromDirectoryAndFilePathsFromDB: deleting file: " + next);
                if (file.delete()) {
                    cVar.a("FileSharingManager", "removeLocalFilesFromDirectoryAndFilePathsFromDB: file " + next + "removed successfully");
                    n0.b().a().f28016g.i0(next).g(new ta.k(next)).c();
                } else {
                    cVar.p("FileSharingManager", "removeLocalFilesFromDirectoryAndFilePathsFromDB: file was not removed (" + next + ")");
                }
            } else {
                u7.c cVar2 = u7.c.f17176a;
                cVar2.p("FileSharingManager", "removeLocalFilesFromDirectoryAndFilePathsFromDB: File to remove is not a file (" + next + ")");
            }
        }
    }

    private void f0() {
        l(4);
    }

    /* access modifiers changed from: private */
    public void g0(Exception exc, e3 e3Var, a aVar) {
        boolean z10;
        if (e3Var.i() != f7.c.CLOSE || s9.g.h(e3Var.e())) {
            z10 = false;
        } else {
            z10 = true;
        }
        w7.a consumerManager = com.liveperson.infra.i.instance.getConsumerManager();
        c cVar = new c(aVar, z10, consumerManager);
        consumerManager.l(exc, new ta.i(this));
        consumerManager.s(cVar);
    }

    private void h0(ua.g gVar, String str, String str2, String str3, long j10, long j11, long j12, String str4) {
        String str5 = str;
        String str6 = str3;
        u7.c cVar = u7.c.f17176a;
        cVar.a("FileSharingManager", "runNewDownloadFileTask: relativePath = " + str3);
        try {
            ua.e eVar = new ua.e();
            String str7 = str2;
            eVar.k(str3).g(str).j(j10).i(j11).n(str2).m(this.f21110h).l(this.f21111i).h(str4).o(this.f21108f);
            ua.g gVar2 = gVar;
            a L = L(gVar, eVar);
            L.t(new b(str, str4, L, j12));
            this.f21120r.add(L);
            t0(str);
        } catch (fb.a e10) {
            u7.c.f17176a.e("FileSharingManager", r7.a.ERR_00000095, "runNewDownloadFileTask: cannot create downloadTask", e10);
        }
    }

    private void i0(ua.d dVar, String str, int i10) {
        dVar.z(new a(dVar, i10, str));
        this.f21119q.add(dVar);
        dVar.C();
    }

    private void j0(Exception exc) {
        if (exc.getMessage() != null) {
            Bundle bundle = new Bundle();
            bundle.putString("KEY_FILE_UPLOAD_ERROR", exc.getMessage());
            a0.b("BROADCAST_FILE_UPLOAD_FAILED", bundle);
        }
    }

    private void k0(int i10) {
        f0();
        Message message = new Message();
        message.what = 4;
        o(message, i10);
    }

    /* access modifiers changed from: private */
    public void l0(int i10) {
        new Handler(Looper.getMainLooper()).post(new j(this, i10));
    }

    private void m0() {
        o oVar = this.f21116n;
        if (oVar != null) {
            oVar.f();
            this.f21116n = null;
        }
    }

    private void n0() {
        Iterator<ua.d> it = this.f21119q.iterator();
        while (it.hasNext()) {
            it.next().v();
        }
        Iterator<a> it2 = this.f21120r.iterator();
        while (it2.hasNext()) {
            it2.next().o();
        }
    }

    private void o0(String str) {
        if (this.f21111i.a()) {
            this.f21111i.b(str, this.f21109g.f28011b.j(str, "asyncMessagingEnt"), this.f21109g.f28011b.k(str), this.f21109g.f28011b.d(str));
            if (this.f21111i.a()) {
                u7.c.f17176a.p("FileSharingManager", "No asyncMessagingEnt url from csds! can;t upload image.");
            }
        }
    }

    private void p0(String str) {
        q0(str);
        o0(str);
    }

    private void q0(String str) {
        if (TextUtils.isEmpty(this.f21110h)) {
            String j10 = this.f21109g.f28011b.j(str, "swift");
            this.f21110h = j10;
            if (TextUtils.isEmpty(j10)) {
                u7.c.f17176a.p("FileSharingManager", "No swift url from csds! can;t upload image.");
                x();
            }
        }
    }

    private void s0(ua.g gVar, Intent intent, BackgroundActionsService.b bVar) {
        String stringExtra = intent.getStringExtra("service_extra_brand_id");
        String stringExtra2 = intent.getStringExtra("service_extra_target_id");
        String stringExtra3 = intent.getStringExtra("service_extra_file_uri");
        String stringExtra4 = intent.getStringExtra("service_extra_file_caption");
        boolean booleanExtra = intent.getBooleanExtra("service_extra_image_from_camera", false);
        if (TextUtils.isEmpty(stringExtra3)) {
            u7.c.f17176a.d("FileSharingManager", r7.a.ERR_0000009A, "uploadImage: Error getting one of the required params for uploading an image");
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("FileSharingManager", "uploadImage: starting a thread from the service. Upload Params: imageUri=" + stringExtra3);
        r0(gVar, stringExtra, stringExtra2, stringExtra3, stringExtra4, booleanExtra, new e(bVar, stringExtra, gVar));
    }

    /* access modifiers changed from: private */
    public void t0(String str) {
        u7.c.f17176a.a("FileSharingManager", "waiting for connection..................");
        cb.f fVar = n0.b().a().f28010a;
        if (fVar.p(str) && fVar.q(str)) {
            n0();
        } else if (!l.a()) {
            x();
        } else if (this.f21116n == null) {
            this.f21116n = new o.b().b("BROADCAST_AMS_CONNECTION_UPDATE_ACTION").b("BROADCAST_KEY_SOCKET_READY_ACTION").c(new ta.l(this, str));
        }
    }

    private void x() {
        u7.c.f17176a.a("FileSharingManager", "Connection unavailable. aborting waiting tasks..");
        m0();
        Iterator<ua.d> it = this.f21119q.iterator();
        while (it.hasNext()) {
            it.next().w();
        }
        Iterator<a> it2 = this.f21120r.iterator();
        while (it2.hasNext()) {
            it2.next().p();
        }
    }

    public void M(ua.g gVar, String str, String str2, String str3, long j10, long j11, String str4, h hVar) {
        Message message = new Message();
        Bundle bundle = new Bundle();
        message.arg1 = 3;
        bundle.putString("brandId", str);
        bundle.putString("targetId", str2);
        bundle.putString("relativePath", str3);
        bundle.putLong("fileRowId", j11);
        bundle.putLong("messageRowId", j10);
        bundle.putString("ORIGINAL_CONVERSATION_ID", str4);
        bundle.putInt("fileSharingType", gVar.ordinal());
        message.setData(bundle);
        if (this.f21117o.h(j11) == null) {
            u7.c.f17176a.a("FileSharingManager", "Adding download image task");
            this.f21117o.m(j11, hVar);
            n(message);
            return;
        }
        u7.c.f17176a.a("FileSharingManager", "Adding download file listener, task for this file is already exists.");
        this.f21117o.m(j11, hVar);
    }

    public String O() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<ua.d> it = this.f21119q.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().m());
            sb2.append(",");
        }
        if (sb2.length() > 0) {
            return sb2.substring(0, sb2.length() - 1);
        }
        return "";
    }

    public boolean a() {
        return S();
    }

    public void b(Intent intent, BackgroundActionsService.b bVar) {
        int intExtra = intent.getIntExtra("extra_action_type", -1);
        int intExtra2 = intent.getIntExtra("extra_file_type", -1);
        u7.c cVar = u7.c.f17176a;
        cVar.a("FileSharingManager", "actionFromService: new action for service. Type = " + intExtra);
        if (intExtra == -1 || intExtra2 == -1) {
            cVar.d("FileSharingManager", r7.a.ERR_00000097, "actionFromService: received type -1. Cannot proceed with action");
            bVar.a(intent.getStringExtra("service_extra_brand_id"));
            return;
        }
        ua.g gVar = ua.g.values()[intExtra2];
        if (intExtra == 1) {
            s0(gVar, intent, bVar);
        } else if (intExtra == 2) {
            N(gVar, intent, bVar);
        } else if (intExtra == 3) {
            c0(gVar, intent, bVar);
        }
    }

    public void b0(ua.g gVar, String str, String str2, String str3, String str4, long j10, long j11, i iVar) {
        long j12 = j11;
        this.f21109g.f28016g.U(j12).g(new ta.f(this, str, str2, str4, j10, j12, gVar, str3, iVar)).c();
    }

    public void e0(String str, int i10, @Nullable List<String> list) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("FileSharingManager", "removeMultipleOlderFiles: removing older files if greater than: " + i10 + ". fileTypeString: " + list);
        i1 i1Var = this.f21109g.f28016g;
        i1Var.Z(str, list).g(new ta.h(this, list, i10, i1Var, str)).c();
    }

    public void r0(ua.g gVar, String str, String str2, String str3, String str4, boolean z10, i iVar) {
        Message obtain = Message.obtain();
        Bundle bundle = new Bundle();
        obtain.arg1 = 1;
        bundle.putString("brandId", str);
        bundle.putString("targetId", str2);
        bundle.putString("uri", str3);
        bundle.putString("caption", str4);
        bundle.putBoolean("fileFromCamera", z10);
        bundle.putInt("fileSharingType", gVar.ordinal());
        obtain.setData(bundle);
        int i10 = f21107s;
        f21107s = i10 + 1;
        obtain.arg2 = i10;
        this.f21118p.put(i10, iVar);
        n(obtain);
    }
}
