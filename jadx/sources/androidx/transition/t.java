package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class t extends AbstractC1882k {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    int f26207e0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    ArrayList f26205c0 = new ArrayList();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f26206d0 = true;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    boolean f26208f0 = false;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f26209g0 = 0;

    class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC1882k f26210a;

        a(AbstractC1882k abstractC1882k) {
            this.f26210a = abstractC1882k;
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void e(AbstractC1882k abstractC1882k) {
            this.f26210a.b0();
            abstractC1882k.X(this);
        }
    }

    static class b extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        t f26212a;

        b(t tVar) {
            this.f26212a = tVar;
        }

        @Override // androidx.transition.q, androidx.transition.AbstractC1882k.f
        public void b(AbstractC1882k abstractC1882k) {
            t tVar = this.f26212a;
            if (tVar.f26208f0) {
                return;
            }
            tVar.i0();
            this.f26212a.f26208f0 = true;
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void e(AbstractC1882k abstractC1882k) {
            t tVar = this.f26212a;
            int i10 = tVar.f26207e0 - 1;
            tVar.f26207e0 = i10;
            if (i10 == 0) {
                tVar.f26208f0 = false;
                tVar.q();
            }
            abstractC1882k.X(this);
        }
    }

    private void n0(AbstractC1882k abstractC1882k) {
        this.f26205c0.add(abstractC1882k);
        abstractC1882k.f26157H = this;
    }

    private void w0() {
        b bVar = new b(this);
        Iterator it = this.f26205c0.iterator();
        while (it.hasNext()) {
            ((AbstractC1882k) it.next()).c(bVar);
        }
        this.f26207e0 = this.f26205c0.size();
    }

    @Override // androidx.transition.AbstractC1882k
    public void V(View view) {
        super.V(view);
        int size = this.f26205c0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1882k) this.f26205c0.get(i10)).V(view);
        }
    }

    @Override // androidx.transition.AbstractC1882k
    public void Z(View view) {
        super.Z(view);
        int size = this.f26205c0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1882k) this.f26205c0.get(i10)).Z(view);
        }
    }

    @Override // androidx.transition.AbstractC1882k
    protected void b0() {
        if (this.f26205c0.isEmpty()) {
            i0();
            q();
            return;
        }
        w0();
        if (this.f26206d0) {
            Iterator it = this.f26205c0.iterator();
            while (it.hasNext()) {
                ((AbstractC1882k) it.next()).b0();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f26205c0.size(); i10++) {
            ((AbstractC1882k) this.f26205c0.get(i10 - 1)).c(new a((AbstractC1882k) this.f26205c0.get(i10)));
        }
        AbstractC1882k abstractC1882k = (AbstractC1882k) this.f26205c0.get(0);
        if (abstractC1882k != null) {
            abstractC1882k.b0();
        }
    }

    @Override // androidx.transition.AbstractC1882k
    protected void cancel() {
        super.cancel();
        int size = this.f26205c0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1882k) this.f26205c0.get(i10)).cancel();
        }
    }

    @Override // androidx.transition.AbstractC1882k
    public void d0(AbstractC1882k.e eVar) {
        super.d0(eVar);
        this.f26209g0 |= 8;
        int size = this.f26205c0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1882k) this.f26205c0.get(i10)).d0(eVar);
        }
    }

    @Override // androidx.transition.AbstractC1882k
    public void f0(AbstractC1878g abstractC1878g) {
        super.f0(abstractC1878g);
        this.f26209g0 |= 4;
        if (this.f26205c0 != null) {
            for (int i10 = 0; i10 < this.f26205c0.size(); i10++) {
                ((AbstractC1882k) this.f26205c0.get(i10)).f0(abstractC1878g);
            }
        }
    }

    @Override // androidx.transition.AbstractC1882k
    public void g0(s sVar) {
        super.g0(sVar);
        this.f26209g0 |= 2;
        int size = this.f26205c0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1882k) this.f26205c0.get(i10)).g0(sVar);
        }
    }

    @Override // androidx.transition.AbstractC1882k
    public void h(v vVar) {
        if (L(vVar.f26215b)) {
            for (AbstractC1882k abstractC1882k : this.f26205c0) {
                if (abstractC1882k.L(vVar.f26215b)) {
                    abstractC1882k.h(vVar);
                    vVar.f26216c.add(abstractC1882k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC1882k
    void j(v vVar) {
        super.j(vVar);
        int size = this.f26205c0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1882k) this.f26205c0.get(i10)).j(vVar);
        }
    }

    @Override // androidx.transition.AbstractC1882k
    String j0(String str) {
        String strJ0 = super.j0(str);
        for (int i10 = 0; i10 < this.f26205c0.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strJ0);
            sb2.append("\n");
            sb2.append(((AbstractC1882k) this.f26205c0.get(i10)).j0(str + "  "));
            strJ0 = sb2.toString();
        }
        return strJ0;
    }

    @Override // androidx.transition.AbstractC1882k
    public void k(v vVar) {
        if (L(vVar.f26215b)) {
            for (AbstractC1882k abstractC1882k : this.f26205c0) {
                if (abstractC1882k.L(vVar.f26215b)) {
                    abstractC1882k.k(vVar);
                    vVar.f26216c.add(abstractC1882k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC1882k
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public t c(AbstractC1882k.f fVar) {
        return (t) super.c(fVar);
    }

    @Override // androidx.transition.AbstractC1882k
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public t d(View view) {
        for (int i10 = 0; i10 < this.f26205c0.size(); i10++) {
            ((AbstractC1882k) this.f26205c0.get(i10)).d(view);
        }
        return (t) super.d(view);
    }

    public t m0(AbstractC1882k abstractC1882k) {
        n0(abstractC1882k);
        long j10 = this.f26176s;
        if (j10 >= 0) {
            abstractC1882k.c0(j10);
        }
        if ((this.f26209g0 & 1) != 0) {
            abstractC1882k.e0(u());
        }
        if ((this.f26209g0 & 2) != 0) {
            y();
            abstractC1882k.g0(null);
        }
        if ((this.f26209g0 & 4) != 0) {
            abstractC1882k.f0(x());
        }
        if ((this.f26209g0 & 8) != 0) {
            abstractC1882k.d0(t());
        }
        return this;
    }

    @Override // androidx.transition.AbstractC1882k
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AbstractC1882k clone() {
        t tVar = (t) super.clone();
        tVar.f26205c0 = new ArrayList();
        int size = this.f26205c0.size();
        for (int i10 = 0; i10 < size; i10++) {
            tVar.n0(((AbstractC1882k) this.f26205c0.get(i10)).clone());
        }
        return tVar;
    }

    public AbstractC1882k o0(int i10) {
        if (i10 < 0 || i10 >= this.f26205c0.size()) {
            return null;
        }
        return (AbstractC1882k) this.f26205c0.get(i10);
    }

    @Override // androidx.transition.AbstractC1882k
    void p(ViewGroup viewGroup, w wVar, w wVar2, ArrayList arrayList, ArrayList arrayList2) {
        long jC = C();
        int size = this.f26205c0.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC1882k abstractC1882k = (AbstractC1882k) this.f26205c0.get(i10);
            if (jC > 0 && (this.f26206d0 || i10 == 0)) {
                long jC2 = abstractC1882k.C();
                if (jC2 > 0) {
                    abstractC1882k.h0(jC2 + jC);
                } else {
                    abstractC1882k.h0(jC);
                }
            }
            abstractC1882k.p(viewGroup, wVar, wVar2, arrayList, arrayList2);
        }
    }

    public int p0() {
        return this.f26205c0.size();
    }

    @Override // androidx.transition.AbstractC1882k
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public t X(AbstractC1882k.f fVar) {
        return (t) super.X(fVar);
    }

    @Override // androidx.transition.AbstractC1882k
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public t Y(View view) {
        for (int i10 = 0; i10 < this.f26205c0.size(); i10++) {
            ((AbstractC1882k) this.f26205c0.get(i10)).Y(view);
        }
        return (t) super.Y(view);
    }

    @Override // androidx.transition.AbstractC1882k
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public t c0(long j10) {
        ArrayList arrayList;
        super.c0(j10);
        if (this.f26176s >= 0 && (arrayList = this.f26205c0) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC1882k) this.f26205c0.get(i10)).c0(j10);
            }
        }
        return this;
    }

    @Override // androidx.transition.AbstractC1882k
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public t e0(TimeInterpolator timeInterpolator) {
        this.f26209g0 |= 1;
        ArrayList arrayList = this.f26205c0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC1882k) this.f26205c0.get(i10)).e0(timeInterpolator);
            }
        }
        return (t) super.e0(timeInterpolator);
    }

    public t u0(int i10) {
        if (i10 == 0) {
            this.f26206d0 = true;
            return this;
        }
        if (i10 == 1) {
            this.f26206d0 = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
    }

    @Override // androidx.transition.AbstractC1882k
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public t h0(long j10) {
        return (t) super.h0(j10);
    }
}
