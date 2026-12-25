package p209ob;

import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import Qb.f;
import Wb.g;
import Wb.x;
import Yb.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.S;
import p126ic.V;
import p126ic.s0;
import p196nc.d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p265sb.c;
import p265sb.l;
import p266sc.a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static final int a(S s10) {
        n.g(s10, "<this>");
        c cVarH = s10.getAnnotations().h(o.a.f40881D);
        if (cVarH == null) {
            return 0;
        }
        g gVar = (g) O.j(cVarH.a(), o.f40865q);
        n.e(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((Wb.n) gVar).b()).intValue();
    }

    public static final AbstractC2530d0 b(i iVar, p265sb.h hVar, S s10, List list, List list2, List list3, S s11, boolean z10) {
        n.g(iVar, "builtIns");
        n.g(hVar, "annotations");
        n.g(list, "contextReceiverTypes");
        n.g(list2, "parameterTypes");
        n.g(s11, "returnType");
        List listG = g(s10, list, list2, list3, s11, iVar);
        InterfaceC2931e interfaceC2931eF = f(iVar, list2.size() + list.size() + (s10 == null ? 0 : 1), z10);
        if (s10 != null) {
            hVar = u(hVar, iVar);
        }
        if (!list.isEmpty()) {
            hVar = t(hVar, iVar, list.size());
        }
        return V.h(s0.b(hVar), interfaceC2931eF, listG);
    }

    public static final f d(S s10) {
        String str;
        n.g(s10, "<this>");
        c cVarH = s10.getAnnotations().h(o.a.f40883E);
        if (cVarH == null) {
            return null;
        }
        Object objJ0 = AbstractC1199u.J0(cVarH.a().values());
        x xVar = objJ0 instanceof x ? (x) objJ0 : null;
        if (xVar != null && (str = (String) xVar.b()) != null) {
            if (!f.n(str)) {
                str = null;
            }
            if (str != null) {
                return f.l(str);
            }
        }
        return null;
    }

    public static final List e(S s10) {
        n.g(s10, "<this>");
        p(s10);
        int iA = a(s10);
        if (iA == 0) {
            return AbstractC1199u.l();
        }
        List listSubList = s10.S0().subList(0, iA);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((B0) it.next()).getType());
        }
        return arrayList;
    }

    public static final InterfaceC2931e f(i iVar, int i10, boolean z10) {
        n.g(iVar, "builtIns");
        InterfaceC2931e interfaceC2931eY = z10 ? iVar.Y(i10) : iVar.D(i10);
        n.d(interfaceC2931eY);
        return interfaceC2931eY;
    }

    public static final List g(S s10, List list, List list2, List list3, S s11, i iVar) {
        f fVar;
        i iVar2;
        n.g(list, "contextReceiverTypes");
        n.g(list2, "parameterTypes");
        n.g(s11, "returnType");
        n.g(iVar, "builtIns");
        int i10 = 0;
        ArrayList arrayList = new ArrayList(list2.size() + list.size() + (s10 != null ? 1 : 0) + 1);
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(d.d((S) it.next()));
        }
        arrayList.addAll(arrayList2);
        a.a(arrayList, s10 != null ? d.d(s10) : null);
        for (Object obj : list2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            S sC = (S) obj;
            if (list3 == null || (fVar = (f) list3.get(i10)) == null || fVar.m()) {
                fVar = null;
            }
            if (fVar != null) {
                Qb.c cVar = o.a.f40883E;
                f fVar2 = o.f40861m;
                String strF = fVar.f();
                n.f(strF, "asString(...)");
                Map mapF = O.f(v.a(fVar2, new x(strF)));
                iVar2 = iVar;
                sC = d.C(sC, p265sb.h.f43060m.a(AbstractC1199u.E0(sC.getAnnotations(), new l(iVar2, cVar, mapF, false, 8, null))));
            } else {
                iVar2 = iVar;
            }
            arrayList.add(d.d(sC));
            i10 = i11;
            iVar = iVar2;
        }
        arrayList.add(d.d(s11));
        return arrayList;
    }

    private static final p223pb.f h(Qb.d dVar) {
        if (!dVar.f() || dVar.e()) {
            return null;
        }
        p223pb.g gVarA = p223pb.g.f41517c.a();
        Qb.c cVarD = dVar.m().d();
        String strF = dVar.j().f();
        n.f(strF, "asString(...)");
        return gVarA.b(cVarD, strF);
    }

    public static final p223pb.f i(S s10) {
        n.g(s10, "<this>");
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (interfaceC2934hR != null) {
            return j(interfaceC2934hR);
        }
        return null;
    }

    public static final p223pb.f j(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        if ((interfaceC2939m instanceof InterfaceC2931e) && i.C0(interfaceC2939m)) {
            return h(e.p(interfaceC2939m));
        }
        return null;
    }

    public static final S k(S s10) {
        n.g(s10, "<this>");
        p(s10);
        if (!s(s10)) {
            return null;
        }
        return ((B0) s10.S0().get(a(s10))).getType();
    }

    public static final S l(S s10) {
        n.g(s10, "<this>");
        p(s10);
        S type = ((B0) AbstractC1199u.v0(s10.S0())).getType();
        n.f(type, "getType(...)");
        return type;
    }

    public static final List m(S s10) {
        n.g(s10, "<this>");
        p(s10);
        List listS0 = s10.S0();
        return listS0.subList(a(s10) + (n(s10) ? 1 : 0), listS0.size() - 1);
    }

    public static final boolean n(S s10) {
        n.g(s10, "<this>");
        return p(s10) && s(s10);
    }

    public static final boolean o(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        p223pb.f fVarJ = j(interfaceC2939m);
        return n.c(fVarJ, pb.f.a.f41513f) || n.c(fVarJ, pb.f.d.f41516f);
    }

    public static final boolean p(S s10) {
        n.g(s10, "<this>");
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        return interfaceC2934hR != null && o(interfaceC2934hR);
    }

    public static final boolean q(S s10) {
        n.g(s10, "<this>");
        return n.c(i(s10), pb.f.a.f41513f);
    }

    public static final boolean r(S s10) {
        n.g(s10, "<this>");
        return n.c(i(s10), pb.f.d.f41516f);
    }

    private static final boolean s(S s10) {
        return s10.getAnnotations().h(o.a.f40879C) != null;
    }

    public static final p265sb.h t(p265sb.h hVar, i iVar, int i10) {
        n.g(hVar, "<this>");
        n.g(iVar, "builtIns");
        Qb.c cVar = o.a.f40881D;
        return hVar.k(cVar) ? hVar : p265sb.h.f43060m.a(AbstractC1199u.E0(hVar, new l(iVar, cVar, O.f(v.a(o.f40865q, new Wb.n(i10))), false, 8, null)));
    }

    public static final p265sb.h u(p265sb.h hVar, i iVar) {
        n.g(hVar, "<this>");
        n.g(iVar, "builtIns");
        Qb.c cVar = o.a.f40879C;
        return hVar.k(cVar) ? hVar : p265sb.h.f43060m.a(AbstractC1199u.E0(hVar, new l(iVar, cVar, O.i(), false, 8, null)));
    }
}
