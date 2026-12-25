package p098gc;

import Lb.r;
import Lb.t;
import Na.AbstractC1199u;
import Nb.g;
import Qb.f;
import Yb.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p070ec.C2374p;
import p070ec.L;
import p070ec.O;
import p070ec.X;
import p251rb.InterfaceC2939m;
import p251rb.h0;
import p251rb.k0;
import p265sb.h;
import p293ub.AbstractC3011b;

/* JADX INFO: loaded from: classes2.dex */
public final class S extends AbstractC3011b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C2374p f35994A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final t f35995B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final C2438a f35996C;

    /* JADX WARN: Illegal instructions before constructor call */
    public S(C2374p c2374p, t tVar, int i10) {
        n.g(c2374p, "c");
        n.g(tVar, "proto");
        p112hc.n nVarH = c2374p.h();
        InterfaceC2939m interfaceC2939mE = c2374p.e();
        h hVarB = h.f43060m.b();
        f fVarB = L.b(c2374p.g(), tVar.N());
        O o10 = O.f34683a;
        t.c cVarT = tVar.T();
        n.f(cVarT, "getVariance(...)");
        super(nVarH, interfaceC2939mE, hVarB, fVarB, o10.d(cVarT), tVar.O(), i10, h0.f42540a, k0.a.f42543a);
        this.f35994A = c2374p;
        this.f35995B = tVar;
        this.f35996C = new C2438a(c2374p.h(), new Q(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List U0(S s10) {
        return AbstractC1199u.U0(s10.f35994A.c().d().b(s10.f35995B, s10.f35994A.g()));
    }

    @Override // p293ub.AbstractC3017h
    protected List S0() {
        List listS = g.s(this.f35995B, this.f35994A.j());
        if (listS.isEmpty()) {
            return AbstractC1199u.e(e.m(this).z());
        }
        X xI = this.f35994A.i();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listS, 10));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            arrayList.add(xI.u((r) it.next()));
        }
        return arrayList;
    }

    @Override // p265sb.b, p265sb.a
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public C2438a getAnnotations() {
        return this.f35996C;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p293ub.AbstractC3017h
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public Void R0(p126ic.S s10) {
        n.g(s10, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
