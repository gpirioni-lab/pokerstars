package hb;

import android.os.Message;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import ib.f;
import s9.k;
import s9.q;
import u7.c;

public class a implements q {

    /* renamed from: a  reason: collision with root package name */
    private final f f26060a;

    /* renamed from: b  reason: collision with root package name */
    private k f26061b;

    /* renamed from: hb.a$a  reason: collision with other inner class name */
    private static class C0372a {

        /* renamed from: a  reason: collision with root package name */
        String f26062a;

        /* renamed from: b  reason: collision with root package name */
        String f26063b;

        /* renamed from: c  reason: collision with root package name */
        b f26064c;

        /* renamed from: d  reason: collision with root package name */
        String f26065d;

        public C0372a(String str, String str2, b bVar, String str3) {
            this.f26062a = str;
            this.f26063b = str2;
            this.f26064c = bVar;
            this.f26065d = str3;
        }
    }

    public enum b {
        KEEP_ALIVE,
        PUBLISH
    }

    public a(f fVar) {
        this.f26060a = fVar;
        k kVar = new k("MessageTimeoutQueue", 10);
        this.f26061b = kVar;
        kVar.p(this);
    }

    public void a(Message message) {
        int i10 = message.what;
        C0372a aVar = (C0372a) message.obj;
        c cVar = c.f17176a;
        cVar.a("MessageTimeoutQueue", "Timeout expired on messages. Set state to Error. requestId: " + i10 + " brandId: " + aVar.f26062a + " conversationId: " + aVar.f26063b);
        if (aVar.f26064c == b.PUBLISH) {
            this.f26060a.b(aVar.f26062a, aVar.f26065d, aVar.f26063b);
        }
        this.f26060a.a(aVar.f26062a);
    }

    public void b(b bVar, int i10, String str, String str2, String str3) {
        c(bVar, i10, str, str2, str3, 0);
    }

    public void c(b bVar, int i10, String str, String str2, String str3, int i11) {
        c cVar = c.f17176a;
        cVar.a("MessageTimeoutQueue", "Adding message. requestId: " + i10 + " brandId: " + str + " dialogId: " + str2);
        Message obtain = Message.obtain();
        obtain.what = i10;
        obtain.obj = new C0372a(str, str2, bVar, str3);
        if (bVar == b.PUBLISH) {
            this.f26061b.o(obtain, i11 + MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND);
        } else if (bVar == b.KEEP_ALIVE) {
            d(i10);
            this.f26061b.o(obtain, i11 + 15000);
        }
    }

    public void d(int i10) {
        c cVar = c.f17176a;
        cVar.a("MessageTimeoutQueue", "Remove message from queue. requestId: " + i10);
        this.f26061b.l(i10);
    }

    public void e() {
        c.f17176a.a("MessageTimeoutQueue", "Remove all messages from queue.");
        this.f26061b.e();
    }
}
