package Cc;

import java.util.concurrent.CancellationException;
import p336xc.AbstractC3144h0;
import p336xc.InterfaceC3173w0;
import p336xc.S0;
import p336xc.Y0;

/* JADX INFO: renamed from: Cc.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0711i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final D f2628a = new D("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D f2629b = new D("REUSABLE_CLAIMED");

    public static final void b(Qa.e eVar, Object obj) {
        if (!(eVar instanceof C0710h)) {
            eVar.H(obj);
            return;
        }
        C0710h c0710h = (C0710h) eVar;
        Object objB = p336xc.D.b(obj);
        if (c0710h.f2624t.W0(c0710h.a())) {
            c0710h.f2626v = objB;
            c0710h.f45338s = 1;
            c0710h.f2624t.V0(c0710h.a(), c0710h);
            return;
        }
        AbstractC3144h0 abstractC3144h0B = S0.f45317a.b();
        if (abstractC3144h0B.g1()) {
            c0710h.f2626v = objB;
            c0710h.f45338s = 1;
            abstractC3144h0B.c1(c0710h);
            return;
        }
        abstractC3144h0B.e1(true);
        try {
            InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) c0710h.a().m(InterfaceC3173w0.f45394o);
            if (interfaceC3173w0 == null || interfaceC3173w0.b()) {
                Qa.e eVar2 = c0710h.f2625u;
                Object obj2 = c0710h.f2627w;
                Qa.i iVarA = eVar2.a();
                Object objI = K.i(iVarA, obj2);
                Y0 y0M = objI != K.f2607a ? p336xc.H.m(eVar2, iVarA, objI) : null;
                try {
                    c0710h.f2625u.H(obj);
                    Ma.D d10 = Ma.D.f10906a;
                    if (y0M == null || y0M.b1()) {
                        K.f(iVarA, objI);
                    }
                } catch (Throwable th) {
                    if (y0M == null || y0M.b1()) {
                        K.f(iVarA, objI);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionJ = interfaceC3173w0.J();
                c0710h.d(objB, cancellationExceptionJ);
                Ma.q.a aVar = Ma.q.f10928r;
                c0710h.H(Ma.q.b(Ma.r.a(cancellationExceptionJ)));
            }
            while (abstractC3144h0B.j1()) {
            }
        } catch (Throwable th2) {
            try {
                c0710h.i(th2);
            } finally {
                abstractC3144h0B.Z0(true);
            }
        }
    }
}
