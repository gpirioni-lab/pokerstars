package fj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import fj.f;
import fj.g;
import fj.h;
import ij.b;
import io.noties.markwon.html.jsoup.parser.c;
import io.noties.markwon.html.jsoup.parser.d;
import io.noties.markwon.html.jsoup.parser.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class i extends h {
    @VisibleForTesting

    /* renamed from: g  reason: collision with root package name */
    static final Set<String> f38434g = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY, "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", CmcdHeadersFactory.OBJECT_TYPE_INIT_SEGMENT, "img", "input", "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", TtmlNode.TAG_SPAN, "strong", "sub", "sup", "textarea", "time", TtmlNode.TAG_TT, "var"})));

    /* renamed from: h  reason: collision with root package name */
    private static final Set<String> f38435h = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"area", "base", "br", "col", "embed", "hr", "img", "input", "keygen", "link", "meta", "param", "source", "track", "wbr"})));

    /* renamed from: i  reason: collision with root package name */
    private static final Set<String> f38436i = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"address", "article", "aside", "blockquote", "canvas", "dd", TtmlNode.TAG_DIV, "dl", "dt", "fieldset", "figcaption", "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav", "noscript", "ol", "output", TtmlNode.TAG_P, "pre", "section", "table", "tfoot", "ul", "video"})));

    /* renamed from: a  reason: collision with root package name */
    private final d f38437a;

    /* renamed from: b  reason: collision with root package name */
    private final n f38438b;

    /* renamed from: c  reason: collision with root package name */
    private final List<g.b> f38439c = new ArrayList(0);

    /* renamed from: d  reason: collision with root package name */
    private g.a f38440d = g.a.i();

    /* renamed from: e  reason: collision with root package name */
    private boolean f38441e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f38442f;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f38443a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                io.noties.markwon.html.jsoup.parser.d$i[] r0 = io.noties.markwon.html.jsoup.parser.d.i.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f38443a = r0
                io.noties.markwon.html.jsoup.parser.d$i r1 = io.noties.markwon.html.jsoup.parser.d.i.StartTag     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f38443a     // Catch:{ NoSuchFieldError -> 0x001d }
                io.noties.markwon.html.jsoup.parser.d$i r1 = io.noties.markwon.html.jsoup.parser.d.i.EndTag     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f38443a     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.noties.markwon.html.jsoup.parser.d$i r1 = io.noties.markwon.html.jsoup.parser.d.i.Character     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: fj.i.a.<clinit>():void");
        }
    }

    i(@NonNull d dVar, @NonNull n nVar) {
        this.f38437a = dVar;
        this.f38438b = nVar;
    }

    @NonNull
    public static i g(@NonNull d dVar) {
        return new i(dVar, n.b());
    }

    protected static <T extends Appendable & CharSequence> void h(@NonNull T t10) {
        CharSequence charSequence = (CharSequence) t10;
        int length = charSequence.length();
        if (length > 0 && 10 != charSequence.charAt(length - 1)) {
            a.a(t10, 10);
        }
    }

    @NonNull
    protected static Map<String, String> j(@NonNull d.g gVar) {
        b bVar = gVar.f38900j;
        int size = bVar.size();
        if (size <= 0) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap(size);
        Iterator<ij.a> it = bVar.iterator();
        while (it.hasNext()) {
            ij.a next = it.next();
            hashMap.put(next.getKey().toLowerCase(Locale.US), next.getValue());
        }
        return Collections.unmodifiableMap(hashMap);
    }

    protected static boolean m(@NonNull String str) {
        return f38436i.contains(str);
    }

    protected static <T extends Appendable & CharSequence> boolean n(@NonNull T t10, @NonNull g gVar) {
        return gVar.f38429b == ((CharSequence) t10).length();
    }

    protected static boolean o(@NonNull String str) {
        return f38434g.contains(str);
    }

    protected static boolean p(@NonNull String str) {
        return f38435h.contains(str);
    }

    public void a(int i10, @NonNull h.a<f.a> aVar) {
        g.a aVar2 = this.f38440d;
        while (true) {
            g.a aVar3 = aVar2.f38432e;
            if (aVar3 == null) {
                break;
            }
            aVar2 = aVar3;
        }
        if (i10 > -1) {
            aVar2.g(i10);
        }
        List<f.a> e10 = aVar2.e();
        if (e10.size() > 0) {
            aVar.a(e10);
        } else {
            aVar.a(Collections.emptyList());
        }
        this.f38440d = g.a.i();
    }

    public void b(int i10, @NonNull h.a<f.b> aVar) {
        if (this.f38439c.size() > 0) {
            if (i10 > -1) {
                for (g.b g10 : this.f38439c) {
                    g10.g(i10);
                }
            }
            aVar.a(Collections.unmodifiableList(this.f38439c));
            this.f38439c.clear();
            return;
        }
        aVar.a(Collections.emptyList());
    }

    public <T extends Appendable & CharSequence> void c(@NonNull T t10, @NonNull String str) {
        e eVar = new e(new io.noties.markwon.html.jsoup.parser.a(str), c.c());
        while (true) {
            d t11 = eVar.t();
            d.i iVar = t11.f38883a;
            if (d.i.EOF != iVar) {
                int i10 = a.f38443a[iVar.ordinal()];
                if (i10 == 1) {
                    d.g gVar = (d.g) t11;
                    if (o(gVar.f38893c)) {
                        u(t10, gVar);
                    } else {
                        r(t10, gVar);
                    }
                } else if (i10 == 2) {
                    d.f fVar = (d.f) t11;
                    if (o(fVar.f38893c)) {
                        t(t10, fVar);
                    } else {
                        q(t10, fVar);
                    }
                } else if (i10 == 3) {
                    s(t10, (d.b) t11);
                }
                t11.a();
            } else {
                return;
            }
        }
    }

    public void d() {
        this.f38439c.clear();
        this.f38440d = g.a.i();
    }

    /* access modifiers changed from: protected */
    public void e(@NonNull g.a aVar, @NonNull g.a aVar2) {
        List list = aVar.f38433f;
        if (list == null) {
            list = new ArrayList(2);
            aVar.f38433f = list;
        }
        list.add(aVar2);
    }

    /* access modifiers changed from: protected */
    public <T extends Appendable & CharSequence> void f(@NonNull T t10, @NonNull g gVar) {
        String a10 = this.f38437a.a(gVar);
        if (a10 != null) {
            a.b(t10, a10);
        }
    }

    /* access modifiers changed from: protected */
    public <T extends Appendable & CharSequence> void i(@NonNull T t10) {
        if (this.f38442f) {
            h(t10);
            this.f38442f = false;
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public g.a k(@NonNull String str) {
        g.a aVar = this.f38440d;
        while (aVar != null && !str.equals(aVar.f38428a) && !aVar.isClosed()) {
            aVar = aVar.f38432e;
        }
        return aVar;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public g.b l(@NonNull String str) {
        int size = this.f38439c.size();
        while (true) {
            size--;
            if (size <= -1) {
                return null;
            }
            g.b bVar = this.f38439c.get(size);
            if (str.equals(bVar.f38428a) && bVar.f38431d < 0) {
                return bVar;
            }
        }
    }

    /* access modifiers changed from: protected */
    public <T extends Appendable & CharSequence> void q(@NonNull T t10, @NonNull d.f fVar) {
        String str = fVar.f38893c;
        g.a k10 = k(str);
        if (k10 != null) {
            if ("pre".equals(str)) {
                this.f38441e = false;
            }
            if (n(t10, k10)) {
                f(t10, k10);
            }
            k10.g(((CharSequence) t10).length());
            if (!k10.f()) {
                this.f38442f = m(k10.f38428a);
            }
            if (TtmlNode.TAG_P.equals(str)) {
                a.a(t10, 10);
            }
            this.f38440d = k10.f38432e;
        }
    }

    /* access modifiers changed from: protected */
    public <T extends Appendable & CharSequence> void r(@NonNull T t10, @NonNull d.g gVar) {
        boolean z10;
        String str = gVar.f38893c;
        if (TtmlNode.TAG_P.equals(this.f38440d.f38428a)) {
            this.f38440d.g(((CharSequence) t10).length());
            a.a(t10, 10);
            this.f38440d = this.f38440d.f38432e;
        } else if ("li".equals(str) && "li".equals(this.f38440d.f38428a)) {
            this.f38440d.g(((CharSequence) t10).length());
            this.f38440d = this.f38440d.f38432e;
        }
        if (m(str)) {
            this.f38441e = "pre".equals(str);
            h(t10);
        } else {
            i(t10);
        }
        CharSequence charSequence = (CharSequence) t10;
        g.a h10 = g.a.h(str, charSequence.length(), j(gVar), this.f38440d);
        if (p(str) || gVar.f38899i) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            String a10 = this.f38437a.a(h10);
            if (a10 != null && a10.length() > 0) {
                a.b(t10, a10);
            }
            h10.g(charSequence.length());
        }
        e(h10.f38432e, h10);
        if (!z10) {
            this.f38440d = h10;
        }
    }

    /* access modifiers changed from: protected */
    public <T extends Appendable & CharSequence> void s(@NonNull T t10, @NonNull d.b bVar) {
        if (this.f38441e) {
            a.b(t10, bVar.d());
            return;
        }
        i(t10);
        this.f38438b.a(t10, bVar.d());
    }

    /* access modifiers changed from: protected */
    public <T extends Appendable & CharSequence> void t(@NonNull T t10, @NonNull d.f fVar) {
        g.b l10 = l(fVar.f38893c);
        if (l10 != null) {
            if (n(t10, l10)) {
                f(t10, l10);
            }
            l10.g(((CharSequence) t10).length());
        }
    }

    /* access modifiers changed from: protected */
    public <T extends Appendable & CharSequence> void u(@NonNull T t10, @NonNull d.g gVar) {
        String str = gVar.f38893c;
        CharSequence charSequence = (CharSequence) t10;
        g.b bVar = new g.b(str, charSequence.length(), j(gVar));
        i(t10);
        if (p(str) || gVar.f38899i) {
            String a10 = this.f38437a.a(bVar);
            if (a10 != null && a10.length() > 0) {
                a.b(t10, a10);
            }
            bVar.g(charSequence.length());
        }
        this.f38439c.add(bVar);
    }
}
