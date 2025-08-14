package sb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lsb/a;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "Lsb/b;", "a", "Lsb/b;", "listener", "<init>", "(Lsb/b;)V", "b", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class a extends BroadcastReceiver {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final C0424a f28101b = new C0424a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f28102a;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J'\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007J\u001c\u0010\u0011\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0012\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0018"}, d2 = {"Lsb/a$a;", "", "", "brandId", "Landroid/content/IntentFilter;", "b", "Landroid/content/Context;", "action", "key", "", "d", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Lsb/b;", "listener", "Landroid/content/BroadcastReceiver;", "a", "context", "c", "ACTION_WELCOME_MESSAGE_CHANGED", "Ljava/lang/String;", "ACTION_WELCOME_MESSAGE_RESPONSE", "KEY_CHANGED_VALUE_NAME", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: sb.a$a  reason: collision with other inner class name */
    public static final class C0424a {
        private C0424a() {
        }

        public /* synthetic */ C0424a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final IntentFilter b(String str) {
            IntentFilter intentFilter = new IntentFilter("welcome.message.response" + str);
            intentFilter.addAction("action.welcome.message.changed");
            return intentFilter;
        }

        public static /* synthetic */ void e(C0424a aVar, Context context, String str, String str2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            aVar.d(context, str, str2);
        }

        @NotNull
        public final BroadcastReceiver a(@NotNull b bVar) {
            return new a(bVar, (DefaultConstructorMarker) null);
        }

        public final void c(@NotNull BroadcastReceiver broadcastReceiver, @NotNull Context context, @NotNull String str) {
            if (Build.VERSION.SDK_INT >= 26) {
                Intent unused = context.registerReceiver(broadcastReceiver, b(str), 4);
            } else {
                context.registerReceiver(broadcastReceiver, b(str));
            }
        }

        public final void d(@NotNull Context context, @NotNull String str, String str2) {
            Intent intent = new Intent(str).setPackage(context.getPackageName());
            if (str2 != null) {
                intent.putExtra("value", str2);
            }
            context.sendBroadcast(intent);
        }
    }

    private a(b bVar) {
        this.f28102a = bVar;
    }

    public /* synthetic */ a(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @NotNull
    public static final BroadcastReceiver a(@NotNull b bVar) {
        return f28101b.a(bVar);
    }

    public static final void b(@NotNull BroadcastReceiver broadcastReceiver, @NotNull Context context, @NotNull String str) {
        f28101b.c(broadcastReceiver, context, str);
    }

    public void onReceive(Context context, Intent intent) {
        String action;
        if (intent != null && (action = intent.getAction()) != null) {
            this.f28102a.r(action);
        }
    }
}
