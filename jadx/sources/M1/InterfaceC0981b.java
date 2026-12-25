package M1;

import D1.C0720b;
import D1.C0733o;
import D1.C0739v;
import G1.AbstractC0879a;
import L1.C0965b;
import L1.C0966c;
import N1.InterfaceC1179z;
import Z1.C1614y;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: M1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0981b {

    /* JADX INFO: renamed from: M1.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D1.V f9378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Z1.D.b f9380d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f9381e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final D1.V f9382f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f9383g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Z1.D.b f9384h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f9385i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f9386j;

        public a(long j10, D1.V v10, int i10, Z1.D.b bVar, long j11, D1.V v11, int i11, Z1.D.b bVar2, long j12, long j13) {
            this.f9377a = j10;
            this.f9378b = v10;
            this.f9379c = i10;
            this.f9380d = bVar;
            this.f9381e = j11;
            this.f9382f = v11;
            this.f9383g = i11;
            this.f9384h = bVar2;
            this.f9385i = j12;
            this.f9386j = j13;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f9377a == aVar.f9377a && this.f9379c == aVar.f9379c && this.f9381e == aVar.f9381e && this.f9383g == aVar.f9383g && this.f9385i == aVar.f9385i && this.f9386j == aVar.f9386j && Objects.equals(this.f9378b, aVar.f9378b) && Objects.equals(this.f9380d, aVar.f9380d) && Objects.equals(this.f9382f, aVar.f9382f) && Objects.equals(this.f9384h, aVar.f9384h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f9377a), this.f9378b, Integer.valueOf(this.f9379c), this.f9380d, Long.valueOf(this.f9381e), this.f9382f, Integer.valueOf(this.f9383g), this.f9384h, Long.valueOf(this.f9385i), Long.valueOf(this.f9386j));
        }
    }

    /* JADX INFO: renamed from: M1.b$b, reason: collision with other inner class name */
    public static final class C0146b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final D1.r f9387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f9388b;

        public C0146b(D1.r rVar, SparseArray sparseArray) {
            this.f9387a = rVar;
            SparseArray sparseArray2 = new SparseArray(rVar.d());
            for (int i10 = 0; i10 < rVar.d(); i10++) {
                int iC = rVar.c(i10);
                sparseArray2.append(iC, (a) AbstractC0879a.e((a) sparseArray.get(iC)));
            }
            this.f9388b = sparseArray2;
        }

        public boolean a(int i10) {
            return this.f9387a.a(i10);
        }

        public int b(int i10) {
            return this.f9387a.c(i10);
        }

        public a c(int i10) {
            return (a) AbstractC0879a.e((a) this.f9388b.get(i10));
        }

        public int d() {
            return this.f9387a.d();
        }
    }

    void L(a aVar, D1.L l10);

    void X(a aVar, D1.N.e eVar, D1.N.e eVar2, int i10);

    void c0(a aVar, C1614y c1614y, Z1.B b10, IOException iOException, boolean z10);

    void h0(a aVar, D1.i0 i0Var);

    void i(D1.N n10, C0146b c0146b);

    void r0(a aVar, C0965b c0965b);

    void v0(a aVar, int i10, long j10, long j11);

    void y(a aVar, Z1.B b10);

    default void R(a aVar) {
    }

    default void U(a aVar) {
    }

    default void a0(a aVar) {
    }

    default void c(a aVar) {
    }

    default void d0(a aVar) {
    }

    default void p(a aVar) {
    }

    default void r(a aVar) {
    }

    default void A(a aVar, D1.e0 e0Var) {
    }

    default void A0(a aVar, D1.L l10) {
    }

    default void B(a aVar, int i10) {
    }

    default void B0(a aVar, long j10) {
    }

    default void C(a aVar, float f10) {
    }

    default void C0(a aVar, F1.e eVar) {
    }

    default void E(a aVar, boolean z10) {
    }

    default void G(a aVar, InterfaceC1179z.a aVar2) {
    }

    default void H(a aVar, String str) {
    }

    default void J(a aVar, int i10) {
    }

    default void K(a aVar, Exception exc) {
    }

    default void M(a aVar, int i10) {
    }

    default void N(a aVar, String str) {
    }

    default void V(a aVar, Exception exc) {
    }

    default void W(a aVar, int i10) {
    }

    default void Y(a aVar, int i10) {
    }

    default void Z(a aVar, boolean z10) {
    }

    default void a(a aVar, Exception exc) {
    }

    default void b(a aVar, InterfaceC1179z.a aVar2) {
    }

    default void f(a aVar, long j10) {
    }

    default void h(a aVar, long j10) {
    }

    default void i0(a aVar, C0965b c0965b) {
    }

    default void k(a aVar, D1.M m10) {
    }

    default void k0(a aVar, int i10) {
    }

    default void l(a aVar, List list) {
    }

    default void l0(a aVar, D1.G g10) {
    }

    default void m(a aVar, boolean z10) {
    }

    default void n0(a aVar, C0965b c0965b) {
    }

    default void o(a aVar, Exception exc) {
    }

    default void q(a aVar, long j10) {
    }

    default void q0(a aVar, int i10) {
    }

    default void s(a aVar, C0720b c0720b) {
    }

    default void t(a aVar, D1.a0 a0Var) {
    }

    default void t0(a aVar, C0965b c0965b) {
    }

    default void u(a aVar, boolean z10) {
    }

    default void u0(a aVar, D1.N.b bVar) {
    }

    default void v(a aVar, D1.H h10) {
    }

    default void w(a aVar, Z1.B b10) {
    }

    default void w0(a aVar, D1.G g10) {
    }

    default void x(a aVar, C0733o c0733o) {
    }

    default void z(a aVar, boolean z10) {
    }

    default void D(a aVar, C1614y c1614y, Z1.B b10) {
    }

    default void F(a aVar, C1614y c1614y, Z1.B b10) {
    }

    default void S(a aVar, boolean z10, int i10) {
    }

    default void T(a aVar, C0739v c0739v, C0966c c0966c) {
    }

    default void b0(a aVar, C0739v c0739v, C0966c c0966c) {
    }

    default void d(a aVar, C1614y c1614y, Z1.B b10) {
    }

    default void e(a aVar, String str, long j10) {
    }

    default void e0(a aVar, Object obj, long j10) {
    }

    default void g(a aVar, D1.A a10, int i10) {
    }

    default void j(a aVar, int i10, long j10) {
    }

    default void j0(a aVar, int i10, int i11) {
    }

    default void m0(a aVar, long j10, int i10) {
    }

    default void o0(a aVar, int i10, boolean z10) {
    }

    default void x0(a aVar, String str, long j10) {
    }

    default void y0(a aVar, boolean z10, int i10) {
    }

    default void O(a aVar, String str, long j10, long j11) {
    }

    default void f0(a aVar, String str, long j10, long j11) {
    }

    default void g0(a aVar, int i10, long j10, long j11) {
    }

    default void n(a aVar, int i10, int i11, boolean z10) {
    }

    default void z0(a aVar, C1614y c1614y, Z1.B b10, int i10) {
    }

    default void I(a aVar, int i10, int i11, int i12, float f10) {
    }
}
