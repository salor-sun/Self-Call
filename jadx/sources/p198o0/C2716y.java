package p198o0;

import I.c;
import androidx.compose.ui.layout.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.K;
import p001a0.S;
import p001a0.Z;
import p001a0.m0;
import p001a0.n0;
import p026bb.n;
import p044d0.C2331c;
import p114i0.L;
import p170m0.AbstractC2658a;

/* JADX INFO: renamed from: o0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2716y extends AbstractC2691d0 {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final a f40359o0 = new a(null);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final m0 f40360p0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final B0 f40361m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private T f40362n0;

    /* JADX INFO: renamed from: o0.y$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: o0.y$b */
    private final class b extends T {
        public b() {
            super(C2716y.this);
        }

        @Override // p198o0.T
        protected void O1() {
            U uG0 = p1().g0();
            n.d(uG0);
            uG0.G1();
        }

        @Override // p170m0.r
        public m U(long j10) {
            N0(j10);
            c cVarF0 = p1().F0();
            Object[] objArr = cVarF0.f7230q;
            int iO = cVarF0.o();
            for (int i10 = 0; i10 < iO; i10++) {
                U uG0 = ((I) objArr[i10]).g0();
                n.d(uG0);
                uG0.Q1(I.g.NotUsed);
            }
            T1(p1().l0().d(this, p1().M(), j10));
            return this;
        }

        @Override // p198o0.S
        public int c1(AbstractC2658a abstractC2658a) {
            Integer num = (Integer) I1().H().get(abstractC2658a);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            K1().u(abstractC2658a, iIntValue);
            return iIntValue;
        }
    }

    static {
        m0 m0VarA = K.a();
        m0VarA.t(Z.f19739b.c());
        m0VarA.E(1.0f);
        m0VarA.D(n0.f19767a.b());
        f40360p0 = m0VarA;
    }

    public C2716y(I i10) {
        super(i10);
        this.f40361m0 = new B0();
        r2().L1(this);
        this.f40362n0 = i10.h0() != null ? new b() : null;
    }

    private final void n3() {
        if (z1()) {
            return;
        }
        p1().j0().K1();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[EDGE_INSN: B:31:0x0084->B:28:0x0084 BREAK  A[LOOP:0: B:17:0x0053->B:27:0x007f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // p198o0.AbstractC2691d0
    public void B2(AbstractC2691d0.f fVar, long j10, C2714w c2714w, int i10, boolean z10) {
        int i11;
        boolean z11;
        Object[] objArr;
        int iO;
        I i12;
        boolean z12;
        boolean z13 = false;
        if (fVar.d(p1())) {
            if (!l3(j10)) {
                i11 = i10;
                if (!L.g(i10, L.f37405a.d()) || (Float.floatToRawIntBits(X1(j10, n2())) & Integer.MAX_VALUE) >= 2139095040) {
                }
                if (z11) {
                    int i13 = c2714w.f40345s;
                    c cVarE0 = p1().E0();
                    objArr = cVarE0.f7230q;
                    iO = cVarE0.o() - 1;
                    while (iO >= 0) {
                        i12 = (I) objArr[iO];
                        if (i12.o()) {
                            int i14 = i11;
                            z12 = z13;
                            fVar.a(i12, j10, c2714w, i14, z12);
                            if (!c2714w.z()) {
                                if (!i12.s0().b3()) {
                                    break;
                                } else {
                                    c2714w.a();
                                }
                            } else {
                                continue;
                            }
                        } else {
                            z12 = z13;
                        }
                        iO--;
                        z13 = z12;
                        i11 = i10;
                    }
                    c2714w.f40345s = i13;
                }
            }
            i11 = i10;
            z13 = z10;
            z11 = true;
            if (z11) {
                int i15 = c2714w.f40345s;
                c cVarE1 = p1().E0();
                objArr = cVarE1.f7230q;
                iO = cVarE1.o() - 1;
                while (iO >= 0) {
                    i12 = (I) objArr[iO];
                    if (i12.o()) {
                        int i16 = i11;
                        z12 = z13;
                        fVar.a(i12, j10, c2714w, i16, z12);
                        if (!c2714w.z()) {
                            if (!i12.s0().b3()) {
                                break;
                                break;
                            }
                            c2714w.a();
                        } else {
                            continue;
                        }
                    } else {
                        z12 = z13;
                    }
                    iO--;
                    z13 = z12;
                    i11 = i10;
                }
                c2714w.f40345s = i15;
            }
        }
        i11 = i10;
        z11 = false;
        z13 = z10;
        if (z11) {
            int i17 = c2714w.f40345s;
            c cVarE2 = p1().E0();
            objArr = cVarE2.f7230q;
            iO = cVarE2.o() - 1;
            while (iO >= 0) {
                i12 = (I) objArr[iO];
                if (i12.o()) {
                    int i18 = i11;
                    z12 = z13;
                    fVar.a(i12, j10, c2714w, i18, z12);
                    if (!c2714w.z()) {
                        if (!i12.s0().b3()) {
                            break;
                            break;
                        }
                        c2714w.a();
                    } else {
                        continue;
                    }
                } else {
                    z12 = z13;
                }
                iO--;
                z13 = z12;
                i11 = i10;
            }
            c2714w.f40345s = i17;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p198o0.AbstractC2691d0, androidx.compose.ui.layout.m
    public void I0(long j10, float f10, C2331c c2331c) {
        super.I0(j10, f10, c2331c);
        n3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p198o0.AbstractC2691d0, androidx.compose.ui.layout.m
    public void J0(long j10, float f10, Function1 function1) {
        super.J0(j10, f10, function1);
        n3();
    }

    @Override // p198o0.AbstractC2691d0
    public void Q2(S s10, C2331c c2331c) throws Throwable {
        n0 n0VarB = M.b(p1());
        c cVarE0 = p1().E0();
        Object[] objArr = cVarE0.f7230q;
        int iO = cVarE0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            I i11 = (I) objArr[i10];
            if (i11.o()) {
                i11.H(s10, c2331c);
            }
        }
        if (n0VarB.getShowLayoutBounds()) {
            Z1(s10, f40360p0);
        }
    }

    @Override // p170m0.r
    public m U(long j10) {
        if (i2()) {
            T tM2 = m2();
            n.d(tM2);
            j10 = tM2.L1();
        }
        N0(j10);
        c cVarF0 = p1().F0();
        Object[] objArr = cVarF0.f7230q;
        int iO = cVarF0.o();
        for (int i10 = 0; i10 < iO; i10++) {
            ((I) objArr[i10]).j0().S1(I.g.NotUsed);
        }
        X2(p1().l0().d(this, p1().N(), j10));
        L2();
        return this;
    }

    @Override // p198o0.AbstractC2691d0
    public void b2() {
        if (m2() == null) {
            o3(new b());
        }
    }

    @Override // p198o0.S
    public int c1(AbstractC2658a abstractC2658a) {
        T tM2 = m2();
        if (tM2 != null) {
            return tM2.c1(abstractC2658a);
        }
        Integer num = (Integer) g2().H().get(abstractC2658a);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // p198o0.AbstractC2691d0
    public T m2() {
        return this.f40362n0;
    }

    @Override // p198o0.AbstractC2691d0
    /* JADX INFO: renamed from: m3, reason: merged with bridge method [inline-methods] */
    public B0 r2() {
        return this.f40361m0;
    }

    protected void o3(T t10) {
        this.f40362n0 = t10;
    }
}
