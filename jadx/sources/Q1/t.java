package Q1;

import G1.AbstractC0879a;
import G1.Y;
import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface t {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Z1.D.b f13616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f13617c;

        /* JADX INFO: renamed from: Q1.t$a$a, reason: collision with other inner class name */
        private static final class C0195a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f13618a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public t f13619b;

            public C0195a(Handler handler, t tVar) {
                this.f13618a = handler;
                this.f13619b = tVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public void g(Handler handler, t tVar) {
            AbstractC0879a.e(handler);
            AbstractC0879a.e(tVar);
            this.f13617c.add(new C0195a(handler, tVar));
        }

        public void h() {
            for (C0195a c0195a : this.f13617c) {
                final t tVar = c0195a.f13619b;
                Y.f1(c0195a.f13618a, new Runnable() { // from class: Q1.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f13613q;
                        tVar.l0(aVar.f13615a, aVar.f13616b);
                    }
                });
            }
        }

        public void i() {
            for (C0195a c0195a : this.f13617c) {
                final t tVar = c0195a.f13619b;
                Y.f1(c0195a.f13618a, new Runnable() { // from class: Q1.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f13609q;
                        tVar.U(aVar.f13615a, aVar.f13616b);
                    }
                });
            }
        }

        public void j() {
            for (C0195a c0195a : this.f13617c) {
                final t tVar = c0195a.f13619b;
                Y.f1(c0195a.f13618a, new Runnable() { // from class: Q1.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f13611q;
                        tVar.N(aVar.f13615a, aVar.f13616b);
                    }
                });
            }
        }

        public void k(final int i10) {
            for (C0195a c0195a : this.f13617c) {
                final t tVar = c0195a.f13619b;
                Y.f1(c0195a.f13618a, new Runnable() { // from class: Q1.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f13604q;
                        tVar.u0(aVar.f13615a, aVar.f13616b, i10);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            for (C0195a c0195a : this.f13617c) {
                final t tVar = c0195a.f13619b;
                Y.f1(c0195a.f13618a, new Runnable() { // from class: Q1.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f13601q;
                        tVar.n0(aVar.f13615a, aVar.f13616b, exc);
                    }
                });
            }
        }

        public void m() {
            for (C0195a c0195a : this.f13617c) {
                final t tVar = c0195a.f13619b;
                Y.f1(c0195a.f13618a, new Runnable() { // from class: Q1.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f13607q;
                        tVar.t0(aVar.f13615a, aVar.f13616b);
                    }
                });
            }
        }

        public void n(t tVar) {
            for (C0195a c0195a : this.f13617c) {
                if (c0195a.f13619b == tVar) {
                    this.f13617c.remove(c0195a);
                }
            }
        }

        public a o(int i10, Z1.D.b bVar) {
            return new a(this.f13617c, i10, bVar);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i10, Z1.D.b bVar) {
            this.f13617c = copyOnWriteArrayList;
            this.f13615a = i10;
            this.f13616b = bVar;
        }
    }

    void N(int i10, Z1.D.b bVar);

    void U(int i10, Z1.D.b bVar);

    void l0(int i10, Z1.D.b bVar);

    void n0(int i10, Z1.D.b bVar, Exception exc);

    void t0(int i10, Z1.D.b bVar);

    void u0(int i10, Z1.D.b bVar, int i11);
}
