package p126ic;

import p012ab.a;
import p112hc.i;
import p112hc.n;
import p140jc.g;

/* JADX INFO: loaded from: classes2.dex */
public final class Y extends O0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n f37849r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a f37850s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final i f37851t;

    public Y(n nVar, a aVar) {
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(aVar, "computation");
        this.f37849r = nVar;
        this.f37850s = aVar;
        this.f37851t = nVar.c(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S c1(g gVar, Y y10) {
        return gVar.a((p182mc.i) y10.f37850s.invoke());
    }

    @Override // p126ic.O0
    protected S Y0() {
        return (S) this.f37851t.invoke();
    }

    @Override // p126ic.O0
    public boolean Z0() {
        return this.f37851t.q();
    }

    @Override // p126ic.S
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public Y e1(g gVar) {
        p026bb.n.g(gVar, "kotlinTypeRefiner");
        return new Y(this.f37849r, new X(gVar, this));
    }
}
