package Nb;

import Lb.o;
import Lb.r;
import Lb.s;
import Lb.t;
import Lb.v;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static final r a(r rVar, h hVar) {
        n.g(rVar, "<this>");
        n.g(hVar, "typeTable");
        if (rVar.j0()) {
            return rVar.R();
        }
        if (rVar.k0()) {
            return hVar.a(rVar.S());
        }
        return null;
    }

    public static final List b(Lb.c cVar, h hVar) {
        n.g(cVar, "<this>");
        n.g(hVar, "typeTable");
        List listB0 = cVar.B0();
        if (listB0.isEmpty()) {
            listB0 = null;
        }
        if (listB0 == null) {
            List<Integer> listA0 = cVar.A0();
            n.f(listA0, "getContextReceiverTypeIdList(...)");
            listB0 = new ArrayList(AbstractC1199u.w(listA0, 10));
            for (Integer num : listA0) {
                n.d(num);
                listB0.add(hVar.a(num.intValue()));
            }
        }
        return listB0;
    }

    public static final List c(Lb.j jVar, h hVar) {
        n.g(jVar, "<this>");
        n.g(hVar, "typeTable");
        List listC0 = jVar.c0();
        if (listC0.isEmpty()) {
            listC0 = null;
        }
        if (listC0 == null) {
            List<Integer> listB0 = jVar.b0();
            n.f(listB0, "getContextReceiverTypeIdList(...)");
            listC0 = new ArrayList(AbstractC1199u.w(listB0, 10));
            for (Integer num : listB0) {
                n.d(num);
                listC0.add(hVar.a(num.intValue()));
            }
        }
        return listC0;
    }

    public static final List d(o oVar, h hVar) {
        n.g(oVar, "<this>");
        n.g(hVar, "typeTable");
        List listB0 = oVar.b0();
        if (listB0.isEmpty()) {
            listB0 = null;
        }
        if (listB0 == null) {
            List<Integer> listA0 = oVar.a0();
            n.f(listA0, "getContextReceiverTypeIdList(...)");
            listB0 = new ArrayList(AbstractC1199u.w(listA0, 10));
            for (Integer num : listA0) {
                n.d(num);
                listB0.add(hVar.a(num.intValue()));
            }
        }
        return listB0;
    }

    public static final r e(s sVar, h hVar) {
        n.g(sVar, "<this>");
        n.g(hVar, "typeTable");
        if (sVar.h0()) {
            r rVarX = sVar.X();
            n.f(rVarX, "getExpandedType(...)");
            return rVarX;
        }
        if (sVar.i0()) {
            return hVar.a(sVar.Y());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
    }

    public static final r f(r rVar, h hVar) {
        n.g(rVar, "<this>");
        n.g(hVar, "typeTable");
        if (rVar.o0()) {
            return rVar.b0();
        }
        if (rVar.p0()) {
            return hVar.a(rVar.c0());
        }
        return null;
    }

    public static final boolean g(Lb.j jVar) {
        n.g(jVar, "<this>");
        return jVar.z0() || jVar.A0();
    }

    public static final boolean h(o oVar) {
        n.g(oVar, "<this>");
        return oVar.w0() || oVar.x0();
    }

    public static final r i(Lb.c cVar, h hVar) {
        n.g(cVar, "<this>");
        n.g(hVar, "typeTable");
        if (cVar.s1()) {
            return cVar.N0();
        }
        if (cVar.t1()) {
            return hVar.a(cVar.O0());
        }
        return null;
    }

    public static final r j(r rVar, h hVar) {
        n.g(rVar, "<this>");
        n.g(hVar, "typeTable");
        if (rVar.r0()) {
            return rVar.e0();
        }
        if (rVar.s0()) {
            return hVar.a(rVar.f0());
        }
        return null;
    }

    public static final r k(Lb.j jVar, h hVar) {
        n.g(jVar, "<this>");
        n.g(hVar, "typeTable");
        if (jVar.z0()) {
            return jVar.j0();
        }
        if (jVar.A0()) {
            return hVar.a(jVar.k0());
        }
        return null;
    }

    public static final r l(o oVar, h hVar) {
        n.g(oVar, "<this>");
        n.g(hVar, "typeTable");
        if (oVar.w0()) {
            return oVar.i0();
        }
        if (oVar.x0()) {
            return hVar.a(oVar.j0());
        }
        return null;
    }

    public static final r m(Lb.j jVar, h hVar) {
        n.g(jVar, "<this>");
        n.g(hVar, "typeTable");
        if (jVar.B0()) {
            r rVarL0 = jVar.l0();
            n.f(rVarL0, "getReturnType(...)");
            return rVarL0;
        }
        if (jVar.C0()) {
            return hVar.a(jVar.m0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    public static final r n(o oVar, h hVar) {
        n.g(oVar, "<this>");
        n.g(hVar, "typeTable");
        if (oVar.y0()) {
            r rVarK0 = oVar.k0();
            n.f(rVarK0, "getReturnType(...)");
            return rVarK0;
        }
        if (oVar.z0()) {
            return hVar.a(oVar.l0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    public static final List o(Lb.c cVar, h hVar) {
        n.g(cVar, "<this>");
        n.g(hVar, "typeTable");
        List listE1 = cVar.e1();
        if (listE1.isEmpty()) {
            listE1 = null;
        }
        if (listE1 == null) {
            List<Integer> listD1 = cVar.d1();
            n.f(listD1, "getSupertypeIdList(...)");
            listE1 = new ArrayList(AbstractC1199u.w(listD1, 10));
            for (Integer num : listD1) {
                n.d(num);
                listE1.add(hVar.a(num.intValue()));
            }
        }
        return listE1;
    }

    public static final r p(r.b bVar, h hVar) {
        n.g(bVar, "<this>");
        n.g(hVar, "typeTable");
        if (bVar.B()) {
            return bVar.y();
        }
        if (bVar.C()) {
            return hVar.a(bVar.z());
        }
        return null;
    }

    public static final r q(v vVar, h hVar) {
        n.g(vVar, "<this>");
        n.g(hVar, "typeTable");
        if (vVar.S()) {
            r rVarM = vVar.M();
            n.f(rVarM, "getType(...)");
            return rVarM;
        }
        if (vVar.T()) {
            return hVar.a(vVar.N());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    public static final r r(s sVar, h hVar) {
        n.g(sVar, "<this>");
        n.g(hVar, "typeTable");
        if (sVar.l0()) {
            r rVarE0 = sVar.e0();
            n.f(rVarE0, "getUnderlyingType(...)");
            return rVarE0;
        }
        if (sVar.m0()) {
            return hVar.a(sVar.f0());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
    }

    public static final List s(t tVar, h hVar) {
        n.g(tVar, "<this>");
        n.g(hVar, "typeTable");
        List listS = tVar.S();
        if (listS.isEmpty()) {
            listS = null;
        }
        if (listS == null) {
            List<Integer> listR = tVar.R();
            n.f(listR, "getUpperBoundIdList(...)");
            listS = new ArrayList(AbstractC1199u.w(listR, 10));
            for (Integer num : listR) {
                n.d(num);
                listS.add(hVar.a(num.intValue()));
            }
        }
        return listS;
    }

    public static final r t(v vVar, h hVar) {
        n.g(vVar, "<this>");
        n.g(hVar, "typeTable");
        if (vVar.U()) {
            return vVar.O();
        }
        if (vVar.V()) {
            return hVar.a(vVar.P());
        }
        return null;
    }
}
