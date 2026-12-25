package p229q3;

import Ma.D;
import Qa.e;
import Ra.b;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1797e;
import androidx.lifecycle.r;
import p313w3.q;
import p336xc.InterfaceC3173w0;

/* JADX INFO: loaded from: classes.dex */
public final class k implements p, InterfaceC1797e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC1803k f42004q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC3173w0 f42005r;

    public k(AbstractC1803k abstractC1803k, InterfaceC3173w0 interfaceC3173w0) {
        this.f42004q = abstractC1803k;
        this.f42005r = interfaceC3173w0;
    }

    @Override // p229q3.p
    public Object b(e eVar) throws Throwable {
        Object objA = q.a(this.f42004q, eVar);
        return objA == b.e() ? objA : D.f10906a;
    }

    @Override // p229q3.p
    public void c() {
        this.f42004q.d(this);
    }

    public void f() {
        InterfaceC3173w0.a.a(this.f42005r, null, 1, null);
    }

    @Override // androidx.lifecycle.InterfaceC1797e
    public void onDestroy(r rVar) {
        f();
    }

    @Override // p229q3.p
    public void start() {
        this.f42004q.a(this);
    }
}
