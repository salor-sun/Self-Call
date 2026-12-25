package D1;

import android.os.Bundle;
import android.os.Looper;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public interface N {

    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f2945b = new a().f();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f2946c = G1.Y.G0(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f2947a;

        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f2948b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final r.b f2949a;

            public a a(int i10) {
                this.f2949a.a(i10);
                return this;
            }

            public a b(b bVar) {
                this.f2949a.b(bVar.f2947a);
                return this;
            }

            public a c(int... iArr) {
                this.f2949a.c(iArr);
                return this;
            }

            public a d() {
                this.f2949a.c(f2948b);
                return this;
            }

            public a e(int i10, boolean z10) {
                this.f2949a.d(i10, z10);
                return this;
            }

            public b f() {
                return new b(this.f2949a.e());
            }

            public a g(int i10) {
                this.f2949a.f(i10);
                return this;
            }

            public a() {
                this.f2949a = new r.b();
            }

            private a(b bVar) {
                r.b bVar2 = new r.b();
                this.f2949a = bVar2;
                bVar2.b(bVar.f2947a);
            }
        }

        public static b e(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f2946c);
            if (integerArrayList == null) {
                return f2945b;
            }
            a aVar = new a();
            for (int i10 = 0; i10 < integerArrayList.size(); i10++) {
                aVar.a(integerArrayList.get(i10).intValue());
            }
            return aVar.f();
        }

        public a b() {
            return new a();
        }

        public boolean c(int i10) {
            return this.f2947a.a(i10);
        }

        public boolean d(int... iArr) {
            return this.f2947a.b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f2947a.equals(((b) obj).f2947a);
            }
            return false;
        }

        public int f(int i10) {
            return this.f2947a.c(i10);
        }

        public int g() {
            return this.f2947a.d();
        }

        public Bundle h() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i10 = 0; i10 < this.f2947a.d(); i10++) {
                arrayList.add(Integer.valueOf(this.f2947a.c(i10)));
            }
            bundle.putIntegerArrayList(f2946c, arrayList);
            return bundle;
        }

        public int hashCode() {
            return this.f2947a.hashCode();
        }

        private b(r rVar) {
            this.f2947a = rVar;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f2950a;

        public c(r rVar) {
            this.f2950a = rVar;
        }

        public boolean a(int... iArr) {
            return this.f2950a.b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f2950a.equals(((c) obj).f2950a);
            }
            return false;
        }

        public int hashCode() {
            return this.f2950a.hashCode();
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String f2951k = G1.Y.G0(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f2952l = G1.Y.G0(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final String f2953m = G1.Y.G0(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f2954n = G1.Y.G0(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f2955o = G1.Y.G0(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f2956p = G1.Y.G0(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f2957q = G1.Y.G0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f2958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2960c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final A f2961d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f2962e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f2963f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f2964g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f2965h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f2966i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f2967j;

        public e(Object obj, int i10, A a10, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f2958a = obj;
            this.f2959b = i10;
            this.f2960c = i10;
            this.f2961d = a10;
            this.f2962e = obj2;
            this.f2963f = i11;
            this.f2964g = j10;
            this.f2965h = j11;
            this.f2966i = i12;
            this.f2967j = i13;
        }

        public static e c(Bundle bundle) {
            int i10 = bundle.getInt(f2951k, 0);
            Bundle bundle2 = bundle.getBundle(f2952l);
            return new e(null, i10, bundle2 == null ? null : A.b(bundle2), null, bundle.getInt(f2953m, 0), bundle.getLong(f2954n, 0L), bundle.getLong(f2955o, 0L), bundle.getInt(f2956p, -1), bundle.getInt(f2957q, -1));
        }

        public boolean a(e eVar) {
            return this.f2960c == eVar.f2960c && this.f2963f == eVar.f2963f && this.f2964g == eVar.f2964g && this.f2965h == eVar.f2965h && this.f2966i == eVar.f2966i && this.f2967j == eVar.f2967j && Objects.equals(this.f2961d, eVar.f2961d);
        }

        public e b(boolean z10, boolean z11) {
            if (z10 && z11) {
                return this;
            }
            return new e(this.f2958a, z11 ? this.f2960c : 0, z10 ? this.f2961d : null, this.f2962e, z11 ? this.f2963f : 0, z10 ? this.f2964g : 0L, z10 ? this.f2965h : 0L, z10 ? this.f2966i : -1, z10 ? this.f2967j : -1);
        }

        public Bundle d(int i10) {
            Bundle bundle = new Bundle();
            if (i10 < 3 || this.f2960c != 0) {
                bundle.putInt(f2951k, this.f2960c);
            }
            A a10 = this.f2961d;
            if (a10 != null) {
                bundle.putBundle(f2952l, a10.e());
            }
            if (i10 < 3 || this.f2963f != 0) {
                bundle.putInt(f2953m, this.f2963f);
            }
            if (i10 < 3 || this.f2964g != 0) {
                bundle.putLong(f2954n, this.f2964g);
            }
            if (i10 < 3 || this.f2965h != 0) {
                bundle.putLong(f2955o, this.f2965h);
            }
            int i11 = this.f2966i;
            if (i11 != -1) {
                bundle.putInt(f2956p, i11);
            }
            int i12 = this.f2967j;
            if (i12 != -1) {
                bundle.putInt(f2957q, i12);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (a(eVar) && Objects.equals(this.f2958a, eVar.f2958a) && Objects.equals(this.f2962e, eVar.f2962e)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f2958a, Integer.valueOf(this.f2960c), this.f2961d, this.f2962e, Integer.valueOf(this.f2963f), Long.valueOf(this.f2964g), Long.valueOf(this.f2965h), Integer.valueOf(this.f2966i), Integer.valueOf(this.f2967j));
        }

        public String toString() {
            String str = "mediaItem=" + this.f2960c + ", period=" + this.f2963f + ", pos=" + this.f2964g;
            if (this.f2966i == -1) {
                return str;
            }
            return str + ", contentPos=" + this.f2965h + ", adGroup=" + this.f2966i + ", ad=" + this.f2967j;
        }
    }

    void A(int i10);

    boolean A0();

    void B(int i10, int i11, List list);

    boolean B0();

    void C(int i10);

    long C0();

    void D(d dVar);

    void D0(int i10);

    void E(int i10, int i11);

    void E0();

    void F();

    void F0();

    L G();

    G G0();

    void H(boolean z10);

    long H0();

    void I();

    long I0();

    void J(C0720b c0720b, boolean z10);

    void J0(A a10, long j10);

    void K(int i10);

    A K0();

    e0 L();

    boolean L0();

    boolean M();

    boolean M0(int i10);

    F1.e N();

    boolean N0();

    void O(d dVar);

    Looper O0();

    int P();

    boolean P0();

    void Q(boolean z10);

    boolean Q0();

    int R();

    V S();

    void T();

    a0 U();

    void V();

    int W();

    long X();

    void Y(int i10, long j10);

    b Z();

    boolean a0();

    void b0(boolean z10);

    int c();

    long c0();

    boolean d();

    long d0();

    M e();

    int e0();

    void f(M m10);

    i0 f0();

    void g();

    float g0();

    long getDuration();

    void h(float f10);

    C0720b h0();

    void i();

    C0733o i0();

    void j(int i10);

    void j0(int i10, int i11);

    int k();

    boolean k0();

    void l(long j10);

    int l0();

    void m(float f10);

    void m0(List list, int i10, long j10);

    void n(Surface surface);

    void n0(int i10);

    boolean o();

    long o0();

    void p(G g10);

    void pause();

    long q();

    long q0();

    void r(boolean z10, int i10);

    void r0(int i10, List list);

    void s();

    void s0(A a10, boolean z10);

    void stop();

    int t();

    long t0();

    void u();

    G u0();

    void v();

    boolean v0();

    void w(List list, boolean z10);

    int w0();

    void x(a0 a0Var);

    void x0(int i10, int i11);

    void y();

    void y0(int i10, int i11, int i12);

    void z(int i10, A a10);

    void z0(List list);

    public interface d {
        default void S() {
        }

        default void D(int i10) {
        }

        default void E(boolean z10) {
        }

        default void H(int i10) {
        }

        default void I(b bVar) {
        }

        default void L(boolean z10) {
        }

        default void P(L l10) {
        }

        default void Q(long j10) {
        }

        default void X(C0720b c0720b) {
        }

        default void Y(G g10) {
        }

        default void a0(C0733o c0733o) {
        }

        default void b(i0 i0Var) {
        }

        default void b0(a0 a0Var) {
        }

        default void c(int i10) {
        }

        default void c0(e0 e0Var) {
        }

        default void d0(int i10) {
        }

        default void f(boolean z10) {
        }

        default void f0(boolean z10) {
        }

        default void g0(G g10) {
        }

        default void k0(float f10) {
        }

        default void m(F1.e eVar) {
        }

        default void m0(L l10) {
        }

        default void n(List list) {
        }

        default void p(M m10) {
        }

        default void s0(long j10) {
        }

        default void v0(long j10) {
        }

        default void w(int i10) {
        }

        default void x0(boolean z10) {
        }

        default void z(H h10) {
        }

        default void M(V v10, int i10) {
        }

        default void O(int i10, boolean z10) {
        }

        default void V(A a10, int i10) {
        }

        default void W(int i10, int i11) {
        }

        default void p0(N n10, c cVar) {
        }

        default void q0(boolean z10, int i10) {
        }

        default void w0(boolean z10, int i10) {
        }

        default void F(e eVar, e eVar2, int i10) {
        }
    }
}
