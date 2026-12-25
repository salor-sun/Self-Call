package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class I implements InterfaceC1807o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final M f24193q;

    public I(M m10) {
        p026bb.n.g(m10, "provider");
        this.f24193q = m10;
    }

    @Override // androidx.lifecycle.InterfaceC1807o
    public void j(r rVar, AbstractC1803k.a aVar) {
        p026bb.n.g(rVar, "source");
        p026bb.n.g(aVar, "event");
        if (aVar == AbstractC1803k.a.ON_CREATE) {
            rVar.y().d(this);
            this.f24193q.e();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
