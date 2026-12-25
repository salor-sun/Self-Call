package N1;

import D1.C0720b;
import D1.C0724f;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.InterfaceC0887i;
import M1.K1;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p023b8.AbstractC1937u;
import p102h2.AbstractC2458b;
import p102h2.AbstractC2459c;
import p102h2.AbstractC2471o;
import p102h2.AbstractC2474s;

/* JADX INFO: loaded from: classes.dex */
public final class P implements InterfaceC1179z {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static boolean f11133q0 = false;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final Object f11134r0 = new Object();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static ScheduledExecutorService f11135s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static int f11136t0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C1159e f11137A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C1163i f11138B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private l f11139C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private C0720b f11140D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private k f11141E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private k f11142F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private D1.M f11143G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f11144H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private ByteBuffer f11145I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f11146J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f11147K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f11148L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long f11149M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private long f11150N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f11151O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f11152P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f11153Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private long f11154R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f11155S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ByteBuffer f11156T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f11157U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private ByteBuffer f11158V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f11159W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f11160X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f11161Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f11162Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11163a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f11164a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E1.p f11165b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f11166b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11167c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f11168c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C f11169d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private C0724f f11170d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f0 f11171e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private C1164j f11172e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final E1.t f11173f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f11174f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e0 f11175g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private long f11176g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AbstractC1937u f11177h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private long f11178h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final B f11179i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f11180i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayDeque f11181j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f11182j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f11183k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private Looper f11184k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11185l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private long f11186l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private o f11187m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private long f11188m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final m f11189n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Handler f11190n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final m f11191o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Context f11192o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e f11193p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f11194p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f11195q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ExoPlayer.a f11196r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f f11197s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f11198t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private K1 f11199u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private InterfaceC1179z.d f11200v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private h f11201w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private h f11202x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private E1.n f11203y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private AudioTrack f11204z;

    private static final class b {
        public static long a(AudioTrack audioTrack, h hVar) {
            return hVar.f11220c == 0 ? hVar.d(audioTrack.getBufferSizeInFrames()) : G1.Y.o1(audioTrack.getBufferSizeInFrames(), 1000000L, P.a0(hVar.f11224g), RoundingMode.DOWN);
        }

        public static void b(AudioTrack audioTrack, C1164j c1164j) {
            audioTrack.setPreferredDevice(c1164j == null ? null : c1164j.f11333a);
        }
    }

