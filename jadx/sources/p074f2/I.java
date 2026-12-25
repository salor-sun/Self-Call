package p074f2;

import D1.C0739v;
import D1.i0;
import G1.AbstractC0879a;
import G1.Y;
import L1.C0965b;
import L1.C0966c;
import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public interface I {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f35185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final I f35186b;

        public a(Handler handler, I i10) {
            this.f35185a = i10 != null ? (Handler) AbstractC0879a.e(handler) : null;
            this.f35186b = i10;
        }

        public static /* synthetic */ void d(a aVar, C0965b c0965b) {
            aVar.getClass();
            c0965b.c();
            ((I) Y.l(aVar.f35186b)).i(c0965b);
        }

        public void k(final String str, final long j10, final long j11) {
            Handler handler = this.f35185a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f2.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((I) Y.l(this.f35416q.f35186b)).j(str, j10, j11);
                    }
                });
            }
        }

        public void l(final String str) {
            Handler handler = this.f35185a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f2.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((I) Y.l(this.f35170q.f35186b)).h(str);
                    }
                });
            }
        }

        public void m(final C0965b c0965b) {
            c0965b.c();
            Handler handler = this.f35185a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f2.H
                    @Override // java.lang.Runnable
                    public final void run() {
                        I.a.d(this.f35183q, c0965b);
                    }
                });
            }
        }

        public void n(final int i10, final long j10) {
            Handler handler = this.f35185a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f2.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((I) Y.l(this.f35172q.f35186b)).t(i10, j10);
                    }
                });
            }
        }

        public void o(final C0965b c0965b) {
            Handler handler = this.f35185a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f2.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((I) Y.l(this.f35178q.f35186b)).y(c0965b);
                    }
                });
            }
        }

        public void p(final C0739v c0739v, final C0966c c0966c) {
            Handler handler = this.f35185a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f2.G
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((I) Y.l(this.f35180q.f35186b)).s(c0739v, c0966c);
                    }
                });
            }
        }

        public void q(final Object obj) {
            if (this.f35185a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f35185a.post(new Runnable() { // from class: f2.A
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((I) Y.l(this.f35165q.f35186b)).v(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void r(final long j10, final int i10) {
            Handler handler = this.f35185a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f2.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((I) Y.l(this.f35175q.f35186b)).C(j10, i10);
                    }
                });
            }
        }

        public void s(final Exception exc) {
            Handler handler = this.f35185a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f2.B
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((I) Y.l(this.f35168q.f35186b)).q(exc);
                    }
                });
            }
        }

        public void t(final i0 i0Var) {
            Handler handler = this.f35185a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: f2.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((I) Y.l(this.f35420q.f35186b)).b(i0Var);
                    }
                });
            }
        }
    }

    void C(long j10, int i10);

    void b(i0 i0Var);

    void h(String str);

    void i(C0965b c0965b);

    void j(String str, long j10, long j11);

    void q(Exception exc);

    void s(C0739v c0739v, C0966c c0966c);

    void t(int i10, long j10);

    void v(Object obj, long j10);

    void y(C0965b c0965b);
}
