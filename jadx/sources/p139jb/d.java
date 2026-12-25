package p139jb;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;
import p125ib.e;
import p125ib.p;
import p125ib.q;
import p126ic.AbstractC2530d0;
import p126ic.C0;
import p126ic.C2544k0;
import p126ic.D0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.r0;
import p126ic.v0;
import p167lb.U0;
import p167lb.Y;
import p167lb.Y0;
import p251rb.InterfaceC2934h;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38404a;

        static {
            int[] iArr = new int[q.values().length];
            try {
                iArr[q.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38404a = iArr;
        }
    }

    private static final AbstractC2530d0 a(r0 r0Var, v0 v0Var, List list, boolean z10) {
        C0 c2544k0;
        List listB = v0Var.b();
        n.f(listB, "getParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            p pVar = (p) obj;
            U0 u10 = (U0) pVar.c();
            S sE = u10 != null ? u10.E() : null;
            q qVarD = pVar.d();
            int i12 = qVarD == null ? -1 : a.f38404a[qVarD.ordinal()];
            if (i12 == -1) {
                Object obj2 = listB.get(i10);
                n.f(obj2, "get(...)");
                c2544k0 = new C2544k0((m0) obj2);
            } else if (i12 == 1) {
                N0 n10 = N0.INVARIANT;
                n.d(sE);
                c2544k0 = new D0(n10, sE);
            } else if (i12 == 2) {
                N0 n11 = N0.IN_VARIANCE;
                n.d(sE);
                c2544k0 = new D0(n11, sE);
            } else {
                if (i12 != 3) {
                    throw new Ma.n();
                }
                N0 n12 = N0.OUT_VARIANCE;
                n.d(sE);
                c2544k0 = new D0(n12, sE);
            }
            arrayList.add(c2544k0);
            i10 = i11;
        }
        return V.k(r0Var, v0Var, arrayList, z10, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final p125ib.n b(e eVar, List list, boolean z10, List list2) {
        InterfaceC2934h interfaceC2934hG;
        n.g(eVar, "<this>");
        n.g(list, "arguments");
        n.g(list2, "annotations");
        p012ab.a aVar = null;
        Object[] objArr = 0;
        Y y10 = eVar instanceof Y ? (Y) eVar : null;
        if (y10 == null || (interfaceC2934hG = y10.g()) == null) {
            throw new Y0("Cannot create type for an unsupported classifier: " + eVar + " (" + eVar.getClass() + ')');
        }
        v0 v0VarN = interfaceC2934hG.n();
        n.f(v0VarN, "getTypeConstructor(...)");
        List listB = v0VarN.b();
        n.f(listB, "getParameters(...)");
        if (listB.size() == list.size()) {
            return new U0(a(list2.isEmpty() ? r0.f37907r.k() : r0.f37907r.k(), v0VarN, list, z10), aVar, 2, objArr == true ? 1 : 0);
        }
        throw new IllegalArgumentException("Class declares " + listB.size() + " type parameters, but " + list.size() + " were provided.");
    }
}
