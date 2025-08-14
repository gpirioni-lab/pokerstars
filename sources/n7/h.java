package n7;

import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0004J\b\u0010\u000b\u001a\u00020\nH\u0016R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Ln7/h;", "", "Ln7/b;", "audioPlayable", "", "a", "b", "c", "e", "d", "", "toString", "", "Ljava/util/Set;", "getMCurrentlyPlayingList", "()Ljava/util/Set;", "mCurrentlyPlayingList", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class h {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f17132b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Set<b> f17133a = new HashSet();

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Ln7/h$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void a(b bVar) {
        c cVar = c.f17176a;
        cVar.a("PlayingAudioManager", "addPlaying: adding " + bVar);
        this.f17133a.add(bVar);
        cVar.a("PlayingAudioManager", toString());
    }

    public final void b(@NotNull b bVar) {
        c cVar = c.f17176a;
        cVar.a("PlayingAudioManager", "addPlayingAndStopOthers: adding " + bVar);
        d();
        a(bVar);
    }

    public final void c(@NotNull b bVar) {
        c cVar = c.f17176a;
        cVar.a("PlayingAudioManager", "removePlaying: removing " + bVar);
        this.f17133a.remove(bVar);
        cVar.a("PlayingAudioManager", toString());
    }

    public final void d() {
        for (b e10 : this.f17133a) {
            e(e10);
        }
        c.f17176a.a("PlayingAudioManager", toString());
    }

    public final void e(@NotNull b bVar) {
        c cVar = c.f17176a;
        cVar.a("PlayingAudioManager", "stopPlaying: stopping and removing " + bVar);
        bVar.i();
        c(bVar);
    }

    @NotNull
    public String toString() {
        return "Currently in list " + this.f17133a.size() + " items. " + this.f17133a;
    }
}
