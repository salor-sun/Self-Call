package N1;

import D1.C0739v;
import G1.AbstractC0879a;
import L1.C0965b;
import L1.C0966c;
import android.os.Handler;

/* JADX INFO: renamed from: N1.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1178y {

    /* JADX INFO: renamed from: N1.y$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f11372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC1178y f11373b;

        public a(Handler handler, InterfaceC1178y interfaceC1178y) {
            this.f11372a = interfaceC1178y != null ? (Handler) AbstractC0879a.e(handler) : null;
            this.f11373b = interfaceC1178y;
        }

        public static /* synthetic */ void d(a aVar, C0965b c0965b) {
            aVar.getClass();
            c0965b.c();
            ((InterfaceC1178y) G1.Y.l(aVar.f11373b)).B(c0965b);
        }

        public void n(final Exception exc) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11341q.f11373b)).x(exc);
                    }
                });
            }
        }

        public void o(final int i10) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11347q.f11373b)).c(i10);
                    }
                });
            }
        }

        public void p(final Exception exc) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11357q.f11373b)).g(exc);
                    }
                });
            }
        }

        public void q(final InterfaceC1179z.a aVar) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11345q.f11373b)).e(aVar);
                    }
                });
            }
        }

        public void r(final InterfaceC1179z.a aVar) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11370q.f11373b)).d(aVar);
                    }
                });
            }
        }

        public void s(final String str, final long j10, final long j11) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11349q.f11373b)).l(str, j10, j11);
                    }
                });
            }
        }

        public void t(final String str) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11353q.f11373b)).k(str);
                    }
                });
            }
        }

        public void u(final C0965b c0965b) {
            c0965b.c();
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1178y.a.d(this.f11362q, c0965b);
                    }
                });
            }
        }

        public void v(final C0965b c0965b) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11355q.f11373b)).r(c0965b);
                    }
                });
            }
        }

        public void w(final C0739v c0739v, final C0966c c0966c) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11359q.f11373b)).u(c0739v, c0966c);
                    }
                });
            }
        }

        public void x(final long j10) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11364q.f11373b)).o(j10);
                    }
                });
            }
        }

        public void y(final boolean z10) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11343q.f11373b)).f(z10);
                    }
                });
            }
        }

        public void z(final int i10, final long j10, final long j11) {
            Handler handler = this.f11372a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: N1.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1178y) G1.Y.l(this.f11366q.f11373b)).A(i10, j10, j11);
                    }
                });
            }
        }
    }

    void A(int i10, long j10, long j11);

    void B(C0965b c0965b);

    void c(int i10);

    void d(InterfaceC1179z.a aVar);

    void e(InterfaceC1179z.a aVar);

    void f(boolean z10);

    void g(Exception exc);

    void k(String str);

    void l(String str, long j10, long j11);

    void o(long j10);

    void r(C0965b c0965b);

    void u(C0739v c0739v, C0966c c0966c);

    void x(Exception exc);
}
