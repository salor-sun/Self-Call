package p046d2;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.InterfaceC0891m;
import G1.N;
import G1.Y;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class m implements n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f34158d = h(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f34159e = h(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f34160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f34161g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p060e2.a f34162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f34163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f34164c;

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f34165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f34166b;

        public boolean c() {
            int i10 = this.f34165a;
            return i10 == 0 || i10 == 1;
        }

        private c(int i10, long j10) {
            this.f34165a = i10;
            this.f34166b = j10;
        }
    }

    private final class d extends Handler implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f34167q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final e f34168r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final long f34169s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private b f34170t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private IOException f34171u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f34172v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Thread f34173w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f34174x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private volatile boolean f34175y;

        public d(Looper looper, e eVar, b bVar, int i10, long j10) {
            super(looper);
            this.f34168r = eVar;
            this.f34170t = bVar;
            this.f34167q = i10;
            this.f34169s = j10;
        }

        private void b() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((b) AbstractC0879a.e(this.f34170t)).n(this.f34168r, jElapsedRealtime, jElapsedRealtime - this.f34169s, this.f34172v);
            this.f34171u = null;
            m.this.f34162a.execute((Runnable) AbstractC0879a.e(m.this.f34163b));
        }

        private void c() {
            m.this.f34163b = null;
        }

        private long d() {
            return Math.min((this.f34172v - 1) * 1000, 5000);
        }

        public void a(boolean z10) {
            this.f34175y = z10;
            this.f34171u = null;
            if (hasMessages(1)) {
                this.f34174x = true;
                removeMessages(1);
                if (!z10) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f34174x = true;
                        this.f34168r.c();
                        Thread thread = this.f34173w;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z10) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) AbstractC0879a.e(this.f34170t)).p(this.f34168r, jElapsedRealtime, jElapsedRealtime - this.f34169s, true);
                this.f34170t = null;
            }
        }

        public void e(int i10) throws IOException {
            IOException iOException = this.f34171u;
            if (iOException != null && this.f34172v > i10) {
                throw iOException;
            }
        }

        public void f(long j10) {
            AbstractC0879a.g(m.this.f34163b == null);
            m.this.f34163b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(1, j10);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f34175y) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                b();
                return;
            }
            if (i10 == 4) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f34169s;
            b bVar = (b) AbstractC0879a.e(this.f34170t);
            if (this.f34174x) {
                bVar.p(this.f34168r, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 2) {
                try {
                    bVar.w(this.f34168r, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    AbstractC0899v.e("LoadTask", "Unexpected exception handling load completed", e10);
                    m.this.f34164c = new h(e10);
                    return;
                }
            }
            if (i11 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f34171u = iOException;
            int i12 = this.f34172v + 1;
            this.f34172v = i12;
            c cVarT = bVar.t(this.f34168r, jElapsedRealtime, j10, iOException, i12);
            if (cVarT.f34165a == 3) {
                m.this.f34164c = this.f34171u;
            } else if (cVarT.f34165a != 2) {
                if (cVarT.f34165a == 1) {
                    this.f34172v = 1;
                }
                f(cVarT.f34166b != -9223372036854775807L ? cVarT.f34166b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f34174x;
                    this.f34173w = Thread.currentThread();
                }
                if (!z10) {
                    N.a("load:" + this.f34168r.getClass().getSimpleName());
                    try {
                        this.f34168r.b();
                        N.b();
                    } catch (Throwable th) {
                        N.b();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f34173w = null;
                    Thread.interrupted();
                }
                if (this.f34175y) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e10) {
                if (this.f34175y) {
                    return;
                }
                obtainMessage(3, e10).sendToTarget();
            } catch (Error e11) {
                if (!this.f34175y) {
                    AbstractC0899v.e("LoadTask", "Unexpected error loading stream", e11);
                    obtainMessage(4, e11).sendToTarget();
                }
                throw e11;
            } catch (Exception e12) {
                if (this.f34175y) {
                    return;
                }
                AbstractC0899v.e("LoadTask", "Unexpected exception loading stream", e12);
                obtainMessage(3, new h(e12)).sendToTarget();
            } catch (OutOfMemoryError e13) {
                if (this.f34175y) {
                    return;
                }
                AbstractC0899v.e("LoadTask", "OutOfMemory error loading stream", e13);
                obtainMessage(3, new h(e13)).sendToTarget();
            }
        }
    }

    public interface e {
        void b();

        void c();
    }

    public interface f {
        void o();
    }

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final f f34177q;

        public g(f fVar) {
            this.f34177q = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f34177q.o();
        }
    }

    public static final class h extends IOException {
        public h(Throwable th) {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unexpected ");
            sb2.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb2.append(str);
            super(sb2.toString(), th);
        }
    }

    static {
        long j10 = -9223372036854775807L;
        f34160f = new c(2, j10);
        f34161g = new c(3, j10);
    }

    public m(String str) {
        this(p060e2.a.o0(Y.V0("ExoPlayer:Loader:" + str), new InterfaceC0891m() { // from class: d2.l
            @Override // G1.InterfaceC0891m
            public final void accept(Object obj) {
                ((ExecutorService) obj).shutdown();
            }
        }));
    }

    public static c h(boolean z10, long j10) {
        return new c(z10 ? 1 : 0, j10);
    }

    @Override // p046d2.n
    public void b() throws IOException {
        k(Integer.MIN_VALUE);
    }

    public void f() {
        ((d) AbstractC0879a.i(this.f34163b)).a(false);
    }

    public void g() {
        this.f34164c = null;
    }

    public boolean i() {
        return this.f34164c != null;
    }

    public boolean j() {
        return this.f34163b != null;
    }

    public void k(int i10) throws IOException {
        IOException iOException = this.f34164c;
        if (iOException != null) {
            throw iOException;
        }
        d dVar = this.f34163b;
        if (dVar != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = dVar.f34167q;
            }
            dVar.e(i10);
        }
    }

    public void l() {
        m(null);
    }

    public void m(f fVar) {
        d dVar = this.f34163b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.f34162a.execute(new g(fVar));
        }
        this.f34162a.a();
    }

    public long n(e eVar, b bVar, int i10) {
        Looper looper = (Looper) AbstractC0879a.i(Looper.myLooper());
        this.f34164c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, eVar, bVar, i10, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }

    public m(p060e2.a aVar) {
        this.f34162a = aVar;
    }

    public interface b {
        void p(e eVar, long j10, long j11, boolean z10);

        c t(e eVar, long j10, long j11, IOException iOException, int i10);

        void w(e eVar, long j10, long j11);

        default void n(e eVar, long j10, long j11, int i10) {
        }
    }
}
