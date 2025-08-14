package jb;

import android.os.Bundle;
import com.liveperson.api.response.model.j;
import com.liveperson.infra.g;
import e7.c;
import gb.o3;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import s9.a0;
import sa.j0;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00152\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00030\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0014R\"\u0010\u0013\u001a\u00020\f8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Ljb/l;", "Lx8/a;", "Le7/c;", "Lx8/b;", "", "a", "Lorg/json/JSONObject;", "jsonObject", "k", "event", "", "j", "Lsa/j0;", "b", "Lsa/j0;", "i", "()Lsa/j0;", "setMController$messaging_release", "(Lsa/j0;)V", "mController", "<init>", "c", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class l extends x8.a<c, x8.b<?, ?>> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f26299c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private j0 f26300b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Ljb/l$a;", "", "", "AGENT_TYPING_ACTION", "Ljava/lang/String;", "AGENT_TYPING_ACTION_IS_TYPING_EXTRA", "ORIGINATOR_ID_EXTRA", "TAG", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u000e\u0010\b\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¨\u0006\n"}, d2 = {"jb/l$b", "Lcom/liveperson/infra/g;", "Lgb/o3;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "dialog", "", "b", "exception", "a", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements g<o3, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f26301a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f26302b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f26303c;

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f26304a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ int[] f26305b;

            static {
                int[] iArr = new int[p8.b.values().length];
                iArr[p8.b.COMPOSING.ordinal()] = 1;
                f26304a = iArr;
                int[] iArr2 = new int[j.b.values().length];
                iArr2[j.b.ChatStateEvent.ordinal()] = 1;
                iArr2[j.b.AcceptStatusEvent.ordinal()] = 2;
                f26305b = iArr2;
            }
        }

        b(l lVar, c cVar, String str) {
            this.f26301a = lVar;
            this.f26302b = cVar;
            this.f26303c = str;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
        }

        /* renamed from: b */
        public void onSuccess(o3 o3Var) {
            int i10;
            String Q = this.f26301a.i().Q(o3Var.q());
            ArrayList<e7.a> a10 = this.f26302b.a();
            String str = this.f26303c;
            l lVar = this.f26301a;
            for (e7.a aVar : a10) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("MessagingEventNotificationHandler", "saving message in dialog " + str);
                j.b bVar = aVar.f18395d.f18032a;
                String str2 = aVar.f18393b;
                int i11 = -1;
                if (bVar == null) {
                    i10 = -1;
                } else {
                    i10 = a.f26305b[bVar.ordinal()];
                }
                boolean z10 = false;
                if (i10 != 1) {
                    if (i10 == 2) {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("is_typing", false);
                        bundle.putString("originator_id", str2);
                        a0.b("agent_typing", bundle);
                        lVar.i().f28021l.x(false);
                    }
                } else if (!Intrinsics.a(str2, Q)) {
                    p8.b bVar2 = aVar.f18395d.f18035d;
                    if (bVar2 != null) {
                        i11 = a.f26304a[bVar2.ordinal()];
                    }
                    if (i11 == 1) {
                        z10 = true;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("is_typing", z10);
                    bundle2.putString("originator_id", str2);
                    a0.b("agent_typing", bundle2);
                    lVar.i().f28021l.x(z10);
                }
            }
        }
    }

    public l(@NotNull j0 j0Var) {
        this.f26300b = j0Var;
    }

    @NotNull
    public String a() {
        return "ms.MessagingEventNotification";
    }

    @NotNull
    public final j0 i() {
        return this.f26300b;
    }

    /* access modifiers changed from: protected */
    /* renamed from: j */
    public boolean f(@NotNull c cVar) {
        if (cVar.a().isEmpty()) {
            return true;
        }
        String str = cVar.a().get(0).f18396e;
        this.f26300b.f28014e.y1(str, cVar.a(), this.f26300b.O().g(str), this.f26300b.O().h(str), new b(this, cVar, str));
        return true;
    }

    /* access modifiers changed from: protected */
    /* renamed from: k */
    public c h(@NotNull JSONObject jSONObject) throws JSONException {
        try {
            return new c(jSONObject);
        } catch (JSONException e10) {
            u7.c.f17176a.e("MessagingEventNotificationHandler", r7.a.ERR_00000056, "Error parsing JSON", e10);
            return null;
        }
    }
}
