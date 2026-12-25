package p167lb;

import Ab.H;
import Ab.T;
import Jb.C;
import Lb.j;
import Nb.f;
import Pb.d;
import Qb.b;
import Qb.c;
import Sb.p;
import Ub.h;
import Ub.i;
import Ub.k;
import Zb.e;
import java.lang.reflect.Method;
import p026bb.n;
import p098gc.InterfaceC2439b;
import p098gc.InterfaceC2456t;
import p098gc.N;
import p209ob.l;
import p209ob.o;
import p237qb.a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.Z;
import p251rb.a0;
import p251rb.b0;
import p251rb.h0;
import p335xb.AbstractC3126f;
import p335xb.q;
import p335xb.t;
import p335xb.w;
import p335xb.z;

/* JADX INFO: loaded from: classes2.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f39054a = new f1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f39055b = b.f13822d.c(new c("java.lang.Void"));

    private f1() {
    }

    private final l a(Class cls) {
        if (cls.isPrimitive()) {
            return e.f(cls.getSimpleName()).l();
        }
        return null;
    }

    private final boolean b(InterfaceC2951z interfaceC2951z) {
        if (h.p(interfaceC2951z) || h.q(interfaceC2951z)) {
            return true;
        }
        return n.c(interfaceC2951z.getName(), a.f42192e.a()) && interfaceC2951z.k().isEmpty();
    }

    private final AbstractC2633n.e d(InterfaceC2951z interfaceC2951z) {
        return new AbstractC2633n.e(new d.b(e(interfaceC2951z), C.c(interfaceC2951z, false, false, 1, null)));
    }

    private final String e(InterfaceC2928b interfaceC2928b) {
        String strE = T.e(interfaceC2928b);
        if (strE != null) {
            return strE;
        }
        if (interfaceC2928b instanceof a0) {
            String strF = Yb.e.w(interfaceC2928b).getName().f();
            n.f(strF, "asString(...)");
            return H.b(strF);
        }
        if (interfaceC2928b instanceof b0) {
            String strF2 = Yb.e.w(interfaceC2928b).getName().f();
            n.f(strF2, "asString(...)");
            return H.e(strF2);
        }
        String strF3 = interfaceC2928b.getName().f();
        n.f(strF3, "asString(...)");
        return strF3;
    }

    public final b c(Class cls) {
        b bVarM;
        n.g(cls, "klass");
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            n.f(componentType, "getComponentType(...)");
            l lVarA = a(componentType);
            return lVarA != null ? new b(o.f40839A, lVarA.l()) : b.f13822d.c(o.a.f40939i.m());
        }
        if (n.c(cls, Void.TYPE)) {
            return f39055b;
        }
        l lVarA2 = a(cls);
        if (lVarA2 != null) {
            return new b(o.f40839A, lVarA2.n());
        }
        b bVarE = AbstractC3126f.e(cls);
        return (bVarE.i() || (bVarM = p237qb.c.f42196a.m(bVarE.a())) == null) ? bVarE : bVarM;
    }

    public final AbstractC2637p f(Z z10) {
        n.g(z10, "possiblyOverriddenProperty");
        Z zA = ((Z) i.L(z10)).a();
        n.f(zA, "getOriginal(...)");
        if (zA instanceof N) {
            N n10 = (N) zA;
            Lb.o oVarM1 = n10.k0();
            Sb.i.f fVar = Ob.a.f12406d;
            n.f(fVar, "propertySignature");
            Ob.a.d dVar = (Ob.a.d) f.a(oVarM1, fVar);
            if (dVar != null) {
                return new AbstractC2637p.c(zA, oVarM1, dVar, n10.N(), n10.K());
            }
        } else if (zA instanceof Cb.f) {
            Cb.f fVar2 = (Cb.f) zA;
            h0 h0VarM = fVar2.m();
            Gb.a aVar = h0VarM instanceof Gb.a ? (Gb.a) h0VarM : null;
            Hb.l lVarC = aVar != null ? aVar.c() : null;
            if (lVarC instanceof w) {
                return new AbstractC2637p.a(((w) lVarC).V());
            }
            if (lVarC instanceof z) {
                Method methodV = ((z) lVarC).V();
                b0 b0VarJ = fVar2.j();
                h0 h0VarM2 = b0VarJ != null ? b0VarJ.m() : null;
                Gb.a aVar2 = h0VarM2 instanceof Gb.a ? (Gb.a) h0VarM2 : null;
                Hb.l lVarC2 = aVar2 != null ? aVar2.c() : null;
                z zVar = lVarC2 instanceof z ? (z) lVarC2 : null;
                return new AbstractC2637p.b(methodV, zVar != null ? zVar.V() : null);
            }
            throw new Y0("Incorrect resolution sequence for Java field " + zA + " (source = " + lVarC + ')');
        }
        a0 a0VarH = zA.h();
        n.d(a0VarH);
        AbstractC2633n.e eVarD = d(a0VarH);
        b0 b0VarJ2 = zA.j();
        return new AbstractC2637p.d(eVarD, b0VarJ2 != null ? d(b0VarJ2) : null);
    }

    public final AbstractC2633n g(InterfaceC2951z interfaceC2951z) {
        Method methodV;
        d.b bVarB;
        d.b bVarE;
        n.g(interfaceC2951z, "possiblySubstitutedFunction");
        InterfaceC2951z interfaceC2951zA = ((InterfaceC2951z) i.L(interfaceC2951z)).a();
        n.f(interfaceC2951zA, "getOriginal(...)");
        if (!(interfaceC2951zA instanceof InterfaceC2439b)) {
            if (interfaceC2951zA instanceof Cb.e) {
                h0 h0VarM = ((Cb.e) interfaceC2951zA).m();
                Gb.a aVar = h0VarM instanceof Gb.a ? (Gb.a) h0VarM : null;
                Hb.l lVarC = aVar != null ? aVar.c() : null;
                z zVar = lVarC instanceof z ? (z) lVarC : null;
                if (zVar != null && (methodV = zVar.V()) != null) {
                    return new AbstractC2633n.c(methodV);
                }
                throw new Y0("Incorrect resolution sequence for Java method " + interfaceC2951zA);
            }
            if (!(interfaceC2951zA instanceof Cb.b)) {
                if (b(interfaceC2951zA)) {
                    return d(interfaceC2951zA);
                }
                throw new Y0("Unknown origin of " + interfaceC2951zA + " (" + interfaceC2951zA.getClass() + ')');
            }
            h0 h0VarM2 = ((Cb.b) interfaceC2951zA).m();
            Gb.a aVar2 = h0VarM2 instanceof Gb.a ? (Gb.a) h0VarM2 : null;
            Hb.l lVarC2 = aVar2 != null ? aVar2.c() : null;
            if (lVarC2 instanceof t) {
                return new AbstractC2633n.b(((t) lVarC2).V());
            }
            if (lVarC2 instanceof q) {
                q qVar = (q) lVarC2;
                if (qVar.r()) {
                    return new AbstractC2633n.a(qVar.u());
                }
            }
            throw new Y0("Incorrect resolution sequence for Java constructor " + interfaceC2951zA + " (" + lVarC2 + ')');
        }
        InterfaceC2456t interfaceC2456t = (InterfaceC2456t) interfaceC2951zA;
        p pVarK0 = interfaceC2456t.k0();
        if ((pVarK0 instanceof j) && (bVarE = Pb.h.f12919a.e((j) pVarK0, interfaceC2456t.N(), interfaceC2456t.K())) != null) {
            return new AbstractC2633n.e(bVarE);
        }
        if (!(pVarK0 instanceof Lb.e) || (bVarB = Pb.h.f12919a.b((Lb.e) pVarK0, interfaceC2456t.N(), interfaceC2456t.K())) == null) {
            return d(interfaceC2951zA);
        }
        InterfaceC2939m interfaceC2939mB = interfaceC2951z.b();
        n.f(interfaceC2939mB, "getContainingDeclaration(...)");
        if (k.b(interfaceC2939mB)) {
            return new AbstractC2633n.e(bVarB);
        }
        InterfaceC2939m interfaceC2939mB2 = interfaceC2951z.b();
        n.f(interfaceC2939mB2, "getContainingDeclaration(...)");
        if (!k.d(interfaceC2939mB2)) {
            return new AbstractC2633n.d(bVarB);
        }
        InterfaceC2938l interfaceC2938l = (InterfaceC2938l) interfaceC2951z;
        if (interfaceC2938l.h0()) {
            if (!n.c(bVarB.e(), "constructor-impl") || !p308vc.q.x(bVarB.d(), ")V", false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
        } else {
            if (!n.c(bVarB.e(), "constructor-impl")) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
            InterfaceC2931e interfaceC2931eI0 = interfaceC2938l.i0();
            n.f(interfaceC2931eI0, "getConstructedClass(...)");
            String strU = p181mb.o.u(interfaceC2931eI0);
            if (p308vc.q.x(bVarB.d(), ")V", false, 2, null)) {
                bVarB = d.b.c(bVarB, null, p308vc.q.A0(bVarB.d(), "V") + strU, 1, null);
            } else if (!p308vc.q.x(bVarB.d(), strU, false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
        }
        return new AbstractC2633n.e(bVarB);
    }
}
