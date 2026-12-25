package p015b0;

import Na.AbstractC1193n;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.AbstractC1629b0;
import p026bb.n;
import p026bb.p;
import p111hb.g;

/* JADX INFO: loaded from: classes.dex */
public final class F extends AbstractC1885c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f26350t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final n f26351u = new n() { // from class: b0.u
        @Override // p015b0.n
        public final double a(double d10) {
            return F.p(d10);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I f26352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f26353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f26354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final G f26355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f26356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f26357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float[] f26358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n f26359l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Function1 f26360m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final n f26361n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final n f26362o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Function1 f26363p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n f26364q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f26365r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f26366s;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double A(G g10, double d10) {
            return AbstractC1886d.o(d10, g10.a(), g10.b(), g10.c(), g10.d(), g10.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double B(G g10, double d10) {
            return AbstractC1886d.p(d10, g10.a(), g10.b(), g10.c(), g10.d(), g10.e(), g10.f(), g10.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean C(float[] fArr, I i10, n nVar, n nVar2, float f10, float f11, int i11) {
            if (i11 == 0) {
                return true;
            }
            k kVar = k.f26395a;
            if (!AbstractC1886d.g(fArr, kVar.q()) || !AbstractC1886d.f(i10, o.f26432a.e()) || f10 != 0.0f || f11 != 1.0f) {
                return false;
            }
            F fP = kVar.p();
            for (double d10 = 0.0d; d10 <= 1.0d; d10 += 0.00392156862745098d) {
                if (!p(d10, nVar, fP.z()) || !p(d10, nVar2, fP.w())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean D(float[] fArr, float f10, float f11) {
            float fO = o(fArr);
            k kVar = k.f26395a;
            if (fO / o(kVar.n()) <= 0.9f || !r(fArr, kVar.q())) {
                return f10 < 0.0f && f11 > 1.0f;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] E(float[] fArr) {
            float[] fArr2 = new float[6];
            if (fArr.length != 9) {
                AbstractC1193n.n(fArr, fArr2, 0, 0, 6, 6, null);
                return fArr2;
            }
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = f10 + f11 + fArr[2];
            fArr2[0] = f10 / f12;
            fArr2[1] = f11 / f12;
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = f13 + f14 + fArr[5];
            fArr2[2] = f13 / f15;
            fArr2[3] = f14 / f15;
            float f16 = fArr[6];
            float f17 = fArr[7];
            float f18 = f16 + f17 + fArr[8];
            fArr2[4] = f16 / f18;
            fArr2[5] = f17 / f18;
            return fArr2;
        }

        private final float o(float[] fArr) {
            if (fArr.length < 6) {
                return 0.0f;
            }
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = fArr[5];
            float f16 = ((((((f10 * f13) + (f11 * f14)) + (f12 * f15)) - (f13 * f14)) - (f11 * f12)) - (f10 * f15)) * 0.5f;
            return f16 < 0.0f ? -f16 : f16;
        }

        private final boolean p(double d10, n nVar, n nVar2) {
            return Math.abs(nVar.a(d10) - nVar2.a(d10)) <= 0.001d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] q(float[] fArr, I i10) {
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = fArr[5];
            float fA = i10.a();
            float fB = i10.b();
            float f16 = 1;
            float f17 = (f16 - f10) / f11;
            float f18 = (f16 - f12) / f13;
            float f19 = (f16 - f14) / f15;
            float f20 = (f16 - fA) / fB;
            float f21 = f10 / f11;
            float f22 = (f12 / f13) - f21;
            float f23 = (fA / fB) - f21;
            float f24 = f18 - f17;
            float f25 = (f14 / f15) - f21;
            float f26 = (((f20 - f17) * f22) - (f23 * f24)) / (((f19 - f17) * f22) - (f24 * f25));
            float f27 = (f23 - (f25 * f26)) / f22;
            float f28 = (1.0f - f27) - f26;
            float f29 = f28 / f11;
            float f30 = f27 / f13;
            float f31 = f26 / f15;
            return new float[]{f29 * f10, f28, f29 * ((1.0f - f10) - f11), f30 * f12, f27, f30 * ((1.0f - f12) - f13), f31 * f14, f26, f31 * ((1.0f - f14) - f15)};
        }

        private final boolean r(float[] fArr, float[] fArr2) {
            float f10 = fArr[0];
            float f11 = fArr2[0];
            float f12 = fArr[1];
            float f13 = fArr2[1];
            float f14 = fArr[2];
            float f15 = fArr2[2];
            float f16 = fArr[3];
            float f17 = fArr2[3];
            float f18 = fArr[4];
            float f19 = fArr2[4];
            float f20 = fArr[5];
            float f21 = fArr2[5];
            float[] fArr3 = {f10 - f11, f12 - f13, f14 - f15, f16 - f17, f18 - f19, f20 - f21};
            float f22 = fArr3[0];
            float f23 = fArr3[1];
            if (((f13 - f21) * f22) - ((f11 - f19) * f23) >= 0.0f && ((f11 - f15) * f23) - ((f13 - f17) * f22) >= 0.0f) {
                float f24 = fArr3[2];
                float f25 = fArr3[3];
                if (((f17 - f13) * f24) - ((f15 - f11) * f25) >= 0.0f && ((f15 - f19) * f25) - ((f17 - f21) * f24) >= 0.0f) {
                    float f26 = fArr3[4];
                    float f27 = fArr3[5];
                    if (((f21 - f17) * f26) - ((f19 - f15) * f27) >= 0.0f && ((f19 - f11) * f27) - ((f21 - f13) * f26) >= 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final n s(final G g10) {
            if (g10.h()) {
                return new n() { // from class: b0.x
                    @Override // p015b0.n
                    public final double a(double d10) {
                        return F.a.t(g10, d10);
                    }
                };
            }
            if (g10.i()) {
                return new n() { // from class: b0.y
                    @Override // p015b0.n
                    public final double a(double d10) {
                        return F.a.u(g10, d10);
                    }
                };
            }
            return (g10.e() == 0.0d && g10.f() == 0.0d) ? new n() { // from class: b0.z
                @Override // p015b0.n
                public final double a(double d10) {
                    return F.a.v(g10, d10);
                }
            } : new n() { // from class: b0.A
                @Override // p015b0.n
                public final double a(double d10) {
                    return F.a.w(g10, d10);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double t(G g10, double d10) {
            return k.f26395a.s(g10, d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double u(G g10, double d10) {
            return k.f26395a.u(g10, d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double v(G g10, double d10) {
            return AbstractC1886d.q(d10, g10.a(), g10.b(), g10.c(), g10.d(), g10.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double w(G g10, double d10) {
            return AbstractC1886d.r(d10, g10.a(), g10.b(), g10.c(), g10.d(), g10.e(), g10.f(), g10.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final n x(final G g10) {
            if (g10.h()) {
                return new n() { // from class: b0.B
                    @Override // p015b0.n
                    public final double a(double d10) {
                        return F.a.y(g10, d10);
                    }
                };
            }
            if (g10.i()) {
                return new n() { // from class: b0.C
                    @Override // p015b0.n
                    public final double a(double d10) {
                        return F.a.z(g10, d10);
                    }
                };
            }
            return (g10.e() == 0.0d && g10.f() == 0.0d) ? new n() { // from class: b0.D
                @Override // p015b0.n
                public final double a(double d10) {
                    return F.a.A(g10, d10);
                }
            } : new n() { // from class: b0.E
                @Override // p015b0.n
                public final double a(double d10) {
                    return F.a.B(g10, d10);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double y(G g10, double d10) {
            return k.f26395a.t(g10, d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double z(G g10, double d10) {
            return k.f26395a.v(g10, d10);
        }

        private a() {
        }
    }

    static final class b extends p implements Function1 {
        b() {
            super(1);
        }

        public final Double a(double d10) {
            return Double.valueOf(F.this.w().a(g.k(d10, F.this.f26353f, F.this.f26354g)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            return a(((Number) obj).doubleValue());
        }
    }

    static final class c extends p implements Function1 {
        c() {
            super(1);
        }

        public final Double a(double d10) {
            return Double.valueOf(g.k(F.this.z().a(d10), F.this.f26353f, F.this.f26354g));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            return a(((Number) obj).doubleValue());
        }
    }

    public F(String str, float[] fArr, I i10, float[] fArr2, n nVar, n nVar2, float f10, float f11, G g10, int i11) {
        super(str, AbstractC1884b.f26383a.b(), i11, null);
        this.f26352e = i10;
        this.f26353f = f10;
        this.f26354g = f11;
        this.f26355h = g10;
        this.f26359l = nVar;
        this.f26360m = new c();
        this.f26361n = new n() { // from class: b0.s
            @Override // p015b0.n
            public final double a(double d10) {
                return F.C(this.f26454a, d10);
            }
        };
        this.f26362o = nVar2;
        this.f26363p = new b();
        this.f26364q = new n() { // from class: b0.t
            @Override // p015b0.n
            public final double a(double d10) {
                return F.u(this.f26455a, d10);
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f10 >= f11) {
            throw new IllegalArgumentException("Invalid range: min=" + f10 + ", max=" + f11 + "; min must be strictly < max");
        }
        a aVar = f26350t;
        float[] fArrE = aVar.E(fArr);
        this.f26356i = fArrE;
        if (fArr2 == null) {
            this.f26357j = aVar.q(fArrE, i10);
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.f26357j = fArr2;
        }
        this.f26358k = AbstractC1886d.k(this.f26357j);
        this.f26365r = aVar.D(fArrE, f10, f11);
        this.f26366s = aVar.C(fArrE, i10, nVar, nVar2, f10, f11, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double C(F f10, double d10) {
        return g.k(f10.f26359l.a(d10), f10.f26353f, f10.f26354g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double q(double d10, double d11) {
        if (d11 < 0.0d) {
            d11 = 0.0d;
        }
        return Math.pow(d11, 1.0d / d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double r(double d10, double d11) {
        if (d11 < 0.0d) {
            d11 = 0.0d;
        }
        return Math.pow(d11, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double u(F f10, double d10) {
        return f10.f26362o.a(g.k(d10, f10.f26353f, f10.f26354g));
    }

    public final float[] A() {
        return this.f26357j;
    }

    public final I B() {
        return this.f26352e;
    }

    @Override // p015b0.AbstractC1885c
    public float c(int i10) {
        return this.f26354g;
    }

    @Override // p015b0.AbstractC1885c
    public float d(int i10) {
        return this.f26353f;
    }

    @Override // p015b0.AbstractC1885c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || F.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        F f10 = (F) obj;
        if (Float.compare(f10.f26353f, this.f26353f) != 0 || Float.compare(f10.f26354g, this.f26354g) != 0 || !n.c(this.f26352e, f10.f26352e) || !Arrays.equals(this.f26356i, f10.f26356i)) {
            return false;
        }
        G g10 = this.f26355h;
        if (g10 != null) {
            return n.c(g10, f10.f26355h);
        }
        if (f10.f26355h == null) {
            return true;
        }
        if (n.c(this.f26359l, f10.f26359l)) {
            return n.c(this.f26362o, f10.f26362o);
        }
        return false;
    }

    @Override // p015b0.AbstractC1885c
    public boolean g() {
        return this.f26366s;
    }

    @Override // p015b0.AbstractC1885c
    public long h(float f10, float f11, float f12) {
        float fA = (float) this.f26364q.a(f10);
        float fA2 = (float) this.f26364q.a(f11);
        float fA3 = (float) this.f26364q.a(f12);
        float[] fArr = this.f26357j;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(((fArr[0] * fA) + (fArr[3] * fA2)) + (fArr[6] * fA3))) << 32) | (((long) Float.floatToRawIntBits((fArr[1] * fA) + (fArr[4] * fA2) + (fArr[7] * fA3))) & 4294967295L);
    }

    @Override // p015b0.AbstractC1885c
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.f26352e.hashCode()) * 31) + Arrays.hashCode(this.f26356i)) * 31;
        float f10 = this.f26353f;
        int iFloatToIntBits = (iHashCode + (f10 == 0.0f ? 0 : Float.floatToIntBits(f10))) * 31;
        float f11 = this.f26354g;
        int iFloatToIntBits2 = (iFloatToIntBits + (f11 == 0.0f ? 0 : Float.floatToIntBits(f11))) * 31;
        G g10 = this.f26355h;
        int iHashCode2 = iFloatToIntBits2 + (g10 != null ? g10.hashCode() : 0);
        return this.f26355h == null ? (((iHashCode2 * 31) + this.f26359l.hashCode()) * 31) + this.f26362o.hashCode() : iHashCode2;
    }

    @Override // p015b0.AbstractC1885c
    public float i(float f10, float f11, float f12) {
        float fA = (float) this.f26364q.a(f10);
        float fA2 = (float) this.f26364q.a(f11);
        float fA3 = (float) this.f26364q.a(f12);
        float[] fArr = this.f26357j;
        return (fArr[2] * fA) + (fArr[5] * fA2) + (fArr[8] * fA3);
    }

    @Override // p015b0.AbstractC1885c
    public long j(float f10, float f11, float f12, float f13, AbstractC1885c abstractC1885c) {
        float[] fArr = this.f26358k;
        return AbstractC1629b0.a((float) this.f26361n.a((fArr[0] * f10) + (fArr[3] * f11) + (fArr[6] * f12)), (float) this.f26361n.a((fArr[1] * f10) + (fArr[4] * f11) + (fArr[7] * f12)), (float) this.f26361n.a((fArr[2] * f10) + (fArr[5] * f11) + (fArr[8] * f12)), f13, abstractC1885c);
    }

    public final n v() {
        return this.f26364q;
    }

    public final n w() {
        return this.f26362o;
    }

    public final float[] x() {
        return this.f26358k;
    }

    public final n y() {
        return this.f26361n;
    }

    public final n z() {
        return this.f26359l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double p(double d10) {
        return d10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public F(String str, float[] fArr, I i10, G g10, int i11) {
        a aVar = f26350t;
        this(str, fArr, i10, null, aVar.x(g10), aVar.s(g10), 0.0f, 1.0f, g10, i11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public F(String str, float[] fArr, I i10, final double d10, float f10, float f11, int i11) {
        n nVar;
        n nVar2;
        if (d10 == 1.0d) {
            nVar = f26351u;
        } else {
            nVar = new n() { // from class: b0.v
                @Override // p015b0.n
                public final double a(double d11) {
                    return F.q(d10, d11);
                }
            };
        }
        n nVar3 = nVar;
        if (d10 == 1.0d) {
            nVar2 = f26351u;
        } else {
            nVar2 = new n() { // from class: b0.w
                @Override // p015b0.n
                public final double a(double d11) {
                    return F.r(d10, d11);
                }
            };
        }
        this(str, fArr, i10, null, nVar3, nVar2, f10, f11, new G(d10, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 96, null), i11);
    }

    public F(F f10, float[] fArr, I i10) {
        this(f10.f(), f10.f26356i, i10, fArr, f10.f26359l, f10.f26362o, f10.f26353f, f10.f26354g, f10.f26355h, -1);
    }
}
