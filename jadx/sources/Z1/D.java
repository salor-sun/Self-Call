package Z1;

import M1.K1;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public interface D {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f19094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19096c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f19097d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f19098e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public b a(Object obj) {
            return this.f19094a.equals(obj) ? this : new b(obj, this.f19095b, this.f19096c, this.f19097d, this.f19098e);
        }

        public boolean b() {
            return this.f19095b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f19094a.equals(bVar.f19094a) && this.f19095b == bVar.f19095b && this.f19096c == bVar.f19096c && this.f19097d == bVar.f19097d && this.f19098e == bVar.f19098e;
        }

        public int hashCode() {
            return ((((((((527 + this.f19094a.hashCode()) * 31) + this.f19095b) * 31) + this.f19096c) * 31) + ((int) this.f19097d)) * 31) + this.f19098e;
        }

        public b(Object obj, long j10) {
            this(obj, -1, -1, j10, -1);
        }

        public b(Object obj, long j10, int i10) {
            this(obj, -1, -1, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10) {
            this(obj, i10, i11, j10, -1);
        }

        private b(Object obj, int i10, int i11, long j10, int i12) {
            this.f19094a = obj;
            this.f19095b = i10;
            this.f19096c = i11;
            this.f19097d = j10;
            this.f19098e = i12;
        }
    }

    public interface c {
        void a(D d10, D1.V v10);
    }

    default boolean c(D1.A a10) {
        return false;
    }

    void d(c cVar);

    void e(c cVar);

    D1.A f();

    void g(C c10);

    void h(c cVar);

    void j(Handler handler, L l10);

    void k();

    void l(Handler handler, Q1.t tVar);

    default boolean m() {
        return true;
    }

    default D1.V o() {
        return null;
    }

    void q(Q1.t tVar);

    void r(c cVar, I1.B b10, K1 k10);

    void s(L l10);

    C u(b bVar, p046d2.b bVar2, long j10);

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19093a = M.f19126b;

        a d(Q1.w wVar);

        a e(p046d2.k kVar);

        D f(D1.A a10);

        default a a(E2.r.a aVar) {
            return this;
        }

        default a b(boolean z10) {
            return this;
        }

        default a c(int i10) {
            return this;
        }
    }

    default void b(D1.A a10) {
    }
}
