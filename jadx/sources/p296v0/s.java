package p296v0;

import K0.r;
import Ma.D;
import Na.AbstractC1199u;
import Z.g;
import androidx.compose.ui.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.p;
import p170m0.i;
import p170m0.j;
import p170m0.m;
import p198o0.AbstractC2691d0;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.C2687b0;
import p198o0.I;
import p198o0.x0;
import p198o0.y0;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.c f44451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f44452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final I f44453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f44454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f44455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s f44456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f44457g;

    static final class a extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ C3040g f44458r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C3040g c3040g) {
            super(1);
            this.f44458r = c3040g;
        }

        public final void a(C c10) {
            A.q(c10, this.f44458r.p());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((C) obj);
            return D.f10906a;
        }
    }

    static final class b extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f44459r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f44459r = str;
        }

        public final void a(C c10) {
            A.m(c10, this.f44459r);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((C) obj);
            return D.f10906a;
        }
    }

    public static final class c extends e.c implements x0 {

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        final /* synthetic */ Function1 f44460E;

        c(Function1 function1) {
            this.f44460E = function1;
        }

        @Override // p198o0.x0
        public void P(C c10) {
            this.f44460E.c(c10);
        }
    }

    public s(e.c cVar, boolean z10, I i10, l lVar) {
        this.f44451a = cVar;
        this.f44452b = z10;
        this.f44453c = i10;
        this.f44454d = lVar;
        this.f44457g = i10.w();
    }

    private final boolean A() {
        return this.f44452b && this.f44454d.B();
    }

    private final void D(List list, l lVar) {
        if (this.f44454d.z()) {
            return;
        }
        F(this, list, false, false, 6, null);
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            s sVar = (s) list.get(size2);
            if (!sVar.A()) {
                lVar.C(sVar.f44454d);
                sVar.D(list, lVar);
            }
        }
    }

    public static /* synthetic */ List F(s sVar, List list, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = new ArrayList();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return sVar.E(list, z10, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v7 */
    private final g a(i iVar) {
        ?? H10;
        s sVarT = t();
        if (sVarT == null) {
            return g.f19054e.a();
        }
        C2687b0 c2687b0Q0 = sVarT.f44453c.q0();
        int iA = AbstractC2695f0.a(8);
        if ((c2687b0Q0.i() & iA) == 0) {
            H10 = 0;
            break;
        }
        e.c cVarK = c2687b0Q0.k();
        loop0: while (true) {
            if (cVarK != null) {
                if ((cVarK.o1() & iA) != 0) {
                    H10 = cVarK;
                    ?? cVar = 0;
                    while (H10 != 0) {
                        if (H10 instanceof x0) {
                            if (((x0) H10).z()) {
                                break loop0;
                            }
                        } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                            e.c cVarN1 = ((AbstractC2705m) H10).N1();
                            int i10 = 0;
                            H10 = H10;
                            cVar = cVar;
                            while (cVarN1 != null) {
                                if ((cVarN1.o1() & iA) != 0) {
                                    i10++;
                                    cVar = cVar;
                                    if (i10 == 1) {
                                        H10 = cVarN1;
                                    } else {
                                        if (cVar == 0) {
                                            cVar = new I.c(new e.c[16], 0);
                                        }
                                        if (H10 != 0) {
                                            cVar.b(H10);
                                            H10 = 0;
                                        }
                                        cVar.b(cVarN1);
                                    }
                                }
                                cVarN1 = cVarN1.k1();
                                H10 = H10;
                                cVar = cVar;
                            }
                            if (i10 == 1) {
                            }
                        }
                        H10 = AbstractC2703k.h(cVar);
                    }
                }
                if ((cVarK.j1() & iA) != 0) {
                    cVarK = cVarK.k1();
                }
            }
            H10 = 0;
            break;
        }
        x0 x0Var = (x0) H10;
        AbstractC2691d0 abstractC2691d0I = x0Var != null ? AbstractC2703k.i(x0Var, AbstractC2695f0.a(8)) : null;
        return abstractC2691d0I == null ? sVarT.a(iVar) : i.b0(abstractC2691d0I, iVar, false, 2, null);
    }

    private final void c(List list) {
        C3040g c3040gF = t.f(this);
        if (c3040gF != null && this.f44454d.B() && !list.isEmpty()) {
            list.add(d(c3040gF, new a(c3040gF)));
        }
        l lVar = this.f44454d;
        x xVar = x.f44485a;
        if (lVar.n(xVar.d()) && !list.isEmpty() && this.f44454d.B()) {
            List list2 = (List) m.a(this.f44454d, xVar.d());
            String str = list2 != null ? (String) AbstractC1199u.l0(list2) : null;
            if (str != null) {
                list.add(0, d(null, new b(str)));
            }
        }
    }

    private final s d(C3040g c3040g, Function1 function1) {
        l lVar = new l();
        lVar.F(false);
        lVar.E(false);
        function1.c(lVar);
        s sVar = new s(new c(function1), false, new I(true, c3040g != null ? t.g(this) : t.e(this)), lVar);
        sVar.f44455e = true;
        sVar.f44456f = this;
        return sVar;
    }

    private final void e(I i10, List list, boolean z10) {
        I.c cVarE0 = i10.E0();
        Object[] objArr = cVarE0.f7230q;
        int iO = cVarE0.o();
        for (int i11 = 0; i11 < iO; i11++) {
            I i12 = (I) objArr[i11];
            if (i12.a() && (z10 || !i12.x())) {
                if (i12.q0().p(AbstractC2695f0.a(8))) {
                    list.add(t.a(i12, this.f44452b));
                } else {
                    e(i12, list, z10);
                }
            }
        }
    }

    private final List g(List list, List list2) {
        F(this, list, false, false, 6, null);
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            s sVar = (s) list.get(size2);
            if (sVar.A()) {
                list2.add(sVar);
            } else if (!sVar.f44454d.z()) {
                sVar.g(list, list2);
            }
        }
        return list2;
    }

    static /* synthetic */ List h(s sVar, List list, List list2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list2 = new ArrayList();
        }
        return sVar.g(list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v3, types: [I.c] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [I.c] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [I.c] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [I.c] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v10 */
    private final x0 i() {
        ?? H10;
        ?? r10 = 0;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        if (!this.f44454d.B()) {
            C2687b0 c2687b0Q0 = this.f44453c.q0();
            int iA = AbstractC2695f0.a(8);
            if ((c2687b0Q0.i() & iA) != 0) {
                loop3: for (e.c cVarK = c2687b0Q0.k(); cVarK != null; cVarK = cVarK.k1()) {
                    if ((cVarK.o1() & iA) != 0) {
                        H10 = cVarK;
                        ?? cVar = 0;
                        while (true) {
                            if (H10 != 0) {
                                if (H10 instanceof x0) {
                                    if (((x0) H10).z()) {
                                        r10 = H10;
                                    }
                                } else if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                                    e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                    int i10 = 0;
                                    H10 = H10;
                                    cVar = cVar;
                                    while (cVarN1 != null) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i10++;
                                            cVar = cVar;
                                            if (i10 == 1) {
                                                H10 = cVarN1;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new I.c(new e.c[16], 0);
                                                }
                                                if (H10 != 0) {
                                                    cVar.b(H10);
                                                    H10 = 0;
                                                }
                                                cVar.b(cVarN1);
                                            }
                                        }
                                        cVarN1 = cVarN1.k1();
                                        H10 = H10;
                                        cVar = cVar;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                H10 = AbstractC2703k.h(cVar);
                            }
                        }
                    }
                    if ((cVarK.j1() & iA) == 0) {
                        break;
                    }
                }
            }
        } else {
            C2687b0 c2687b0Q1 = this.f44453c.q0();
            int iA2 = AbstractC2695f0.a(8);
            if ((c2687b0Q1.i() & iA2) != 0) {
                e.c cVarK2 = c2687b0Q1.k();
                H10 = 0;
                while (cVarK2 != null) {
                    if ((cVarK2.o1() & iA2) != 0) {
                        ?? H11 = cVarK2;
                        ?? cVar2 = 0;
                        while (H11 != 0) {
                            if (H11 instanceof x0) {
                                x0 x0Var = (x0) H11;
                                if (x0Var.z()) {
                                    if (x0Var.d1()) {
                                        return x0Var;
                                    }
                                    if (H10 == 0) {
                                        H10 = x0Var;
                                    }
                                }
                            } else if ((H11.o1() & iA2) != 0 && (H11 instanceof AbstractC2705m)) {
                                e.c cVarN2 = ((AbstractC2705m) H11).N1();
                                int i11 = 0;
                                H11 = H11;
                                cVar2 = cVar2;
                                while (cVarN2 != null) {
                                    if ((cVarN2.o1() & iA2) != 0) {
                                        i11++;
                                        cVar2 = cVar2;
                                        if (i11 == 1) {
                                            H11 = cVarN2;
                                        } else {
                                            if (cVar2 == 0) {
                                                cVar2 = new I.c(new e.c[16], 0);
                                            }
                                            if (H11 != 0) {
                                                cVar2.b(H11);
                                                H11 = 0;
                                            }
                                            cVar2.b(cVarN2);
                                        }
                                    }
                                    cVarN2 = cVarN2.k1();
                                    H11 = H11;
                                    cVar2 = cVar2;
                                }
                                if (i11 == 1) {
                                }
                            }
                            H11 = AbstractC2703k.h(cVar2);
                        }
                    }
                    if ((cVarK2.j1() & iA2) == 0) {
                        break;
                    }
                    cVarK2 = cVarK2.k1();
                    H10 = H10;
                }
                r10 = H10;
            }
        }
        return (x0) r10;
    }

    public static /* synthetic */ List o(s sVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = !sVar.f44452b;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        return sVar.n(z10, z11, z12);
    }

    public final boolean B() {
        AbstractC2691d0 abstractC2691d0F = f();
        if (abstractC2691d0F != null) {
            return abstractC2691d0F.F2();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final boolean C() {
        if (this.f44455e || !v().isEmpty()) {
            return false;
        }
        I iW0 = this.f44453c.w0();
        while (iW0 != null) {
            l lVarD = iW0.d();
            if (lVarD != null && lVarD.B()) {
                if (iW0 == null) {
                    return true;
                }
                return false;
            }
            iW0 = iW0.w0();
        }
        iW0 = null;
        if (iW0 == null) {
            return true;
        }
        return false;
    }

    public final List E(List list, boolean z10, boolean z11) {
        if (this.f44455e) {
            return AbstractC1199u.l();
        }
        e(this.f44453c, list, z11);
        if (z10) {
            c(list);
        }
        return list;
    }

    public final s b() {
        return new s(this.f44451a, true, this.f44453c, this.f44454d);
    }

    public final AbstractC2691d0 f() {
        AbstractC2691d0 abstractC2691d0I;
        if (!this.f44455e) {
            x0 x0VarI = i();
            return (x0VarI == null || (abstractC2691d0I = AbstractC2703k.i(x0VarI, AbstractC2695f0.a(8))) == null) ? this.f44453c.W() : abstractC2691d0I;
        }
        s sVarT = t();
        if (sVarT != null) {
            return sVarT.f();
        }
        return null;
    }

    public final g j() {
        i iVarV;
        AbstractC2691d0 abstractC2691d0F = f();
        if (abstractC2691d0F != null) {
            if (!abstractC2691d0F.a()) {
                abstractC2691d0F = null;
            }
            if (abstractC2691d0F != null && (iVarV = abstractC2691d0F.v()) != null) {
                return a(iVarV);
            }
        }
        return g.f19054e.a();
    }

    public final g k() {
        g gVarB;
        AbstractC2691d0 abstractC2691d0F = f();
        if (abstractC2691d0F != null) {
            if (!abstractC2691d0F.a()) {
                abstractC2691d0F = null;
            }
            if (abstractC2691d0F != null && (gVarB = j.b(abstractC2691d0F)) != null) {
                return gVarB;
            }
        }
        return g.f19054e.a();
    }

    public final g l() {
        g gVarC;
        AbstractC2691d0 abstractC2691d0F = f();
        if (abstractC2691d0F != null) {
            if (!abstractC2691d0F.a()) {
                abstractC2691d0F = null;
            }
            if (abstractC2691d0F != null && (gVarC = j.c(abstractC2691d0F)) != null) {
                return gVarC;
            }
        }
        return g.f19054e.a();
    }

    public final List m() {
        return o(this, false, false, false, 7, null);
    }

    public final List n(boolean z10, boolean z11, boolean z12) {
        if (!z10 && this.f44454d.z()) {
            return AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList();
        return A() ? h(this, arrayList, null, 2, null) : E(arrayList, z11, z12);
    }

    public final l p() {
        if (!A()) {
            return this.f44454d;
        }
        l lVarP = this.f44454d.p();
        D(new ArrayList(), lVarP);
        return lVarP;
    }

    public final int q() {
        return this.f44457g;
    }

    public final m r() {
        return this.f44453c;
    }

    public final I s() {
        return this.f44453c;
    }

    public final s t() {
        I iW0;
        s sVar = this.f44456f;
        if (sVar != null) {
            return sVar;
        }
        if (!this.f44452b) {
            iW0 = null;
            break;
        }
        iW0 = this.f44453c.w0();
        while (true) {
            if (iW0 != null) {
                l lVarD = iW0.d();
                if (lVarD != null && lVarD.B()) {
                    break;
                }
                iW0 = iW0.w0();
            } else {
                iW0 = null;
                break;
            }
        }
        if (iW0 == null) {
            iW0 = this.f44453c.w0();
            while (iW0 != null) {
                if (!iW0.q0().p(AbstractC2695f0.a(8))) {
                    iW0 = iW0.w0();
                }
            }
            iW0 = null;
        }
        if (iW0 == null) {
            return null;
        }
        return t.a(iW0, this.f44452b);
    }

    public final long u() {
        AbstractC2691d0 abstractC2691d0F = f();
        if (abstractC2691d0F != null) {
            if (!abstractC2691d0F.a()) {
                abstractC2691d0F = null;
            }
            if (abstractC2691d0F != null) {
                return j.e(abstractC2691d0F);
            }
        }
        return Z.e.f19049b.c();
    }

    public final List v() {
        return o(this, false, true, false, 4, null);
    }

    public final long w() {
        AbstractC2691d0 abstractC2691d0F = f();
        return abstractC2691d0F != null ? abstractC2691d0F.g() : r.f8097b.a();
    }

    public final g x() {
        x0 x0VarI = i();
        return x0VarI == null ? this.f44453c.W().g3() : y0.c(x0VarI.e0(), y0.a(this.f44454d));
    }

    public final l y() {
        return this.f44454d;
    }

    public final boolean z() {
        return this.f44455e;
    }
}
