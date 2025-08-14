package za;

import f7.h;
import gb.b0;
import lb.b;
import x8.o;

public class c implements com.liveperson.infra.c {

    /* renamed from: a  reason: collision with root package name */
    private final b0 f28926a;

    /* renamed from: b  reason: collision with root package name */
    private h f28927b;

    /* renamed from: c  reason: collision with root package name */
    private String f28928c;

    /* renamed from: d  reason: collision with root package name */
    private String f28929d;

    public c(b0 b0Var, String str, String str2, h hVar) {
        this.f28926a = b0Var;
        this.f28929d = str;
        this.f28928c = str2;
        this.f28927b = hVar;
    }

    public void execute() {
        if (!this.f28926a.O0(this.f28929d)) {
            u7.c.f17176a.p("ChangeConversationTTRCommand", "No open conversation found. aborting changing ttr type command");
            return;
        }
        o.c().j(new b(this.f28928c, this.f28926a.B0(this.f28929d).c(), this.f28927b, 0));
    }
}
