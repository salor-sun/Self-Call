package D1;

import G1.AbstractC0879a;
import G1.AbstractC0886h;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Objects;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public abstract class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V f2983a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2984b = G1.Y.G0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2985c = G1.Y.G0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2986d = G1.Y.G0(2);

    class a extends V {
        a() {
        }

        @Override // D1.V
        public int f(Object obj) {
            return -1;
        }

        @Override // D1.V
        public b k(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // D1.V
        public int m() {
            return 0;
        }

        @Override // D1.V
        public Object q(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // D1.V
        public d s(int i10, d dVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // D1.V
        public int t() {
            return 0;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f2987h = G1.Y.G0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f2988i = G1.Y.G0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f2989j = G1.Y.G0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f2990k = G1.Y.G0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f2991l = G1.Y.G0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f2992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f2993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f2995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f2996e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f2997f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public C0719a f2998g = C0719a.f3046g;

        public static b a(Bundle bundle) {
            int i10 = bundle.getInt(f2987h, 0);
            long j10 = bundle.getLong(f2988i, -9223372036854775807L);
            long j11 = bundle.getLong(f2989j, 0L);
            boolean z10 = bundle.getBoolean(f2990k, false);
            Bundle bundle2 = bundle.getBundle(f2991l);
            C0719a c0719aA = bundle2 != null ? C0719a.a(bundle2) : C0719a.f3046g;
            b bVar = new b();
            bVar.u(null, null, i10, j10, j11, c0719aA, z10);
            return bVar;
        }

        public int b(int i10) {
            return this.f2998g.b(i10).f3070b;
        }

        public long c(int i10, int i11) {
            C0719a.C0030a c0030aB = this.f2998g.b(i10);
            if (c0030aB.f3070b != -1) {
                return c0030aB.f3075g[i11];
            }
            return -9223372036854775807L;
        }

        public int d() {
            return this.f2998g.f3053b;
        }

        public int e(long j10) {
            return this.f2998g.c(j10, this.f2995d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (Objects.equals(this.f2992a, bVar.f2992a) && Objects.equals(this.f2993b, bVar.f2993b) && this.f2994c == bVar.f2994c && this.f2995d == bVar.f2995d && this.f2996e == bVar.f2996e && this.f2997f == bVar.f2997f && Objects.equals(this.f2998g, bVar.f2998g)) {
                    return true;
                }
            }
            return false;
        }

        public int f(long j10) {
            return this.f2998g.d(j10, this.f2995d);
        }

        public long g(int i10) {
            return this.f2998g.b(i10).f3069a;
        }

        public long h() {
            return this.f2998g.f3054c;
        }

        public int hashCode() {
            Object obj = this.f2992a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f2993b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f2994c) * 31;
            long j10 = this.f2995d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f2996e;
            return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f2997f ? 1 : 0)) * 31) + this.f2998g.hashCode();
        }

        public int i(int i10, int i11) {
            C0719a.C0030a c0030aB = this.f2998g.b(i10);
            if (c0030aB.f3070b != -1) {
                return c0030aB.f3074f[i11];
            }
            return 0;
        }

        public long j(int i10) {
            return this.f2998g.b(i10).f3077i;
        }

        public long k() {
            return this.f2995d;
        }

        public int l(int i10) {
            return this.f2998g.b(i10).d();
        }

        public int m(int i10, int i11) {
            return this.f2998g.b(i10).g(i11);
        }

        public long n() {
            return G1.Y.B1(this.f2996e);
        }

        public long o() {
            return this.f2996e;
        }

        public int p() {
            return this.f2998g.f3056e;
        }

        public boolean q(int i10) {
            return !this.f2998g.b(i10).h();
        }

        public boolean r(int i10) {
            return i10 == d() - 1 && this.f2998g.e(i10);
        }

        public boolean s(int i10) {
            return this.f2998g.b(i10).f3078j;
        }

        public b t(Object obj, Object obj2, int i10, long j10, long j11) {
            return u(obj, obj2, i10, j10, j11, C0719a.f3046g, false);
        }

        public b u(Object obj, Object obj2, int i10, long j10, long j11, C0719a c0719a, boolean z10) {
            this.f2992a = obj;
            this.f2993b = obj2;
            this.f2994c = i10;
            this.f2995d = j10;
            this.f2996e = j11;
            this.f2998g = c0719a;
            this.f2997f = z10;
            return this;
        }

        public Bundle v() {
            Bundle bundle = new Bundle();
            int i10 = this.f2994c;
            if (i10 != 0) {
                bundle.putInt(f2987h, i10);
            }
            long j10 = this.f2995d;
            if (j10 != -9223372036854775807L) {
                bundle.putLong(f2988i, j10);
            }
            long j11 = this.f2996e;
            if (j11 != 0) {
                bundle.putLong(f2989j, j11);
            }
            boolean z10 = this.f2997f;
            if (z10) {
                bundle.putBoolean(f2990k, z10);
            }
            if (!this.f2998g.equals(C0719a.f3046g)) {
                bundle.putBundle(f2991l, this.f2998g.g());
            }
            return bundle;
        }
    }

    public static final class c extends V {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AbstractC1937u f2999e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AbstractC1937u f3000f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int[] f3001g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f3002h;

        public c(AbstractC1937u abstractC1937u, AbstractC1937u abstractC1937u2, int[] iArr) {
            AbstractC0879a.a(abstractC1937u.size() == iArr.length);
            this.f2999e = abstractC1937u;
            this.f3000f = abstractC1937u2;
            this.f3001g = iArr;
            this.f3002h = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f3002h[iArr[i10]] = i10;
            }
        }

        @Override // D1.V
        public int e(boolean z10) {
            if (u()) {
                return -1;
            }
            if (z10) {
                return this.f3001g[0];
            }
            return 0;
        }

        @Override // D1.V
        public int f(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // D1.V
        public int g(boolean z10) {
            if (u()) {
                return -1;
            }
            return z10 ? this.f3001g[t() - 1] : t() - 1;
        }

        @Override // D1.V
        public int i(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != g(z10)) {
                return z10 ? this.f3001g[this.f3002h[i10] + 1] : i10 + 1;
            }
            if (i11 == 2) {
                return e(z10);
            }
            return -1;
        }

        @Override // D1.V
        public b k(int i10, b bVar, boolean z10) {
            b bVar2 = (b) this.f3000f.get(i10);
            bVar.u(bVar2.f2992a, bVar2.f2993b, bVar2.f2994c, bVar2.f2995d, bVar2.f2996e, bVar2.f2998g, bVar2.f2997f);
            return bVar;
        }

        @Override // D1.V
        public int m() {
            return this.f3000f.size();
        }

        @Override // D1.V
        public int p(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != e(z10)) {
                return z10 ? this.f3001g[this.f3002h[i10] - 1] : i10 - 1;
            }
            if (i11 == 2) {
                return g(z10);
            }
            return -1;
        }

        @Override // D1.V
        public Object q(int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // D1.V
        public d s(int i10, d dVar, long j10) {
            d dVar2 = (d) this.f2999e.get(i10);
            dVar.h(dVar2.f3019a, dVar2.f3021c, dVar2.f3022d, dVar2.f3023e, dVar2.f3024f, dVar2.f3025g, dVar2.f3026h, dVar2.f3027i, dVar2.f3028j, dVar2.f3030l, dVar2.f3031m, dVar2.f3032n, dVar2.f3033o, dVar2.f3034p);
            dVar.f3029k = dVar2.f3029k;
            return dVar;
        }

        @Override // D1.V
        public int t() {
            return this.f2999e.size();
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f3020b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f3022d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f3023e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f3024f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f3025g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f3026h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f3027i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public A.g f3028j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f3029k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f3030l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f3031m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3032n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f3033o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f3034p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Object f3009q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final Object f3010r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final A f3011s = new A.c().c("androidx.media3.common.Timeline").h(Uri.EMPTY).a();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f3012t = G1.Y.G0(1);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final String f3013u = G1.Y.G0(2);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final String f3014v = G1.Y.G0(3);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final String f3015w = G1.Y.G0(4);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f3016x = G1.Y.G0(5);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f3017y = G1.Y.G0(6);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f3018z = G1.Y.G0(7);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final String f3003A = G1.Y.G0(8);

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f3004B = G1.Y.G0(9);

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final String f3005C = G1.Y.G0(10);

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final String f3006D = G1.Y.G0(11);

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final String f3007E = G1.Y.G0(12);

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final String f3008F = G1.Y.G0(13);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f3019a = f3009q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public A f3021c = f3011s;

        public static d a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(f3012t);
            A aB = bundle2 != null ? A.b(bundle2) : A.f2661i;
            long j10 = bundle.getLong(f3013u, -9223372036854775807L);
            long j11 = bundle.getLong(f3014v, -9223372036854775807L);
            long j12 = bundle.getLong(f3015w, -9223372036854775807L);
            boolean z10 = bundle.getBoolean(f3016x, false);
            boolean z11 = bundle.getBoolean(f3017y, false);
            Bundle bundle3 = bundle.getBundle(f3018z);
            A.g gVarB = bundle3 != null ? A.g.b(bundle3) : null;
            boolean z12 = bundle.getBoolean(f3003A, false);
            long j13 = bundle.getLong(f3004B, 0L);
            long j14 = bundle.getLong(f3005C, -9223372036854775807L);
            int i10 = bundle.getInt(f3006D, 0);
            int i11 = bundle.getInt(f3007E, 0);
            long j15 = bundle.getLong(f3008F, 0L);
            d dVar = new d();
            dVar.h(f3010r, aB, null, j10, j11, j12, z10, z11, gVarB, j13, j14, i10, i11, j15);
            dVar.f3029k = z12;
            return dVar;
        }

        public long b() {
            return G1.Y.l0(this.f3025g);
        }

        public long c() {
            return G1.Y.B1(this.f3030l);
        }

        public long d() {
            return this.f3030l;
        }

        public long e() {
            return G1.Y.B1(this.f3031m);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class.equals(obj.getClass())) {
                d dVar = (d) obj;
                if (Objects.equals(this.f3019a, dVar.f3019a) && Objects.equals(this.f3021c, dVar.f3021c) && Objects.equals(this.f3022d, dVar.f3022d) && Objects.equals(this.f3028j, dVar.f3028j) && this.f3023e == dVar.f3023e && this.f3024f == dVar.f3024f && this.f3025g == dVar.f3025g && this.f3026h == dVar.f3026h && this.f3027i == dVar.f3027i && this.f3029k == dVar.f3029k && this.f3030l == dVar.f3030l && this.f3031m == dVar.f3031m && this.f3032n == dVar.f3032n && this.f3033o == dVar.f3033o && this.f3034p == dVar.f3034p) {
                    return true;
                }
            }
            return false;
        }

        public long f() {
            return this.f3034p;
        }

        public boolean g() {
            return this.f3028j != null;
        }

        public d h(Object obj, A a10, Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, A.g gVar, long j13, long j14, int i10, int i11, long j15) {
            A.h hVar;
            this.f3019a = obj;
            this.f3021c = a10 != null ? a10 : f3011s;
            this.f3020b = (a10 == null || (hVar = a10.f2669b) == null) ? null : hVar.f2778i;
            this.f3022d = obj2;
            this.f3023e = j10;
            this.f3024f = j11;
            this.f3025g = j12;
            this.f3026h = z10;
            this.f3027i = z11;
            this.f3028j = gVar;
            this.f3030l = j13;
            this.f3031m = j14;
            this.f3032n = i10;
            this.f3033o = i11;
            this.f3034p = j15;
            this.f3029k = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f3019a.hashCode()) * 31) + this.f3021c.hashCode()) * 31;
            Object obj = this.f3022d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            A.g gVar = this.f3028j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j10 = this.f3023e;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f3024f;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f3025g;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f3026h ? 1 : 0)) * 31) + (this.f3027i ? 1 : 0)) * 31) + (this.f3029k ? 1 : 0)) * 31;
            long j13 = this.f3030l;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f3031m;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f3032n) * 31) + this.f3033o) * 31;
            long j15 = this.f3034p;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }

        public Bundle i() {
            Bundle bundle = new Bundle();
            if (!A.f2661i.equals(this.f3021c)) {
                bundle.putBundle(f3012t, this.f3021c.e());
            }
            long j10 = this.f3023e;
            if (j10 != -9223372036854775807L) {
                bundle.putLong(f3013u, j10);
            }
            long j11 = this.f3024f;
            if (j11 != -9223372036854775807L) {
                bundle.putLong(f3014v, j11);
            }
            long j12 = this.f3025g;
            if (j12 != -9223372036854775807L) {
                bundle.putLong(f3015w, j12);
            }
            boolean z10 = this.f3026h;
            if (z10) {
                bundle.putBoolean(f3016x, z10);
            }
            boolean z11 = this.f3027i;
            if (z11) {
                bundle.putBoolean(f3017y, z11);
            }
            A.g gVar = this.f3028j;
            if (gVar != null) {
                bundle.putBundle(f3018z, gVar.c());
            }
            boolean z12 = this.f3029k;
            if (z12) {
                bundle.putBoolean(f3003A, z12);
            }
            long j13 = this.f3030l;
            if (j13 != 0) {
                bundle.putLong(f3004B, j13);
            }
            long j14 = this.f3031m;
            if (j14 != -9223372036854775807L) {
                bundle.putLong(f3005C, j14);
            }
            int i10 = this.f3032n;
            if (i10 != 0) {
                bundle.putInt(f3006D, i10);
            }
            int i11 = this.f3033o;
            if (i11 != 0) {
                bundle.putInt(f3007E, i11);
            }
            long j15 = this.f3034p;
            if (j15 != 0) {
                bundle.putLong(f3008F, j15);
            }
            return bundle;
        }
    }

    protected V() {
    }

    public static V b(Bundle bundle) {
        AbstractC1937u abstractC1937uC = c(new p009a8.e() { // from class: D1.T
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return V.d.a((Bundle) obj);
            }
        }, bundle.getBinder(f2984b));
        AbstractC1937u abstractC1937uC2 = c(new p009a8.e() { // from class: D1.U
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return V.b.a((Bundle) obj);
            }
        }, bundle.getBinder(f2985c));
        int[] intArray = bundle.getIntArray(f2986d);
        if (intArray == null) {
            intArray = d(abstractC1937uC.size());
        }
        return new c(abstractC1937uC, abstractC1937uC2, intArray);
    }

    private static AbstractC1937u c(p009a8.e eVar, IBinder iBinder) {
        return iBinder == null ? AbstractC1937u.F() : AbstractC0886h.d(eVar, BinderC0727i.a(iBinder));
    }

    private static int[] d(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    public final V a(int i10) {
        if (t() == 1) {
            return this;
        }
        d dVarS = s(i10, new d(), 0L);
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        int i11 = dVarS.f3032n;
        while (true) {
            int i12 = dVarS.f3033o;
            if (i11 > i12) {
                dVarS.f3033o = i12 - dVarS.f3032n;
                dVarS.f3032n = 0;
                return new c(AbstractC1937u.G(dVarS), aVarS.k(), new int[]{0});
            }
            b bVarK = k(i11, new b(), true);
            bVarK.f2994c = 0;
            aVarS.a(bVarK);
            i11++;
        }
    }

    public int e(boolean z10) {
        return u() ? -1 : 0;
    }

    public boolean equals(Object obj) {
        int iG;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v10 = (V) obj;
        if (v10.t() != t() || v10.m() != m()) {
            return false;
        }
        d dVar = new d();
        b bVar = new b();
        d dVar2 = new d();
        b bVar2 = new b();
        for (int i10 = 0; i10 < t(); i10++) {
            if (!r(i10, dVar).equals(v10.r(i10, dVar2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < m(); i11++) {
            if (!k(i11, bVar, true).equals(v10.k(i11, bVar2, true))) {
                return false;
            }
        }
        int iE = e(true);
        if (iE != v10.e(true) || (iG = g(true)) != v10.g(true)) {
            return false;
        }
        while (iE != iG) {
            int i12 = i(iE, 0, true);
            if (i12 != v10.i(iE, 0, true)) {
                return false;
            }
            iE = i12;
        }
        return true;
    }

    public abstract int f(Object obj);

    public int g(boolean z10) {
        if (u()) {
            return -1;
        }
        return t() - 1;
    }

    public final int h(int i10, b bVar, d dVar, int i11, boolean z10) {
        int i12 = j(i10, bVar).f2994c;
        if (r(i12, dVar).f3033o != i10) {
            return i10 + 1;
        }
        int i13 = i(i12, i11, z10);
        if (i13 == -1) {
            return -1;
        }
        return r(i13, dVar).f3032n;
    }

    public int hashCode() {
        d dVar = new d();
        b bVar = new b();
        int iT = 217 + t();
        for (int i10 = 0; i10 < t(); i10++) {
            iT = (iT * 31) + r(i10, dVar).hashCode();
        }
        int iM = (iT * 31) + m();
        for (int i11 = 0; i11 < m(); i11++) {
            iM = (iM * 31) + k(i11, bVar, true).hashCode();
        }
        int iE = e(true);
        while (iE != -1) {
            iM = (iM * 31) + iE;
            iE = i(iE, 0, true);
        }
        return iM;
    }

    public int i(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == g(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == g(z10) ? e(z10) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public final b j(int i10, b bVar) {
        return k(i10, bVar, false);
    }

    public abstract b k(int i10, b bVar, boolean z10);

    public b l(Object obj, b bVar) {
        return k(f(obj), bVar, true);
    }

    public abstract int m();

    public final Pair n(d dVar, b bVar, int i10, long j10) {
        return (Pair) AbstractC0879a.e(o(dVar, bVar, i10, j10, 0L));
    }

    public final Pair o(d dVar, b bVar, int i10, long j10, long j11) {
        AbstractC0879a.c(i10, 0, t());
        s(i10, dVar, j11);
        if (j10 == -9223372036854775807L) {
            j10 = dVar.d();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = dVar.f3032n;
        j(i11, bVar);
        while (i11 < dVar.f3033o && bVar.f2996e != j10) {
            int i12 = i11 + 1;
            if (j(i12, bVar).f2996e > j10) {
                break;
            }
            i11 = i12;
        }
        k(i11, bVar, true);
        long jMin = j10 - bVar.f2996e;
        long j12 = bVar.f2995d;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        return Pair.create(AbstractC0879a.e(bVar.f2993b), Long.valueOf(Math.max(0L, jMin)));
    }

    public int p(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == e(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == e(z10) ? g(z10) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object q(int i10);

    public final d r(int i10, d dVar) {
        return s(i10, dVar, 0L);
    }

    public abstract d s(int i10, d dVar, long j10);

    public abstract int t();

    public final boolean u() {
        return t() == 0;
    }

    public final boolean v(int i10, b bVar, d dVar, int i11, boolean z10) {
        return h(i10, bVar, dVar, i11, z10) == -1;
    }

    public final Bundle w() {
        ArrayList arrayList = new ArrayList();
        int iT = t();
        d dVar = new d();
        for (int i10 = 0; i10 < iT; i10++) {
            arrayList.add(s(i10, dVar, 0L).i());
        }
        ArrayList arrayList2 = new ArrayList();
        int iM = m();
        b bVar = new b();
        for (int i11 = 0; i11 < iM; i11++) {
            arrayList2.add(k(i11, bVar, false).v());
        }
        int[] iArr = new int[iT];
        if (iT > 0) {
            iArr[0] = e(true);
        }
        for (int i12 = 1; i12 < iT; i12++) {
            iArr[i12] = i(iArr[i12 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        bundle.putBinder(f2984b, new BinderC0727i(arrayList));
        bundle.putBinder(f2985c, new BinderC0727i(arrayList2));
        bundle.putIntArray(f2986d, iArr);
        return bundle;
    }
}
