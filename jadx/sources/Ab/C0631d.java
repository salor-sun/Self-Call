package Ab;

import Na.AbstractC1199u;
import Wb.C1562b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p251rb.InterfaceC2931e;

/* JADX INFO: renamed from: Ab.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0631d extends AbstractC0629b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0631d(D d10) {
        super(d10);
        p026bb.n.g(d10, "javaTypeEnhancementState");
    }

    private final List B(Wb.g gVar) {
        if (!(gVar instanceof C1562b)) {
            return gVar instanceof Wb.k ? AbstractC1199u.e(((Wb.k) gVar).c().h()) : AbstractC1199u.l();
        }
        Iterable iterable = (Iterable) ((C1562b) gVar).b();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC1199u.B(arrayList, B((Wb.g) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Ab.AbstractC0629b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Iterable m(p265sb.c cVar) {
        p265sb.h annotations;
        p026bb.n.g(cVar, "<this>");
        InterfaceC2931e interfaceC2931eL = Yb.e.l(cVar);
        return (interfaceC2931eL == null || (annotations = interfaceC2931eL.getAnnotations()) == null) ? AbstractC1199u.l() : annotations;
    }

    @Override // Ab.AbstractC0629b
    public boolean o() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Ab.AbstractC0629b
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Iterable c(p265sb.c cVar, boolean z10) {
        p026bb.n.g(cVar, "<this>");
        Map mapA = cVar.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapA.entrySet()) {
            AbstractC1199u.B(arrayList, (!z10 || p026bb.n.c((Qb.f) entry.getKey(), I.f510c)) ? B((Wb.g) entry.getValue()) : AbstractC1199u.l());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Ab.AbstractC0629b
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Qb.c k(p265sb.c cVar) {
        p026bb.n.g(cVar, "<this>");
        return cVar.f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Ab.AbstractC0629b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Object l(p265sb.c cVar) {
        p026bb.n.g(cVar, "<this>");
        InterfaceC2931e interfaceC2931eL = Yb.e.l(cVar);
        p026bb.n.d(interfaceC2931eL);
        return interfaceC2931eL;
    }
}
