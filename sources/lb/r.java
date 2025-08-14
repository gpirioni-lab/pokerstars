package lb;

import b7.b;
import b7.q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00052\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B+\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0014J\b\u0010\u0005\u001a\u00020\u0003H\u0014J\u0014\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0006H\u0014R\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Llb/r;", "Lb7/b;", "Lb7/q$a;", "", "e", "g", "Lx8/a;", "h", "d", "Ljava/lang/String;", "getConversationId", "()Ljava/lang/String;", "conversationId", "getDialogId", "dialogId", "", "f", "Ljava/lang/Integer;", "fromSeq", "socketUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "a", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class r extends b<q.a, r> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f26572g = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f26573d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f26574e;

    /* renamed from: f  reason: collision with root package name */
    private final Integer f26575f;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Llb/r$a;", "", "", "SUBSCRIBE_MESSAGING_EVENTS_TYPE", "Ljava/lang/String;", "TAG", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public r(@NotNull String str, @NotNull String str2, @NotNull String str3, Integer num) {
        super(str);
        this.f26573d = str2;
        this.f26574e = str3;
        this.f26575f = num;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String e() {
        return new q(this.f26573d, this.f26574e, this.f26575f).c(f());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String g() {
        return "ms.SubscribeMessagingEvents";
    }

    /* access modifiers changed from: protected */
    @NotNull
    public x8.a<q.a, r> h() {
        return new s(this.f26574e);
    }
}
