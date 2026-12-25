package Jb;

import p126ic.B0;
import p126ic.J0;
import p126ic.N0;
import p126ic.Q;
import p126ic.S;
import p126ic.v0;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.N;
import p251rb.a0;
import p251rb.l0;
import p251rb.m0;

/* JADX INFO: renamed from: Jb.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0963j {
    public static final String a(InterfaceC2931e interfaceC2931e, G g10) {
        p026bb.n.g(interfaceC2931e, "klass");
        p026bb.n.g(g10, "typeMappingConfiguration");
        String strE = g10.e(interfaceC2931e);
        if (strE != null) {
            return strE;
        }
        InterfaceC2939m interfaceC2939mB = interfaceC2931e.b();
        p026bb.n.f(interfaceC2939mB, "getContainingDeclaration(...)");
        String strH = Qb.h.b(interfaceC2931e.getName()).h();
        p026bb.n.f(strH, "getIdentifier(...)");
        if (interfaceC2939mB instanceof N) {
            Qb.c cVarF = ((N) interfaceC2939mB).f();
            if (cVarF.c()) {
                return strH;
            }
            return p308vc.q.G(cVarF.a(), '.', '/', false, 4, null) + '/' + strH;
        }
        InterfaceC2931e interfaceC2931e2 = interfaceC2939mB instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mB : null;
        if (interfaceC2931e2 == null) {
            throw new IllegalArgumentException("Unexpected container: " + interfaceC2939mB + " for " + interfaceC2931e);
        }
        String strC = g10.c(interfaceC2931e2);
        if (strC == null) {
            strC = a(interfaceC2931e2, g10);
        }
        return strC + '$' + strH;
    }

    public static /* synthetic */ String b(InterfaceC2931e interfaceC2931e, G g10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            g10 = H.f7919a;
        }
        return a(interfaceC2931e, g10);
    }

    public static final boolean c(InterfaceC2927a interfaceC2927a) {
        p026bb.n.g(interfaceC2927a, "descriptor");
        if (interfaceC2927a instanceof InterfaceC2938l) {
            return true;
        }
        S sE = interfaceC2927a.e();
        p026bb.n.d(sE);
        if (!p209ob.i.D0(sE)) {
            return false;
        }
        S sE2 = interfaceC2927a.e();
        p026bb.n.d(sE2);
        return (J0.l(sE2) || (interfaceC2927a instanceof a0)) ? false : true;
    }

    public static final Object d(S s10, t tVar, I i10, G g10, q qVar, p012ab.o oVar) {
        Object objD;
        S s11;
        Object objD2;
        p026bb.n.g(s10, "kotlinType");
        p026bb.n.g(tVar, "factory");
        p026bb.n.g(i10, "mode");
        p026bb.n.g(g10, "typeMappingConfiguration");
        p026bb.n.g(oVar, "writeGenericType");
        S sB = g10.b(s10);
        if (sB != null) {
            return d(sB, tVar, i10, g10, qVar, oVar);
        }
        if (p209ob.h.r(s10)) {
            return d(p209ob.p.a(s10), tVar, i10, g10, qVar, oVar);
        }
        p140jc.s sVar = p140jc.s.f38434a;
        Object objB = J.b(sVar, s10, tVar, i10);
        if (objB != null) {
            Object objA = J.a(tVar, objB, i10.d());
            oVar.r(s10, objA, i10);
            return objA;
        }
        v0 v0VarU0 = s10.U0();
        if (v0VarU0 instanceof Q) {
            Q q10 = (Q) v0VarU0;
            S sI = q10.i();
            if (sI == null) {
                sI = g10.f(q10.m());
            }
            return d(p196nc.d.D(sI), tVar, i10, g10, qVar, oVar);
        }
        InterfaceC2934h interfaceC2934hR = v0VarU0.r();
        if (interfaceC2934hR == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + s10);
        }
        if (p154kc.l.m(interfaceC2934hR)) {
            Object objE = tVar.e("error/NonExistentClass");
            g10.a(s10, (InterfaceC2931e) interfaceC2934hR);
            return objE;
        }
        boolean z10 = interfaceC2934hR instanceof InterfaceC2931e;
        if (z10 && p209ob.i.d0(s10)) {
            if (s10.S0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            B0 b10 = (B0) s10.S0().get(0);
            S type = b10.getType();
            p026bb.n.f(type, "getType(...)");
            if (b10.b() == N0.IN_VARIANCE) {
                objD2 = tVar.e("java/lang/Object");
            } else {
                N0 n0B = b10.b();
                p026bb.n.f(n0B, "getProjectionKind(...)");
                objD2 = d(type, tVar, i10.f(n0B, true), g10, qVar, oVar);
            }
            return tVar.a('[' + tVar.d(objD2));
        }
        if (!z10) {
            if (interfaceC2934hR instanceof m0) {
                S sO = p196nc.d.o((m0) interfaceC2934hR);
                if (s10.V0()) {
                    sO = p196nc.d.B(sO);
                }
                return d(sO, tVar, i10, g10, null, p266sc.i.l());
            }
            if ((interfaceC2934hR instanceof l0) && i10.b()) {
                return d(((l0) interfaceC2934hR).M(), tVar, i10, g10, qVar, oVar);
            }
            throw new UnsupportedOperationException("Unknown type " + s10);
        }
        if (Ub.k.b(interfaceC2934hR) && !i10.c() && (s11 = (S) p126ic.H.a(sVar, s10)) != null) {
            return d(s11, tVar, i10.g(), g10, qVar, oVar);
        }
        if (i10.e() && p209ob.i.m0((InterfaceC2931e) interfaceC2934hR)) {
            objD = tVar.f();
        } else {
            InterfaceC2931e interfaceC2931e = (InterfaceC2931e) interfaceC2934hR;
            InterfaceC2931e interfaceC2931eA = interfaceC2931e.a();
            p026bb.n.f(interfaceC2931eA, "getOriginal(...)");
            objD = g10.d(interfaceC2931eA);
            if (objD == null) {
                if (interfaceC2931e.l() == EnumC2932f.ENUM_ENTRY) {
                    InterfaceC2939m interfaceC2939mB = interfaceC2931e.b();
                    p026bb.n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC2931e = (InterfaceC2931e) interfaceC2939mB;
                }
                InterfaceC2931e interfaceC2931eA2 = interfaceC2931e.a();
                p026bb.n.f(interfaceC2931eA2, "getOriginal(...)");
                objD = tVar.e(a(interfaceC2931eA2, g10));
            }
        }
        oVar.r(s10, objD, i10);
        return objD;
    }

    public static /* synthetic */ Object e(S s10, t tVar, I i10, G g10, q qVar, p012ab.o oVar, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            oVar = p266sc.i.l();
        }
        return d(s10, tVar, i10, g10, qVar, oVar);
    }
}
