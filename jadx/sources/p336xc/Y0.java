package p336xc;

import Cc.K;
import Cc.z;
import Ma.D;
import Ma.v;
import Qa.e;
import Qa.f;
import Qa.i;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class Y0 extends z {
    private volatile boolean threadLocalIsSet;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ThreadLocal f45334u;

    /* JADX WARN: Illegal instructions before constructor call */
    public Y0(i iVar, e eVar) {
        Z0 z10 = Z0.f45336q;
        super(iVar.m(z10) == null ? iVar.R0(z10) : iVar, eVar);
        this.f45334u = new ThreadLocal();
        if (eVar.a().m(f.f13808c) instanceof J) {
            return;
        }
        Object objI = K.i(iVar, null);
        K.f(iVar, objI);
        c1(iVar, objI);
    }

    @Override // Cc.z, p336xc.AbstractC3129a
    protected void X0(Object obj) {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f45334u.get();
            if (pair != null) {
                K.f((i) pair.getFirst(), pair.getSecond());
            }
            this.f45334u.remove();
        }
        Object objA = D.a(obj, this.f2659t);
        e eVar = this.f2659t;
        i iVarA = eVar.a();
        Object objI = K.i(iVarA, null);
        Y0 y0M = objI != K.f2607a ? H.m(eVar, iVarA, objI) : null;
        try {
            this.f2659t.H(objA);
            D d10 = D.f10906a;
        } finally {
            if (y0M == null || y0M.b1()) {
                K.f(iVarA, objI);
            }
        }
    }

    public final boolean b1() {
        boolean z10 = this.threadLocalIsSet && this.f45334u.get() == null;
        this.f45334u.remove();
        return !z10;
    }

    public final void c1(i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f45334u.set(v.a(iVar, obj));
    }
}