    private static final class c {
        public static void a(AudioTrack audioTrack, K1 k10) {
            LogSessionId logSessionIdA = k10.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdA);
        }
    }

    public interface d {
        C1165k a(C0739v c0739v, C0720b c0720b);
    }

    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f11205a = new W.a().h();

        int a(int i10, int i11, int i12, int i13, int i14, int i15, double d10);
    }

    public interface f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f11206a = new Z();

        AudioTrack a(InterfaceC1179z.a aVar, C0720b c0720b, int i10, Context context);

        default int b(int i10) {
            return G1.Y.P(i10);
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f11207a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private E1.p f11209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f11210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f11211e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f11212f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private d f11215i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ExoPlayer.a f11217k;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f11216j = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C1159e f11208b = C1159e.f11301c;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e f11213g = e.f11205a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private f f11214h = f.f11206a;

        public g(Context context) {
            this.f11207a = context;
        }

        public P k() {
            AbstractC0879a.g(!this.f11212f);
            this.f11212f = true;
            if (this.f11209c == null) {
                this.f11209c = new i(new E1.o[0]);
            }
            if (this.f11215i == null) {
                this.f11215i = new E(this.f11207a);
            }
            return new P(this);
        }

        public g l(boolean z10) {
            this.f11211e = z10;
            return this;
        }

        public g m(boolean z10) {
            this.f11210d = z10;
            return this;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0739v f11218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f11221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11222e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f11223f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f11224g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f11225h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final E1.n f11226i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f11227j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f11228k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f11229l;

        public h(C0739v c0739v, int i10, int i11, int i12, int i13, int i14, int i15, int i16, E1.n nVar, boolean z10, boolean z11, boolean z12) {
            this.f11218a = c0739v;
            this.f11219b = i10;
            this.f11220c = i11;
            this.f11221d = i12;
            this.f11222e = i13;
            this.f11223f = i14;
            this.f11224g = i15;
            this.f11225h = i16;
            this.f11226i = nVar;
            this.f11227j = z10;
            this.f11228k = z11;
            this.f11229l = z12;
        }

        public InterfaceC1179z.a a() {
            return new InterfaceC1179z.a(this.f11224g, this.f11222e, this.f11223f, this.f11229l, this.f11220c == 1, this.f11225h);
        }

        public boolean b(h hVar) {
            return hVar.f11220c == this.f11220c && hVar.f11224g == this.f11224g && hVar.f11222e == this.f11222e && hVar.f11223f == this.f11223f && hVar.f11221d == this.f11221d && hVar.f11227j == this.f11227j && hVar.f11228k == this.f11228k;
        }

        public h c(int i10) {
            return new h(this.f11218a, this.f11219b, this.f11220c, this.f11221d, this.f11222e, this.f11223f, this.f11224g, i10, this.f11226i, this.f11227j, this.f11228k, this.f11229l);
        }

        public long d(long j10) {
            return G1.Y.k1(j10, this.f11222e);
        }

        public long e(long j10) {
            return G1.Y.k1(j10, this.f11218a.f3333H);
        }

        public boolean f() {
            return this.f11220c == 1;
        }
    }

    public static class i implements E1.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final E1.o[] f11230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d0 f11231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final E1.s f11232c;

        public i(E1.o... oVarArr) {
            this(oVarArr, new d0(), new E1.s());
        }

        @Override // E1.p
        public long a(long j10) {
            return this.f11232c.b() ? this.f11232c.h(j10) : j10;
        }

        @Override // E1.p
        public E1.o[] b() {
            return this.f11230a;
        }

        @Override // E1.p
        public long c() {
            return this.f11231b.u();
        }

        @Override // E1.p
        public boolean d(boolean z10) {
            this.f11231b.D(z10);
            return z10;
        }

        @Override // E1.p
        public D1.M e(D1.M m10) {
            this.f11232c.j(m10.f2942a);
            this.f11232c.i(m10.f2943b);
            return m10;
        }

        public i(E1.o[] oVarArr, d0 d0Var, E1.s sVar) {
            E1.o[] oVarArr2 = new E1.o[oVarArr.length + 2];
            this.f11230a = oVarArr2;
            System.arraycopy(oVarArr, 0, oVarArr2, 0, oVarArr.length);
            this.f11231b = d0Var;
            this.f11232c = sVar;
            oVarArr2[oVarArr.length] = d0Var;
            oVarArr2[oVarArr.length + 1] = sVar;
        }
    }

    public static final class j extends RuntimeException {
        private j(String str) {
            super(str);
        }
    }

    private static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D1.M f11233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f11235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f11236d;

        private k(D1.M m10, long j10, long j11) {
            this.f11233a = m10;
            this.f11234b = j10;
            this.f11235c = j11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f11237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C1163i f11238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AudioRouting.OnRoutingChangedListener f11239c = new AudioRouting.OnRoutingChangedListener() { // from class: N1.S
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.f11249a.b(audioRouting);
            }
        };

        public l(AudioTrack audioTrack, C1163i c1163i) {
            this.f11237a = audioTrack;
            this.f11238b = c1163i;
            audioTrack.addOnRoutingChangedListener(this.f11239c, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(AudioRouting audioRouting) {
            AudioDeviceInfo routedDevice;
            if (this.f11239c == null || (routedDevice = audioRouting.getRoutedDevice()) == null) {
                return;
            }
            this.f11238b.j(routedDevice);
        }

        public void c() {
            this.f11237a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) AbstractC0879a.e(this.f11239c));
            this.f11239c = null;
        }
    }

    private static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Exception f11240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f11241b = -9223372036854775807L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f11242c = -9223372036854775807L;

        public void a() {
            this.f11240a = null;
            this.f11241b = -9223372036854775807L;
            this.f11242c = -9223372036854775807L;
        }

        public boolean b() {
            if (this.f11240a == null) {
                return false;
            }
            return P.e0() || SystemClock.elapsedRealtime() < this.f11242c;
        }

        public void c(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f11240a == null) {
                this.f11240a = exc;
            }
            if (this.f11241b == -9223372036854775807L && !P.e0()) {
                this.f11241b = 200 + jElapsedRealtime;
            }
            long j10 = this.f11241b;
            if (j10 == -9223372036854775807L || jElapsedRealtime < j10) {
                this.f11242c = jElapsedRealtime + 50;
                return;
            }
            Exception exc2 = this.f11240a;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = this.f11240a;
            a();
            throw exc3;
        }
    }

    private final class n implements B.a {
        private n() {
        }

        @Override // N1.B.a
        public void a(long j10) {
            if (P.this.f11200v != null) {
                P.this.f11200v.a(j10);
            }
        }

        @Override // N1.B.a
        public void b(int i10, long j10) {
            if (P.this.f11200v != null) {
                P.this.f11200v.i(i10, j10, SystemClock.elapsedRealtime() - P.this.f11178h0);
            }
        }

        @Override // N1.B.a
        public void c(long j10) {
            AbstractC0899v.i("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j10);
        }

        @Override // N1.B.a
        public void d(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + P.this.b0() + ", " + P.this.c0();
            if (P.f11133q0) {
                throw new j(str);
            }
            AbstractC0899v.i("DefaultAudioSink", str);
        }

        @Override // N1.B.a
        public void e(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + P.this.b0() + ", " + P.this.c0();
            if (P.f11133q0) {
                throw new j(str);
            }
            AbstractC0899v.i("DefaultAudioSink", str);
        }
    }

    private final class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f11244a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack$StreamEventCallback f11245b;

        class a extends AudioTrack$StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ P f11247a;

            a(P p10) {
                this.f11247a = p10;
            }

            public void onDataRequest(AudioTrack audioTrack, int i10) {
                if (audioTrack.equals(P.this.f11204z) && P.this.f11200v != null && P.this.f11162Z) {
                    P.this.f11200v.l();
                }
            }

            public void onPresentationEnded(AudioTrack audioTrack) {
                if (audioTrack.equals(P.this.f11204z)) {
                    P.this.f11161Y = true;
                }
            }

            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(P.this.f11204z) && P.this.f11200v != null && P.this.f11162Z) {
                    P.this.f11200v.l();
                }
            }
        }

        public o() {
            this.f11245b = new a(P.this);
        }

        public void a(AudioTrack audioTrack) {
            Handler handler = this.f11244a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new V(handler), this.f11245b);
        }

        public void b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f11245b);
            this.f11244a.removeCallbacksAndMessages(null);
        }
    }

    private boolean A0() {
        h hVar = this.f11202x;
        return hVar != null && hVar.f11227j;
    }

    private static int B0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    private int C0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        if (Build.VERSION.SDK_INT >= 26) {
            return audioTrack.write(byteBuffer, i10, 1, j10 * 1000);
        }
        if (this.f11145I == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f11145I = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f11145I.putInt(1431633921);
        }
        if (this.f11146J == 0) {
            this.f11145I.putInt(4, i10);
            this.f11145I.putLong(8, j10 * 1000);
            this.f11145I.position(0);
            this.f11146J = i10;
        }
        int iRemaining = this.f11145I.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f11145I, iRemaining, 1);
            if (iWrite < 0) {
                this.f11146J = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iB0 = B0(audioTrack, byteBuffer, i10);
        if (iB0 < 0) {
            this.f11146J = 0;
            return iB0;
        }
        this.f11146J -= iB0;
        return iB0;
    }

    public static /* synthetic */ void E(AudioTrack audioTrack, final InterfaceC1179z.d dVar, Handler handler, final InterfaceC1179z.a aVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (dVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: N1.O
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.d(aVar);
                    }
                });
            }
            synchronized (f11134r0) {
                try {
                    int i10 = f11136t0 - 1;
                    f11136t0 = i10;
                    if (i10 == 0) {
                        f11135s0.shutdown();
                        f11135s0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (dVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: N1.O
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.d(aVar);
                    }
                });
            }
            synchronized (f11134r0) {
                try {
                    int i11 = f11136t0 - 1;
                    f11136t0 = i11;
                    if (i11 == 0) {
                        f11135s0.shutdown();
                        f11135s0 = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private void O(long j10) {
        D1.M mE;
        if (A0()) {
            mE = D1.M.f2939d;
        } else {
            mE = y0() ? this.f11165b.e(this.f11143G) : D1.M.f2939d;
            this.f11143G = mE;
        }
        D1.M m10 = mE;
        this.f11144H = y0() ? this.f11165b.d(this.f11144H) : false;
        this.f11181j.add(new k(m10, Math.max(0L, j10), this.f11202x.d(c0())));
        x0();
        InterfaceC1179z.d dVar = this.f11200v;
        if (dVar != null) {
            dVar.f(this.f11144H);
        }
    }

    private long P(long j10) {
        while (!this.f11181j.isEmpty() && j10 >= ((k) this.f11181j.getFirst()).f11235c) {
            this.f11142F = (k) this.f11181j.remove();
        }
        k kVar = this.f11142F;
        long j11 = j10 - kVar.f11235c;
        long jK0 = G1.Y.k0(j11, kVar.f11233a.f2942a);
        if (!this.f11181j.isEmpty()) {
            k kVar2 = this.f11142F;
            return kVar2.f11234b + jK0 + kVar2.f11236d;
        }
        long jA = this.f11165b.a(j11);
        k kVar3 = this.f11142F;
        long j12 = kVar3.f11234b + jA;
        kVar3.f11236d = jA - jK0;
        return j12;
    }

    private long Q(long j10) {
        long jC = this.f11165b.c();
        long jD = j10 + this.f11202x.d(jC);
        long j11 = this.f11186l0;
        if (jC > j11) {
            long jD2 = this.f11202x.d(jC - j11);
            this.f11186l0 = jC;
            d0(jD2);
        }
        return jD;
    }

    private AudioTrack R(InterfaceC1179z.a aVar, C0720b c0720b, int i10, C0739v c0739v, Context context) throws InterfaceC1179z.c {
        try {
            AudioTrack audioTrackA = this.f11197s.a(aVar, c0720b, i10, context);
            int state = audioTrackA.getState();
            if (state == 1) {
                return audioTrackA;
            }
            try {
                audioTrackA.release();
            } catch (Exception unused) {
            }
            throw new InterfaceC1179z.c(state, aVar.f11375b, aVar.f11376c, aVar.f11374a, aVar.f11379f, c0739v, aVar.f11378e, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e10) {
            throw new InterfaceC1179z.c(0, aVar.f11375b, aVar.f11376c, aVar.f11374a, aVar.f11379f, c0739v, aVar.f11378e, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:38:? A[SYNTHETIC] */
    private AudioTrack S(h hVar) throws InterfaceC1179z.c {
        P p10;
        InterfaceC1179z.c cVar;
        InterfaceC1179z.d dVar;
        Context context;
        int i10;
        try {
            int i11 = this.f11166b0;
            int i12 = this.f11198t;
            if (i12 != -1) {
                try {
                    Context context2 = this.f11163a;
                    if (context2 == null || Build.VERSION.SDK_INT < 34) {
                        i10 = i11;
                        context = null;
                    } else {
                        if (this.f11192o0 == null) {
                            this.f11192o0 = context2.createDeviceContext(i12);
                        }
                        context = this.f11192o0;
                        i10 = 0;
                    }
                } catch (InterfaceC1179z.c e10) {
                    cVar = e10;
                    p10 = this;
                    dVar = p10.f11200v;
                    if (dVar != null) {
                        throw cVar;
                    }
                    dVar.g(cVar);
                    throw cVar;
                }
            } else {
                i10 = i11;
                context = null;
            }
            p10 = this;
            try {
                AudioTrack audioTrackR = p10.R(hVar.a(), this.f11140D, i10, hVar.f11218a, context);
                ExoPlayer.a aVar = p10.f11196r;
                if (aVar == null) {
                    return audioTrackR;
                }
                aVar.D(i0(audioTrackR));
                return audioTrackR;
            } catch (InterfaceC1179z.c e11) {
                e = e11;
                cVar = e;
                dVar = p10.f11200v;
                if (dVar != null) {
                    throw cVar;
                }
                dVar.g(cVar);
                throw cVar;
            }
        } catch (InterfaceC1179z.c e12) {
            e = e12;
            p10 = this;
        }
    }

    private AudioTrack T() throws InterfaceC1179z.c {
        try {
            return S((h) AbstractC0879a.e(this.f11202x));
        } catch (InterfaceC1179z.c e10) {
            h hVar = this.f11202x;
            if (hVar.f11225h > 1000000) {
                h hVarC = hVar.c(1000000);
                try {
                    AudioTrack audioTrackS = S(hVarC);
                    this.f11202x = hVarC;
                    return audioTrackS;
                } catch (InterfaceC1179z.c e11) {
                    e10.addSuppressed(e11);
                    j0();
                    throw e10;
                }
            }
            j0();
            throw e10;
        }
    }

    private void U(long j10) throws Exception {
        P p10;
        int iB0;
        InterfaceC1179z.d dVar;
        if (this.f11158V == null || this.f11191o.b()) {
            return;
        }
        int iRemaining = this.f11158V.remaining();
        boolean z10 = false;
        if (this.f11174f0) {
            AbstractC0879a.g(j10 != -9223372036854775807L);
            if (j10 == Long.MIN_VALUE) {
                j10 = this.f11176g0;
            } else {
                this.f11176g0 = j10;
            }
            p10 = this;
            iB0 = p10.C0(this.f11204z, this.f11158V, iRemaining, j10);
        } else {
            p10 = this;
            iB0 = B0(p10.f11204z, p10.f11158V, iRemaining);
        }
        p10.f11178h0 = SystemClock.elapsedRealtime();
        if (iB0 < 0) {
            if (g0(iB0)) {
                if (c0() > 0) {
                    z10 = true;
                } else if (i0(p10.f11204z)) {
                    j0();
                    z10 = true;
                }
            }
            InterfaceC1179z.f fVar = new InterfaceC1179z.f(iB0, p10.f11202x.f11218a, z10);
            InterfaceC1179z.d dVar2 = p10.f11200v;
            if (dVar2 != null) {
                dVar2.g(fVar);
            }
            if (!fVar.f11387r || p10.f11163a == null) {
                p10.f11191o.c(fVar);
                return;
            }
            C1159e c1159e = C1159e.f11301c;
            p10.f11137A = c1159e;
            p10.f11138B.g(c1159e);
            throw fVar;
        }
        p10.f11191o.a();
        if (i0(p10.f11204z)) {
            if (p10.f11150N > 0) {
                p10.f11182j0 = false;
            }
            if (p10.f11162Z && (dVar = p10.f11200v) != null && iB0 < iRemaining && !p10.f11182j0) {
                dVar.h();
            }
        }
        int i10 = p10.f11202x.f11220c;
        if (i10 == 0) {
            p10.f11149M += (long) iB0;
        }
        if (iB0 == iRemaining) {
            if (i10 != 0) {
                AbstractC0879a.g(p10.f11158V == p10.f11156T);
                p10.f11150N += ((long) p10.f11151O) * ((long) p10.f11157U);
            }
            p10.f11158V = null;
        }
    }

    private boolean V() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.f11203y.f()) {
            U(Long.MIN_VALUE);
            return this.f11158V == null;
        }
        this.f11203y.h();
        p0(Long.MIN_VALUE);
        return this.f11203y.e() && ((byteBuffer = this.f11158V) == null || !byteBuffer.hasRemaining());
    }

    private static int W(int i10, int i11, int i12) {
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12);
        AbstractC0879a.g(minBufferSize != -2);
        return minBufferSize;
    }

    private static int X(Context context) {
        int deviceId = context.getDeviceId();
        if (deviceId == 0 || deviceId == -1) {
            return -1;
        }
        return deviceId;
    }

    private static int Y(int i10, ByteBuffer byteBuffer) {
        if (i10 == 20) {
            return p102h2.H.h(byteBuffer);
        }
        if (i10 != 30) {
            switch (i10) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iM = p102h2.F.m(G1.Y.S(byteBuffer, byteBuffer.position()));
                    if (iM != -1) {
                        return iM;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i10) {
                        case 14:
                            int iB = AbstractC2458b.b(byteBuffer);
                            if (iB == -1) {
                                return 0;
                            }
                            return AbstractC2458b.i(byteBuffer, iB) * 16;
                        case 15:
                            return IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                        case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                            return IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                        case 17:
                            return AbstractC2459c.f(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i10);
                    }
                    break;
            }
            return AbstractC2458b.e(byteBuffer);
        }
        return AbstractC2471o.f(byteBuffer);
    }

    private static String Z(Looper looper) {
        return looper == null ? "null" : looper.getThread().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int a0(int i10) {
        int iB = AbstractC2474s.b(i10);
        AbstractC0879a.g(iB != -2147483647);
        return iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long b0() {
        h hVar = this.f11202x;
        return hVar.f11220c == 0 ? this.f11147K / ((long) hVar.f11219b) : this.f11148L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long c0() {
        h hVar = this.f11202x;
        return hVar.f11220c == 0 ? G1.Y.o(this.f11149M, hVar.f11221d) : this.f11150N;
    }

    private void d0(long j10) {
        this.f11188m0 += j10;
        if (this.f11190n0 == null) {
            this.f11190n0 = new Handler(Looper.myLooper());
        }
        this.f11190n0.removeCallbacksAndMessages(null);
        this.f11190n0.postDelayed(new Runnable() { // from class: N1.N
            @Override // java.lang.Runnable
            public final void run() {
                this.f11130q.l0();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e0() {
        boolean z10;
        synchronized (f11134r0) {
            z10 = f11136t0 > 0;
        }
        return z10;
    }

    private boolean f0() throws InterfaceC1179z.c {
        K1 k10;
        if (this.f11189n.b()) {
            return false;
        }
        AudioTrack audioTrackT = T();
        this.f11204z = audioTrackT;
        if (i0(audioTrackT)) {
            q0(this.f11204z);
            h hVar = this.f11202x;
            if (hVar.f11228k) {
                AudioTrack audioTrack = this.f11204z;
                C0739v c0739v = hVar.f11218a;
                audioTrack.setOffloadDelayPadding(c0739v.f3335J, c0739v.f3336K);
            }
        }
        if (Build.VERSION.SDK_INT >= 31 && (k10 = this.f11199u) != null) {
            c.a(this.f11204z, k10);
        }
        B b10 = this.f11179i;
        AudioTrack audioTrack2 = this.f11204z;
        h hVar2 = this.f11202x;
        b10.u(audioTrack2, hVar2.f11220c == 2, hVar2.f11224g, hVar2.f11221d, hVar2.f11225h, this.f11194p0);
        w0();
        int i10 = this.f11170d0.f3221a;
        if (i10 != 0) {
            this.f11204z.attachAuxEffect(i10);
            this.f11204z.setAuxEffectSendLevel(this.f11170d0.f3222b);
        }
        C1164j c1164j = this.f11172e0;
        if (c1164j != null) {
            b.b(this.f11204z, c1164j);
            C1163i c1163i = this.f11138B;
            if (c1163i != null) {
                c1163i.j(this.f11172e0.f11333a);
            }
        }
        C1163i c1163i2 = this.f11138B;
        if (c1163i2 != null) {
            this.f11139C = new l(this.f11204z, c1163i2);
        }
        this.f11153Q = true;
        int audioSessionId = this.f11204z.getAudioSessionId();
        boolean z10 = audioSessionId != this.f11166b0;
        this.f11166b0 = audioSessionId;
        InterfaceC1179z.d dVar = this.f11200v;
        if (dVar != null) {
            dVar.e(this.f11202x.a());
            if (z10) {
                this.f11168c0 = true;
                this.f11200v.c(this.f11166b0);
            }
        }
        return true;
    }

    private static boolean g0(int i10) {
        return i10 == -6 || i10 == -32;
    }

    private boolean h0() {
        return this.f11204z != null;
    }

    private static boolean i0(AudioTrack audioTrack) {
        return Build.VERSION.SDK_INT >= 29 && audioTrack.isOffloadedPlayback();
    }

    private void j0() {
        if (this.f11202x.f()) {
            this.f11180i0 = true;
        }
    }

    private ByteBuffer k0(ByteBuffer byteBuffer) {
        if (this.f11202x.f11220c == 0) {
            int iH = (int) G1.Y.H(G1.Y.U0(20L), this.f11202x.f11222e);
            long jC0 = c0();
            if (jC0 < iH) {
                h hVar = this.f11202x;
                return c0.a(byteBuffer, hVar.f11224g, hVar.f11221d, (int) jC0, iH);
            }
        }
        return byteBuffer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0() {
        if (this.f11188m0 >= 300000) {
            this.f11200v.b();
            this.f11188m0 = 0L;
        }
    }

    private void m0() {
        Context context;
        Looper looperMyLooper = Looper.myLooper();
        AbstractC0879a.h(this.f11138B == null || this.f11184k0 == looperMyLooper, "DefaultAudioSink accessed on multiple threads: " + Z(this.f11184k0) + " and " + Z(looperMyLooper));
        if (this.f11138B == null && (context = this.f11163a) != null) {
            this.f11184k0 = looperMyLooper;
            C1163i c1163i = new C1163i(context, new C1163i.f() { // from class: N1.M
                @Override // N1.C1163i.f
                public final void a(C1159e c1159e) {
                    this.f11129a.n0(c1159e);
                }
            }, this.f11140D, this.f11172e0);
            this.f11138B = c1163i;
            this.f11137A = c1163i.h();
        }
        AbstractC0879a.e(this.f11137A);
    }

    private void o0() {
        if (this.f11160X) {
            return;
        }
        this.f11160X = true;
        this.f11179i.h(c0());
        if (i0(this.f11204z)) {
            this.f11161Y = false;
        }
        this.f11204z.stop();
        this.f11146J = 0;
    }

    private void p0(long j10) throws Exception {
        U(j10);
        if (this.f11158V != null) {
            return;
        }
        if (!this.f11203y.f()) {
            ByteBuffer byteBuffer = this.f11156T;
            if (byteBuffer != null) {
                v0(byteBuffer);
                U(j10);
                return;
            }
            return;
        }
        while (!this.f11203y.e()) {
            do {
                ByteBuffer byteBufferD = this.f11203y.d();
                if (byteBufferD.hasRemaining()) {
                    v0(byteBufferD);
                    U(j10);
                } else {
                    ByteBuffer byteBuffer2 = this.f11156T;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f11203y.i(this.f11156T);
                    }
                }
            } while (this.f11158V == null);
            return;
        }
    }

    private void q0(AudioTrack audioTrack) {
        if (this.f11187m == null) {
            this.f11187m = new o();
        }
        this.f11187m.a(audioTrack);
    }

    private static void r0(final AudioTrack audioTrack, final InterfaceC1179z.d dVar, final InterfaceC1179z.a aVar) {
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (f11134r0) {
            try {
                if (f11135s0 == null) {
                    f11135s0 = G1.Y.W0("ExoPlayer:AudioTrackReleaseThread");
                }
                f11136t0++;
                f11135s0.schedule(new Runnable() { // from class: N1.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        P.E(audioTrack, dVar, handler, aVar);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void s0() {
        this.f11147K = 0L;
        this.f11148L = 0L;
        this.f11149M = 0L;
        this.f11150N = 0L;
        this.f11182j0 = false;
        this.f11151O = 0;
        this.f11142F = new k(this.f11143G, 0L, 0L);
        this.f11154R = 0L;
        this.f11141E = null;
        this.f11181j.clear();
        this.f11156T = null;
        this.f11157U = 0;
        this.f11158V = null;
        this.f11160X = false;
        this.f11159W = false;
        this.f11161Y = false;
        this.f11145I = null;
        this.f11146J = 0;
        this.f11171e.n();
        x0();
    }

    private void t0(D1.M m10) {
        k kVar = new k(m10, -9223372036854775807L, -9223372036854775807L);
        if (h0()) {
            this.f11141E = kVar;
        } else {
            this.f11142F = kVar;
        }
    }

    private void u0() {
        if (h0()) {
            try {
                this.f11204z.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f11143G.f2942a).setPitch(this.f11143G.f2943b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                AbstractC0899v.j("DefaultAudioSink", "Failed to set playback params", e10);
            }
            D1.M m10 = new D1.M(this.f11204z.getPlaybackParams().getSpeed(), this.f11204z.getPlaybackParams().getPitch());
            this.f11143G = m10;
            this.f11179i.v(m10.f2942a);
        }
    }

    private void v0(ByteBuffer byteBuffer) {
        AbstractC0879a.g(this.f11158V == null);
        if (byteBuffer.hasRemaining()) {
            this.f11158V = k0(byteBuffer);
        }
    }

    private void w0() {
        if (h0()) {
            this.f11204z.setVolume(this.f11155S);
        }
    }

    private void x0() {
        E1.n nVar = this.f11202x.f11226i;
        this.f11203y = nVar;
        nVar.b();
    }

    private boolean y0() {
        if (this.f11174f0) {
            return false;
        }
        h hVar = this.f11202x;
        return hVar.f11220c == 0 && !z0(hVar.f11218a.f3334I);
    }

    private boolean z0(int i10) {
        return this.f11167c && G1.Y.J0(i10);
    }

    @Override // N1.InterfaceC1179z
    public void A() {
        AbstractC0879a.g(this.f11164a0);
        if (this.f11174f0) {
            return;
        }
        this.f11174f0 = true;
        flush();
    }

    @Override // N1.InterfaceC1179z
    public void B(boolean z10) {
        this.f11144H = z10;
        t0(A0() ? D1.M.f2939d : this.f11143G);
    }

    @Override // N1.InterfaceC1179z
    public void a() {
        C1163i c1163i = this.f11138B;
        if (c1163i != null) {
            c1163i.k();
        }
    }

    @Override // N1.InterfaceC1179z
    public boolean b(C0739v c0739v) {
        return k(c0739v) != 0;
    }

    @Override // N1.InterfaceC1179z
    public boolean c() {
        if (h0()) {
            return this.f11159W && !g();
        }
        return true;
    }

    @Override // N1.InterfaceC1179z
    public void d(C0724f c0724f) {
        if (this.f11170d0.equals(c0724f)) {
            return;
        }
        int i10 = c0724f.f3221a;
        float f10 = c0724f.f3222b;
        AudioTrack audioTrack = this.f11204z;
        if (audioTrack != null) {
            if (this.f11170d0.f3221a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.f11204z.setAuxEffectSendLevel(f10);
            }
        }
        this.f11170d0 = c0724f;
    }

    @Override // N1.InterfaceC1179z
    public D1.M e() {
        return this.f11143G;
    }

    @Override // N1.InterfaceC1179z
    public void f(D1.M m10) {
        this.f11143G = new D1.M(G1.Y.q(m10.f2942a, 0.1f, 8.0f), G1.Y.q(m10.f2943b, 0.1f, 8.0f));
        if (A0()) {
            u0();
        } else {
            t0(m10);
        }
    }

    @Override // N1.InterfaceC1179z
    public void flush() {
        if (h0()) {
            s0();
            if (this.f11179i.k()) {
                this.f11204z.pause();
            }
            if (i0(this.f11204z)) {
                ((o) AbstractC0879a.e(this.f11187m)).b(this.f11204z);
            }
            InterfaceC1179z.a aVarA = this.f11202x.a();
            h hVar = this.f11201w;
            if (hVar != null) {
                this.f11202x = hVar;
                this.f11201w = null;
            }
            this.f11179i.s();
            l lVar = this.f11139C;
            if (lVar != null) {
                lVar.c();
                this.f11139C = null;
            }
            r0(this.f11204z, this.f11200v, aVarA);
            this.f11204z = null;
        }
        this.f11191o.a();
        this.f11189n.a();
        this.f11186l0 = 0L;
        this.f11188m0 = 0L;
        Handler handler = this.f11190n0;
        if (handler != null) {
            ((Handler) AbstractC0879a.e(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // N1.InterfaceC1179z
    public boolean g() {
        if (h0()) {
            return !(Build.VERSION.SDK_INT >= 29 && this.f11204z.isOffloadedPlayback() && this.f11161Y) && this.f11179i.j(c0());
        }
        return false;
    }

    @Override // N1.InterfaceC1179z
    public void h(int i10) {
        if (this.f11168c0) {
            if (this.f11166b0 != i10) {
                return;
            } else {
                this.f11168c0 = false;
            }
        }
        if (this.f11166b0 != i10) {
            this.f11166b0 = i10;
            this.f11164a0 = i10 != 0;
            flush();
        }
    }

    @Override // N1.InterfaceC1179z
    public void i() {
        this.f11162Z = true;
        if (h0()) {
            this.f11179i.x();
            if (!this.f11160X || i0(this.f11204z)) {
                this.f11204z.play();
            }
        }
    }

    @Override // N1.InterfaceC1179z
    public long j() {
        if (h0()) {
            return b.a(this.f11204z, this.f11202x);
        }
        return -9223372036854775807L;
    }

    @Override // N1.InterfaceC1179z
    public int k(C0739v c0739v) {
        m0();
        if (!"audio/raw".equals(c0739v.f3357o)) {
            return this.f11137A.j(c0739v, this.f11140D) ? 2 : 0;
        }
        if (G1.Y.K0(c0739v.f3334I)) {
            int i10 = c0739v.f3334I;
            return (i10 == 2 || (this.f11167c && i10 == 4)) ? 2 : 1;
        }
        AbstractC0899v.i("DefaultAudioSink", "Invalid PCM encoding: " + c0739v.f3334I);
        return 0;
    }

    @Override // N1.InterfaceC1179z
    public void l(int i10) {
        AbstractC0879a.g(Build.VERSION.SDK_INT >= 29);
        this.f11185l = i10;
    }

    @Override // N1.InterfaceC1179z
    public void m(float f10) {
        if (this.f11155S != f10) {
            this.f11155S = f10;
            w0();
        }
    }

    @Override // N1.InterfaceC1179z
    public void n() {
        if (this.f11174f0) {
            this.f11174f0 = false;
            flush();
        }
    }

    public void n0(C1159e c1159e) {
        Looper looperMyLooper = Looper.myLooper();
        AbstractC0879a.h(this.f11184k0 == looperMyLooper, "Current looper (" + Z(looperMyLooper) + ") is not the playback looper (" + Z(this.f11184k0) + ")");
        C1159e c1159e2 = this.f11137A;
        if (c1159e2 == null || c1159e.equals(c1159e2)) {
            return;
        }
        this.f11137A = c1159e;
        InterfaceC1179z.d dVar = this.f11200v;
        if (dVar != null) {
            dVar.j();
        }
    }

    @Override // N1.InterfaceC1179z
    public void o(C0739v c0739v, int i10, int[] iArr) throws InterfaceC1179z.b {
        E1.n nVar;
        int i11;
        int i12;
        boolean z10;
        int iIntValue;
        int iIntValue2;
        boolean z11;
        int i13;
        int i14;
        int iA;
        m0();
        int iP0 = -1;
        if ("audio/raw".equals(c0739v.f3357o)) {
            AbstractC0879a.a(G1.Y.K0(c0739v.f3334I));
            iP0 = G1.Y.p0(c0739v.f3334I, c0739v.f3332G);
            AbstractC1937u.a aVar = new AbstractC1937u.a();
            aVar.j(this.f11177h);
            if (z0(c0739v.f3334I)) {
                aVar.a(this.f11175g);
            } else {
                aVar.a(this.f11173f);
                aVar.i(this.f11165b.b());
            }
            E1.n nVar2 = new E1.n(aVar.k());
            if (nVar2.equals(this.f11203y)) {
                nVar2 = this.f11203y;
            }
            this.f11171e.o(c0739v.f3335J, c0739v.f3336K);
            this.f11169d.m(iArr);
            try {
                E1.o.a aVarA = nVar2.a(new E1.o.a(c0739v));
                int i15 = aVarA.f4460c;
                i11 = aVarA.f4458a;
                int iB = this.f11197s.b(aVarA.f4459b);
                int iP1 = G1.Y.p0(i15, aVarA.f4459b);
                i12 = 0;
                iIntValue = i15;
                iIntValue2 = iB;
                z11 = this.f11183k;
                nVar = nVar2;
                i13 = iP1;
                z10 = false;
            } catch (E1.o.b e10) {
                throw new InterfaceC1179z.b(e10, c0739v);
            }
        } else {
            nVar = new E1.n(AbstractC1937u.F());
            i11 = c0739v.f3333H;
            C1165k c1165kP = this.f11185l != 0 ? p(c0739v) : C1165k.f11334d;
            if (this.f11185l == 0 || !c1165kP.f11335a) {
                Pair pairH = this.f11137A.h(c0739v, this.f11140D);
                if (pairH == null) {
                    throw new InterfaceC1179z.b("Unable to configure passthrough for: " + c0739v, c0739v);
                }
                i12 = 2;
                z10 = false;
                iIntValue = ((Integer) pairH.first).intValue();
                iIntValue2 = ((Integer) pairH.second).intValue();
                z11 = this.f11183k;
            } else {
                int iF = D1.I.f((String) AbstractC0879a.e(c0739v.f3357o), c0739v.f3353k);
                int iB2 = this.f11197s.b(c0739v.f3332G);
                z10 = c1165kP.f11336b;
                iIntValue = iF;
                iIntValue2 = iB2;
                z11 = true;
                i12 = 1;
            }
            i13 = iP0;
        }
        if (iIntValue == 0) {
            throw new InterfaceC1179z.b("Invalid output encoding (mode=" + i12 + ") for: " + c0739v, c0739v);
        }
        if (iIntValue2 == 0) {
            throw new InterfaceC1179z.b("Invalid output channel config (mode=" + i12 + ") for: " + c0739v, c0739v);
        }
        int i16 = c0739v.f3352j;
        if ("audio/vnd.dts.hd;profile=lbr".equals(c0739v.f3357o) && i16 == -1) {
            i16 = 768000;
        }
        int i17 = i16;
        if (i10 != 0) {
            iA = i10;
            i14 = i11;
        } else {
            i14 = i11;
            iA = this.f11193p.a(W(i11, iIntValue2, iIntValue), iIntValue, i12, i13 != -1 ? i13 : 1, i14, i17, z11 ? 8.0d : 1.0d);
        }
        this.f11180i0 = false;
        boolean z12 = z10;
        int i18 = i12;
        h hVar = new h(c0739v, iP0, i18, i13, i14, iIntValue2, iIntValue, iA, nVar, z11, z12, this.f11174f0);
        if (h0()) {
            this.f11201w = hVar;
        } else {
            this.f11202x = hVar;
        }
    }

    @Override // N1.InterfaceC1179z
    public C1165k p(C0739v c0739v) {
        return this.f11180i0 ? C1165k.f11334d : this.f11195q.a(c0739v, this.f11140D);
    }

    @Override // N1.InterfaceC1179z
    public void pause() {
        this.f11162Z = false;
        if (h0()) {
            this.f11179i.r();
            if (!this.f11160X || i0(this.f11204z)) {
                this.f11204z.pause();
            }
        }
    }

    @Override // N1.InterfaceC1179z
    public boolean q(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        ByteBuffer byteBuffer2 = this.f11156T;
        AbstractC0879a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f11201w != null) {
            if (!V()) {
                return false;
            }
            if (this.f11201w.b(this.f11202x)) {
                this.f11202x = this.f11201w;
                this.f11201w = null;
                AudioTrack audioTrack = this.f11204z;
                if (audioTrack != null && i0(audioTrack) && this.f11202x.f11228k) {
                    if (this.f11204z.getPlayState() == 3) {
                        this.f11204z.setOffloadEndOfStream();
                        this.f11179i.a();
                    }
                    AudioTrack audioTrack2 = this.f11204z;
                    C0739v c0739v = this.f11202x.f11218a;
                    audioTrack2.setOffloadDelayPadding(c0739v.f3335J, c0739v.f3336K);
                    this.f11182j0 = true;
                }
            } else {
                o0();
                if (g()) {
                    return false;
                }
                flush();
            }
            O(j10);
        }
        if (!h0()) {
            try {
                if (!f0()) {
                    return false;
                }
            } catch (InterfaceC1179z.c e10) {
                if (e10.f11382r) {
                    throw e10;
                }
                this.f11189n.c(e10);
                return false;
            }
        }
        this.f11189n.a();
        if (this.f11153Q) {
            this.f11154R = Math.max(0L, j10);
            this.f11152P = false;
            this.f11153Q = false;
            if (A0()) {
                u0();
            }
            O(j10);
            if (this.f11162Z) {
                i();
            }
        }
        if (!this.f11179i.m(c0())) {
            return false;
        }
        if (this.f11156T == null) {
            AbstractC0879a.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            h hVar = this.f11202x;
            if (hVar.f11220c != 0 && this.f11151O == 0) {
                int iY = Y(hVar.f11224g, byteBuffer);
                this.f11151O = iY;
                if (iY == 0) {
                    return true;
                }
            }
            if (this.f11141E != null) {
                if (!V()) {
                    return false;
                }
                O(j10);
                this.f11141E = null;
            }
            long jE = this.f11154R + this.f11202x.e(b0() - this.f11171e.m());
            if (!this.f11152P && Math.abs(jE - j10) > 200000) {
                InterfaceC1179z.d dVar = this.f11200v;
                if (dVar != null) {
                    dVar.g(new InterfaceC1179z.e(j10, jE));
                }
                this.f11152P = true;
            }
            if (this.f11152P) {
                if (!V()) {
                    return false;
                }
                long j11 = j10 - jE;
                this.f11154R += j11;
                this.f11152P = false;
                O(j10);
                InterfaceC1179z.d dVar2 = this.f11200v;
                if (dVar2 != null && j11 != 0) {
                    dVar2.k();
                }
            }
            if (this.f11202x.f11220c == 0) {
                this.f11147K += (long) byteBuffer.remaining();
            } else {
                this.f11148L += ((long) this.f11151O) * ((long) i10);
            }
            this.f11156T = byteBuffer;
            this.f11157U = i10;
        }
        p0(j10);
        if (!this.f11156T.hasRemaining()) {
            this.f11156T = null;
            this.f11157U = 0;
            return true;
        }
        if (!this.f11179i.l(c0())) {
            return false;
        }
        AbstractC0899v.i("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // N1.InterfaceC1179z
    public void r() {
        if (!this.f11159W && h0() && V()) {
            o0();
            this.f11159W = true;
        }
    }

    @Override // N1.InterfaceC1179z
    public void reset() {
        flush();
        p023b8.Y it = this.f11177h.iterator();
        while (it.hasNext()) {
            ((E1.o) it.next()).reset();
        }
        this.f11173f.reset();
        this.f11175g.reset();
        E1.n nVar = this.f11203y;
        if (nVar != null) {
            nVar.j();
        }
        this.f11162Z = false;
        this.f11180i0 = false;
    }

    @Override // N1.InterfaceC1179z
    public void s(K1 k10) {
        this.f11199u = k10;
    }

    @Override // N1.InterfaceC1179z
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.f11172e0 = audioDeviceInfo == null ? null : new C1164j(audioDeviceInfo);
        C1163i c1163i = this.f11138B;
        if (c1163i != null) {
            c1163i.j(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.f11204z;
        if (audioTrack != null) {
            b.b(audioTrack, this.f11172e0);
        }
    }

    @Override // N1.InterfaceC1179z
    public void t(C0720b c0720b) {
        if (this.f11140D.equals(c0720b)) {
            return;
        }
        this.f11140D = c0720b;
        if (this.f11174f0) {
            return;
        }
        C1163i c1163i = this.f11138B;
        if (c1163i != null) {
            c1163i.i(c0720b);
        }
        flush();
    }

    @Override // N1.InterfaceC1179z
    public void u(InterfaceC1179z.d dVar) {
        this.f11200v = dVar;
    }

    @Override // N1.InterfaceC1179z
    public void v(int i10, int i11) {
        h hVar;
        AudioTrack audioTrack = this.f11204z;
        if (audioTrack == null || !i0(audioTrack) || (hVar = this.f11202x) == null || !hVar.f11228k) {
            return;
        }
        this.f11204z.setOffloadDelayPadding(i10, i11);
    }

    @Override // N1.InterfaceC1179z
    public long w(boolean z10) {
        if (!h0() || this.f11153Q) {
            return Long.MIN_VALUE;
        }
        return Q(P(Math.min(this.f11179i.c(), this.f11202x.d(c0()))));
    }

    @Override // N1.InterfaceC1179z
    public void x(InterfaceC0887i interfaceC0887i) {
        this.f11179i.w(interfaceC0887i);
    }

    @Override // N1.InterfaceC1179z
    public void z() {
        this.f11152P = true;
    }

    private P(g gVar) {
        Context applicationContext = gVar.f11207a == null ? null : gVar.f11207a.getApplicationContext();
        this.f11163a = applicationContext;
        this.f11140D = C0720b.f3188h;
        this.f11137A = applicationContext != null ? null : gVar.f11208b;
        this.f11165b = gVar.f11209c;
        this.f11167c = gVar.f11210d;
        int i10 = Build.VERSION.SDK_INT;
        this.f11183k = gVar.f11211e;
        this.f11185l = 0;
        this.f11193p = gVar.f11213g;
        this.f11195q = (d) AbstractC0879a.e(gVar.f11215i);
        this.f11179i = new B(new n());
        C c10 = new C();
        this.f11169d = c10;
        f0 f0Var = new f0();
        this.f11171e = f0Var;
        this.f11173f = new E1.t();
        this.f11175g = new e0();
        this.f11177h = AbstractC1937u.H(f0Var, c10);
        this.f11155S = 1.0f;
        this.f11166b0 = 0;
        this.f11170d0 = new C0724f(0, 0.0f);
        D1.M m10 = D1.M.f2939d;
        this.f11142F = new k(m10, 0L, 0L);
        this.f11143G = m10;
        this.f11144H = false;
        this.f11181j = new ArrayDeque();
        this.f11189n = new m();
        this.f11191o = new m();
        this.f11196r = gVar.f11217k;
        this.f11197s = gVar.f11214h;
        this.f11198t = (i10 < 34 || gVar.f11207a == null) ? -1 : X(gVar.f11207a);
        this.f11194p0 = gVar.f11216j;
    }
}
