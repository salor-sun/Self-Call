package Ib;

import Na.AbstractC1199u;
import java.util.Iterator;

/* JADX INFO: renamed from: Ib.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0934f implements p265sb.h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Qb.c f7663q;

    public C0934f(Qb.c cVar) {
        p026bb.n.g(cVar, "fqNameToMatch");
        this.f7663q = cVar;
    }

    @Override // p265sb.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0933e h(Qb.c cVar) {
        p026bb.n.g(cVar, "fqName");
        if (p026bb.n.c(cVar, this.f7663q)) {
            return C0933e.f7661a;
        }
        return null;
    }

    @Override // p265sb.h
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return AbstractC1199u.l().iterator();
    }

    @Override // p265sb.h
    public boolean k(Qb.c cVar) {
        return sb.h.b.b(this, cVar);
    }
}
