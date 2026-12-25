package p039ca;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p012ab.a;
import p125ib.d;
import p125ib.n;

/* JADX INFO: loaded from: classes2.dex */
public final class P implements n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f27850q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f27851r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a f27852s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private n f27853t;

    public P(d dVar, boolean z10, a aVar) {
        p026bb.n.g(dVar, "classifier");
        p026bb.n.g(aVar, "kTypeProvider");
        this.f27850q = dVar;
        this.f27851r = z10;
        this.f27852s = aVar;
    }

    private final n g() {
        if (this.f27853t == null) {
            this.f27853t = (n) this.f27852s.invoke();
        }
        n nVar = this.f27853t;
        p026bb.n.d(nVar);
        return nVar;
    }

    @Override // p125ib.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d d() {
        return this.f27850q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return p026bb.n.c(g(), obj);
        }
        P p10 = (P) obj;
        return p026bb.n.c(d(), p10.d()) && f() == p10.f();
    }

    @Override // p125ib.n
    public boolean f() {
        return this.f27851r;
    }

    @Override // p125ib.b
    public List getAnnotations() {
        return g().getAnnotations();
    }

    public int hashCode() {
        return (d().hashCode() * 31) + Boolean.hashCode(f());
    }

    @Override // p125ib.n
    public List n() {
        return g().n();
    }

    public String toString() {
        return g().toString();
    }

    public /* synthetic */ P(d dVar, boolean z10, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, (i10 & 2) != 0 ? false : z10, aVar);
    }
}
