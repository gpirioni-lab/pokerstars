package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.n;
import java.util.ArrayList;
import java.util.Iterator;

public class r extends n {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<n> f7022a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f7023b = true;

    /* renamed from: c  reason: collision with root package name */
    int f7024c;

    /* renamed from: d  reason: collision with root package name */
    boolean f7025d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f7026e = 0;

    class a extends o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f7027a;

        a(n nVar) {
            this.f7027a = nVar;
        }

        public void onTransitionEnd(@NonNull n nVar) {
            this.f7027a.runAnimators();
            nVar.removeListener(this);
        }
    }

    static class b extends o {

        /* renamed from: a  reason: collision with root package name */
        r f7029a;

        b(r rVar) {
            this.f7029a = rVar;
        }

        public void onTransitionEnd(@NonNull n nVar) {
            r rVar = this.f7029a;
            int i10 = rVar.f7024c - 1;
            rVar.f7024c = i10;
            if (i10 == 0) {
                rVar.f7025d = false;
                rVar.end();
            }
            nVar.removeListener(this);
        }

        public void onTransitionStart(@NonNull n nVar) {
            r rVar = this.f7029a;
            if (!rVar.f7025d) {
                rVar.start();
                this.f7029a.f7025d = true;
            }
        }
    }

    private void i(@NonNull n nVar) {
        this.f7022a.add(nVar);
        nVar.mParent = this;
    }

    private void w() {
        b bVar = new b(this);
        Iterator<n> it = this.f7022a.iterator();
        while (it.hasNext()) {
            it.next().addListener(bVar);
        }
        this.f7024c = this.f7022a.size();
    }

    @NonNull
    /* renamed from: a */
    public r addListener(@NonNull n.g gVar) {
        return (r) super.addListener(gVar);
    }

    @NonNull
    /* renamed from: b */
    public r addTarget(int i10) {
        for (int i11 = 0; i11 < this.f7022a.size(); i11++) {
            this.f7022a.get(i11).addTarget(i10);
        }
        return (r) super.addTarget(i10);
    }

    @NonNull
    /* renamed from: c */
    public r addTarget(@NonNull View view) {
        for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
            this.f7022a.get(i10).addTarget(view);
        }
        return (r) super.addTarget(view);
    }

    /* access modifiers changed from: protected */
    public void cancel() {
        super.cancel();
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f7022a.get(i10).cancel();
        }
    }

    public void captureEndValues(@NonNull u uVar) {
        if (isValidTarget(uVar.f7034b)) {
            Iterator<n> it = this.f7022a.iterator();
            while (it.hasNext()) {
                n next = it.next();
                if (next.isValidTarget(uVar.f7034b)) {
                    next.captureEndValues(uVar);
                    uVar.f7035c.add(next);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void capturePropagationValues(u uVar) {
        super.capturePropagationValues(uVar);
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f7022a.get(i10).capturePropagationValues(uVar);
        }
    }

    public void captureStartValues(@NonNull u uVar) {
        if (isValidTarget(uVar.f7034b)) {
            Iterator<n> it = this.f7022a.iterator();
            while (it.hasNext()) {
                n next = it.next();
                if (next.isValidTarget(uVar.f7034b)) {
                    next.captureStartValues(uVar);
                    uVar.f7035c.add(next);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void createAnimators(ViewGroup viewGroup, v vVar, v vVar2, ArrayList<u> arrayList, ArrayList<u> arrayList2) {
        long startDelay = getStartDelay();
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = this.f7022a.get(i10);
            if (startDelay > 0 && (this.f7023b || i10 == 0)) {
                long startDelay2 = nVar.getStartDelay();
                if (startDelay2 > 0) {
                    nVar.setStartDelay(startDelay2 + startDelay);
                } else {
                    nVar.setStartDelay(startDelay);
                }
            }
            nVar.createAnimators(viewGroup, vVar, vVar2, arrayList, arrayList2);
        }
    }

    @NonNull
    /* renamed from: e */
    public r addTarget(@NonNull Class<?> cls) {
        for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
            this.f7022a.get(i10).addTarget(cls);
        }
        return (r) super.addTarget(cls);
    }

    @NonNull
    public n excludeTarget(@NonNull View view, boolean z10) {
        for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
            this.f7022a.get(i10).excludeTarget(view, z10);
        }
        return super.excludeTarget(view, z10);
    }

    @NonNull
    /* renamed from: f */
    public r addTarget(@NonNull String str) {
        for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
            this.f7022a.get(i10).addTarget(str);
        }
        return (r) super.addTarget(str);
    }

    /* access modifiers changed from: package-private */
    public void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f7022a.get(i10).forceToEnd(viewGroup);
        }
    }

    @NonNull
    public r h(@NonNull n nVar) {
        i(nVar);
        long j10 = this.mDuration;
        if (j10 >= 0) {
            nVar.setDuration(j10);
        }
        if ((this.f7026e & 1) != 0) {
            nVar.setInterpolator(getInterpolator());
        }
        if ((this.f7026e & 2) != 0) {
            getPropagation();
            nVar.setPropagation((q) null);
        }
        if ((this.f7026e & 4) != 0) {
            nVar.setPathMotion(getPathMotion());
        }
        if ((this.f7026e & 8) != 0) {
            nVar.setEpicenterCallback(getEpicenterCallback());
        }
        return this;
    }

    @Nullable
    public n j(int i10) {
        if (i10 < 0 || i10 >= this.f7022a.size()) {
            return null;
        }
        return this.f7022a.get(i10);
    }

    public int k() {
        return this.f7022a.size();
    }

    @NonNull
    /* renamed from: l */
    public r removeListener(@NonNull n.g gVar) {
        return (r) super.removeListener(gVar);
    }

    @NonNull
    /* renamed from: m */
    public r removeTarget(int i10) {
        for (int i11 = 0; i11 < this.f7022a.size(); i11++) {
            this.f7022a.get(i11).removeTarget(i10);
        }
        return (r) super.removeTarget(i10);
    }

    @NonNull
    /* renamed from: n */
    public r removeTarget(@NonNull View view) {
        for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
            this.f7022a.get(i10).removeTarget(view);
        }
        return (r) super.removeTarget(view);
    }

    @NonNull
    /* renamed from: o */
    public r removeTarget(@NonNull Class<?> cls) {
        for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
            this.f7022a.get(i10).removeTarget(cls);
        }
        return (r) super.removeTarget(cls);
    }

    @NonNull
    /* renamed from: p */
    public r removeTarget(@NonNull String str) {
        for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
            this.f7022a.get(i10).removeTarget(str);
        }
        return (r) super.removeTarget(str);
    }

    public void pause(View view) {
        super.pause(view);
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f7022a.get(i10).pause(view);
        }
    }

    @NonNull
    public r q(@NonNull n nVar) {
        this.f7022a.remove(nVar);
        nVar.mParent = null;
        return this;
    }

    @NonNull
    /* renamed from: r */
    public r setDuration(long j10) {
        ArrayList<n> arrayList;
        super.setDuration(j10);
        if (this.mDuration >= 0 && (arrayList = this.f7022a) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f7022a.get(i10).setDuration(j10);
            }
        }
        return this;
    }

    public void resume(View view) {
        super.resume(view);
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f7022a.get(i10).resume(view);
        }
    }

    /* access modifiers changed from: protected */
    public void runAnimators() {
        if (this.f7022a.isEmpty()) {
            start();
            end();
            return;
        }
        w();
        if (!this.f7023b) {
            for (int i10 = 1; i10 < this.f7022a.size(); i10++) {
                this.f7022a.get(i10 - 1).addListener(new a(this.f7022a.get(i10)));
            }
            n nVar = this.f7022a.get(0);
            if (nVar != null) {
                nVar.runAnimators();
                return;
            }
            return;
        }
        Iterator<n> it = this.f7022a.iterator();
        while (it.hasNext()) {
            it.next().runAnimators();
        }
    }

    @NonNull
    /* renamed from: s */
    public r setInterpolator(@Nullable TimeInterpolator timeInterpolator) {
        this.f7026e |= 1;
        ArrayList<n> arrayList = this.f7022a;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f7022a.get(i10).setInterpolator(timeInterpolator);
            }
        }
        return (r) super.setInterpolator(timeInterpolator);
    }

    /* access modifiers changed from: package-private */
    public void setCanRemoveViews(boolean z10) {
        super.setCanRemoveViews(z10);
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f7022a.get(i10).setCanRemoveViews(z10);
        }
    }

    public void setEpicenterCallback(n.f fVar) {
        super.setEpicenterCallback(fVar);
        this.f7026e |= 8;
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f7022a.get(i10).setEpicenterCallback(fVar);
        }
    }

    public void setPathMotion(g gVar) {
        super.setPathMotion(gVar);
        this.f7026e |= 4;
        if (this.f7022a != null) {
            for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
                this.f7022a.get(i10).setPathMotion(gVar);
            }
        }
    }

    public void setPropagation(q qVar) {
        super.setPropagation(qVar);
        this.f7026e |= 2;
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f7022a.get(i10).setPropagation(qVar);
        }
    }

    @NonNull
    public r t(int i10) {
        if (i10 == 0) {
            this.f7023b = true;
        } else if (i10 == 1) {
            this.f7023b = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public String toString(String str) {
        String nVar = super.toString(str);
        for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(nVar);
            sb2.append("\n");
            sb2.append(this.f7022a.get(i10).toString(str + "  "));
            nVar = sb2.toString();
        }
        return nVar;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: u */
    public r setSceneRoot(ViewGroup viewGroup) {
        super.setSceneRoot(viewGroup);
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f7022a.get(i10).setSceneRoot(viewGroup);
        }
        return this;
    }

    @NonNull
    /* renamed from: v */
    public r setStartDelay(long j10) {
        return (r) super.setStartDelay(j10);
    }

    public n clone() {
        r rVar = (r) super.clone();
        rVar.f7022a = new ArrayList<>();
        int size = this.f7022a.size();
        for (int i10 = 0; i10 < size; i10++) {
            rVar.i(this.f7022a.get(i10).clone());
        }
        return rVar;
    }

    @NonNull
    public n excludeTarget(@NonNull String str, boolean z10) {
        for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
            this.f7022a.get(i10).excludeTarget(str, z10);
        }
        return super.excludeTarget(str, z10);
    }

    @NonNull
    public n excludeTarget(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.f7022a.size(); i11++) {
            this.f7022a.get(i11).excludeTarget(i10, z10);
        }
        return super.excludeTarget(i10, z10);
    }

    @NonNull
    public n excludeTarget(@NonNull Class<?> cls, boolean z10) {
        for (int i10 = 0; i10 < this.f7022a.size(); i10++) {
            this.f7022a.get(i10).excludeTarget(cls, z10);
        }
        return super.excludeTarget(cls, z10);
    }
}
