package gb;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.liveperson.api.response.model.m;
import com.liveperson.infra.i;
import n8.d;
import org.json.JSONException;
import org.json.JSONObject;
import ua.f;
import x7.g;

public class z3 extends d {

    /* renamed from: j  reason: collision with root package name */
    private c f26003j;

    /* renamed from: k  reason: collision with root package name */
    private b f26004k;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f26005a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f26006b;

        /* JADX WARNING: Can't wrap try/catch for region: R(21:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|28) */
        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|28) */
        /* JADX WARNING: Can't wrap try/catch for region: R(24:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|28) */
        /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0062 */
        static {
            /*
                gb.z3$c[] r0 = gb.z3.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f26006b = r0
                r1 = 1
                gb.z3$c r2 = gb.z3.c.AGENT_FORM     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f26006b     // Catch:{ NoSuchFieldError -> 0x001d }
                gb.z3$c r3 = gb.z3.c.AGENT_STRUCTURED_CONTENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f26006b     // Catch:{ NoSuchFieldError -> 0x0028 }
                gb.z3$c r4 = gb.z3.c.AGENT_DOCUMENT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f26006b     // Catch:{ NoSuchFieldError -> 0x0033 }
                gb.z3$c r5 = gb.z3.c.AGENT_IMAGE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.liveperson.api.response.model.c[] r4 = com.liveperson.api.response.model.c.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f26005a = r4
                com.liveperson.api.response.model.c r5 = com.liveperson.api.response.model.c.hosted_file     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = f26005a     // Catch:{ NoSuchFieldError -> 0x004e }
                com.liveperson.api.response.model.c r4 = com.liveperson.api.response.model.c.forms_secure_submission     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f26005a     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.liveperson.api.response.model.c r1 = com.liveperson.api.response.model.c.text_plain     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = f26005a     // Catch:{ NoSuchFieldError -> 0x0062 }
                com.liveperson.api.response.model.c r1 = com.liveperson.api.response.model.c.text_html     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                int[] r0 = f26005a     // Catch:{ NoSuchFieldError -> 0x006d }
                com.liveperson.api.response.model.c r1 = com.liveperson.api.response.model.c.forms_secure_invitation     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gb.z3.a.<clinit>():void");
        }
    }

    public enum b {
        PENDING,
        SENT,
        RECEIVED,
        READ,
        ERROR,
        QUEUED,
        VIEWED,
        SUBMITTED,
        EXPIRED,
        OFFLINE;

        public static boolean validChange(b bVar, b bVar2) {
            b bVar3;
            b bVar4;
            if (bVar == OFFLINE || bVar == (bVar3 = PENDING) || bVar == ERROR || ((bVar == (bVar4 = QUEUED) && bVar2 != bVar3) || (bVar2.ordinal() > bVar.ordinal() && bVar2 != bVar4))) {
                return true;
            }
            return false;
        }

        public boolean isReceivedMessageNotRead() {
            return this == RECEIVED;
        }
    }

    public enum c {
        SYSTEM_RESOLVED,
        SYSTEM_DIALOG_RESOLVED,
        SYSTEM_MASKED,
        LOADING,
        UNREAD_INDICATOR,
        CONTROLLER_SYSTEM,
        BRAND,
        CONSUMER,
        CONSUMER_URL,
        CONSUMER_FORM,
        CONSUMER_MASKED,
        CONSUMER_IMAGE,
        CONSUMER_DOCUMENT,
        CONSUMER_IMAGE_MASKED,
        CONSUMER_URL_MASKED,
        CONSUMER_VOICE,
        AGENT,
        AGENT_URL,
        AGENT_IMAGE,
        AGENT_DOCUMENT,
        AGENT_FORM,
        AGENT_STRUCTURED_CONTENT,
        AGENT_IS_TYPING_INDICATOR,
        AGENT_QUICK_REPLIES,
        AGENT_MARKDOWN_HYPERLINK,
        COBROWSE,
        DATE_HEADER;

        @Nullable
        private static c getFileMessageType(e7.a aVar) {
            String str;
            c7.a aVar2 = aVar.f18395d.f18034c;
            if (!(aVar2 instanceof c7.b)) {
                return null;
            }
            String g10 = ((c7.b) aVar2).g();
            int lastIndexOf = g10.lastIndexOf(46);
            if (lastIndexOf >= 0) {
                str = g10.substring(lastIndexOf + 1).toLowerCase();
            } else {
                str = "";
            }
            u7.c cVar = u7.c.f17176a;
            cVar.a("MessagingChatMessage", "getMessageContentTypeForConsumer: file extension: " + str);
            if (f.b().contains(str)) {
                if (aVar.f18398g.f18042b == m.b.CONSUMER) {
                    return CONSUMER_IMAGE;
                }
                return AGENT_IMAGE;
            } else if (f.a().contains(str)) {
                if (aVar.f18398g.f18042b == m.b.CONSUMER) {
                    return CONSUMER_DOCUMENT;
                }
                return AGENT_DOCUMENT;
            } else if (f.c().contains(str)) {
                return CONSUMER_VOICE;
            } else {
                return null;
            }
        }

        public static c getMessageContentTypeForAgent(e7.a aVar, com.liveperson.api.response.model.c cVar) {
            int i10 = a.f26005a[cVar.ordinal()];
            if (i10 == 1 || i10 == 3 || i10 == 4) {
                if (cVar.isFile()) {
                    c fileMessageType = getFileMessageType(aVar);
                    if (fileMessageType != null) {
                        return fileMessageType;
                    }
                    u7.c.f17176a.d("MessagingChatMessage", r7.a.ERR_000000A0, "getMessageContentTypeForAgent: file extension not recognized. Return Agent type");
                }
                return AGENT;
            } else if (i10 != 5) {
                return AGENT;
            } else {
                return AGENT_FORM;
            }
        }

        public static c getMessageContentTypeForConsumer(e7.a aVar, com.liveperson.api.response.model.c cVar) {
            int i10 = a.f26005a[cVar.ordinal()];
            if (i10 == 1) {
                c fileMessageType = getFileMessageType(aVar);
                if (fileMessageType != null) {
                    return fileMessageType;
                }
                u7.c.f17176a.d("MessagingChatMessage", r7.a.ERR_0000009F, "getMessageContentTypeForConsumer: file extension not recognized. Return CONSUMER type");
                return CONSUMER;
            } else if (i10 != 2) {
                return CONSUMER;
            } else {
                return CONSUMER_FORM;
            }
        }

        public static boolean isAgent(c cVar) {
            return cVar == AGENT || cVar == AGENT_URL || cVar == AGENT_FORM || cVar == AGENT_STRUCTURED_CONTENT || cVar == AGENT_IS_TYPING_INDICATOR || cVar == AGENT_DOCUMENT || cVar == AGENT_IMAGE || cVar == AGENT_MARKDOWN_HYPERLINK;
        }

        public static boolean isConsumer(c cVar) {
            return CONSUMER == cVar || CONSUMER_MASKED == cVar || LOADING == cVar || CONSUMER_IMAGE == cVar || CONSUMER_IMAGE_MASKED == cVar || CONSUMER_URL == cVar || CONSUMER_URL_MASKED == cVar || CONSUMER_FORM == cVar || CONSUMER_VOICE == cVar || CONSUMER_DOCUMENT == cVar;
        }

        public static boolean isConsumerFile(c cVar) {
            return cVar == CONSUMER_IMAGE || cVar == CONSUMER_IMAGE_MASKED || cVar == CONSUMER_DOCUMENT || cVar == CONSUMER_VOICE;
        }

        public static boolean isConsumerMaskedMessage(c cVar) {
            return cVar == CONSUMER_MASKED || cVar == CONSUMER_IMAGE_MASKED || cVar == CONSUMER_URL_MASKED;
        }

        public static boolean isConsumerUnmasked(c cVar) {
            return CONSUMER == cVar || CONSUMER_IMAGE == cVar || CONSUMER_URL == cVar || CONSUMER_DOCUMENT == cVar;
        }

        public static boolean isImage(c cVar) {
            return cVar == CONSUMER_IMAGE || cVar == CONSUMER_IMAGE_MASKED || cVar == AGENT_IMAGE;
        }

        public static boolean isSystem(c cVar) {
            return cVar == SYSTEM_RESOLVED || cVar == SYSTEM_DIALOG_RESOLVED || cVar == SYSTEM_MASKED || cVar == BRAND || cVar == CONTROLLER_SYSTEM;
        }

        public static boolean isSystemResolved(c cVar) {
            return cVar == SYSTEM_RESOLVED || cVar == SYSTEM_DIALOG_RESOLVED;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z3(String str, String str2, long j10, String str3, String str4, c cVar, b bVar, s9.m mVar) {
        super(str, str2, j10, str3, str4, mVar);
        this.f26003j = cVar;
        this.f26004k = bVar;
    }

    public String r() {
        try {
            int i10 = a.f26006b[this.f26003j.ordinal()];
            if (i10 == 1) {
                return new JSONObject(e()).getString("title");
            }
            if (i10 == 2) {
                return i.instance.getApplicationContext().getString(g.lp_new_message);
            }
            if (i10 != 3 && i10 != 4) {
                return e();
            }
            if (e().isEmpty()) {
                return i.instance.getApplicationContext().getString(g.lp_new_message);
            }
            return e();
        } catch (JSONException e10) {
            u7.c.f17176a.e("MessagingChatMessage", r7.a.ERR_000000A1, "JSONException while unpacking Agent Form.", e10);
            return e();
        }
    }

    public b s() {
        return this.f26004k;
    }

    public c t() {
        return this.f26003j;
    }

    public String toString() {
        return "[MessageRowId " + d() + "\n" + super.toString() + "\nMessageType " + this.f26003j + "\nMessageState " + this.f26004k + "]";
    }

    public boolean u() {
        c cVar = this.f26003j;
        return cVar == c.CONSUMER_IMAGE || cVar == c.CONSUMER_DOCUMENT || cVar == c.CONSUMER_IMAGE_MASKED || cVar == c.CONSUMER_VOICE || cVar == c.AGENT_IMAGE || cVar == c.AGENT_DOCUMENT;
    }

    public boolean v(String str) {
        return (t() == c.SYSTEM_RESOLVED || t() == c.SYSTEM_DIALOG_RESOLVED) && !TextUtils.equals(g(), str);
    }

    public void w(long j10) {
        this.f18733e = j10;
    }

    public void x(b bVar) {
        this.f26004k = bVar;
    }

    public void y(c cVar) {
        this.f26003j = cVar;
    }

    public Bundle z(z3 z3Var) {
        Bundle bundle = new Bundle();
        if (this.f26004k != z3Var.s()) {
            b s10 = z3Var.s();
            this.f26004k = s10;
            bundle.putInt("EXTRA_MESSAGE_STATE", s10.ordinal());
        }
        if (h() != z3Var.h()) {
            p(z3Var.h());
            bundle.putLong("EXTRA_SERVER_SEQUENCE", (long) h());
        }
        if (!TextUtils.equals(b(), z3Var.b())) {
            k(z3Var.b());
            bundle.putString("EXTRA_DIALOG_ID", b());
        }
        if (!TextUtils.equals(c(), z3Var.c())) {
            l(z3Var.c());
        }
        n(z3Var.d());
        y(z3Var.t());
        j(z3Var.a());
        return bundle;
    }

    public z3(String str, String str2, long j10, String str3, String str4, c cVar, b bVar, int i10, String str5, s9.m mVar) {
        this(str, str2, j10, str3, str4, cVar, bVar, mVar);
        j(str5);
        p(i10);
    }

    public z3(z3 z3Var) {
        this(z3Var.g(), z3Var.e(), z3Var.i(), z3Var.b(), z3Var.c(), z3Var.t(), z3Var.f26004k, z3Var.h(), z3Var.a(), s9.m.NONE);
        w(z3Var.d());
    }
}
