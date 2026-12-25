package p338y0;

import I0.d;
import I0.e;
import I0.g;
import I0.i;
import I0.k;
import I0.q;
import I0.r;
import K0.t;
import K0.v;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f45513a = v.f8105b.a();

    public static final A a(A a10, int i10, int i11, long j10, q qVar, D d10, g gVar, int i12, int i13, r rVar) {
        long j11;
        long j12;
        int iH = i10;
        q qVarJ = qVar;
        i.a aVar = i.f7309b;
        if (i.k(iH, aVar.g()) || i.k(iH, a10.h())) {
            if (v.f(j10) == 0) {
                j11 = 0;
                j12 = j10;
            } else {
                j11 = 0;
                j12 = j10;
                if (v.e(j12, a10.e())) {
                }
            }
            if ((qVarJ == null || n.c(qVarJ, a10.j())) && ((k.j(i11, k.f7323b.f()) || k.j(i11, a10.i())) && ((d10 == null || n.c(d10, a10.g())) && ((gVar == null || n.c(gVar, a10.f())) && ((e.f(i12, e.f7263b.b()) || e.f(i12, a10.d())) && ((d.g(i13, d.f7258b.c()) || d.g(i13, a10.c())) && (rVar == null || n.c(rVar, a10.k())))))))) {
                return a10;
            }
        } else {
            j11 = 0;
            j12 = j10;
        }
        long jE = v.f(j12) == j11 ? a10.e() : j12;
        if (qVarJ == null) {
            qVarJ = a10.j();
        }
        q qVar2 = qVarJ;
        if (i.k(iH, aVar.g())) {
            iH = a10.h();
        }
        return new A(iH, !k.j(i11, k.f7323b.f()) ? i11 : a10.i(), jE, qVar2, b(a10, d10), gVar == null ? a10.f() : gVar, !e.f(i12, e.f7263b.b()) ? i12 : a10.d(), !d.g(i13, d.f7258b.c()) ? i13 : a10.c(), rVar == null ? a10.k() : rVar, null);
    }

    private static final D b(A a10, D d10) {
        if (a10.g() == null) {
            return d10;
        }
        return d10 == null ? a10.g() : a10.g().c(d10);
    }

    public static final A c(A a10, t tVar) {
        int iH = a10.h();
        i.a aVar = i.f7309b;
        int iF = i.k(iH, aVar.g()) ? aVar.f() : a10.h();
        int iD = S0.d(tVar, a10.i());
        long jE = v.f(a10.e()) == 0 ? f45513a : a10.e();
        q qVarJ = a10.j();
        if (qVarJ == null) {
            qVarJ = q.f7340c.a();
        }
        q qVar = qVarJ;
        D dG = a10.g();
        g gVarF = a10.f();
        int iD2 = a10.d();
        e.a aVar2 = e.f7263b;
        int iA = e.f(iD2, aVar2.b()) ? aVar2.a() : a10.d();
        int iC = a10.c();
        d.a aVar3 = d.f7258b;
        int iB = d.g(iC, aVar3.c()) ? aVar3.b() : a10.c();
        r rVarK = a10.k();
        if (rVarK == null) {
            rVarK = r.f7344c.a();
        }
        return new A(iF, iD, jE, qVar, dG, gVarF, iA, iB, rVarK, null);
    }
}
