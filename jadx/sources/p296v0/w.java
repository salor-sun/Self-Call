package p296v0;

import K0.p;
import K0.q;
import Z.g;
import android.os.Trace;
import java.util.List;
import p170m0.m;
import p225q.AbstractC2869n;
import p225q.AbstractC2870o;
import p225q.F;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f44467a = new g(0.0f, 0.0f, 10.0f, 10.0f);

    public static final AbstractC2869n a(v vVar, int i10) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            s sVarD = vVar.d();
            if (sVarD.s().o() && sVarD.s().a()) {
                F f10 = new F(48);
                D dA = E.a();
                dA.b(q.a(sVarD.k()));
                b(dA, sVarD, i10, f10, sVarD, E.a());
                return f10;
            }
            return AbstractC2870o.a();
        } finally {
            Trace.endSection();
        }
    }

    private static final void b(D d10, s sVar, int i10, F f10, s sVar2, D d11) {
        m mVarR;
        D d12;
        s sVar3;
        int i11;
        F f11;
        D d13;
        boolean z10 = (sVar2.s().o() && sVar2.s().a()) ? false : true;
        if (!d10.isEmpty() || sVar2.q() == sVar.q()) {
            if (!z10 || sVar2.z()) {
                p pVarA = q.a(sVar2.x());
                d11.b(pVarA);
                int iQ = sVar2.q() == sVar.q() ? i10 : sVar2.q();
                if (!d11.a(d10)) {
                    if (sVar2.z()) {
                        s sVarT = sVar2.t();
                        f10.q(iQ, new u(sVar2, q.a((sVarT == null || (mVarR = sVarT.r()) == null || !mVarR.o()) ? f44467a : sVarT.k())));
                        return;
                    } else {
                        if (iQ == i10) {
                            f10.q(iQ, new u(sVar2, d11.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                f10.q(iQ, new u(sVar2, d11.getBounds()));
                List listV = sVar2.v();
                int size = listV.size() - 1;
                while (-1 < size) {
                    if (((s) listV.get(size)).p().n(x.f44485a.u())) {
                        d12 = d10;
                        sVar3 = sVar;
                        i11 = i10;
                        f11 = f10;
                        d13 = d11;
                    } else {
                        d12 = d10;
                        sVar3 = sVar;
                        i11 = i10;
                        f11 = f10;
                        d13 = d11;
                        b(d12, sVar3, i11, f11, (s) listV.get(size), d13);
                    }
                    size--;
                    d10 = d12;
                    sVar = sVar3;
                    i10 = i11;
                    f10 = f11;
                    d11 = d13;
                }
                D d14 = d10;
                if (d(sVar2)) {
                    d14.c(pVarA);
                }
            }
        }
    }

    public static final boolean c(s sVar) {
        if (sVar.B()) {
            return true;
        }
        l lVarY = sVar.y();
        x xVar = x.f44485a;
        return lVarY.n(xVar.k()) || sVar.y().n(xVar.o());
    }

    public static final boolean d(s sVar) {
        if (c(sVar)) {
            return false;
        }
        return sVar.y().B() || sVar.y().o();
    }
}
