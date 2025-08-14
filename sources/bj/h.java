package bj;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.e;
import java.util.List;
import ko.s;
import lo.d;

class h extends e {

    /* renamed from: a  reason: collision with root package name */
    private final TextView.BufferType f29289a;

    /* renamed from: b  reason: collision with root package name */
    private final d f29290b;

    /* renamed from: c  reason: collision with root package name */
    private final m f29291c;

    /* renamed from: d  reason: collision with root package name */
    private final g f29292d;

    /* renamed from: e  reason: collision with root package name */
    private final List<i> f29293e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final e.b f29294f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f29295g;

    h(@NonNull TextView.BufferType bufferType, @Nullable e.b bVar, @NonNull d dVar, @NonNull m mVar, @NonNull g gVar, @NonNull List<i> list, boolean z10) {
        this.f29289a = bufferType;
        this.f29294f = bVar;
        this.f29290b = dVar;
        this.f29291c = mVar;
        this.f29292d = gVar;
        this.f29293e = list;
        this.f29295g = z10;
    }

    @NonNull
    public Spanned b(@NonNull String str) {
        Spanned d10 = d(c(str));
        if (!TextUtils.isEmpty(d10) || !this.f29295g || TextUtils.isEmpty(str)) {
            return d10;
        }
        return new SpannableStringBuilder(str);
    }

    @NonNull
    public s c(@NonNull String str) {
        for (i processMarkdown : this.f29293e) {
            str = processMarkdown.processMarkdown(str);
        }
        return this.f29290b.b(str);
    }

    @NonNull
    public Spanned d(@NonNull s sVar) {
        for (i beforeRender : this.f29293e) {
            beforeRender.beforeRender(sVar);
        }
        l a10 = this.f29291c.a();
        sVar.a(a10);
        for (i afterRender : this.f29293e) {
            afterRender.afterRender(sVar, a10);
        }
        return a10.builder().l();
    }
}
