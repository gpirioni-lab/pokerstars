package wf;

import com.pokerstars.mf.a1;
import com.pokerstars.mf.j4;
import com.pokerstars.mpsrv.ChallengeQuestion;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.Regulator;
import com.pokerstars.mpsrv.VectorChallengeQuestion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class v {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final v f40767a = new v();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static List<d> f40768b = r.j();

    /* renamed from: c  reason: collision with root package name */
    private static d f40769c;

    /* renamed from: d  reason: collision with root package name */
    private static d f40770d;

    /* renamed from: e  reason: collision with root package name */
    private static Regulator.Listener f40771e;

    public static final class a extends Regulator.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f40772a;

        a(a1 a1Var) {
            this.f40772a = a1Var;
        }

        public void onGetAvailableChallengeQuestions(long j10, VectorChallengeQuestion vectorChallengeQuestion) {
            List list;
            super.onGetAvailableChallengeQuestions(j10, vectorChallengeQuestion);
            v vVar = v.f40767a;
            if (vectorChallengeQuestion != null) {
                list = new ArrayList(s.u(vectorChallengeQuestion, 10));
                Iterator it = vectorChallengeQuestion.iterator();
                while (it.hasNext()) {
                    ChallengeQuestion challengeQuestion = (ChallengeQuestion) it.next();
                    list.add(new d(challengeQuestion.getId(), challengeQuestion.getQuestion()));
                }
            } else {
                list = r.j();
            }
            vVar.j(list);
            a1 a1Var = this.f40772a;
            v vVar2 = v.f40767a;
            a1Var.a((Object) null, vVar2.e(), (Error) null);
            vVar2.c();
        }

        public void onGetAvailableChallengeQuestionsError(@NotNull Error error) {
            super.onGetAvailableChallengeQuestionsError(error);
            v vVar = v.f40767a;
            vVar.j(r.j());
            this.f40772a.a((Object) null, (Object) null, (Error) null);
            vVar.c();
        }
    }

    private v() {
    }

    private final void b(a1 a1Var) {
        f40771e = new a(a1Var);
    }

    /* access modifiers changed from: private */
    public final void c() {
        Regulator.Listener listener = f40771e;
        if (listener != null) {
            listener.delete();
        }
        f40771e = null;
    }

    public final d d(Long l10) {
        T t10;
        boolean z10;
        Iterator<T> it = f40768b.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            long a10 = ((d) t10).a();
            if (l10 != null && a10 == l10.longValue()) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        return (d) t10;
    }

    @NotNull
    public final List<d> e() {
        return f40768b;
    }

    public final d f() {
        return f40769c;
    }

    public final d g() {
        return f40770d;
    }

    public final void h(@NotNull a1 a1Var) {
        if (j4.f31247a.L()) {
            b(a1Var);
            Regulator.getAvailableChallengeQuestions();
            return;
        }
        a1Var.a((Object) null, (Object) null, (Error) null);
    }

    public final void i() {
        f40769c = null;
        f40770d = null;
    }

    public final void j(@NotNull List<d> list) {
        f40768b = list;
    }

    public final void k(d dVar) {
        f40769c = dVar;
    }

    public final void l(d dVar) {
        f40770d = dVar;
    }
}
