package N1;

import G1.AbstractC0879a;
import G1.InterfaceC0887i;
import android.media.AudioTrack;
import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class B {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f11086A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f11087B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f11088C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    boolean f11089D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f11090E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f11091F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f11092G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f11093H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private InterfaceC0887i f11094I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f11095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f11096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AudioTrack f11097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private A f11099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f11103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f11107m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f11108n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Method f11109o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f11110p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11111q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11112r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f11113s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f11114t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f11115u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f11116v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f11117w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f11118x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f11119y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f11120z;

    public interface a {
        void a(long j10);

        void b(int i10, long j10);

        void c(long j10);

        void d(long j10, long j11, long j12, long j13);

        void e(long j10, long j11, long j12, long j13);
    }

    public B(a aVar) {
        this.f11095a = (a) AbstractC0879a.e(aVar);
        try {
            this.f11109o = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f11096b = new long[10];
        this.f11091F = -9223372036854775807L;
        this.f11090E = -9223372036854775807L;
        this.f11094I = InterfaceC0887i.f6170a;
    }

    private boolean b() {
        return this.f11101g && ((AudioTrack) AbstractC0879a.e(this.f11097c)).getPlayState() == 2 && d() == 0;
    }

    private long d() {
        if (this.f11120z != -9223372036854775807L) {
            return Math.min(this.f11088C, g());
        }
        long jE = this.f11094I.e();
        if (jE - this.f11114t >= 5) {
            y(jE);
            this.f11114t = jE;
        }
        return this.f11115u + this.f11093H + (this.f11116v << 32);
    }

    private long e(long j10) {
        long jK0;
        if (this.f11119y == 0) {
            jK0 = this.f11120z != -9223372036854775807L ? G1.Y.k1(g(), this.f11100f) : f();
        } else {
            jK0 = G1.Y.k0(j10 + this.f11107m, this.f11103i);
        }
        long jMax = Math.max(0L, jK0 - this.f11110p);
        return this.f11120z != -9223372036854775807L ? Math.min(G1.Y.k1(this.f11088C, this.f11100f), jMax) : jMax;
    }

    private long f() {
        return G1.Y.k1(d(), this.f11100f);
    }

    private long g() {
        if (((AudioTrack) AbstractC0879a.e(this.f11097c)).getPlayState() == 2) {
            return this.f11087B;
        }
        return this.f11087B + G1.Y.H(G1.Y.k0(G1.Y.U0(this.f11094I.e()) - this.f11120z, this.f11103i), this.f11100f);
    }

    private boolean i() {
        int underrunCount = ((AudioTrack) AbstractC0879a.e(this.f11097c)).getUnderrunCount();
        boolean z10 = underrunCount > this.f11106l;
        this.f11106l = underrunCount;
        return z10;
    }

    private void n() {
        long jA = this.f11094I.a() / 1000;
        if (jA - this.f11108n >= 30000) {
            long jF = f();
            if (jF != 0) {
                this.f11096b[this.f11118x] = G1.Y.q0(jF, this.f11103i) - jA;
                this.f11118x = (this.f11118x + 1) % 10;
                int i10 = this.f11119y;
                if (i10 < 10) {
                    this.f11119y = i10 + 1;
                }
                this.f11108n = jA;
                this.f11107m = 0L;
                int i11 = 0;
                while (true) {
                    int i12 = this.f11119y;
                    if (i11 >= i12) {
                        break;
                    }
                    this.f11107m += this.f11096b[i11] / ((long) i12);
                    i11++;
                }
            } else {
                return;
            }
        }
        if (this.f11101g) {
            return;
        }
        p(jA);
        ((A) AbstractC0879a.e(this.f11099e)).i(jA, this.f11103i, e(jA));
    }

    private void o(long j10) {
        if (this.f11089D) {
            long j11 = this.f11105k;
            if (j11 == -9223372036854775807L || j10 < j11) {
                return;
            }
            long jB = this.f11094I.b() - G1.Y.B1(G1.Y.q0(j10 - j11, this.f11103i));
            this.f11105k = -9223372036854775807L;
            this.f11095a.a(jB);
        }
    }

    private void p(long j10) {
        Method method;
        if (!this.f11112r || (method = this.f11109o) == null || j10 - this.f11113s < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) G1.Y.l((Integer) method.invoke(AbstractC0879a.e(this.f11097c), null))).intValue()) * 1000) - this.f11102h;
            this.f11110p = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f11110p = jMax;
            if (jMax > 5000000) {
                this.f11095a.c(jMax);
                this.f11110p = 0L;
            }
        } catch (Exception unused) {
            this.f11109o = null;
        }
        this.f11113s = j10;
    }

    private static boolean q(int i10) {
        return false;
    }

    private void t() {
        this.f11107m = 0L;
        this.f11119y = 0;
        this.f11118x = 0;
        this.f11108n = 0L;
        this.f11090E = -9223372036854775807L;
        this.f11091F = -9223372036854775807L;
        this.f11104j = false;
    }

    private void y(long j10) {
        AudioTrack audioTrack = (AudioTrack) AbstractC0879a.e(this.f11097c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f11101g) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f11117w = this.f11115u;
            }
            playbackHeadPosition += this.f11117w;
        }
        if (Build.VERSION.SDK_INT <= 29) {
            if (playbackHeadPosition == 0 && this.f11115u > 0 && playState == 3) {
                if (this.f11086A == -9223372036854775807L) {
                    this.f11086A = j10;
                    return;
                }
                return;
            }
            this.f11086A = -9223372036854775807L;
        }
        long j11 = this.f11115u;
        if (j11 > playbackHeadPosition) {
            if (this.f11092G) {
                this.f11093H += j11;
                this.f11092G = false;
            } else {
                this.f11116v++;
            }
        }
        this.f11115u = playbackHeadPosition;
    }

    public void a() {
        this.f11092G = true;
        A a10 = this.f11099e;
        if (a10 != null) {
            a10.d();
        }
    }

    public long c() {
        AudioTrack audioTrack = (AudioTrack) AbstractC0879a.e(this.f11097c);
        if (audioTrack.getPlayState() == 3) {
            n();
        }
        long jA = this.f11094I.a() / 1000;
        A a10 = (A) AbstractC0879a.e(this.f11099e);
        boolean zF = a10.f();
        long jE = zF ? a10.e(jA, this.f11103i) : e(jA);
        int playState = audioTrack.getPlayState();
        if (playState != 3) {
            if (playState == 1) {
                o(jE);
            }
            return jE;
        }
        if (zF || !a10.h()) {
            o(jE);
        }
        long j10 = this.f11091F;
        if (j10 != -9223372036854775807L) {
            long j11 = jE - this.f11090E;
            long jK0 = G1.Y.k0(jA - j10, this.f11103i);
            long j12 = this.f11090E + jK0;
            long jAbs = Math.abs(j12 - jE);
            if (j11 != 0 && jAbs < 1000000) {
                long j13 = (jK0 * 10) / 100;
                jE = G1.Y.s(jE, j12 - j13, j12 + j13);
            }
        }
        if (!this.f11089D && !this.f11104j) {
            long j14 = this.f11090E;
            if (j14 != -9223372036854775807L && jE > j14) {
                this.f11104j = true;
                this.f11095a.a(this.f11094I.b() - G1.Y.B1(G1.Y.q0(G1.Y.B1(jE - j14), this.f11103i)));
            }
        }
        this.f11091F = jA;
        this.f11090E = jE;
        return jE;
    }

    public void h(long j10) {
        this.f11087B = d();
        this.f11120z = G1.Y.U0(this.f11094I.e());
        this.f11088C = j10;
    }

    public boolean j(long j10) {
        return j10 > G1.Y.H(c(), this.f11100f) || b();
    }

    public boolean k() {
        return ((AudioTrack) AbstractC0879a.e(this.f11097c)).getPlayState() == 3;
    }

    public boolean l(long j10) {
        return this.f11086A != -9223372036854775807L && j10 > 0 && this.f11094I.e() - this.f11086A >= 200;
    }

    public boolean m(long j10) {
        int playState = ((AudioTrack) AbstractC0879a.e(this.f11097c)).getPlayState();
        if (this.f11101g) {
            if (playState == 2) {
                this.f11111q = false;
                return false;
            }
            if (playState == 1 && d() == 0) {
                return false;
            }
        }
        if (i()) {
            this.f11095a.b(this.f11098d, G1.Y.B1(this.f11102h));
        }
        return true;
    }

    public void r() {
        t();
        if (this.f11120z == -9223372036854775807L) {
            ((A) AbstractC0879a.e(this.f11099e)).j();
        }
        this.f11087B = d();
    }

    public void s() {
        t();
        this.f11097c = null;
        this.f11099e = null;
    }

    public void u(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12, boolean z11) {
        this.f11097c = audioTrack;
        this.f11098d = i12;
        this.f11099e = new A(audioTrack, this.f11095a);
        this.f11100f = audioTrack.getSampleRate();
        this.f11101g = z10 && q(i10);
        boolean zK0 = G1.Y.K0(i10);
        this.f11112r = zK0;
        this.f11102h = zK0 ? G1.Y.k1(i12 / i11, this.f11100f) : -9223372036854775807L;
        this.f11115u = 0L;
        this.f11116v = 0L;
        this.f11092G = false;
        this.f11093H = 0L;
        this.f11117w = 0L;
        this.f11111q = false;
        this.f11120z = -9223372036854775807L;
        this.f11086A = -9223372036854775807L;
        this.f11113s = 0L;
        this.f11110p = 0L;
        this.f11103i = 1.0f;
        this.f11106l = 0;
        this.f11105k = -9223372036854775807L;
        this.f11089D = z11;
    }

    public void v(float f10) {
        this.f11103i = f10;
        A a10 = this.f11099e;
        if (a10 != null) {
            a10.j();
        }
        t();
    }

    public void w(InterfaceC0887i interfaceC0887i) {
        this.f11094I = interfaceC0887i;
    }

    public void x() {
        if (this.f11120z != -9223372036854775807L) {
            this.f11120z = G1.Y.U0(this.f11094I.e());
        }
        this.f11105k = f();
        ((A) AbstractC0879a.e(this.f11099e)).j();
    }
}
