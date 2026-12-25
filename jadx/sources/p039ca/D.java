package p039ca;

import Na.AbstractC1199u;
import java.util.List;
import p125ib.d;
import p125ib.n;

/* JADX INFO: loaded from: classes2.dex */
public final class D implements n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f27836q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f27837r;

    public D(d dVar, boolean z10) {
        p026bb.n.g(dVar, "classifier");
        this.f27836q = dVar;
        this.f27837r = z10;
    }

    @Override // p125ib.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d d() {
        return this.f27836q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return p026bb.n.c(d(), d10.d()) && f() == d10.f();
    }

    @Override // p125ib.n
    public boolean f() {
        return this.f27837r;
    }

    @Override // p125ib.b
    public List getAnnotations() {
        return AbstractC1199u.l();
    }

    public int hashCode() {
        return (d().hashCode() * 31) + Boolean.hashCode(f());
    }

    @Override // p125ib.n
    public List n() {
        return AbstractC1199u.l();
    }
}
