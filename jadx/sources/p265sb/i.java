package p265sb;

import Qb.c;
import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f43063q;

    public i(List list) {
        n.g(list, "annotations");
        this.f43063q = list;
    }

    @Override // p265sb.h
    public c h(c cVar) {
        return h.b.a(this, cVar);
    }

    @Override // p265sb.h
    public boolean isEmpty() {
        return this.f43063q.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f43063q.iterator();
    }

    @Override // p265sb.h
    public boolean k(c cVar) {
        return h.b.b(this, cVar);
    }

    public String toString() {
        return this.f43063q.toString();
    }
}
