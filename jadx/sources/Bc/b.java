package Bc;

import Ac.G;
import Ma.D;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d[] f2177q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2178r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2179s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private x f2180t;

    protected final d g() {
        d dVarH;
        x xVar;
        synchronized (this) {
            try {
                d[] dVarArrJ = this.f2177q;
                if (dVarArrJ == null) {
                    dVarArrJ = j(2);
                    this.f2177q = dVarArrJ;
                } else if (this.f2178r >= dVarArrJ.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrJ, dVarArrJ.length * 2);
                    p026bb.n.f(objArrCopyOf, "copyOf(...)");
                    this.f2177q = (d[]) objArrCopyOf;
                    dVarArrJ = (d[]) objArrCopyOf;
                }
                int i10 = this.f2179s;
                do {
                    dVarH = dVarArrJ[i10];
                    if (dVarH == null) {
                        dVarH = h();
                        dVarArrJ[i10] = dVarH;
                    }
                    i10++;
                    if (i10 >= dVarArrJ.length) {
                        i10 = 0;
                    }
                    p026bb.n.e(dVarH, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!dVarH.a(this));
                this.f2179s = i10;
                this.f2178r++;
                xVar = this.f2180t;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (xVar != null) {
            xVar.b0(1);
        }
        return dVarH;
    }

    protected abstract d h();

    public final G i() {
        x xVar;
        synchronized (this) {
            xVar = this.f2180t;
            if (xVar == null) {
                xVar = new x(this.f2178r);
                this.f2180t = xVar;
            }
        }
        return xVar;
    }

    protected abstract d[] j(int i10);

    protected final void m(d dVar) {
        x xVar;
        int i10;
        Qa.e[] eVarArrB;
        synchronized (this) {
            try {
                int i11 = this.f2178r - 1;
                this.f2178r = i11;
                xVar = this.f2180t;
                if (i11 == 0) {
                    this.f2179s = 0;
                }
                p026bb.n.e(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                eVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Qa.e eVar : eVarArrB) {
            if (eVar != null) {
                Ma.q.a aVar = Ma.q.f10928r;
                eVar.H(Ma.q.b(D.f10906a));
            }
        }
        if (xVar != null) {
            xVar.b0(-1);
        }
    }

    protected final int n() {
        return this.f2178r;
    }

    protected final d[] o() {
        return this.f2177q;
    }
}
