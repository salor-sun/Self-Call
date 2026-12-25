package Wb;

import p126ic.AbstractC2530d0;
import p126ic.S;
import p251rb.AbstractC2950y;
import p251rb.H;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Qb.b f18259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Qb.f f18260c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Qb.b bVar, Qb.f fVar) {
        super(Ma.v.a(bVar, fVar));
        p026bb.n.g(bVar, "enumClassId");
        p026bb.n.g(fVar, "enumEntryName");
        this.f18259b = bVar;
        this.f18260c = fVar;
    }

    @Override // Wb.g
    public S a(H h10) {
        AbstractC2530d0 abstractC2530d0R;
        p026bb.n.g(h10, "module");
        InterfaceC2931e interfaceC2931eB = AbstractC2950y.b(h10, this.f18259b);
        if (interfaceC2931eB != null) {
            if (!Ub.i.A(interfaceC2931eB)) {
                interfaceC2931eB = null;
            }
            if (interfaceC2931eB != null && (abstractC2530d0R = interfaceC2931eB.r()) != null) {
                return abstractC2530d0R;
            }
        }
        return p154kc.l.d(p154kc.k.f38644N0, this.f18259b.toString(), this.f18260c.toString());
    }

    public final Qb.f c() {
        return this.f18260c;
    }

    @Override // Wb.g
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18259b.h());
        sb2.append('.');
        sb2.append(this.f18260c);
        return sb2.toString();
    }
}
