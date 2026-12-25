package p336xc;

import Cc.C0710h;
import Cc.K;
import Ec.h;
import Ma.D;
import Ma.q;
import Ma.r;
import Qa.e;
import Qa.i;
import java.util.concurrent.CancellationException;
import p026bb.n;

/* JADX INFO: renamed from: xc.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3130a0 extends h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f45338s;

    public AbstractC3130a0(int i10) {
        this.f45338s = i10;
    }

    public abstract e e();

    public Throwable g(Object obj) {
        B b10 = obj instanceof B ? (B) obj : null;
        if (b10 != null) {
            return b10.f45272a;
        }
        return null;
    }

    public final void i(Throwable th) {
        L.a(e().a(), new Q("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            e eVarE = e();
            n.e(eVarE, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C0710h c0710h = (C0710h) eVarE;
            e eVar = c0710h.f2625u;
            Object obj = c0710h.f2627w;
            i iVarA = eVar.a();
            Object objI = K.i(iVarA, obj);
            InterfaceC3173w0 interfaceC3173w0 = null;
            Y0 y0M = objI != K.f2607a ? H.m(eVar, iVarA, objI) : null;
            try {
                i iVarA2 = eVar.a();
                Object objJ = j();
                Throwable thG = g(objJ);
                if (thG == null && AbstractC3132b0.b(this.f45338s)) {
                    interfaceC3173w0 = (InterfaceC3173w0) iVarA2.m(InterfaceC3173w0.f45394o);
                }
                if (interfaceC3173w0 != null && !interfaceC3173w0.b()) {
                    CancellationException cancellationExceptionJ = interfaceC3173w0.J();
                    d(objJ, cancellationExceptionJ);
                    q.a aVar = q.f10928r;
                    eVar.H(q.b(r.a(cancellationExceptionJ)));
                } else if (thG != null) {
                    q.a aVar2 = q.f10928r;
                    eVar.H(q.b(r.a(thG)));
                } else {
                    q.a aVar3 = q.f10928r;
                    eVar.H(q.b(h(objJ)));
                }
                D d10 = D.f10906a;
            } finally {
                if (y0M == null || y0M.b1()) {
                    K.f(iVarA, objI);
                }
            }
        } catch (Throwable th) {
            i(th);
        }
    }

    public Object h(Object obj) {
        return obj;
    }

    public void d(Object obj, Throwable th) {
    }
}
