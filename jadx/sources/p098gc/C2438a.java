package p098gc;

import java.util.Iterator;
import java.util.List;
import p012ab.a;
import p026bb.E;
import p026bb.x;
import p112hc.i;
import p112hc.m;
import p112hc.n;
import p125ib.k;
import p265sb.c;
import p265sb.h;

/* JADX INFO: renamed from: gc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2438a implements h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final /* synthetic */ k[] f35997r = {E.j(new x(C2438a.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i f35998q;

    public C2438a(n nVar, a aVar) {
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(aVar, "compute");
        this.f35998q = nVar.c(aVar);
    }

    private final List a() {
        return (List) m.a(this.f35998q, this, f35997r[0]);
    }

    @Override // p265sb.h
    public c h(Qb.c cVar) {
        return h.b.a(this, cVar);
    }

    @Override // p265sb.h
    public boolean isEmpty() {
        return a().isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return a().iterator();
    }

    @Override // p265sb.h
    public boolean k(Qb.c cVar) {
        return h.b.b(this, cVar);
    }
}
