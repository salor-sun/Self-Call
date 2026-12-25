package p074f2;

import D1.C0739v;
import D1.i0;
import G1.I;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface J {

    public interface b {
        void a(long j10);

        void b();
    }

    public static final class c extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final C0739v f35188q;

        public c(Throwable th, C0739v c0739v) {
            super(th);
            this.f35188q = c0739v;
        }
    }

    void a();

    boolean b(long j10, b bVar);

    boolean c();

    boolean d();

    void e(int i10, C0739v c0739v, long j10, int i11, List list);

    void f(long j10);

    void g();

    void h(float f10);

    void i(long j10, long j11);

    void j(Surface surface, I i10);

    void k(List list);

    boolean l(boolean z10);

    void m();

    void n(s sVar);

    void o();

    Surface p();

    void q();

    void r();

    void s(a aVar, Executor executor);

    void t(int i10);

    boolean u(C0739v c0739v);

    void v();

    void w(boolean z10);

    void x(boolean z10);

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35187a = new C0466a();

        /* JADX INFO: renamed from: f2.J$a$a, reason: collision with other inner class name */
        class C0466a implements a {
            C0466a() {
            }
        }

        default void a() {
        }

        default void c() {
        }

        default void d() {
        }

        default void b(i0 i0Var) {
        }
    }
}
