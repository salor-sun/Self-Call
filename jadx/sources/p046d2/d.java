package p046d2;

import G1.AbstractC0879a;
import I1.B;
import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    public interface a {

        /* JADX INFO: renamed from: d2.d$a$a, reason: collision with other inner class name */
        public static final class C0445a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList f34105a = new CopyOnWriteArrayList();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: d2.d$a$a$a, reason: collision with other inner class name */
            static final class C0446a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f34106a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f34107b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f34108c;

                public C0446a(Handler handler, a aVar) {
                    this.f34106a = handler;
                    this.f34107b = aVar;
                }

                public void d() {
                    this.f34108c = true;
                }
            }

            public void b(Handler handler, a aVar) {
                AbstractC0879a.e(handler);
                AbstractC0879a.e(aVar);
                d(aVar);
                this.f34105a.add(new C0446a(handler, aVar));
            }

            public void c(int i10, long j10, long j11) {
                final int i11;
                final long j12;
                final long j13;
                for (final C0446a c0446a : this.f34105a) {
                    if (c0446a.f34108c) {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                    } else {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                        c0446a.f34106a.post(new Runnable() { // from class: d2.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0446a.f34107b.J(i11, j12, j13);
                            }
                        });
                    }
                    i10 = i11;
                    j10 = j12;
                    j11 = j13;
                }
            }

            public void d(a aVar) {
                for (C0446a c0446a : this.f34105a) {
                    if (c0446a.f34107b == aVar) {
                        c0446a.d();
                        this.f34105a.remove(c0446a);
                    }
                }
            }
        }

        void J(int i10, long j10, long j11);
    }

    default long a() {
        return -9223372036854775807L;
    }

    void c(a aVar);

    void d(Handler handler, a aVar);

    B f();

    long g();
}
