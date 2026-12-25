package p126ic;

import Ma.j;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import Na.X;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p112hc.f;
import p112hc.g;
import p154kc.i;
import p154kc.k;
import p154kc.l;
import p196nc.d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class A0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f37770f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f37771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x0 f37772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f37773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f37774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f37775e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:57:0x0136  */
        /* JADX WARN: Code duplicated, block: B:88:0x01cf  */
        public final S a(S s10, G0 g10, Set set, boolean z10) {
            M0 m0F;
            S type;
            S type2;
            S type3;
            n.g(s10, "<this>");
            n.g(g10, "substitutor");
            M0 m0X0 = s10.X0();
            if (m0X0 instanceof I) {
                I i10 = (I) m0X0;
                AbstractC2530d0 abstractC2530d0C1 = i10.c1();
                if (!abstractC2530d0C1.U0().b().isEmpty() && abstractC2530d0C1.U0().r() != null) {
                    List<m0> listB = abstractC2530d0C1.U0().b();
                    n.f(listB, "getParameters(...)");
                    ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
                    for (m0 m0Var : listB) {
                        B0 c2544k0 = (B0) AbstractC1199u.m0(s10.S0(), m0Var.getIndex());
                        if (!z10 || c2544k0 == null || (type3 = c2544k0.getType()) == null || d.i(type3)) {
                            boolean z11 = set != null && set.contains(m0Var);
                            if (c2544k0 == null || z11) {
                                c2544k0 = new C2544k0(m0Var);
                            } else {
                                E0 e0J = g10.j();
                                S type4 = c2544k0.getType();
                                n.f(type4, "getType(...)");
                                if (e0J.e(type4) == null) {
                                    c2544k0 = new C2544k0(m0Var);
                                }
                            }
                        }
                        arrayList.add(c2544k0);
                    }
                    abstractC2530d0C1 = F0.f(abstractC2530d0C1, arrayList, null, 2, null);
                }
                AbstractC2530d0 abstractC2530d0D1 = i10.d1();
                if (!abstractC2530d0D1.U0().b().isEmpty() && abstractC2530d0D1.U0().r() != null) {
                    List<m0> listB2 = abstractC2530d0D1.U0().b();
                    n.f(listB2, "getParameters(...)");
                    ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(listB2, 10));
                    for (m0 m0Var2 : listB2) {
                        B0 c2544k1 = (B0) AbstractC1199u.m0(s10.S0(), m0Var2.getIndex());
                        if (!z10 || c2544k1 == null || (type2 = c2544k1.getType()) == null || d.i(type2)) {
                            boolean z12 = set != null && set.contains(m0Var2);
                            if (c2544k1 == null || z12) {
                                c2544k1 = new C2544k0(m0Var2);
                            } else {
                                E0 e0J2 = g10.j();
                                S type5 = c2544k1.getType();
                                n.f(type5, "getType(...)");
                                if (e0J2.e(type5) == null) {
                                    c2544k1 = new C2544k0(m0Var2);
                                }
                            }
                        }
                        arrayList2.add(c2544k1);
                    }
                    abstractC2530d0D1 = F0.f(abstractC2530d0D1, arrayList2, null, 2, null);
                }
                m0F = V.e(abstractC2530d0C1, abstractC2530d0D1);
            } else {
                if (!(m0X0 instanceof AbstractC2530d0)) {
                    throw new Ma.n();
                }
                AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) m0X0;
                if (abstractC2530d0.U0().b().isEmpty() || abstractC2530d0.U0().r() == null) {
                    m0F = abstractC2530d0;
                } else {
                    List<m0> listB3 = abstractC2530d0.U0().b();
                    n.f(listB3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(listB3, 10));
                    for (m0 m0Var3 : listB3) {
                        B0 c2544k2 = (B0) AbstractC1199u.m0(s10.S0(), m0Var3.getIndex());
                        if (!z10 || c2544k2 == null || (type = c2544k2.getType()) == null || d.i(type)) {
                            boolean z13 = set != null && set.contains(m0Var3);
                            if (c2544k2 == null || z13) {
                                c2544k2 = new C2544k0(m0Var3);
                            } else {
                                E0 e0J3 = g10.j();
                                S type6 = c2544k2.getType();
                                n.f(type6, "getType(...)");
                                if (e0J3.e(type6) == null) {
                                    c2544k2 = new C2544k0(m0Var3);
                                }
                            }
                        }
                        arrayList3.add(c2544k2);
                    }
                    m0F = F0.f(abstractC2530d0, arrayList3, null, 2, null);
                }
            }
            S sN = g10.n(L0.b(m0F, m0X0), N0.OUT_VARIANCE);
            n.f(sN, "safeSubstitute(...)");
            return sN;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m0 f37776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final G f37777b;

        public b(m0 m0Var, G g10) {
            n.g(m0Var, "typeParameter");
            n.g(g10, ReactProgressBarViewManager.PROP_ATTR);
            this.f37776a = m0Var;
            this.f37777b = g10;
        }

        public final G a() {
            return this.f37777b;
        }

        public final m0 b() {
            return this.f37776a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return n.c(bVar.f37776a, this.f37776a) && n.c(bVar.f37777b, this.f37777b);
        }

        public int hashCode() {
            int iHashCode = this.f37776a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f37777b.hashCode();
        }

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f37776a + ", typeAttr=" + this.f37777b + ')';
        }
    }

    public A0(F f10, x0 x0Var) {
        n.g(f10, "projectionComputer");
        n.g(x0Var, "options");
        this.f37771a = f10;
        this.f37772b = x0Var;
        f fVar = new f("Type parameter upper bound erasure results");
        this.f37773c = fVar;
        this.f37774d = j.b(new y0(this));
        g gVarI = fVar.i(new z0(this));
        n.f(gVarI, "createMemoizedFunction(...)");
        this.f37775e = gVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i c(A0 a10) {
        return l.d(k.f38640L0, a10.toString());
    }

    private final S d(G g10) {
        S sD;
        AbstractC2530d0 abstractC2530d0A = g10.a();
        return (abstractC2530d0A == null || (sD = d.D(abstractC2530d0A)) == null) ? h() : sD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S f(A0 a10, b bVar) {
        return a10.g(bVar.b(), bVar.a());
    }

    private final S g(m0 m0Var, G g10) {
        B0 b0A;
        Set setC = g10.c();
        if (setC != null && setC.contains(m0Var.a())) {
            return d(g10);
        }
        AbstractC2530d0 abstractC2530d0R = m0Var.r();
        n.f(abstractC2530d0R, "getDefaultType(...)");
        Set<m0> setL = d.l(abstractC2530d0R, setC);
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(O.e(AbstractC1199u.w(setL, 10)), 16));
        for (m0 m0Var2 : setL) {
            if (setC == null || !setC.contains(m0Var2)) {
                b0A = this.f37771a.a(m0Var2, g10, this, e(m0Var2, g10.d(m0Var)));
            } else {
                b0A = J0.t(m0Var2, g10);
                n.f(b0A, "makeStarProjection(...)");
            }
            Pair pairA = v.a(m0Var2.n(), b0A);
            linkedHashMap.put(pairA.c(), pairA.d());
        }
        G0 g0G = G0.g(w0.a.e(w0.f37936c, linkedHashMap, false, 2, null));
        n.f(g0G, "create(...)");
        List upperBounds = m0Var.getUpperBounds();
        n.f(upperBounds, "getUpperBounds(...)");
        Set setI = i(g0G, upperBounds, g10);
        if (setI.isEmpty()) {
            return d(g10);
        }
        if (!this.f37772b.a()) {
            if (setI.size() == 1) {
                return (S) AbstractC1199u.H0(setI);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
        List listU0 = AbstractC1199u.U0(setI);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listU0, 10));
        Iterator it = listU0.iterator();
        while (it.hasNext()) {
            arrayList.add(((S) it.next()).X0());
        }
        return p140jc.d.a(arrayList);
    }

    private final i h() {
        return (i) this.f37774d.getValue();
    }

    private final Set i(G0 g10, List list, G g11) {
        Set setB = X.b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            S s10 = (S) it.next();
            InterfaceC2934h interfaceC2934hR = s10.U0().r();
            if (interfaceC2934hR instanceof InterfaceC2931e) {
                setB.add(f37770f.a(s10, g10, g11.c(), this.f37772b.b()));
            } else if (interfaceC2934hR instanceof m0) {
                Set setC = g11.c();
                if (setC == null || !setC.contains(interfaceC2934hR)) {
                    List upperBounds = ((m0) interfaceC2934hR).getUpperBounds();
                    n.f(upperBounds, "getUpperBounds(...)");
                    setB.addAll(i(g10, upperBounds, g11));
                } else {
                    setB.add(d(g11));
                }
            }
            if (!this.f37772b.a()) {
                break;
            }
        }
        return X.a(setB);
    }

    public final S e(m0 m0Var, G g10) {
        n.g(m0Var, "typeParameter");
        n.g(g10, ReactProgressBarViewManager.PROP_ATTR);
        Object objC = this.f37775e.c(new b(m0Var, g10));
        n.f(objC, "invoke(...)");
        return (S) objC;
    }

    public /* synthetic */ A0(F f10, x0 x0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, (i10 & 2) != 0 ? new x0(false, false) : x0Var);
    }
}
