package p364zc;

import Qa.e;
import Qa.i;
import java.util.concurrent.CancellationException;
import p336xc.AbstractC3129a;
import p336xc.C0;
import p336xc.C3175x0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends AbstractC3129a implements g {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final g f46183t;

    public h(i iVar, g gVar, boolean z10, boolean z11) {
        super(iVar, z10, z11);
        this.f46183t = gVar;
    }

    protected final g b1() {
        return this.f46183t;
    }

    @Override // p364zc.w
    public Object c(Object obj, e eVar) {
        return this.f46183t.c(obj, eVar);
    }

    @Override // p364zc.w
    public Object d(Object obj) {
        return this.f46183t.d(obj);
    }

    @Override // p364zc.v
    public Object g(e eVar) {
        return this.f46183t.g(eVar);
    }

    @Override // p364zc.v
    public Object h() {
        return this.f46183t.h();
    }

    @Override // p364zc.w
    public boolean i(Throwable th) {
        return this.f46183t.i(th);
    }

    @Override // p364zc.v
    public i iterator() {
        return this.f46183t.iterator();
    }

    @Override // p336xc.C0, p336xc.InterfaceC3173w0
    public final void j(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C3175x0(A(), null, this);
        }
        v(cancellationException);
    }

    @Override // p336xc.C0
    public void v(Throwable th) {
        CancellationException cancellationExceptionO0 = C0.O0(this, th, null, 1, null);
        this.f46183t.j(cancellationExceptionO0);
        s(cancellationExceptionO0);
    }
}
