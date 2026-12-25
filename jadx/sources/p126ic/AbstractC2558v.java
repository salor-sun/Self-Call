package p126ic;

import Ub.i;
import p026bb.n;
import p154kc.l;
import p251rb.H;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.N;

/* JADX INFO: renamed from: ic.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2558v implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f37935a;

    private final boolean d(InterfaceC2934h interfaceC2934h) {
        return (l.m(interfaceC2934h) || i.E(interfaceC2934h)) ? false : true;
    }

    protected final boolean c(InterfaceC2934h interfaceC2934h, InterfaceC2934h interfaceC2934h2) {
        n.g(interfaceC2934h, "first");
        n.g(interfaceC2934h2, "second");
        if (!n.c(interfaceC2934h.getName(), interfaceC2934h2.getName())) {
            return false;
        }
        InterfaceC2939m interfaceC2939mB = interfaceC2934h.b();
        for (InterfaceC2939m interfaceC2939mB2 = interfaceC2934h2.b(); interfaceC2939mB != null && interfaceC2939mB2 != null; interfaceC2939mB2 = interfaceC2939mB2.b()) {
            if (interfaceC2939mB instanceof H) {
                return interfaceC2939mB2 instanceof H;
            }
            if (interfaceC2939mB2 instanceof H) {
                return false;
            }
            if (interfaceC2939mB instanceof N) {
                return (interfaceC2939mB2 instanceof N) && n.c(((N) interfaceC2939mB).f(), ((N) interfaceC2939mB2).f());
            }
            if ((interfaceC2939mB2 instanceof N) || !n.c(interfaceC2939mB.getName(), interfaceC2939mB2.getName())) {
                return false;
            }
            interfaceC2939mB = interfaceC2939mB.b();
        }
        return true;
    }

    protected abstract boolean e(InterfaceC2934h interfaceC2934h);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0) || obj.hashCode() != hashCode()) {
            return false;
        }
        v0 v0Var = (v0) obj;
        if (v0Var.b().size() != b().size()) {
            return false;
        }
        InterfaceC2934h interfaceC2934hR = r();
        InterfaceC2934h interfaceC2934hR2 = v0Var.r();
        if (interfaceC2934hR2 != null && d(interfaceC2934hR) && d(interfaceC2934hR2)) {
            return e(interfaceC2934hR2);
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f37935a;
        if (i10 != 0) {
            return i10;
        }
        InterfaceC2934h interfaceC2934hR = r();
        int iHashCode = d(interfaceC2934hR) ? i.m(interfaceC2934hR).hashCode() : System.identityHashCode(this);
        this.f37935a = iHashCode;
        return iHashCode;
    }

    @Override // p126ic.v0
    public abstract InterfaceC2934h r();
}
