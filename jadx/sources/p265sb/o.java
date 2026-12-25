package p265sb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Qb.c;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p294uc.i;
import p294uc.l;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f43072q;

    public o(List list) {
        n.g(list, "delegates");
        this.f43072q = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c n(c cVar, h hVar) {
        n.g(hVar, "it");
        return hVar.h(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i o(h hVar) {
        n.g(hVar, "it");
        return AbstractC1199u.Z(hVar);
    }

    @Override // p265sb.h
    public c h(c cVar) {
        n.g(cVar, "fqName");
        return (c) l.C(l.K(AbstractC1199u.Z(this.f43072q), new m(cVar)));
    }

    @Override // p265sb.h
    public boolean isEmpty() {
        List list = this.f43072q;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((h) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return l.D(AbstractC1199u.Z(this.f43072q), n.f43071q).iterator();
    }

    @Override // p265sb.h
    public boolean k(c cVar) {
        n.g(cVar, "fqName");
        Iterator it = AbstractC1199u.Z(this.f43072q).iterator();
        while (it.hasNext()) {
            if (((h) it.next()).k(cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(h... hVarArr) {
        this(AbstractC1193n.I0(hVarArr));
        n.g(hVarArr, "delegates");
    }
}
