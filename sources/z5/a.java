package z5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.DefaultLoadControl;
import java.io.InputStream;
import r5.h;
import s5.j;
import y5.g;
import y5.m;
import y5.n;
import y5.o;
import y5.r;

public class a implements n<g, InputStream> {

    /* renamed from: b  reason: collision with root package name */
    public static final r5.g<Integer> f16407b = r5.g.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", Integer.valueOf(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS));
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final m<g, g> f16408a;

    /* renamed from: z5.a$a  reason: collision with other inner class name */
    public static class C0231a implements o<g, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final m<g, g> f16409a = new m<>(500);

        @NonNull
        public n<g, InputStream> b(r rVar) {
            return new a(this.f16409a);
        }
    }

    public a(@Nullable m<g, g> mVar) {
        this.f16408a = mVar;
    }

    /* renamed from: c */
    public n.a<InputStream> b(@NonNull g gVar, int i10, int i11, @NonNull h hVar) {
        m<g, g> mVar = this.f16408a;
        if (mVar != null) {
            g a10 = mVar.a(gVar, 0, 0);
            if (a10 == null) {
                this.f16408a.b(gVar, 0, 0, gVar);
            } else {
                gVar = a10;
            }
        }
        return new n.a<>(gVar, new j(gVar, ((Integer) hVar.c(f16407b)).intValue()));
    }

    /* renamed from: d */
    public boolean a(@NonNull g gVar) {
        return true;
    }
}
