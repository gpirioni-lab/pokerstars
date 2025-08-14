package c9;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tagmanager.DataLayer;
import com.google.firebase.messaging.Constants;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.sequences.Sequence;
import n7.e;
import n8.f;
import org.jetbrains.annotations.NotNull;
import s9.m;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010%J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007H\u0002J \u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rJ\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0018\u0010\u0015\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0017\u001a\u00020\u0016J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0002J\u0006\u0010\u001c\u001a\u00020\u0002J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0016\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010 \u001a\u00020\u0005R\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\"¨\u0006&"}, d2 = {"Lc9/d;", "", "", "id", "brandId", "", "a", "", "g", "msgId", "key", "f", "d", "Landroid/content/Context;", "applicationContext", "n", "Ln8/f;", "pushMessage", "p", "messageId", "h", "i", "", "o", "j", "k", "pushType", "q", "l", "m", "e", "b", "c", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "preferences", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f17408a = new d();

    /* renamed from: b  reason: collision with root package name */
    private static SharedPreferences f17409b;

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "id", "Ln8/f;", "b", "(Ljava/lang/String;)Ln8/f;"}, k = 3, mv = {1, 6, 0})
    static final class a extends t implements Function1<String, f> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f17410l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(1);
            this.f17410l = str;
        }

        /* renamed from: b */
        public final f invoke(@NotNull String str) {
            return d.f17408a.h(str, this.f17410l);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln8/f;", "it", "", "a", "(Ln8/f;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0})
    static final class b extends t implements Function1<f, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f17411l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull f fVar) {
            return Boolean.valueOf(fVar.o());
        }
    }

    private d() {
    }

    private final void a(String str, String str2) {
        boolean z10;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putStringSet;
        SharedPreferences.Editor edit2;
        SharedPreferences.Editor putStringSet2;
        SharedPreferences sharedPreferences = f17409b;
        Set<String> set = null;
        if (sharedPreferences != null) {
            set = sharedPreferences.getStringSet("all_ids", (Set) null);
        }
        c cVar = c.f17176a;
        cVar.a("PushMessagePreferences", "addIdToSet: Adding notification id: " + cVar.m(str) + " into the list.");
        if (set == null || set.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            HashSet hashSet = new HashSet();
            hashSet.add(str);
            SharedPreferences sharedPreferences2 = f17409b;
            if (sharedPreferences2 != null && (edit2 = sharedPreferences2.edit()) != null && (putStringSet2 = edit2.putStringSet("all_ids", hashSet)) != null) {
                putStringSet2.apply();
                return;
            }
            return;
        }
        set.add(str);
        SharedPreferences sharedPreferences3 = f17409b;
        if (sharedPreferences3 != null && (edit = sharedPreferences3.edit()) != null && (putStringSet = edit.putStringSet("all_ids", set)) != null) {
            putStringSet.apply();
        }
    }

    private final void d(String str) {
        SharedPreferences.Editor editor;
        SharedPreferences.Editor putStringSet;
        Set<String> g10 = g();
        SharedPreferences sharedPreferences = f17409b;
        if (sharedPreferences != null) {
            editor = sharedPreferences.edit();
        } else {
            editor = null;
        }
        c cVar = c.f17176a;
        cVar.a("PushMessagePreferences", "Stored Push Message Ids: " + cVar.m(g10));
        if (g10 != null) {
            Iterator<String> it = g10.iterator();
            while (it.hasNext()) {
                String next = it.next();
                f h10 = h(next, str);
                boolean z10 = true;
                if (h10 == null || !h10.o()) {
                    z10 = false;
                }
                if (z10) {
                    c cVar2 = c.f17176a;
                    cVar2.a("PushMessagePreferences", "clearExpiredPushMessages: Found expired push message in prefs. id: " + cVar2.m(next) + ". Removing related data.");
                    e(str, next);
                    it.remove();
                }
            }
            if (!(editor == null || (putStringSet = editor.putStringSet("all_ids", g10)) == null)) {
                putStringSet.apply();
            }
            if (editor != null) {
                editor.apply();
            }
        }
    }

    private final String f(String str, String str2, String str3) {
        return str3 + "::" + str2 + "::" + str;
    }

    private final Set<String> g() {
        SharedPreferences sharedPreferences = f17409b;
        if (sharedPreferences != null) {
            return sharedPreferences.getStringSet("all_ids", (Set) null);
        }
        return null;
    }

    public final void b(@NotNull String str) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor remove;
        SharedPreferences.Editor remove2;
        c.f17176a.a("PushMessagePreferences", "cleanUp: Cleaning up PushMessage preferences.");
        d(str);
        SharedPreferences sharedPreferences = f17409b;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (remove = edit.remove("is_push_notification_clicked")) != null && (remove2 = remove.remove("clicked_notification_id")) != null) {
            remove2.apply();
        }
    }

    public final void c() {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor clear;
        c.f17176a.a("PushMessagePreferences", "clearAll: Clearing all data of PushMessage preferences");
        SharedPreferences sharedPreferences = f17409b;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (clear = edit.clear()) != null) {
            clear.apply();
        }
    }

    public final void e(@NotNull String str, @NotNull String str2) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor remove;
        SharedPreferences.Editor remove2;
        SharedPreferences.Editor remove3;
        SharedPreferences.Editor remove4;
        SharedPreferences.Editor remove5;
        SharedPreferences.Editor remove6;
        SharedPreferences.Editor remove7;
        SharedPreferences.Editor remove8;
        SharedPreferences.Editor remove9;
        SharedPreferences.Editor remove10;
        SharedPreferences.Editor remove11;
        SharedPreferences.Editor remove12;
        SharedPreferences.Editor remove13;
        SharedPreferences.Editor remove14;
        SharedPreferences.Editor remove15;
        c cVar = c.f17176a;
        cVar.a("PushMessagePreferences", "clearPushMessage: Clearing PushMessage with id: " + str2 + " from preferences");
        SharedPreferences sharedPreferences = f17409b;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (remove = edit.remove(f(str, str2, TtmlNode.ATTR_ID))) != null && (remove2 = remove.remove(f(str, str2, "time_created"))) != null && (remove3 = remove2.remove(f(str, str2, Constants.MessagePayloadKeys.COLLAPSE_KEY))) != null && (remove4 = remove3.remove(f(str, str2, "conversationId"))) != null && (remove5 = remove4.remove(f(str, str2, WebComponentsConstants.StarsWebConstants.MESSAGE))) != null && (remove6 = remove5.remove(f(str, str2, "title"))) != null && (remove7 = remove6.remove(f(str, str2, "agentName"))) != null && (remove8 = remove7.remove(f(str, str2, "agentPid"))) != null && (remove9 = remove8.remove(f(str, str2, "transactionId"))) != null && (remove10 = remove9.remove(f(str, str2, DataLayer.EVENT_KEY))) != null && (remove11 = remove10.remove(f(str, str2, "backendService"))) != null && (remove12 = remove11.remove(f(str, str2, "leEngagementId"))) != null && (remove13 = remove12.remove(f(str, str2, "leCampaignId"))) != null && (remove14 = remove13.remove(f(str, str2, "isOutboundCampaign"))) != null && (remove15 = remove14.remove(f(str, str2, "lookBackPeriod"))) != null) {
            remove15.apply();
        }
    }

    public final f h(@NotNull String str, @NotNull String str2) {
        String str3;
        boolean z10;
        String str4;
        String str5;
        String str6;
        Long l10;
        String str7;
        String str8;
        Long l11;
        String str9;
        String str10;
        String str11;
        String str12;
        Boolean bool;
        String str13;
        String str14 = null;
        if (f17409b == null) {
            c.f17176a.d("PushMessagePreferences", r7.a.ERR_00000151, "getCachedPushMessage: PushMessage preferences is not initialized");
            return null;
        }
        m mVar = m.VERSION_1;
        SharedPreferences sharedPreferences = f17409b;
        if (sharedPreferences != null) {
            str3 = sharedPreferences.getString(f(str2, str, WebComponentsConstants.StarsWebConstants.MESSAGE), "");
        } else {
            str3 = null;
        }
        String a10 = e.a(mVar, str3);
        if (a10 == null || a10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return null;
        }
        SharedPreferences sharedPreferences2 = f17409b;
        if (sharedPreferences2 != null) {
            str4 = sharedPreferences2.getString(f(str2, str, "agentName"), "");
        } else {
            str4 = null;
        }
        f fVar = new f(str2, e.a(mVar, str4), a10);
        SharedPreferences sharedPreferences3 = f17409b;
        if (sharedPreferences3 != null) {
            str5 = sharedPreferences3.getString(f(str2, str, "backendService"), "");
        } else {
            str5 = null;
        }
        fVar.q(e.a(mVar, str5));
        SharedPreferences sharedPreferences4 = f17409b;
        if (sharedPreferences4 != null) {
            str6 = sharedPreferences4.getString(f(str2, str, TtmlNode.ATTR_ID), "");
        } else {
            str6 = null;
        }
        fVar.y(e.a(mVar, str6));
        SharedPreferences sharedPreferences5 = f17409b;
        if (sharedPreferences5 != null) {
            l10 = Long.valueOf(sharedPreferences5.getLong(f(str2, str, "time_created"), 0));
        } else {
            l10 = null;
        }
        fVar.z(l10);
        SharedPreferences sharedPreferences6 = f17409b;
        if (sharedPreferences6 != null) {
            str7 = sharedPreferences6.getString(f(str2, str, Constants.MessagePayloadKeys.COLLAPSE_KEY), "");
        } else {
            str7 = null;
        }
        fVar.s(e.a(mVar, str7));
        SharedPreferences sharedPreferences7 = f17409b;
        if (sharedPreferences7 != null) {
            str8 = sharedPreferences7.getString(f(str2, str, "conversationId"), "");
        } else {
            str8 = null;
        }
        fVar.t(e.a(mVar, str8));
        SharedPreferences sharedPreferences8 = f17409b;
        if (sharedPreferences8 != null) {
            l11 = Long.valueOf(sharedPreferences8.getLong(f(str2, str, "lookBackPeriod"), -1));
        } else {
            l11 = null;
        }
        fVar.v(l11);
        SharedPreferences sharedPreferences9 = f17409b;
        if (sharedPreferences9 != null) {
            str9 = sharedPreferences9.getString(f(str2, str, "agentPid"), "");
        } else {
            str9 = null;
        }
        fVar.p(e.a(mVar, str9));
        SharedPreferences sharedPreferences10 = f17409b;
        if (sharedPreferences10 != null) {
            str10 = sharedPreferences10.getString(f(str2, str, "transactionId"), "");
        } else {
            str10 = null;
        }
        fVar.B(e.a(mVar, str10));
        SharedPreferences sharedPreferences11 = f17409b;
        if (sharedPreferences11 != null) {
            str11 = sharedPreferences11.getString(f(str2, str, "leCampaignId"), "");
        } else {
            str11 = null;
        }
        String a11 = e.a(mVar, str11);
        SharedPreferences sharedPreferences12 = f17409b;
        if (sharedPreferences12 != null) {
            str12 = sharedPreferences12.getString(f(str2, str, "leEngagementId"), "");
        } else {
            str12 = null;
        }
        String a12 = e.a(mVar, str12);
        SharedPreferences sharedPreferences13 = f17409b;
        if (sharedPreferences13 != null) {
            bool = Boolean.valueOf(sharedPreferences13.getBoolean(f(str2, str, "isOutboundCampaign"), false));
        } else {
            bool = null;
        }
        fVar.r(new com.liveperson.infra.b(Long.valueOf(Long.parseLong(a11)), Long.valueOf(Long.parseLong(a12)), bool.booleanValue()));
        SharedPreferences sharedPreferences14 = f17409b;
        if (sharedPreferences14 != null) {
            str13 = sharedPreferences14.getString(f(str2, str, "title"), "");
        } else {
            str13 = null;
        }
        fVar.A(e.a(mVar, str13));
        SharedPreferences sharedPreferences15 = f17409b;
        if (sharedPreferences15 != null) {
            str14 = sharedPreferences15.getString(f(str2, str, DataLayer.EVENT_KEY), "");
        }
        fVar.x(e.a(mVar, str14));
        return fVar;
    }

    @NotNull
    public final String i(String str, @NotNull String str2) {
        m mVar = m.VERSION_1;
        SharedPreferences sharedPreferences = f17409b;
        String str3 = null;
        if (sharedPreferences != null) {
            if (str != null) {
                str3 = f17408a.f(str2, str, WebComponentsConstants.StarsWebConstants.MESSAGE);
            }
            str3 = sharedPreferences.getString(str3, "");
        }
        return e.a(mVar, str3);
    }

    public final String j() {
        String string;
        SharedPreferences sharedPreferences = f17409b;
        String str = "";
        if (!(sharedPreferences == null || (string = sharedPreferences.getString("clicked_notification_id", str)) == null)) {
            str = string;
        }
        c cVar = c.f17176a;
        cVar.a("PushMessagePreferences", "getClickedNotificationId: Clicked notification id: " + cVar.m(str));
        return str;
    }

    public final String k(@NotNull String str) {
        Sequence V;
        Sequence C;
        Sequence s10;
        Object obj;
        Set<String> g10 = g();
        if (g10 == null || (V = z.V(g10)) == null || (C = q.C(V, new a(str))) == null || (s10 = q.s(C, b.f17411l)) == null) {
            return null;
        }
        Iterator it = s10.iterator();
        if (!it.hasNext()) {
            obj = null;
        } else {
            obj = it.next();
            if (it.hasNext()) {
                Long l10 = ((f) obj).l();
                do {
                    Object next = it.next();
                    Long l11 = ((f) next).l();
                    if (l10.compareTo(l11) < 0) {
                        obj = next;
                        l10 = l11;
                    }
                } while (it.hasNext());
            }
        }
        f fVar = (f) obj;
        if (fVar != null) {
            return fVar.k();
        }
        return null;
    }

    @NotNull
    public final String l() {
        SharedPreferences sharedPreferences = f17409b;
        String string = sharedPreferences != null ? sharedPreferences.getString("key_push_type", "") : null;
        return string == null ? "" : string;
    }

    public final String m(String str, @NotNull String str2) {
        String str3;
        m mVar = m.VERSION_1;
        SharedPreferences sharedPreferences = f17409b;
        String str4 = null;
        if (sharedPreferences != null) {
            if (str != null) {
                str3 = f17408a.f(str2, str, "transactionId");
            } else {
                str3 = null;
            }
            str4 = sharedPreferences.getString(str3, (String) null);
        }
        return e.a(mVar, str4);
    }

    public final void n(@NotNull Context context) {
        if (f17409b == null) {
            f17409b = context.getSharedPreferences("lp_push_message_shared_pref", 0);
        }
    }

    public final boolean o() {
        SharedPreferences sharedPreferences = f17409b;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean("is_push_notification_clicked", false);
        }
        return false;
    }

    public final void p(@NotNull String str, @NotNull f fVar) {
        SharedPreferences.Editor editor;
        SharedPreferences sharedPreferences = f17409b;
        if (sharedPreferences == null) {
            c.f17176a.d("PushMessagePreferences", r7.a.ERR_00000151, "setCachedPushMessage: PushMessage preferences is not initialized");
            return;
        }
        if (sharedPreferences != null) {
            editor = sharedPreferences.edit();
        } else {
            editor = null;
        }
        String k10 = fVar.k();
        if (editor != null) {
            editor.putString(f(str, k10, TtmlNode.ATTR_ID), e.b(m.VERSION_1, k10));
        }
        if (editor != null) {
            editor.putLong(f(str, k10, "time_created"), fVar.l().longValue());
        }
        if (editor != null) {
            editor.putString(f(str, k10, Constants.MessagePayloadKeys.COLLAPSE_KEY), e.b(m.VERSION_1, fVar.d()));
        }
        if (editor != null) {
            editor.putString(f(str, k10, "conversationId"), e.b(m.VERSION_1, fVar.e()));
        }
        if (editor != null) {
            editor.putString(f(str, k10, WebComponentsConstants.StarsWebConstants.MESSAGE), e.b(m.VERSION_1, fVar.i()));
        }
        if (editor != null) {
            editor.putString(f(str, k10, "backendService"), e.b(m.VERSION_1, fVar.b()));
        }
        if (editor != null) {
            editor.putString(f(str, k10, "agentName"), e.b(m.VERSION_1, fVar.g()));
        }
        if (editor != null) {
            editor.putString(f(str, k10, "agentPid"), e.b(m.VERSION_1, fVar.a()));
        }
        if (editor != null) {
            editor.putString(f(str, k10, "transactionId"), e.b(m.VERSION_1, fVar.n()));
        }
        if (editor != null) {
            editor.putString(f(str, k10, "title"), e.b(m.VERSION_1, fVar.m()));
        }
        if (editor != null) {
            editor.putString(f(str, k10, DataLayer.EVENT_KEY), e.b(m.VERSION_1, fVar.j()));
        }
        if (fVar.c() != null) {
            if (editor != null) {
                editor.putString(f(str, k10, "leEngagementId"), e.b(m.VERSION_1, String.valueOf(fVar.c().c())));
            }
            if (editor != null) {
                editor.putString(f(str, k10, "leCampaignId"), e.b(m.VERSION_1, String.valueOf(fVar.c().a())));
            }
            if (editor != null) {
                editor.putBoolean(f(str, k10, "isOutboundCampaign"), fVar.c().f());
            }
            if (editor != null) {
                editor.putLong(f(str, k10, "lookBackPeriod"), fVar.h().longValue());
            }
        }
        if (editor != null) {
            editor.apply();
        }
        a(k10, str);
    }

    public final void q(@NotNull String str) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        SharedPreferences sharedPreferences = f17409b;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (putString = edit.putString("key_push_type", str)) != null) {
            putString.apply();
        }
    }
}
