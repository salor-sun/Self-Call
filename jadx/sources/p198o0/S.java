package p198o0;

import K0.o;
import K0.r;
import Ma.D;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.s;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.p;
import p170m0.AbstractC2658a;
import p170m0.i;
import p170m0.t;
import p170m0.y;
import p225q.O;
import p225q.P;

/* JADX INFO: loaded from: classes.dex */
public abstract class S extends m implements j, Y {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final b f40054E = new b(null);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Function1 f40055F = a.f40065r;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f40056A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final m.a f40057B = n.a(this);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private w0 f40058C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private O f40059D;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private c f40060v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Function1 f40061w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private s0 f40062x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f40063y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f40064z;

    static final class a extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f40065r = new a();

        a() {
            super(1);
        }

        public final void a(s0 s0Var) {
            if (s0Var.y0()) {
                s0Var.a().j1(s0Var);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((s0) obj);
            return D.f10906a;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    private final class c implements y {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f40066q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private long f40067r = K0.n.f8087b.a();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f40068s = r.f8097b.a();

        public c() {
        }

        @Override // K0.l
        public float P0() {
            return S.this.P0();
        }

        public final boolean a() {
            return this.f40066q;
        }

        public final long b() {
            return this.f40067r;
        }

        public final long g() {
            return this.f40068s;
        }

        @Override // K0.d
        public float getDensity() {
            return S.this.getDensity();
        }

        public final void o(boolean z10) {
            this.f40066q = z10;
        }

        @Override // p170m0.y
        public void o0(s sVar, float f10) {
            S.this.B1(sVar, f10);
        }

        @Override // p170m0.y
        public i v() {
            this.f40066q = true;
            i iVarV = S.this.v();
            if (K0.n.f(this.f40067r, K0.n.f8087b.a())) {
                this.f40067r = o.d(p170m0.j.f(iVarV));
                this.f40068s = iVarV.g();
            }
            S.this.p1().b0().H();
            return iVarV;
        }

        public final void y(long j10) {
            this.f40067r = j10;
        }

        public final void z(long j10) {
            this.f40068s = j10;
        }
    }

    static final class d extends p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ long f40071s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ long f40072t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ s0 f40073u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j10, long j11, s0 s0Var) {
            super(0);
            this.f40071s = j10;
            this.f40072t = j11;
            this.f40073u = s0Var;
        }

        public final void a() {
            S.this.u1().o(false);
            S.this.u1().y(this.f40071s);
            S.this.u1().z(this.f40072t);
            Function1 function1A = this.f40073u.b().A();
            if (function1A != null) {
                function1A.c(S.this.u1());
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class e implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f40074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f40075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f40076c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1 f40077d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1 f40078e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ S f40079f;

        e(int i10, int i11, Map map, Function1 function1, Function1 function2, S s10) {
            this.f40074a = i10;
            this.f40075b = i11;
            this.f40076c = map;
            this.f40077d = function1;
            this.f40078e = function2;
            this.f40079f = s10;
        }

        @Override // p170m0.t
        public Function1 A() {
            return this.f40077d;
        }

        @Override // p170m0.t
        public int getHeight() {
            return this.f40075b;
        }

        @Override // p170m0.t
        public int getWidth() {
            return this.f40074a;
        }

        @Override // p170m0.t
        public Map y() {
            return this.f40076c;
        }

        @Override // p170m0.t
        public void z() {
            this.f40078e.c(this.f40079f.s1());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A1(P p10) {
        I i10;
        Object[] objArr = p10.f41724b;
        long[] jArr = p10.f41723a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j10 = jArr[i11];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j10) < 128 && (i10 = (I) ((I0) objArr[(i11 << 3) + i13]).get()) != null) {
                        if (c0()) {
                            i10.p1(false);
                        } else {
                            i10.t1(false);
                        }
                    }
                    j10 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x009f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final void a1(I i10, s sVar) {
        char c10;
        long j10;
        long j11;
        long j12;
        int i11;
        int i12;
        long[] jArr;
        long[] jArr2;
        long j13;
        int i13;
        char c11;
        long j14;
        int i14;
        int i15;
        int i16;
        boolean z10;
        O o10 = this.f40059D;
        char c12 = 7;
        long j15 = -9187201950435737472L;
        int i17 = 8;
        if (o10 != null) {
            Object[] objArr = o10.f41702c;
            long[] jArr3 = o10.f41700a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i18 = 0;
                j11 = 128;
                while (true) {
                    long j16 = jArr3[i18];
                    j12 = 255;
                    if ((((~j16) << c12) & j16 & j15) != j15) {
                        int i19 = 8 - ((~(i18 - length)) >>> 31);
                        int i20 = 0;
                        while (i20 < i19) {
                            if ((j16 & 255) < 128) {
                                c11 = c12;
                                P p10 = (P) objArr[(i18 << 3) + i20];
                                j14 = j15;
                                Object[] objArr2 = p10.f41724b;
                                long[] jArr4 = p10.f41723a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i21 = i17;
                                    int i22 = 0;
                                    while (true) {
                                        int i23 = length2;
                                        long j17 = jArr4[i22];
                                        jArr2 = jArr3;
                                        j13 = j16;
                                        if ((((~j17) << c11) & j17 & j14) != j14) {
                                            int i24 = 8 - ((~(i22 - i23)) >>> 31);
                                            int i25 = 0;
                                            while (i25 < i24) {
                                                if ((j17 & 255) < 128) {
                                                    int i26 = (i22 << 3) + i25;
                                                    I i27 = (I) ((I0) objArr2[i26]).get();
                                                    i15 = i25;
                                                    if (i27 != null) {
                                                        boolean zA = i27.a();
                                                        i16 = i20;
                                                        z10 = zA;
                                                        if (!z10) {
                                                            p10.A(i26);
                                                        }
                                                    } else {
                                                        i16 = i20;
                                                    }
                                                    if (!z10) {
                                                        p10.A(i26);
                                                    }
                                                } else {
                                                    i15 = i25;
                                                    i16 = i20;
                                                }
                                                j17 >>= i21;
                                                i25 = i15 + 1;
                                                i20 = i16;
                                            }
                                            i13 = i20;
                                            if (i24 != i21) {
                                                break;
                                            }
                                        } else {
                                            i13 = i20;
                                        }
                                        length2 = i23;
                                        if (i22 == length2) {
                                            break;
                                        }
                                        i22++;
                                        jArr3 = jArr2;
                                        j16 = j13;
                                        i20 = i13;
                                        i21 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j13 = j16;
                                    i13 = i20;
                                }
                                i14 = 8;
                            } else {
                                jArr2 = jArr3;
                                j13 = j16;
                                i13 = i20;
                                c11 = c12;
                                j14 = j15;
                                i14 = i17;
                            }
                            i17 = i14;
                            j16 = j13 >> i14;
                            c12 = c11;
                            j15 = j14;
                            i20 = i13 + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c10 = c12;
                        j10 = j15;
                        if (i19 != i17) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c10 = c12;
                        j10 = j15;
                    }
                    if (i18 == length) {
                        break;
                    }
                    i18++;
                    c12 = c10;
                    j15 = j10;
                    jArr3 = jArr;
                    i17 = 8;
                }
            } else {
                c10 = 7;
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
        }
        O o11 = this.f40059D;
        if (o11 != null) {
            long[] jArr5 = o11.f41700a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i28 = 0;
                while (true) {
                    long j18 = jArr5[i28];
                    if ((((~j18) << c10) & j18 & j10) != j10) {
                        int i29 = 8 - ((~(i28 - length3)) >>> 31);
                        for (int i30 = 0; i30 < i29; i30++) {
                            if ((j18 & j12) < j11) {
                                int i31 = (i28 << 3) + i30;
                                if (((P) o11.f41702c[i31]).d()) {
                                    o11.v(i31);
                                }
                            }
                            j18 >>= 8;
                        }
                        if (i29 != 8) {
                            break;
                        }
                    }
                    if (i28 == length3) {
                        break;
                    } else {
                        i28++;
                    }
                }
            }
        }
        O o12 = this.f40059D;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (o12 == null) {
            i11 = 0;
            i12 = 1;
            o12 = new O(i11, i12, defaultConstructorMarker);
            this.f40059D = o12;
        } else {
            i11 = 0;
            i12 = 1;
        }
        Object objE = o12.e(sVar);
        if (objE == null) {
            objE = new P(i11, i12, null);
            o12.x(sVar, objE);
        }
        ((P) objE).w(new I0(i10));
    }

    private final void d1(s0 s0Var, long j10, long j11) {
        p0 snapshotObserver;
        O o10 = this.f40059D;
        w0 w0Var = this.f40058C;
        if (w0Var == null) {
            w0Var = new w0();
            this.f40058C = w0Var;
        }
        n0 n0VarV0 = p1().v0();
        if (n0VarV0 != null && (snapshotObserver = n0VarV0.getSnapshotObserver()) != null) {
            snapshotObserver.h(s0Var, f40055F, new d(j10, j11, s0Var));
        }
        w0Var.d(c0(), this, o10);
    }

    static /* synthetic */ void e1(S s10, s0 s0Var, long j10, long j11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureRulers-OSxE8f4");
        }
        if ((i10 & 2) != 0) {
            j10 = K0.n.f8087b.a();
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = r.f8097b.a();
        }
        s10.d1(s0Var, j12, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[LOOP:0: B:11:0x001e->B:21:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[EDGE_INSN: B:27:0x0058->B:22:0x0058 BREAK  A[LOOP:0: B:11:0x001e->B:21:0x0055], SYNTHETIC] */
    public final void j1(s0 s0Var) {
        if (this.f40056A) {
            return;
        }
        Function1 function1A = s0Var.b().A();
        O o10 = this.f40059D;
        if (function1A != null) {
            e1(this, s0Var, 0L, 0L, 6, null);
            this.f40061w = function1A;
            return;
        }
        if (o10 != null) {
            Object[] objArr = o10.f41702c;
            long[] jArr = o10.f41700a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                A1((P) objArr[(i10 << 3) + i12]);
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            o10.k();
        }
    }

    private final S l1(s sVar) {
        S s10 = this;
        while (true) {
            w0 w0Var = s10.f40058C;
            if (w0Var != null && w0Var.b(sVar)) {
                return s10;
            }
            S sR1 = s10.r1();
            if (sR1 == null) {
                return s10;
            }
            s10 = sR1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c u1() {
        c cVar = this.f40060v;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f40060v = cVar2;
        return cVar2;
    }

    public final void B1(s sVar, float f10) {
        w0 w0Var = this.f40058C;
        if (w0Var == null) {
            w0Var = new w0();
            this.f40058C = w0Var;
        }
        w0Var.e(sVar, f10);
    }

    public abstract void C1();

    public void D1(boolean z10) {
        this.f40063y = z10;
    }

    public final void E1(boolean z10) {
        this.f40056A = z10;
    }

    public final void F1(boolean z10) {
        this.f40064z = z10;
    }

    @Override // p198o0.Y
    public void K(boolean z10) {
        S sR1 = r1();
        I iP1 = sR1 != null ? sR1.p1() : null;
        if (p026bb.n.c(iP1, p1())) {
            D1(z10);
            return;
        }
        if ((iP1 != null ? iP1.d0() : null) != I.e.LayingOut) {
            if ((iP1 != null ? iP1.d0() : null) != I.e.LookaheadLayingOut) {
                return;
            }
        }
        D1(z10);
    }

    @Override // p170m0.u
    public final int L(AbstractC2658a abstractC2658a) {
        int iC1;
        if (o1() && (iC1 = c1(abstractC2658a)) != Integer.MIN_VALUE) {
            return iC1 + K0.n.h(s0());
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.layout.j
    public t V0(int i10, int i11, Map map, Function1 function1, Function1 function2) {
        if (!((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0)) {
            p156l0.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new e(i10, i11, map, function1, function2, this);
    }

    @Override // p170m0.h
    public boolean c0() {
        return false;
    }

    public abstract int c1(AbstractC2658a abstractC2658a);

    /* JADX WARN: Code duplicated, block: B:66:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x011b A[LOOP:2: B:57:0x00ee->B:67:0x011b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x011e A[EDGE_INSN: B:80:0x011e->B:68:0x011e BREAK  A[LOOP:2: B:57:0x00ee->B:67:0x011b], SYNTHETIC] */
    public final void k1(t tVar) {
        char c10;
        O o10 = this.f40059D;
        char c11 = 7;
        if (tVar == null) {
            if (o10 != null) {
                Object[] objArr = o10.f41702c;
                long[] jArr = o10.f41700a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i10 != length) {
                                break;
                                break;
                            }
                            i10++;
                        } else {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((j10 & 255) < 128) {
                                    A1((P) objArr[(i10 << 3) + i12]);
                                }
                                j10 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            } else if (i10 != length) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
            }
            if (o10 != null) {
                o10.k();
            }
            w0 w0Var = this.f40058C;
            if (w0Var != null) {
                w0Var.a();
                return;
            }
            return;
        }
        if (this.f40056A) {
            return;
        }
        Function1 function1A = tVar.A();
        if (function1A != null) {
            boolean z10 = this.f40061w != function1A;
            long jA = K0.n.f8087b.a();
            long jA2 = r.f8097b.a();
            if (!z10 && u1().a()) {
                i iVarV = v();
                jA = o.d(p170m0.j.f(iVarV));
                jA2 = iVarV.g();
                z10 = (K0.n.f(jA, u1().b()) && r.e(jA2, u1().g())) ? false : true;
            }
            long j11 = jA;
            long j12 = jA2;
            if (z10) {
                s0 s0Var = this.f40062x;
                if (s0Var != null) {
                    s0Var.c(tVar);
                } else {
                    s0Var = new s0(tVar, this);
                    this.f40062x = s0Var;
                }
                d1(s0Var, j11, j12);
                this.f40061w = tVar.A();
                return;
            }
            return;
        }
        if (o10 != null) {
            Object[] objArr2 = o10.f41702c;
            long[] jArr2 = o10.f41700a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i13 = 0;
                while (true) {
                    long j13 = jArr2[i13];
                    if ((((~j13) << c11) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j13 & 255) < 128) {
                                A1((P) objArr2[(i13 << 3) + i15]);
                            }
                            j13 >>= 8;
                            i15++;
                            c11 = c11;
                        }
                        c10 = c11;
                        if (i14 != 8) {
                            break;
                        }
                    } else {
                        c10 = c11;
                    }
                    if (i13 == length2) {
                        break;
                    }
                    i13++;
                    c11 = c10;
                }
            }
            o10.k();
        }
    }

    public final float m1(s sVar, float f10) {
        if (this.f40056A) {
            return f10;
        }
        S s10 = this;
        while (true) {
            w0 w0Var = s10.f40058C;
            float fC = w0Var != null ? w0Var.c(sVar, Float.NaN) : Float.NaN;
            if (!Float.isNaN(fC)) {
                s10.a1(p1(), sVar);
                return sVar.a(fC, s10.v(), v());
            }
            S sR1 = s10.r1();
            if (sR1 == null) {
                s10.a1(p1(), sVar);
                return f10;
            }
            s10 = sR1;
        }
    }

    public abstract S n1();

    public abstract boolean o1();

    public abstract I p1();

    public abstract t q1();

    public abstract S r1();

    public final m.a s1() {
        return this.f40057B;
    }

    public abstract long t1();

    public abstract i v();

    protected final void v1(AbstractC2691d0 abstractC2691d0) {
        AbstractC2684a abstractC2684aY;
        AbstractC2691d0 abstractC2691d0S2 = abstractC2691d0.s2();
        if (!p026bb.n.c(abstractC2691d0S2 != null ? abstractC2691d0S2.p1() : null, abstractC2691d0.p1())) {
            abstractC2691d0.g2().y().m();
            return;
        }
        InterfaceC2686b interfaceC2686bI = abstractC2691d0.g2().I();
        if (interfaceC2686bI == null || (abstractC2684aY = interfaceC2686bI.y()) == null) {
            return;
        }
        abstractC2684aY.m();
    }

    public final void w1(s sVar) {
        O o10 = l1(sVar).f40059D;
        P p10 = o10 != null ? (P) o10.u(sVar) : null;
        if (p10 != null) {
            A1(p10);
        }
    }

    public boolean x1() {
        return this.f40063y;
    }

    public final boolean y1() {
        return this.f40056A;
    }

    public final boolean z1() {
        return this.f40064z;
    }
}
