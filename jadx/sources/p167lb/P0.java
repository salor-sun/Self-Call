package p167lb;

import Ob.a;
import Ub.k;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p026bb.n;
import p098gc.N;
import p126ic.J0;
import p181mb.h;
import p181mb.i;
import p181mb.l;
import p181mb.o;
import p251rb.AbstractC2945t;
import p251rb.InterfaceC2939m;
import p251rb.Z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class P0 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    public static final h b(K0.a aVar, boolean z10) {
        AbstractC2633n.e eVarC;
        Method methodC;
        h aVar2;
        a.c cVarC;
        h cVar;
        Method methodM;
        if (AbstractC2614d0.f39033q.a().d(aVar.o().t0())) {
            return l.f39559a;
        }
        AbstractC2637p abstractC2637pF = f1.f39054a.f(aVar.o().j0());
        if (abstractC2637pF instanceof AbstractC2637p.c) {
            AbstractC2637p.c cVar2 = (AbstractC2637p.c) abstractC2637pF;
            a.d dVarF = cVar2.f();
            if (z10) {
                if (dVarF.G()) {
                    cVarC = dVarF.B();
                } else {
                    cVarC = null;
                }
            } else if (dVarF.H()) {
                cVarC = dVarF.C();
            } else {
                cVarC = null;
            }
            Method methodI = cVarC != null ? aVar.o().c0().I(cVar2.d().getString(cVarC.x()), cVar2.d().getString(cVarC.w())) : null;
            if (methodI != null) {
                if (!Modifier.isStatic(methodI.getModifiers())) {
                    cVar = aVar.h0() ? new i.h.a(methodI, f(aVar)) : new i.h.e(methodI);
                } else if (d(aVar)) {
                    cVar = aVar.h0() ? new i.h.b(methodI) : new i.h.f(methodI);
                } else {
                    cVar = aVar.h0() ? new i.h.c(methodI, false, f(aVar)) : new i.h.g(methodI);
                }
                aVar2 = cVar;
            } else if (k.e(aVar.o().j0()) && n.c(aVar.o().j0().g(), AbstractC2945t.f42551d)) {
                Class clsT = o.t(aVar.o().j0().b());
                if (clsT == null || (methodM = o.m(clsT, aVar.o().j0())) == null) {
                    throw new Y0("Underlying property of inline class " + aVar.o() + " should have a field");
                }
                aVar2 = aVar.h0() ? new mb.k.a(methodM, f(aVar)) : new mb.k.b(methodM);
            } else {
                Field fieldS0 = aVar.o().s0();
                if (fieldS0 == null) {
                    throw new Y0("No accessors or field is found for property " + aVar.o());
                }
                aVar2 = c(aVar, z10, fieldS0);
            }
        } else if (abstractC2637pF instanceof AbstractC2637p.a) {
            aVar2 = c(aVar, z10, ((AbstractC2637p.a) abstractC2637pF).b());
        } else {
            if (!(abstractC2637pF instanceof AbstractC2637p.b)) {
                if (!(abstractC2637pF instanceof AbstractC2637p.d)) {
                    throw new Ma.n();
                }
                if (z10) {
                    eVarC = ((AbstractC2637p.d) abstractC2637pF).b();
                } else {
                    eVarC = ((AbstractC2637p.d) abstractC2637pF).c();
                    if (eVarC == null) {
                        throw new Y0("No setter found for property " + aVar.o());
                    }
                }
                Method methodI2 = aVar.o().c0().I(eVarC.c(), eVarC.b());
                if (methodI2 != null) {
                    Modifier.isStatic(methodI2.getModifiers());
                    return aVar.h0() ? new i.h.a(methodI2, f(aVar)) : new i.h.e(methodI2);
                }
                throw new Y0("No accessor found for property " + aVar.o());
            }
            if (z10) {
                methodC = ((AbstractC2637p.b) abstractC2637pF).b();
            } else {
                AbstractC2637p.b bVar = (AbstractC2637p.b) abstractC2637pF;
                methodC = bVar.c();
                if (methodC == null) {
                    throw new Y0("No source found for setter of Java method property: " + bVar.b());
                }
            }
            aVar2 = aVar.h0() ? new i.h.a(methodC, f(aVar)) : new i.h.e(methodC);
        }
        return o.j(aVar2, aVar.j0(), false, 2, null);
    }

    private static final i c(K0.a aVar, boolean z10, Field field) {
        if (g(aVar.o().j0()) || !Modifier.isStatic(field.getModifiers())) {
            if (z10) {
                return aVar.h0() ? new i.f.a(field, f(aVar)) : new i.f.c(field);
            }
            return aVar.h0() ? new i.g.a(field, e(aVar), f(aVar)) : new i.g.c(field, e(aVar));
        }
        if (!d(aVar)) {
            return z10 ? new i.f.e(field) : new i.g.e(field, e(aVar));
        }
        if (z10) {
            return aVar.h0() ? new i.f.b(field) : new i.f.d(field);
        }
        return aVar.h0() ? new i.g.b(field, e(aVar)) : new i.g.d(field, e(aVar));
    }

    private static final boolean d(K0.a aVar) {
        return aVar.o().j0().getAnnotations().k(j1.j());
    }

    private static final boolean e(K0.a aVar) {
        return !J0.l(aVar.o().j0().getType());
    }

    public static final Object f(K0.a aVar) {
        n.g(aVar, "<this>");
        return aVar.o().o0();
    }

    private static final boolean g(Z z10) {
        InterfaceC2939m interfaceC2939mB = z10.b();
        n.f(interfaceC2939mB, "getContainingDeclaration(...)");
        if (!Ub.i.x(interfaceC2939mB)) {
            return false;
        }
        InterfaceC2939m interfaceC2939mB2 = interfaceC2939mB.b();
        if (Ub.i.C(interfaceC2939mB2) || Ub.i.t(interfaceC2939mB2)) {
            return (z10 instanceof N) && Pb.h.f(((N) z10).k0());
        }
        return true;
    }
}
