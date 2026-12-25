package p126ic;

import p026bb.n;
import p265sb.h;

/* JADX INFO: renamed from: ic.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2562z extends E0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E0 f37946c;

    public AbstractC2562z(E0 e10) {
        n.g(e10, "substitution");
        this.f37946c = e10;
    }

    @Override // p126ic.E0
    public boolean a() {
        return this.f37946c.a();
    }

    @Override // p126ic.E0
    public h d(h hVar) {
        n.g(hVar, "annotations");
        return this.f37946c.d(hVar);
    }

    @Override // p126ic.E0
    public B0 e(S s10) {
        n.g(s10, "key");
        return this.f37946c.e(s10);
    }

    @Override // p126ic.E0
    public boolean f() {
        return this.f37946c.f();
    }

    @Override // p126ic.E0
    public S g(S s10, N0 n10) {
        n.g(s10, "topLevelType");
        n.g(n10, "position");
        return this.f37946c.g(s10, n10);
    }
}
