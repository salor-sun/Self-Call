package Ub;

import Na.AbstractC1199u;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p251rb.E;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.N;
import p251rb.l0;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17480a = new a();

    /* JADX INFO: renamed from: Ub.a$a, reason: collision with other inner class name */
    public static final class C0250a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Pa.a.d(Yb.e.o((InterfaceC2931e) obj).a(), Yb.e.o((InterfaceC2931e) obj2).a());
        }
    }

    private a() {
    }

    private static final void b(InterfaceC2931e interfaceC2931e, LinkedHashSet linkedHashSet, p027bc.k kVar, boolean z10) {
        for (InterfaceC2939m interfaceC2939m : bc.n.a.a(kVar, p027bc.d.f27383t, null, 2, null)) {
            if (interfaceC2939m instanceof InterfaceC2931e) {
                InterfaceC2931e interfaceC2931eY = (InterfaceC2931e) interfaceC2939m;
                if (interfaceC2931eY.o0()) {
                    Qb.f name = interfaceC2931eY.getName();
                    p026bb.n.f(name, "getName(...)");
                    InterfaceC2934h interfaceC2934hF = kVar.f(name, p363zb.d.WHEN_GET_ALL_DESCRIPTORS);
                    interfaceC2931eY = interfaceC2934hF instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hF : interfaceC2934hF instanceof l0 ? ((l0) interfaceC2934hF).y() : null;
                }
                if (interfaceC2931eY != null) {
                    if (i.z(interfaceC2931eY, interfaceC2931e)) {
                        linkedHashSet.add(interfaceC2931eY);
                    }
                    if (z10) {
                        p027bc.k kVarY = interfaceC2931eY.Y();
                        p026bb.n.f(kVarY, "getUnsubstitutedInnerClassesScope(...)");
                        b(interfaceC2931e, linkedHashSet, kVarY, z10);
                    }
                }
            }
        }
    }

    public Collection a(InterfaceC2931e interfaceC2931e, boolean z10) {
        Object next;
        InterfaceC2939m interfaceC2939mB;
        p026bb.n.g(interfaceC2931e, "sealedClass");
        if (interfaceC2931e.w() != E.SEALED) {
            return AbstractC1199u.l();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z10) {
            Iterator it = Yb.e.u(interfaceC2931e).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((InterfaceC2939m) next) instanceof N));
            interfaceC2939mB = (InterfaceC2939m) next;
        } else {
            interfaceC2939mB = interfaceC2931e.b();
        }
        if (interfaceC2939mB instanceof N) {
            b(interfaceC2931e, linkedHashSet, ((N) interfaceC2939mB).q(), z10);
        }
        p027bc.k kVarY = interfaceC2931e.Y();
        p026bb.n.f(kVarY, "getUnsubstitutedInnerClassesScope(...)");
        b(interfaceC2931e, linkedHashSet, kVarY, true);
        return AbstractC1199u.N0(linkedHashSet, new C0250a());
    }
}
