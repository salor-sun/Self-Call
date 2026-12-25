package p001a0;

import Ma.F;
import Ma.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p015b0.AbstractC1885c;
import p015b0.AbstractC1886d;
import p015b0.k;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f19739b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f19740c = AbstractC1629b0.c(4278190080L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f19741d = AbstractC1629b0.c(4282664004L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f19742e = AbstractC1629b0.c(4287137928L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f19743f = AbstractC1629b0.c(4291611852L);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f19744g = AbstractC1629b0.c(4294967295L);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f19745h = AbstractC1629b0.c(4294901760L);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f19746i = AbstractC1629b0.c(4278255360L);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f19747j = AbstractC1629b0.c(4278190335L);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f19748k = AbstractC1629b0.c(4294967040L);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f19749l = AbstractC1629b0.c(4278255615L);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f19750m = AbstractC1629b0.c(4294902015L);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f19751n = AbstractC1629b0.b(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f19752o = AbstractC1629b0.a(0.0f, 0.0f, 0.0f, 0.0f, k.f26395a.r());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f19753a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return Z.f19740c;
        }

        public final long b() {
            return Z.f19747j;
        }

        public final long c() {
            return Z.f19745h;
        }

        public final long d() {
            return Z.f19751n;
        }

        public final long e() {
            return Z.f19752o;
        }

        public final long f() {
            return Z.f19744g;
        }

        private a() {
        }
    }

    private /* synthetic */ Z(long j10) {
        this.f19753a = j10;
    }

    public static final /* synthetic */ Z g(long j10) {
        return new Z(j10);
    }

    public static final long i(long j10, AbstractC1885c abstractC1885c) {
        return AbstractC1886d.i(p(j10), abstractC1885c, 0, 2, null).a(j10);
    }

    public static final long j(long j10, float f10, float f11, float f12, float f13) {
        return AbstractC1629b0.a(f11, f12, f13, f10, p(j10));
    }

    public static /* synthetic */ long k(long j10, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = n(j10);
        }
        float f14 = f10;
        if ((i10 & 2) != 0) {
            f11 = r(j10);
        }
        float f15 = f11;
        if ((i10 & 4) != 0) {
            f12 = q(j10);
        }
        float f16 = f12;
        if ((i10 & 8) != 0) {
            f13 = o(j10);
        }
        return j(j10, f14, f15, f16, f13);
    }

    public static boolean l(long j10, Object obj) {
        return (obj instanceof Z) && j10 == ((Z) obj).u();
    }

    public static final boolean m(long j10, long j11) {
        return z.h(j10, j11);
    }

    public static final float n(long j10) {
        float fC;
        float f10;
        if (z.f(63 & j10) == 0) {
            fC = (float) F.c(z.f(z.f(j10 >>> 56) & 255));
            f10 = 255.0f;
        } else {
            fC = (float) F.c(z.f(z.f(j10 >>> 6) & 1023));
            f10 = 1023.0f;
        }
        return fC / f10;
    }

    public static final float o(long j10) {
        int i10;
        int i11;
        int i12;
        if (z.f(63 & j10) == 0) {
            return ((float) F.c(z.f(z.f(j10 >>> 32) & 255))) / 255.0f;
        }
        short sF = (short) z.f(z.f(j10 >>> 16) & 65535);
        int i13 = Short.MIN_VALUE & sF;
        int i14 = ((65535 & sF) >>> 10) & 31;
        int i15 = sF & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - e0.f19759a;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final AbstractC1885c p(long j10) {
        k kVar = k.f26395a;
        return kVar.m()[(int) z.f(j10 & 63)];
    }

    public static final float q(long j10) {
        int i10;
        int i11;
        int i12;
        if (z.f(63 & j10) == 0) {
            return ((float) F.c(z.f(z.f(j10 >>> 40) & 255))) / 255.0f;
        }
        short sF = (short) z.f(z.f(j10 >>> 32) & 65535);
        int i13 = Short.MIN_VALUE & sF;
        int i14 = ((65535 & sF) >>> 10) & 31;
        int i15 = sF & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - e0.f19759a;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final float r(long j10) {
        int i10;
        int i11;
        int i12;
        if (z.f(63 & j10) == 0) {
            return ((float) F.c(z.f(z.f(j10 >>> 48) & 255))) / 255.0f;
        }
        short sF = (short) z.f(z.f(j10 >>> 48) & 65535);
        int i13 = Short.MIN_VALUE & sF;
        int i14 = ((65535 & sF) >>> 10) & 31;
        int i15 = sF & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - e0.f19759a;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static int s(long j10) {
        return z.j(j10);
    }

    public static String t(long j10) {
        return "Color(" + r(j10) + ", " + q(j10) + ", " + o(j10) + ", " + n(j10) + ", " + p(j10).f() + ')';
    }

    public boolean equals(Object obj) {
        return l(this.f19753a, obj);
    }

    public int hashCode() {
        return s(this.f19753a);
    }

    public String toString() {
        return t(this.f19753a);
    }

    public final /* synthetic */ long u() {
        return this.f19753a;
    }

    public static long h(long j10) {
        return j10;
    }
}
