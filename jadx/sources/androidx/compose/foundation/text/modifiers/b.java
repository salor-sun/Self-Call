package androidx.compose.foundation.text.modifiers;

import B.A;
import B0.AbstractC0689h;
import C.f;
import C.g;
import I0.d;
import I0.i;
import I0.k;
import I0.s;
import K0.v;
import Na.AbstractC1199u;
import Z.h;
import android.os.Trace;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.InterfaceC1631c0;
import p001a0.P;
import p001a0.S;
import p001a0.Z;
import p001a0.w0;
import p026bb.n;
import p029c0.c;
import p170m0.AbstractC2659b;
import p170m0.r;
import p170m0.t;
import p198o0.AbstractC2712u;
import p198o0.D;
import p198o0.G;
import p198o0.InterfaceC2711t;
import p198o0.x0;
import p198o0.y0;
import p296v0.C;
import p338y0.C3206d;
import p338y0.C3224m;
import p338y0.M0;
import p338y0.N0;
import p338y0.R0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e.c implements D, InterfaceC2711t, x0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private C3206d f21682E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private R0 f21683F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private AbstractC0689h.b f21684G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Function1 f21685H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f21686I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f21687J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f21688K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f21689L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private List f21690M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private Function1 f21691N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private g f21692O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Function1 f21693P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private Map f21694Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private f f21695R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private Function1 f21696S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private a f21697T;

    public /* synthetic */ b(C3206d c3206d, R0 r10, AbstractC0689h.b bVar, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function2, g gVar, InterfaceC1631c0 interfaceC1631c0, A a10, Function1 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3206d, r10, bVar, function1, i10, z10, i11, i12, list, function2, gVar, interfaceC1631c0, a10, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R1(b bVar, List list) {
        N0 n0B;
        N0 n0B2 = bVar.Y1().b();
        if (n0B2 == null || (n0B = N0.b(n0B2, new M0(n0B2.k().j(), bVar.f21683F.J((16777214 & 1) != 0 ? Z.f19739b.e() : Z.f19739b.e(), (16777214 & 2) != 0 ? v.f8105b.a() : 0L, (16777214 & 4) != 0 ? null : null, (16777214 & 8) != 0 ? null : null, (16777214 & 16) != 0 ? null : null, (16777214 & 32) != 0 ? null : null, (16777214 & 64) != 0 ? null : null, (16777214 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? v.f8105b.a() : 0L, (16777214 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : null, (16777214 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? null : null, (16777214 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : null, (16777214 & 2048) != 0 ? Z.f19739b.e() : 0L, (16777214 & 4096) != 0 ? null : null, (16777214 & 8192) != 0 ? null : null, (16777214 & 16384) != 0 ? null : null, (16777214 & 32768) != 0 ? i.f7309b.g() : 0, (16777214 & 65536) != 0 ? k.f7323b.f() : 0, (16777214 & 131072) != 0 ? v.f8105b.a() : 0L, (16777214 & 262144) != 0 ? null : null, (16777214 & 524288) != 0 ? null : null, (16777214 & 1048576) != 0 ? I0.e.f7263b.b() : 0, (16777214 & 2097152) != 0 ? d.f7258b.c() : 0, (16777214 & 4194304) != 0 ? null : null, (16777214 & 8388608) != 0 ? null : null), n0B2.k().g(), n0B2.k().e(), n0B2.k().h(), n0B2.k().f(), n0B2.k().b(), n0B2.k().d(), n0B2.k().c(), n0B2.k().a(), (DefaultConstructorMarker) null), 0L, 2, null)) == null) {
            n0B = null;
        } else {
            list.add(n0B);
        }
        return n0B != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S1(b bVar, C3206d c3206d) {
        bVar.d2(c3206d);
        bVar.a2();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T1(b bVar, boolean z10) {
        a aVar = bVar.f21697T;
        if (aVar == null) {
            return false;
        }
        Function1 function1 = bVar.f21693P;
        if (function1 != null) {
            n.d(aVar);
            function1.c(aVar);
        }
        a aVar2 = bVar.f21697T;
        if (aVar2 != null) {
            aVar2.f(z10);
        }
        bVar.a2();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U1(b bVar) {
        bVar.V1();
        bVar.a2();
        return true;
    }

    private final f Y1() {
        if (this.f21695R == null) {
            this.f21695R = new f(this.f21682E, this.f21683F, this.f21684G, this.f21686I, this.f21687J, this.f21688K, this.f21689L, this.f21690M, null, null);
        }
        f fVar = this.f21695R;
        n.d(fVar);
        return fVar;
    }

    private final f Z1(K0.d dVar) {
        f fVarA;
        a aVar = this.f21697T;
        if (aVar != null && aVar.d() && (fVarA = aVar.a()) != null) {
            fVarA.j(dVar);
            return fVarA;
        }
        f fVarY1 = Y1();
        fVarY1.j(dVar);
        return fVarY1;
    }

    private final void a2() {
        y0.b(this);
        G.b(this);
        AbstractC2712u.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D c2(m mVar, m.a aVar) {
        m.a.L(aVar, mVar, 0, 0, 0.0f, 4, null);
        return Ma.D.f10906a;
    }

    private final boolean d2(C3206d c3206d) {
        a aVar = this.f21697T;
        if (aVar != null) {
            if (n.c(c3206d, aVar.c())) {
                return false;
            }
            aVar.g(c3206d);
            f fVarA = aVar.a();
            if (fVarA == null) {
                return false;
            }
            fVarA.n(c3206d, this.f21683F, this.f21684G, this.f21686I, this.f21687J, this.f21688K, this.f21689L, AbstractC1199u.l(), null);
            return true;
        }
        a aVar2 = new a(this.f21682E, c3206d, false, null, 12, null);
        f fVar = new f(c3206d, this.f21683F, this.f21684G, this.f21686I, this.f21687J, this.f21688K, this.f21689L, AbstractC1199u.l(), null, null);
        fVar.j(Y1().a());
        aVar2.e(fVar);
        this.f21697T = aVar2;
        return true;
    }

    @Override // p198o0.x0
    public void P(C c10) {
        Function1 function1 = this.f21696S;
        if (function1 == null) {
            function1 = new Function1() { // from class: C.i
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.R1(this.f2278q, (List) obj));
                }
            };
            this.f21696S = function1;
        }
        p296v0.A.s(c10, this.f21682E);
        a aVar = this.f21697T;
        if (aVar != null) {
            p296v0.A.u(c10, aVar.c());
            p296v0.A.r(c10, aVar.d());
        }
        p296v0.A.v(c10, null, new Function1() { // from class: C.j
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.S1(this.f2279q, (C3206d) obj));
            }
        }, 1, null);
        p296v0.A.x(c10, null, new Function1() { // from class: C.k
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.T1(this.f2280q, ((Boolean) obj).booleanValue()));
            }
        }, 1, null);
        p296v0.A.b(c10, null, new p012ab.a() { // from class: C.l
            @Override // p012ab.a
            public final Object invoke() {
                return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.U1(this.f2281q));
            }
        }, 1, null);
        p296v0.A.g(c10, null, function1, 1, null);
    }

    public final void V1() {
        this.f21697T = null;
    }

    public final void W1(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (z11 || z12 || z13) {
            Y1().n(this.f21682E, this.f21683F, this.f21684G, this.f21686I, this.f21687J, this.f21688K, this.f21689L, this.f21690M, null);
        }
        if (t1()) {
            if (z11 || (z10 && this.f21696S != null)) {
                y0.b(this);
            }
            if (z11 || z12 || z13) {
                G.b(this);
                AbstractC2712u.a(this);
            }
            if (z10) {
                AbstractC2712u.a(this);
            }
        }
    }

    public final void X1(c cVar) {
        o(cVar);
    }

    public final t b2(j jVar, r rVar, long j10) {
        return d0(jVar, rVar, j10);
    }

    @Override // p198o0.D
    public t d0(j jVar, r rVar, long j10) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            f fVarZ1 = Z1(jVar);
            boolean zE = fVarZ1.e(j10, jVar.getLayoutDirection());
            N0 n0C = fVarZ1.c();
            n0C.v().l().a();
            if (zE) {
                G.a(this);
                Function1 function1 = this.f21685H;
                if (function1 != null) {
                    function1.c(n0C);
                }
                Map linkedHashMap = this.f21694Q;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(AbstractC2659b.a(), Integer.valueOf(Math.round(n0C.h())));
                linkedHashMap.put(AbstractC2659b.b(), Integer.valueOf(Math.round(n0C.j())));
                this.f21694Q = linkedHashMap;
            }
            Function1 function2 = this.f21691N;
            if (function2 != null) {
                function2.c(n0C.y());
            }
            final m mVarU = rVar.U(K0.b.f8068b.b((int) (n0C.z() >> 32), (int) (n0C.z() >> 32), (int) (n0C.z() & 4294967295L), (int) (n0C.z() & 4294967295L)));
            int iZ = (int) (n0C.z() >> 32);
            int iZ2 = (int) (n0C.z() & 4294967295L);
            Map map = this.f21694Q;
            n.d(map);
            return jVar.z0(iZ, iZ2, map, new Function1() { // from class: C.h
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return androidx.compose.foundation.text.modifiers.b.c2(mVarU, (androidx.compose.ui.layout.m.a) obj);
                }
            });
        } finally {
            Trace.endSection();
        }
    }

    public final boolean e2(Function1 function1, Function1 function2, g gVar, Function1 function3) {
        boolean z10;
        if (this.f21685H != function1) {
            this.f21685H = function1;
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f21691N != function2) {
            this.f21691N = function2;
            z10 = true;
        }
        if (!n.c(this.f21692O, gVar)) {
            this.f21692O = gVar;
            z10 = true;
        }
        if (this.f21693P == function3) {
            return z10;
        }
        this.f21693P = function3;
        return true;
    }

    public final boolean f2(InterfaceC1631c0 interfaceC1631c0, R0 r10) {
        return (n.c(interfaceC1631c0, null) && r10.F(this.f21683F)) ? false : true;
    }

    public final boolean g2(R0 r10, List list, int i10, int i11, boolean z10, AbstractC0689h.b bVar, int i12, A a10) {
        boolean z11 = !this.f21683F.G(r10);
        this.f21683F = r10;
        if (!n.c(this.f21690M, list)) {
            this.f21690M = list;
            z11 = true;
        }
        if (this.f21689L != i10) {
            this.f21689L = i10;
            z11 = true;
        }
        if (this.f21688K != i11) {
            this.f21688K = i11;
            z11 = true;
        }
        if (this.f21687J != z10) {
            this.f21687J = z10;
            z11 = true;
        }
        if (!n.c(this.f21684G, bVar)) {
            this.f21684G = bVar;
            z11 = true;
        }
        if (!s.g(this.f21686I, i12)) {
            this.f21686I = i12;
            z11 = true;
        }
        if (n.c(null, a10)) {
            return z11;
        }
        return true;
    }

    public final boolean h2(C3206d c3206d) {
        boolean zC = n.c(this.f21682E.i(), c3206d.i());
        boolean z10 = (zC && this.f21682E.l(c3206d)) ? false : true;
        if (z10) {
            this.f21682E = c3206d;
        }
        if (!zC) {
            V1();
        }
        return z10;
    }

    @Override // p198o0.InterfaceC2711t
    public void o(c cVar) {
        if (t1()) {
            S sF = cVar.T0().F();
            N0 n0C = Z1(cVar).c();
            C3224m c3224mV = n0C.v();
            boolean z10 = true;
            boolean z11 = n0C.i() && !s.g(this.f21686I, s.f7354a.e());
            if (z11) {
                Z.g gVarA = h.a(Z.e.f19049b.c(), Z.k.d((((long) Float.floatToRawIntBits((int) (n0C.z() >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (n0C.z() & 4294967295L))) & 4294967295L)));
                sF.l();
                S.d(sF, gVarA, 0, 2, null);
            }
            try {
                I0.j jVarA = this.f21683F.A();
                if (jVarA == null) {
                    jVarA = I0.j.f7318b.b();
                }
                I0.j jVar = jVarA;
                w0 w0VarX = this.f21683F.x();
                if (w0VarX == null) {
                    w0VarX = w0.f19787d.a();
                }
                w0 w0Var = w0VarX;
                p029c0.g gVarI = this.f21683F.i();
                if (gVarI == null) {
                    gVarI = p029c0.j.f27566a;
                }
                p029c0.g gVar = gVarI;
                P pG = this.f21683F.g();
                if (pG != null) {
                    C3224m.F(c3224mV, sF, pG, this.f21683F.d(), w0Var, jVar, gVar, 0, 64, null);
                } else {
                    Z.a aVar = Z.f19739b;
                    long jE = aVar.e();
                    if (jE == 16) {
                        jE = this.f21683F.h() != 16 ? this.f21683F.h() : aVar.a();
                    }
                    c3224mV.C(sF, (32 & 2) != 0 ? Z.f19739b.e() : jE, (32 & 4) != 0 ? null : w0Var, (32 & 8) != 0 ? null : jVar, (32 & 16) == 0 ? gVar : null, (32 & 32) != 0 ? p029c0.f.f27561h.a() : 0);
                }
                if (z11) {
                    sF.g();
                }
                a aVar2 = this.f21697T;
                if (!((aVar2 == null || !aVar2.d()) ? C.m.a(this.f21682E) : false)) {
                    List list = this.f21690M;
                    if (list != null && !list.isEmpty()) {
                        z10 = false;
                    }
                    if (z10) {
                        return;
                    }
                }
                cVar.g1();
            } catch (Throwable th) {
                if (z11) {
                    sF.g();
                }
                throw th;
            }
        }
    }

    @Override // androidx.compose.ui.e.c
    public boolean r1() {
        return false;
    }

    private b(C3206d c3206d, R0 r10, AbstractC0689h.b bVar, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function2, g gVar, InterfaceC1631c0 interfaceC1631c0, A a10, Function1 function3) {
        this.f21682E = c3206d;
        this.f21683F = r10;
        this.f21684G = bVar;
        this.f21685H = function1;
        this.f21686I = i10;
        this.f21687J = z10;
        this.f21688K = i11;
        this.f21689L = i12;
        this.f21690M = list;
        this.f21691N = function2;
        this.f21692O = gVar;
        this.f21693P = function3;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C3206d f21698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C3206d f21699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f21700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f21701d;

        public a(C3206d c3206d, C3206d c3206d2, boolean z10, f fVar) {
            this.f21698a = c3206d;
            this.f21699b = c3206d2;
            this.f21700c = z10;
            this.f21701d = fVar;
        }

        public final f a() {
            return this.f21701d;
        }

        public final C3206d b() {
            return this.f21698a;
        }

        public final C3206d c() {
            return this.f21699b;
        }

        public final boolean d() {
            return this.f21700c;
        }

        public final void e(f fVar) {
            this.f21701d = fVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return n.c(this.f21698a, aVar.f21698a) && n.c(this.f21699b, aVar.f21699b) && this.f21700c == aVar.f21700c && n.c(this.f21701d, aVar.f21701d);
        }

        public final void f(boolean z10) {
            this.f21700c = z10;
        }

        public final void g(C3206d c3206d) {
            this.f21699b = c3206d;
        }

        public int hashCode() {
            int iHashCode = ((((this.f21698a.hashCode() * 31) + this.f21699b.hashCode()) * 31) + Boolean.hashCode(this.f21700c)) * 31;
            f fVar = this.f21701d;
            return iHashCode + (fVar == null ? 0 : fVar.hashCode());
        }

        public String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.f21698a) + ", substitution=" + ((Object) this.f21699b) + ", isShowingSubstitution=" + this.f21700c + ", layoutCache=" + this.f21701d + ')';
        }

        public /* synthetic */ a(C3206d c3206d, C3206d c3206d2, boolean z10, f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(c3206d, c3206d2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : fVar);
        }
    }
}
