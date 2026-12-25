package p223pb;

import Na.AbstractC1199u;
import Na.K;
import Qb.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.G0;
import p126ic.N0;
import p126ic.S;
import p224pc.t;
import p251rb.AbstractC2945t;
import p251rb.E;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.c0;
import p251rb.h0;
import p251rb.m0;
import p251rb.t0;
import p265sb.h;
import p293ub.AbstractC3027s;
import p293ub.O;
import p293ub.V;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends O {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final a f41507U = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final t0 b(e eVar, int i10, m0 m0Var) {
            String lowerCase;
            String strF = m0Var.getName().f();
            n.f(strF, "asString(...)");
            if (n.c(strF, "T")) {
                lowerCase = "instance";
            } else if (n.c(strF, "E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strF.toLowerCase(Locale.ROOT);
                n.f(lowerCase, "toLowerCase(...)");
            }
            h hVarB = h.f43060m.b();
            f fVarL = f.l(lowerCase);
            n.f(fVarL, "identifier(...)");
            AbstractC2530d0 abstractC2530d0R = m0Var.r();
            n.f(abstractC2530d0R, "getDefaultType(...)");
            h0 h0Var = h0.f42540a;
            n.f(h0Var, "NO_SOURCE");
            return new V(eVar, null, i10, hVarB, fVarL, abstractC2530d0R, false, false, false, null, h0Var);
        }

        public final e a(b bVar, boolean z10) {
            n.g(bVar, "functionClass");
            List listU = bVar.u();
            e eVar = new e(bVar, null, InterfaceC2928b.a.DECLARATION, z10, null);
            c0 c0VarQ0 = bVar.Q0();
            List listL = AbstractC1199u.l();
            List listL2 = AbstractC1199u.l();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listU) {
                if (((m0) obj).o() != N0.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            Iterable<K> iterableA1 = AbstractC1199u.a1(arrayList);
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(iterableA1, 10));
            for (K k10 : iterableA1) {
                arrayList2.add(e.f41507U.b(eVar, k10.c(), (m0) k10.d()));
            }
            eVar.Y0(null, c0VarQ0, listL, listL2, arrayList2, ((m0) AbstractC1199u.v0(listU)).r(), E.ABSTRACT, AbstractC2945t.f42552e);
            eVar.g1(true);
            return eVar;
        }

        private a() {
        }
    }

    public /* synthetic */ e(InterfaceC2939m interfaceC2939m, e eVar, InterfaceC2928b.a aVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2939m, eVar, aVar, z10);
    }

    private final InterfaceC2951z w1(List list) {
        f fVar;
        int size = k().size() - list.size();
        boolean z10 = true;
        if (size == 0) {
            List listK = k();
            n.f(listK, "getValueParameters(...)");
            List<Pair> listC1 = AbstractC1199u.c1(list, listK);
            if (listC1 != null && listC1.isEmpty()) {
                return this;
            }
            for (Pair pair : listC1) {
                if (!n.c((f) pair.getFirst(), ((t0) pair.getSecond()).getName())) {
                }
            }
            return this;
        }
        List<t0> listK2 = k();
        n.f(listK2, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listK2, 10));
        for (t0 t0Var : listK2) {
            f name = t0Var.getName();
            n.f(name, "getName(...)");
            int index = t0Var.getIndex();
            int i10 = index - size;
            if (i10 >= 0 && (fVar = (f) list.get(i10)) != null) {
                name = fVar;
            }
            arrayList.add(t0Var.z0(this, name, index));
        }
        AbstractC3027s.c cVarZ0 = Z0(G0.f37790b);
        if (list.isEmpty()) {
            z10 = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((f) it.next()) == null) {
                }
            }
            z10 = false;
        }
        AbstractC3027s.c cVarP = cVarZ0.G(z10).b(arrayList).p(a());
        n.f(cVarP, "setOriginal(...)");
        InterfaceC2951z interfaceC2951zT0 = super.T0(cVarP);
        n.d(interfaceC2951zT0);
        return interfaceC2951zT0;
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2951z
    public boolean I() {
        return false;
    }

    @Override // p293ub.O, p293ub.AbstractC3027s
    /* JADX INFO: renamed from: S0 */
    protected AbstractC3027s v1(InterfaceC2939m interfaceC2939m, InterfaceC2951z interfaceC2951z, InterfaceC2928b.a aVar, f fVar, h hVar, h0 h0Var) {
        n.g(interfaceC2939m, "newOwner");
        n.g(aVar, "kind");
        n.g(hVar, "annotations");
        n.g(h0Var, "source");
        return new e(interfaceC2939m, (e) interfaceC2951z, aVar, s());
    }

    @Override // p293ub.AbstractC3027s
    protected InterfaceC2951z T0(AbstractC3027s.c cVar) {
        n.g(cVar, "configuration");
        e eVar = (e) super.T0(cVar);
        if (eVar == null) {
            return null;
        }
        List listK = eVar.k();
        n.f(listK, "getValueParameters(...)");
        if (listK != null && listK.isEmpty()) {
            return eVar;
        }
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            S type = ((t0) it.next()).getType();
            n.f(type, "getType(...)");
            if (p209ob.h.d(type) != null) {
                List listK2 = eVar.k();
                n.f(listK2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList(AbstractC1199u.w(listK2, 10));
                Iterator it2 = listK2.iterator();
                while (it2.hasNext()) {
                    S type2 = ((t0) it2.next()).getType();
                    n.f(type2, "getType(...)");
                    arrayList.add(p209ob.h.d(type2));
                }
                return eVar.w1(arrayList);
            }
        }
        return eVar;
    }

    @Override // p293ub.AbstractC3027s, p251rb.D
    public boolean v() {
        return false;
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2951z
    public boolean z() {
        return false;
    }

    private e(InterfaceC2939m interfaceC2939m, e eVar, InterfaceC2928b.a aVar, boolean z10) {
        super(interfaceC2939m, eVar, h.f43060m.b(), t.f41606i, aVar, h0.f42540a);
        m1(true);
        o1(z10);
        f1(false);
    }
}
