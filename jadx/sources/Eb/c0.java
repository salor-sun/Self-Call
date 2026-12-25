package Eb;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p126ic.AbstractC2530d0;
import p126ic.I0;
import p126ic.N0;
import p251rb.InterfaceC2939m;
import p251rb.h0;
import p293ub.AbstractC3011b;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends AbstractC3011b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Db.k f4721A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Hb.y f4722B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Db.k kVar, Hb.y yVar, int i10, InterfaceC2939m interfaceC2939m) {
        super(kVar.e(), interfaceC2939m, new Db.g(kVar, yVar, false, 4, null), yVar.getName(), N0.INVARIANT, false, i10, h0.f42540a, kVar.a().v());
        p026bb.n.g(kVar, "c");
        p026bb.n.g(yVar, "javaTypeParameter");
        p026bb.n.g(interfaceC2939m, "containingDeclaration");
        this.f4721A = kVar;
        this.f4722B = yVar;
    }

    private final List T0() {
        Collection upperBounds = this.f4722B.getUpperBounds();
        if (upperBounds.isEmpty()) {
            AbstractC2530d0 abstractC2530d0I = this.f4721A.d().p().i();
            p026bb.n.f(abstractC2530d0I, "getAnyType(...)");
            AbstractC2530d0 abstractC2530d0J = this.f4721A.d().p().J();
            p026bb.n.f(abstractC2530d0J, "getNullableAnyType(...)");
            return AbstractC1199u.e(p126ic.V.e(abstractC2530d0I, abstractC2530d0J));
        }
        Collection collection = upperBounds;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f4721A.g().p((Hb.j) it.next(), Fb.b.b(I0.COMMON, false, false, this, 3, null)));
        }
        return arrayList;
    }

    @Override // p293ub.AbstractC3017h
    protected List M0(List list) {
        p026bb.n.g(list, "bounds");
        return this.f4721A.a().r().r(this, list, this.f4721A);
    }

    @Override // p293ub.AbstractC3017h
    protected void R0(p126ic.S s10) {
        p026bb.n.g(s10, "type");
    }

    @Override // p293ub.AbstractC3017h
    protected List S0() {
        return T0();
    }
}
