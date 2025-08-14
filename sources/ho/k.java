package ho;

import java.util.regex.Pattern;
import ko.u;
import mo.c;
import mo.f;
import mo.g;
import mo.h;

public class k extends mo.a {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final Pattern[][] f41878e = {new Pattern[]{null, null}, new Pattern[]{Pattern.compile("^<(?:script|pre|style)(?:\\s|>|$)", 2), Pattern.compile("</(?:script|pre|style)>", 2)}, new Pattern[]{Pattern.compile("^<!--"), Pattern.compile("-->")}, new Pattern[]{Pattern.compile("^<[?]"), Pattern.compile("\\?>")}, new Pattern[]{Pattern.compile("^<![A-Z]"), Pattern.compile(">")}, new Pattern[]{Pattern.compile("^<!\\[CDATA\\["), Pattern.compile("\\]\\]>")}, new Pattern[]{Pattern.compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|section|source|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2), null}, new Pattern[]{Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>])\\s*$", 2), null}};

    /* renamed from: a  reason: collision with root package name */
    private final ko.k f41879a;

    /* renamed from: b  reason: collision with root package name */
    private final Pattern f41880b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f41881c;

    /* renamed from: d  reason: collision with root package name */
    private a f41882d;

    public static class b extends mo.b {
        public f a(h hVar, g gVar) {
            int e10 = hVar.e();
            CharSequence b10 = hVar.b();
            if (hVar.d() < 4 && b10.charAt(e10) == '<') {
                for (int i10 = 1; i10 <= 7; i10++) {
                    if (i10 != 7 || !(gVar.b().e() instanceof u)) {
                        Pattern pattern = k.f41878e[i10][0];
                        Pattern pattern2 = k.f41878e[i10][1];
                        if (pattern.matcher(b10.subSequence(e10, b10.length())).find()) {
                            return f.d(new k(pattern2)).b(hVar.getIndex());
                        }
                    }
                }
            }
            return f.c();
        }
    }

    public c b(h hVar) {
        if (this.f41881c) {
            return c.d();
        }
        if (!hVar.a() || this.f41880b != null) {
            return c.b(hVar.getIndex());
        }
        return c.d();
    }

    public ko.a e() {
        return this.f41879a;
    }

    public void f(CharSequence charSequence) {
        this.f41882d.a(charSequence);
        Pattern pattern = this.f41880b;
        if (pattern != null && pattern.matcher(charSequence).find()) {
            this.f41881c = true;
        }
    }

    public void g() {
        this.f41879a.o(this.f41882d.b());
        this.f41882d = null;
    }

    private k(Pattern pattern) {
        this.f41879a = new ko.k();
        this.f41881c = false;
        this.f41882d = new a();
        this.f41880b = pattern;
    }
}
