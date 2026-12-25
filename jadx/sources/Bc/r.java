package Bc;

import Ac.InterfaceC0652d;
import Ma.D;
import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3179z0;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends Sa.d implements InterfaceC0652d, Sa.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final InterfaceC0652d f2223t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Qa.i f2224u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f2225v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Qa.i f2226w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Qa.e f2227x;

    public r(InterfaceC0652d interfaceC0652d, Qa.i iVar) {
        super(n.f2217q, Qa.j.f13810q);
        this.f2223t = interfaceC0652d;
        this.f2224u = iVar;
        this.f2225v = ((Number) iVar.M0(0, new Function2() { // from class: Bc.q
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return Integer.valueOf(r.C(((Integer) obj).intValue(), (Qa.i.b) obj2));
            }
        })).intValue();
    }

    private final void A(Qa.i iVar, Qa.i iVar2, Object obj) {
        if (iVar2 instanceof k) {
            E((k) iVar2, obj);
        }
        u.b(this, iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int C(int i10, Qa.i.b bVar) {
        return i10 + 1;
    }

    private final Object D(Qa.e eVar, Object obj) {
        Qa.i iVarA = eVar.a();
        AbstractC3179z0.i(iVarA);
        Qa.i iVar = this.f2226w;
        if (iVar != iVarA) {
            A(iVarA, iVar, obj);
            this.f2226w = iVarA;
        }
        this.f2227x = eVar;
        p012ab.o oVar = s.f2228a;
        InterfaceC0652d interfaceC0652d = this.f2223t;
        p026bb.n.e(interfaceC0652d, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        p026bb.n.e(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objR = oVar.r(interfaceC0652d, obj, this);
        if (!p026bb.n.c(objR, Ra.b.e())) {
            this.f2227x = null;
        }
        return objR;
    }

    private final void E(k kVar, Object obj) {
        throw new IllegalStateException(p308vc.q.j("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + kVar.f2216r + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // Sa.d, Qa.e
    public Qa.i a() {
        Qa.i iVar = this.f2226w;
        return iVar == null ? Qa.j.f13810q : iVar;
    }

    @Override // Ac.InterfaceC0652d
    public Object d(Object obj, Qa.e eVar) {
        try {
            Object objD = D(eVar, obj);
            if (objD == Ra.b.e()) {
                Sa.h.c(eVar);
            }
            return objD == Ra.b.e() ? objD : D.f10906a;
        } catch (Throwable th) {
            this.f2226w = new k(th, eVar.a());
            throw th;
        }
    }

    @Override // Sa.a, Sa.e
    public Sa.e f() {
        Qa.e eVar = this.f2227x;
        if (eVar instanceof Sa.e) {
            return (Sa.e) eVar;
        }
        return null;
    }

    @Override // Sa.a
    public StackTraceElement s() {
        return null;
    }

    @Override // Sa.a
    protected Object t(Object obj) {
        Throwable thD = Ma.q.d(obj);
        if (thD != null) {
            this.f2226w = new k(thD, a());
        }
        Qa.e eVar = this.f2227x;
        if (eVar != null) {
            eVar.H(obj);
        }
        return Ra.b.e();
    }

    @Override // Sa.d, Sa.a
    public void u() {
        super.u();
    }
}
