package Db;

import Ab.E;
import kotlin.Lazy;
import p251rb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f3782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f3783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f3784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Fb.e f3785d;

    public k(d dVar, p pVar, Lazy lazy) {
        p026bb.n.g(dVar, "components");
        p026bb.n.g(pVar, "typeParameterResolver");
        p026bb.n.g(lazy, "delegateForDefaultTypeQualifiers");
        this.f3782a = dVar;
        this.f3783b = pVar;
        this.f3784c = lazy;
        this.f3785d = new Fb.e(this, pVar);
    }

    public final d a() {
        return this.f3782a;
    }

    public final E b() {
        return (E) this.f3784c.getValue();
    }

    public final Lazy c() {
        return this.f3784c;
    }

    public final H d() {
        return this.f3782a.m();
    }

    public final p112hc.n e() {
        return this.f3782a.u();
    }

    public final p f() {
        return this.f3783b;
    }

    public final Fb.e g() {
        return this.f3785d;
    }
}
