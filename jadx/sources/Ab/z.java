package Ab;

import Na.AbstractC1199u;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.t0;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements Ub.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f655a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean b(InterfaceC2951z interfaceC2951z) {
            if (interfaceC2951z.k().size() != 1) {
                return false;
            }
            InterfaceC2939m interfaceC2939mB = interfaceC2951z.b();
            InterfaceC2931e interfaceC2931e = interfaceC2939mB instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mB : null;
            if (interfaceC2931e == null) {
                return false;
            }
            List listK = interfaceC2951z.k();
            p026bb.n.f(listK, "getValueParameters(...)");
            InterfaceC2934h interfaceC2934hR = ((t0) AbstractC1199u.I0(listK)).getType().U0().r();
            InterfaceC2931e interfaceC2931e2 = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
            return interfaceC2931e2 != null && p209ob.i.s0(interfaceC2931e) && p026bb.n.c(Yb.e.o(interfaceC2931e), Yb.e.o(interfaceC2931e2));
        }

        private final Jb.s c(InterfaceC2951z interfaceC2951z, t0 t0Var) {
            if (Jb.C.e(interfaceC2951z) || b(interfaceC2951z)) {
                p126ic.S type = t0Var.getType();
                p026bb.n.f(type, "getType(...)");
                return Jb.C.g(p196nc.d.B(type));
            }
            p126ic.S type2 = t0Var.getType();
            p026bb.n.f(type2, "getType(...)");
            return Jb.C.g(type2);
        }

        public final boolean a(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2) {
            p026bb.n.g(interfaceC2927a, "superDescriptor");
            p026bb.n.g(interfaceC2927a2, "subDescriptor");
            if ((interfaceC2927a2 instanceof Cb.e) && (interfaceC2927a instanceof InterfaceC2951z)) {
                Cb.e eVar = (Cb.e) interfaceC2927a2;
                eVar.k().size();
                InterfaceC2951z interfaceC2951z = (InterfaceC2951z) interfaceC2927a;
                interfaceC2951z.k().size();
                List listK = eVar.a().k();
                p026bb.n.f(listK, "getValueParameters(...)");
                List listK2 = interfaceC2951z.a().k();
                p026bb.n.f(listK2, "getValueParameters(...)");
                for (Pair pair : AbstractC1199u.c1(listK, listK2)) {
                    t0 t0Var = (t0) pair.getFirst();
                    t0 t0Var2 = (t0) pair.getSecond();
                    p026bb.n.d(t0Var);
                    boolean z10 = c((InterfaceC2951z) interfaceC2927a2, t0Var) instanceof Jb.s.d;
                    p026bb.n.d(t0Var2);
                    if (z10 != (c(interfaceC2951z, t0Var2) instanceof Jb.s.d)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private a() {
        }
    }

    private final boolean c(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, InterfaceC2931e interfaceC2931e) {
        if ((interfaceC2927a instanceof InterfaceC2928b) && (interfaceC2927a2 instanceof InterfaceC2951z) && !p209ob.i.h0(interfaceC2927a2)) {
            C0636i c0636i = C0636i.f624o;
            InterfaceC2951z interfaceC2951z = (InterfaceC2951z) interfaceC2927a2;
            Qb.f name = interfaceC2951z.getName();
            p026bb.n.f(name, "getName(...)");
            if (!c0636i.n(name)) {
                U.a aVar = U.f573a;
                Qb.f name2 = interfaceC2951z.getName();
                p026bb.n.f(name2, "getName(...)");
                if (!aVar.k(name2)) {
                    return false;
                }
            }
            InterfaceC2928b interfaceC2928bJ = T.j((InterfaceC2928b) interfaceC2927a);
            boolean z10 = interfaceC2927a instanceof InterfaceC2951z;
            InterfaceC2951z interfaceC2951z2 = z10 ? (InterfaceC2951z) interfaceC2927a : null;
            if (!(interfaceC2951z2 != null && interfaceC2951z.H0() == interfaceC2951z2.H0()) && (interfaceC2928bJ == null || !interfaceC2951z.H0())) {
                return true;
            }
            if ((interfaceC2931e instanceof Cb.c) && interfaceC2951z.v0() == null && interfaceC2928bJ != null && !T.l(interfaceC2931e, interfaceC2928bJ)) {
                if ((interfaceC2928bJ instanceof InterfaceC2951z) && z10 && C0636i.l((InterfaceC2951z) interfaceC2928bJ) != null) {
                    String strC = Jb.C.c(interfaceC2951z, false, false, 2, null);
                    InterfaceC2951z interfaceC2951zA = ((InterfaceC2951z) interfaceC2927a).a();
                    p026bb.n.f(interfaceC2951zA, "getOriginal(...)");
                    if (p026bb.n.c(strC, Jb.C.c(interfaceC2951zA, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // Ub.j
    public Ub.j.b a(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, InterfaceC2931e interfaceC2931e) {
        p026bb.n.g(interfaceC2927a, "superDescriptor");
        p026bb.n.g(interfaceC2927a2, "subDescriptor");
        if (c(interfaceC2927a, interfaceC2927a2, interfaceC2931e)) {
            return Ub.j.b.INCOMPATIBLE;
        }
        return f655a.a(interfaceC2927a, interfaceC2927a2) ? Ub.j.b.INCOMPATIBLE : Ub.j.b.UNKNOWN;
    }

    @Override // Ub.j
    public Ub.j.a b() {
        return Ub.j.a.CONFLICTS_ONLY;
    }
}
