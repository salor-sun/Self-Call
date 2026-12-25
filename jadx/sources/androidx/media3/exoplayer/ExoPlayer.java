package androidx.media3.exoplayer;

import D1.C0720b;
import G1.AbstractC0879a;
import G1.InterfaceC0887i;
import L1.C0967d;
import M1.C1035x0;
import android.content.Context;
import android.os.Looper;
import androidx.media3.exoplayer.C1834j;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import p102h2.C2469m;

/* JADX INFO: loaded from: classes.dex */
public interface ExoPlayer extends D1.N {

    public interface a {
        default void D(boolean z10) {
        }

        void G(boolean z10);
    }

    public static final class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        long f24327A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        long f24328B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        boolean f24329C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        boolean f24330D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        L1.I f24331E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        boolean f24332F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        boolean f24333G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        String f24334H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        boolean f24335I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        g1 f24336J;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f24337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        InterfaceC0887i f24338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f24339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        p009a8.q f24340d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        p009a8.q f24341e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        p009a8.q f24342f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        p009a8.q f24343g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        p009a8.q f24344h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        p009a8.e f24345i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Looper f24346j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f24347k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        C0720b f24348l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f24349m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f24350n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f24351o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f24352p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f24353q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f24354r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f24355s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f24356t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        L1.M f24357u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        L1.L f24358v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        long f24359w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        long f24360x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        long f24361y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        L1.G f24362z;

        public b(final Context context) {
            this(context, new p009a8.q() { // from class: L1.x
                @Override // p009a8.q
                public final Object get() {
                    return ExoPlayer.b.a(context);
                }
            }, new p009a8.q() { // from class: L1.y
                @Override // p009a8.q
                public final Object get() {
                    return ExoPlayer.b.b(context);
                }
            });
        }

        public static /* synthetic */ L1.K a(Context context) {
            return new C0967d(context);
        }

        public static /* synthetic */ Z1.D.a b(Context context) {
            return new Z1.r(context, new C2469m());
        }

        public static /* synthetic */ p031c2.G d(Context context) {
            return new p031c2.n(context);
        }

        public ExoPlayer e() {
            AbstractC0879a.g(!this.f24332F);
            this.f24332F = true;
            return new Y(this, null);
        }

        public b f(C0720b c0720b, boolean z10) {
            AbstractC0879a.g(!this.f24332F);
            this.f24348l = (C0720b) AbstractC0879a.e(c0720b);
            this.f24349m = z10;
            return this;
        }

        public b g(Looper looper) {
            AbstractC0879a.g(!this.f24332F);
            AbstractC0879a.e(looper);
            this.f24346j = looper;
            return this;
        }

        public b h(long j10) {
            AbstractC0879a.a(j10 > 0);
            AbstractC0879a.g(!this.f24332F);
            this.f24359w = j10;
            return this;
        }

        public b i(long j10) {
            AbstractC0879a.a(j10 > 0);
            AbstractC0879a.g(!this.f24332F);
            this.f24360x = j10;
            return this;
        }

        private b(final Context context, p009a8.q qVar, p009a8.q qVar2) {
            this(context, qVar, qVar2, new p009a8.q() { // from class: L1.z
                @Override // p009a8.q
                public final Object get() {
                    return ExoPlayer.b.d(context);
                }
            }, new p009a8.q() { // from class: L1.A
                @Override // p009a8.q
                public final Object get() {
                    return new C1834j();
                }
            }, new p009a8.q() { // from class: L1.B
                @Override // p009a8.q
                public final Object get() {
                    return p046d2.i.n(context);
                }
            }, new p009a8.e() { // from class: L1.C
                @Override // p009a8.e
                public final Object apply(Object obj) {
                    return new C1035x0((InterfaceC0887i) obj);
                }
            });
        }

        private b(Context context, p009a8.q qVar, p009a8.q qVar2, p009a8.q qVar3, p009a8.q qVar4, p009a8.q qVar5, p009a8.e eVar) {
            this.f24337a = (Context) AbstractC0879a.e(context);
            this.f24340d = qVar;
            this.f24341e = qVar2;
            this.f24342f = qVar3;
            this.f24343g = qVar4;
            this.f24344h = qVar5;
            this.f24345i = eVar;
            this.f24346j = G1.Y.b0();
            this.f24348l = C0720b.f3188h;
            this.f24350n = 0;
            this.f24354r = 1;
            this.f24355s = 0;
            this.f24356t = true;
            this.f24357u = L1.M.f8494g;
            this.f24359w = 5000L;
            this.f24360x = 15000L;
            this.f24361y = 3000L;
            this.f24358v = L1.L.f8474i;
            this.f24362z = new C1832i.b().a();
            this.f24338b = InterfaceC0887i.f6170a;
            this.f24327A = 500L;
            this.f24328B = 2000L;
            this.f24330D = true;
            this.f24334H = "";
            this.f24347k = -1000;
            this.f24336J = new C1838l();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f24363b = new c(-9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f24364a;

        public c(long j10) {
            this.f24364a = j10;
        }
    }

    void a();

    void b(Z1.D d10);

    boolean isScrubbingModeEnabled();

    int p0();

    void setImageOutput(ImageOutput imageOutput);

    void setScrubbingModeEnabled(boolean z10);
}
