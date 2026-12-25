package Eb;

import Na.AbstractC1199u;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b0 extends U {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b0(Db.k kVar) {
        super(kVar, null, 2, 0 == true ? 1 : 0);
        p026bb.n.g(kVar, "c");
    }

    @Override // Eb.U
    protected void C(Qb.f fVar, Collection collection) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(collection, "result");
    }

    @Override // Eb.U
    protected p251rb.c0 O() {
        return null;
    }

    @Override // Eb.U
    protected U.a Y(Hb.r rVar, List list, p126ic.S s10, List list2) {
        p026bb.n.g(rVar, "method");
        p026bb.n.g(list, "methodTypeParameters");
        p026bb.n.g(s10, "returnType");
        p026bb.n.g(list2, "valueParameters");
        return new U.a(s10, null, list2, list, false, AbstractC1199u.l());
    }
}
