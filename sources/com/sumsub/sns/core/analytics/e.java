package com.sumsub.sns.core.analytics;

import com.sumsub.sns.core.data.model.SNSTrackEvents;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0001\fB\u0011\b\u0000\u0012\u0006\u0010+\u001a\u00020)¢\u0006\u0004\b1\u00102J\b\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u00072\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dH\u0016J;\u0010\f\u001a\u00020\u00072*\u0010#\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\"0!\"\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\"H\u0016¢\u0006\u0004\b\f\u0010$J\b\u0010%\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0016R\u0014\u0010+\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010.R$\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u00100¨\u00063"}, d2 = {"Lcom/sumsub/sns/core/analytics/e;", "Lcom/sumsub/sns/core/analytics/h;", "Lcom/sumsub/sns/core/analytics/n;", "Lcom/sumsub/sns/core/analytics/i;", "Lcom/sumsub/sns/core/analytics/g;", "Lcom/sumsub/sns/core/analytics/a;", "Lcom/sumsub/sns/core/analytics/j;", "Lcom/sumsub/sns/core/analytics/l;", "Lcom/sumsub/sns/core/data/model/SNSTrackEvents;", "o", "Lcom/sumsub/sns/core/analytics/SdkEvent;", "event", "a", "Lcom/sumsub/sns/core/analytics/Screen;", "screen", "Lcom/sumsub/sns/core/analytics/Action;", "action", "b", "Lcom/sumsub/sns/core/analytics/Control;", "control", "d", "e", "n", "f", "c", "k", "i", "l", "j", "", "", "", "payload", "", "Lkotlin/Pair;", "pairs", "([Lkotlin/Pair;)Lcom/sumsub/sns/core/analytics/l;", "g", "", "immediately", "", "", "J", "ts", "", "Lcom/sumsub/sns/core/analytics/m;", "Ljava/util/List;", "eventDescription", "Ljava/util/Map;", "<init>", "(J)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class e implements h, n, i, g, a, j, l {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f33364d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final SimpleDateFormat f33365e;

    /* renamed from: a  reason: collision with root package name */
    private final long f33366a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<m> f33367b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private Map<String, ? extends Object> f33368c;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/core/analytics/e$a;", "", "", "TAG", "Ljava/lang/String;", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/core/analytics/m;", "it", "", "a", "(Lcom/sumsub/sns/core/analytics/m;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function1<m, CharSequence> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f33369a = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull m mVar) {
            return mVar.getText();
        }
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        f33365e = simpleDateFormat;
    }

    public e(long j10) {
        this.f33366a = j10;
    }

    private final SNSTrackEvents o() {
        String str = "msdk:" + z.r0(this.f33367b, ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, b.f33369a, 30, (Object) null);
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        wg.a.a(aVar, "Analytics", str, (Throwable) null, 4, (Object) null);
        Map<String, ? extends Object> map = this.f33368c;
        if (map != null) {
            wg.a.a(aVar, "Analytics", "payload: " + map, (Throwable) null, 4, (Object) null);
        }
        return new SNSTrackEvents(str, f33365e.format(new Date()), this.f33368c);
    }

    @NotNull
    public j a(@NotNull SdkEvent sdkEvent) {
        this.f33367b.add(sdkEvent);
        return this;
    }

    @NotNull
    public i b() {
        return this;
    }

    @NotNull
    public j c() {
        this.f33367b.add(ControlAction.Clicked);
        return this;
    }

    @NotNull
    public j d() {
        this.f33367b.add(NavigationAction.Open);
        return this;
    }

    @NotNull
    public j e() {
        this.f33367b.add(NavigationAction.Appear);
        return this;
    }

    @NotNull
    public j f() {
        this.f33367b.add(NavigationAction.Cancel);
        return this;
    }

    @NotNull
    public l g() {
        return this;
    }

    @NotNull
    public j i() {
        this.f33367b.add(ControlAction.Expanded);
        return this;
    }

    @NotNull
    public j j() {
        this.f33367b.add(ActionState.Completed);
        return this;
    }

    @NotNull
    public j k() {
        this.f33367b.add(ControlAction.Collapsed);
        return this;
    }

    @NotNull
    public j l() {
        this.f33367b.add(ActionState.Failed);
        return this;
    }

    @NotNull
    public j n() {
        this.f33367b.add(NavigationAction.Close);
        return this;
    }

    @NotNull
    public n a(@NotNull Screen screen) {
        this.f33367b.add(Domain.Ui);
        this.f33367b.add(screen);
        return this;
    }

    @NotNull
    public a a(@NotNull Action action) {
        this.f33367b.add(Domain.PrimaryAction);
        this.f33367b.add(action);
        return this;
    }

    @NotNull
    public g a(@NotNull Control control) {
        this.f33367b.add(control);
        return this;
    }

    @NotNull
    public j a() {
        this.f33367b.add(ActionState.Started);
        return this;
    }

    @NotNull
    public l a(@NotNull Map<String, ? extends Object> map) {
        this.f33368c = n0.v(map);
        return this;
    }

    @NotNull
    public l a(@NotNull Pair<String, ? extends Object>... pairArr) {
        this.f33368c = n0.x(pairArr);
        return this;
    }

    public void a(boolean z10) {
        b.f33346a.a(o(), z10);
    }
}
