package p167lb;

import Ma.D;
import p026bb.n;
import p251rb.InterfaceC2951z;
import p251rb.Z;
import p293ub.AbstractC3024o;

/* JADX INFO: renamed from: lb.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2625j extends AbstractC3024o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC2614d0 f39074a;

    public C2625j(AbstractC2614d0 abstractC2614d0) {
        n.g(abstractC2614d0, "container");
        this.f39074a = abstractC2614d0;
    }

    @Override // p293ub.AbstractC3024o, p251rb.InterfaceC2941o
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public A i(InterfaceC2951z interfaceC2951z, D d10) {
        n.g(interfaceC2951z, "descriptor");
        n.g(d10, "data");
        return new C2624i0(this.f39074a, interfaceC2951z);
    }

    @Override // p251rb.InterfaceC2941o
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public A f(Z z10, D d10) {
        n.g(z10, "descriptor");
        n.g(d10, "data");
        int i10 = (z10.Q() != null ? 1 : 0) + (z10.T() != null ? 1 : 0);
        if (z10.S()) {
            if (i10 == 0) {
                return new C2628k0(this.f39074a, z10);
            }
            if (i10 == 1) {
                return new C2632m0(this.f39074a, z10);
            }
            if (i10 == 2) {
                return new C2636o0(this.f39074a, z10);
            }
        } else {
            if (i10 == 0) {
                return new B0(this.f39074a, z10);
            }
            if (i10 == 1) {
                return new E0(this.f39074a, z10);
            }
            if (i10 == 2) {
                return new H0(this.f39074a, z10);
            }
        }
        throw new Y0("Unsupported property: " + z10);
    }
}
