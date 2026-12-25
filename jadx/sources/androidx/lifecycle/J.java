package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC1807o, AutoCloseable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f24194q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final H f24195r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f24196s;

    public J(String str, H h10) {
        p026bb.n.g(str, "key");
        p026bb.n.g(h10, "handle");
        this.f24194q = str;
        this.f24195r = h10;
    }

    public final void a(W2.f fVar, AbstractC1803k abstractC1803k) {
        p026bb.n.g(fVar, "registry");
        p026bb.n.g(abstractC1803k, "lifecycle");
        if (this.f24196s) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f24196s = true;
        abstractC1803k.a(this);
        fVar.c(this.f24194q, this.f24195r.a());
    }

    public final H b() {
        return this.f24195r;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.lifecycle.InterfaceC1807o
    public void j(r rVar, AbstractC1803k.a aVar) {
        p026bb.n.g(rVar, "source");
        p026bb.n.g(aVar, "event");
        if (aVar == AbstractC1803k.a.ON_DESTROY) {
            this.f24196s = false;
            rVar.y().d(this);
        }
    }

    public final boolean m() {
        return this.f24196s;
    }
}
