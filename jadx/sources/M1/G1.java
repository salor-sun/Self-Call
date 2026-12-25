package M1;

import D1.AbstractC0728j;
import D1.C0734p;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0880b;
import L1.C0965b;
import N1.InterfaceC1179z;
import Q1.C1252h;
import Q1.InterfaceC1257m;
import Z1.C1614y;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.exoplayer.C1851s;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class G1 implements InterfaceC0981b, H1.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f9293A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f9294B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9295a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H1 f9297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PlaybackSession f9298d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f9304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PlaybackMetrics.Builder f9305k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9306l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private D1.L f9309o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f9310p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private b f9311q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f9312r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private C0739v f9313s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C0739v f9314t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private C0739v f9315u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f9316v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9317w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f9318x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f9319y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f9320z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f9296b = AbstractC0880b.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final D1.V.d f9300f = new D1.V.d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final D1.V.b f9301g = new D1.V.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HashMap f9303i = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f9302h = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f9299e = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9307m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f9308n = 0;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9322b;

        public a(int i10, int i11) {
            this.f9321a = i10;
            this.f9322b = i11;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0739v f9323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f9325c;

        public b(C0739v c0739v, int i10, String str) {
            this.f9323a = c0739v;
            this.f9324b = i10;
            this.f9325c = str;
        }
    }

    private G1(Context context, PlaybackSession playbackSession) {
        this.f9295a = context.getApplicationContext();
        this.f9298d = playbackSession;
        C1039z0 c1039z0 = new C1039z0();
        this.f9297c = c1039z0;
        c1039z0.e(this);
    }

    private boolean I0(b bVar) {
        return bVar != null && bVar.f9325c.equals(this.f9297c.a());
    }

    public static G1 J0(Context context) {
        MediaMetricsManager mediaMetricsManagerA = w1.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new G1(context, mediaMetricsManagerA.createPlaybackSession());
    }

    private void K0() {
        PlaybackMetrics.Builder builder = this.f9305k;
        if (builder != null && this.f9294B) {
            builder.setAudioUnderrunCount(this.f9293A);
            this.f9305k.setVideoFramesDropped(this.f9319y);
            this.f9305k.setVideoFramesPlayed(this.f9320z);
            Long l10 = (Long) this.f9302h.get(this.f9304j);
            this.f9305k.setNetworkTransferDurationMillis(l10 == null ? 0L : l10.longValue());
            Long l11 = (Long) this.f9303i.get(this.f9304j);
            this.f9305k.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.f9305k.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.f9305k.build();
            this.f9296b.execute(new Runnable() { // from class: M1.E1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9284q.f9298d.reportPlaybackMetrics(playbackMetricsBuild);
                }
            });
        }
        this.f9305k = null;
        this.f9304j = null;
        this.f9293A = 0;
        this.f9319y = 0;
        this.f9320z = 0;
        this.f9313s = null;
        this.f9314t = null;
        this.f9315u = null;
        this.f9294B = false;
    }

    private static int L0(int i10) {
        switch (G1.Y.e0(i10)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    private static C0734p M0(AbstractC1937u abstractC1937u) {
        C0734p c0734p;
        p023b8.Y it = abstractC1937u.iterator();
        while (it.hasNext()) {
            D1.e0.a aVar = (D1.e0.a) it.next();
            for (int i10 = 0; i10 < aVar.f3216a; i10++) {
                if (aVar.h(i10) && (c0734p = aVar.d(i10).f3361s) != null) {
                    return c0734p;
                }
            }
        }
        return null;
    }

    private static int N0(C0734p c0734p) {
        for (int i10 = 0; i10 < c0734p.f3279t; i10++) {
            UUID uuid = c0734p.e(i10).f3281r;
            if (uuid.equals(AbstractC0728j.f3239d)) {
                return 3;
            }
            if (uuid.equals(AbstractC0728j.f3240e)) {
                return 2;
            }
            if (uuid.equals(AbstractC0728j.f3238c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a O0(D1.L l10, Context context, boolean z10) {
        int i10;
        boolean z11;
        if (l10.f2936q == 1001) {
            return new a(20, 0);
        }
        if (l10 instanceof C1851s) {
            C1851s c1851s = (C1851s) l10;
            z11 = c1851s.f25217z == 1;
            i10 = c1851s.f25214D;
        } else {
            i10 = 0;
            z11 = false;
        }
        Throwable th = (Throwable) AbstractC0879a.e(l10.getCause());
        if (!(th instanceof IOException)) {
            if (z11 && (i10 == 0 || i10 == 1)) {
                return new a(35, 0);
            }
            if (z11 && i10 == 3) {
                return new a(15, 0);
            }
            if (z11 && i10 == 2) {
                return new a(23, 0);
            }
            if (th instanceof U1.A.c) {
                return new a(13, G1.Y.f0(((U1.A.c) th).f17234t));
            }
            if (th instanceof U1.s) {
                return new a(14, ((U1.s) th).f17324s);
            }
            if (th instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th instanceof InterfaceC1179z.c) {
                return new a(17, ((InterfaceC1179z.c) th).f11381q);
            }
            if (th instanceof InterfaceC1179z.f) {
                return new a(18, ((InterfaceC1179z.f) th).f11386q);
            }
            if (!(th instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new a(L0(errorCode), errorCode);
        }
        if (th instanceof I1.w) {
            return new a(5, ((I1.w) th).f7476t);
        }
        if ((th instanceof I1.v) || (th instanceof D1.J)) {
            return new a(z10 ? 10 : 11, 0);
        }
        boolean z12 = th instanceof I1.u;
        if (z12 || (th instanceof I1.C.a)) {
            if (G1.A.e(context).g() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th.getCause();
            if (cause instanceof UnknownHostException) {
                return new a(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new a(7, 0);
            }
            return (z12 && ((I1.u) th).f7474s == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (l10.f2936q == 1002) {
            return new a(21, 0);
        }
        if (!(th instanceof InterfaceC1257m.a)) {
            if (!(th instanceof I1.s.a) || !(th.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) AbstractC0879a.e(th.getCause())).getCause();
            return ((cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th2 = (Throwable) AbstractC0879a.e(th.getCause());
        if (th2 instanceof MediaDrm.MediaDrmStateException) {
            int iF0 = G1.Y.f0(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
            return new a(L0(iF0), iF0);
        }
        if (th2 instanceof MediaDrmResetException) {
            return new a(27, 0);
        }
        if (th2 instanceof NotProvisionedException) {
            return new a(24, 0);
        }
        if (th2 instanceof DeniedByServerException) {
            return new a(29, 0);
        }
        if (th2 instanceof Q1.O) {
            return new a(23, 0);
        }
        return th2 instanceof C1252h.e ? new a(28, 0) : new a(30, 0);
    }

    private static Pair P0(String str) {
        String[] strArrT1 = G1.Y.t1(str, "-");
        return Pair.create(strArrT1[0], strArrT1.length >= 2 ? strArrT1[1] : null);
    }

    private static int R0(Context context) {
        switch (G1.A.e(context).g()) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    private static int S0(D1.A a10) {
        D1.A.h hVar = a10.f2669b;
        if (hVar == null) {
            return 0;
        }
        int iE0 = G1.Y.E0(hVar.f2770a, hVar.f2771b);
        if (iE0 == 0) {
            return 3;
        }
        if (iE0 != 1) {
            return iE0 != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int T0(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 1 : 4;
        }
        return 3;
    }

    private void U0(InterfaceC0981b.C0146b c0146b) {
        for (int i10 = 0; i10 < c0146b.d(); i10++) {
            int iB = c0146b.b(i10);
            InterfaceC0981b.a aVarC = c0146b.c(iB);
            if (iB == 0) {
                this.f9297c.d(aVarC);
            } else if (iB == 11) {
                this.f9297c.f(aVarC, this.f9306l);
            } else {
                this.f9297c.c(aVarC);
            }
        }
    }

    private void V0(long j10) {
        int iR0 = R0(this.f9295a);
        if (iR0 != this.f9308n) {
            this.f9308n = iR0;
            final NetworkEvent networkEventBuild = L0.a().setNetworkType(iR0).setTimeSinceCreatedMillis(j10 - this.f9299e).build();
            this.f9296b.execute(new Runnable() { // from class: M1.C1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9274q.f9298d.reportNetworkEvent(networkEventBuild);
                }
            });
        }
    }

    private void W0(long j10) {
        D1.L l10 = this.f9309o;
        if (l10 == null) {
            return;
        }
        a aVarO0 = O0(l10, this.f9295a, this.f9317w == 4);
        final PlaybackErrorEvent playbackErrorEventBuild = AbstractC1001h1.a().setTimeSinceCreatedMillis(j10 - this.f9299e).setErrorCode(aVarO0.f9321a).setSubErrorCode(aVarO0.f9322b).setException(l10).build();
        this.f9296b.execute(new Runnable() { // from class: M1.D1
            @Override // java.lang.Runnable
            public final void run() {
                this.f9280q.f9298d.reportPlaybackErrorEvent(playbackErrorEventBuild);
            }
        });
        this.f9294B = true;
        this.f9309o = null;
    }

    private void X0(D1.N n10, InterfaceC0981b.C0146b c0146b, long j10) {
        if (n10.c() != 2) {
            this.f9316v = false;
        }
        if (n10.G() == null) {
            this.f9318x = false;
        } else if (c0146b.a(10)) {
            this.f9318x = true;
        }
        int iF1 = f1(n10);
        if (this.f9307m != iF1) {
            this.f9307m = iF1;
            this.f9294B = true;
            final PlaybackStateEvent playbackStateEventBuild = s1.a().setState(this.f9307m).setTimeSinceCreatedMillis(j10 - this.f9299e).build();
            this.f9296b.execute(new Runnable() { // from class: M1.F1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9289q.f9298d.reportPlaybackStateEvent(playbackStateEventBuild);
                }
            });
        }
    }

    private void Y0(D1.N n10, InterfaceC0981b.C0146b c0146b, long j10) {
        if (c0146b.a(2)) {
            D1.e0 e0VarL = n10.L();
            boolean zC = e0VarL.c(2);
            boolean zC2 = e0VarL.c(1);
            boolean zC3 = e0VarL.c(3);
            if (zC || zC2 || zC3) {
                if (!zC) {
                    d1(j10, null, 0);
                }
                if (!zC2) {
                    Z0(j10, null, 0);
                }
                if (!zC3) {
                    b1(j10, null, 0);
                }
            }
        }
        if (I0(this.f9310p)) {
            b bVar = this.f9310p;
            C0739v c0739v = bVar.f9323a;
            if (c0739v.f3365w != -1) {
                d1(j10, c0739v, bVar.f9324b);
                this.f9310p = null;
            }
        }
        if (I0(this.f9311q)) {
            b bVar2 = this.f9311q;
            Z0(j10, bVar2.f9323a, bVar2.f9324b);
            this.f9311q = null;
        }
        if (I0(this.f9312r)) {
            b bVar3 = this.f9312r;
            b1(j10, bVar3.f9323a, bVar3.f9324b);
            this.f9312r = null;
        }
    }

    private void Z0(long j10, C0739v c0739v, int i10) {
        if (Objects.equals(this.f9314t, c0739v)) {
            return;
        }
        if (this.f9314t == null && i10 == 0) {
            i10 = 1;
        }
        this.f9314t = c0739v;
        e1(0, j10, c0739v, i10);
    }

    private void a1(D1.N n10, InterfaceC0981b.C0146b c0146b) {
        C0734p c0734pM0;
        if (c0146b.a(0)) {
            InterfaceC0981b.a aVarC = c0146b.c(0);
            if (this.f9305k != null) {
                c1(aVarC.f9378b, aVarC.f9380d);
            }
        }
        if (c0146b.a(2) && this.f9305k != null && (c0734pM0 = M0(n10.L().b())) != null) {
            R0.a(G1.Y.l(this.f9305k)).setDrmType(N0(c0734pM0));
        }
        if (c0146b.a(1011)) {
            this.f9293A++;
        }
    }

    private void b1(long j10, C0739v c0739v, int i10) {
        if (Objects.equals(this.f9315u, c0739v)) {
            return;
        }
        if (this.f9315u == null && i10 == 0) {
            i10 = 1;
        }
        this.f9315u = c0739v;
        e1(2, j10, c0739v, i10);
    }

    private void c1(D1.V v10, Z1.D.b bVar) {
        int iF;
        PlaybackMetrics.Builder builder = this.f9305k;
        if (bVar == null || (iF = v10.f(bVar.f19094a)) == -1) {
            return;
        }
        v10.j(iF, this.f9301g);
        v10.r(this.f9301g.f2994c, this.f9300f);
        builder.setStreamType(S0(this.f9300f.f3021c));
        D1.V.d dVar = this.f9300f;
        if (dVar.f3031m != -9223372036854775807L && !dVar.f3029k && !dVar.f3027i && !dVar.g()) {
            builder.setMediaDurationMillis(this.f9300f.e());
        }
        builder.setPlaybackType(this.f9300f.g() ? 2 : 1);
        this.f9294B = true;
    }

    private void d1(long j10, C0739v c0739v, int i10) {
        if (Objects.equals(this.f9313s, c0739v)) {
            return;
        }
        if (this.f9313s == null && i10 == 0) {
            i10 = 1;
        }
        this.f9313s = c0739v;
        e1(1, j10, c0739v, i10);
    }

    private void e1(int i10, long j10, C0739v c0739v, int i11) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = A0.a(i10).setTimeSinceCreatedMillis(j10 - this.f9299e);
        if (c0739v != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(T0(i11));
            String str = c0739v.f3356n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c0739v.f3357o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c0739v.f3353k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i12 = c0739v.f3352j;
            if (i12 != -1) {
                timeSinceCreatedMillis.setBitrate(i12);
            }
            int i13 = c0739v.f3364v;
            if (i13 != -1) {
                timeSinceCreatedMillis.setWidth(i13);
            }
            int i14 = c0739v.f3365w;
            if (i14 != -1) {
                timeSinceCreatedMillis.setHeight(i14);
            }
            int i15 = c0739v.f3332G;
            if (i15 != -1) {
                timeSinceCreatedMillis.setChannelCount(i15);
            }
            int i16 = c0739v.f3333H;
            if (i16 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i16);
            }
            String str4 = c0739v.f3346d;
            if (str4 != null) {
                Pair pairP0 = P0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairP0.first);
                Object obj = pairP0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = c0739v.f3368z;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f9294B = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.f9296b.execute(new Runnable() { // from class: M1.B1
            @Override // java.lang.Runnable
            public final void run() {
                this.f9270q.f9298d.reportTrackChangeEvent(trackChangeEventBuild);
            }
        });
    }

    private int f1(D1.N n10) {
        int iC = n10.c();
        if (this.f9316v) {
            return 5;
        }
        if (this.f9318x) {
            return 13;
        }
        if (iC == 4) {
            return 11;
        }
        if (iC == 2) {
            int i10 = this.f9307m;
            if (i10 == 0 || i10 == 2 || i10 == 12) {
                return 2;
            }
            if (n10.a0()) {
                return n10.R() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (iC == 3) {
            if (n10.a0()) {
                return n10.R() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (iC != 1 || this.f9307m == 0) {
            return this.f9307m;
        }
        return 12;
    }

    @Override // M1.InterfaceC0981b
    public void L(InterfaceC0981b.a aVar, D1.L l10) {
        this.f9309o = l10;
    }

    public LogSessionId Q0() {
        return this.f9298d.getSessionId();
    }

    @Override // M1.InterfaceC0981b
    public void X(InterfaceC0981b.a aVar, D1.N.e eVar, D1.N.e eVar2, int i10) {
        if (i10 == 1) {
            this.f9316v = true;
        }
        this.f9306l = i10;
    }

    @Override // M1.InterfaceC0981b
    public void c0(InterfaceC0981b.a aVar, C1614y c1614y, Z1.B b10, IOException iOException, boolean z10) {
        this.f9317w = b10.f19086a;
    }

    @Override // M1.InterfaceC0981b
    public void h0(InterfaceC0981b.a aVar, D1.i0 i0Var) {
        b bVar = this.f9310p;
        if (bVar != null) {
            C0739v c0739v = bVar.f9323a;
            if (c0739v.f3365w == -1) {
                this.f9310p = new b(c0739v.b().F0(i0Var.f3232a).h0(i0Var.f3233b).P(), bVar.f9324b, bVar.f9325c);
            }
        }
    }

    @Override // M1.InterfaceC0981b
    public void i(D1.N n10, InterfaceC0981b.C0146b c0146b) {
        if (c0146b.d() == 0) {
            return;
        }
        U0(c0146b);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a1(n10, c0146b);
        W0(jElapsedRealtime);
        Y0(n10, c0146b, jElapsedRealtime);
        V0(jElapsedRealtime);
        X0(n10, c0146b, jElapsedRealtime);
        if (c0146b.a(1028)) {
            this.f9297c.g(c0146b.c(1028));
        }
    }

    @Override // M1.H1.a
    public void p0(InterfaceC0981b.a aVar, String str) {
        Z1.D.b bVar = aVar.f9380d;
        if (bVar == null || !bVar.b()) {
            K0();
            this.f9304j = str;
            this.f9305k = W0.a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.8.0");
            c1(aVar.f9378b, aVar.f9380d);
        }
    }

    @Override // M1.InterfaceC0981b
    public void r0(InterfaceC0981b.a aVar, C0965b c0965b) {
        this.f9319y += c0965b.f8511g;
        this.f9320z += c0965b.f8509e;
    }

    @Override // M1.H1.a
    public void s0(InterfaceC0981b.a aVar, String str, boolean z10) {
        Z1.D.b bVar = aVar.f9380d;
        if ((bVar == null || !bVar.b()) && str.equals(this.f9304j)) {
            K0();
        }
        this.f9302h.remove(str);
        this.f9303i.remove(str);
    }

    @Override // M1.InterfaceC0981b
    public void v0(InterfaceC0981b.a aVar, int i10, long j10, long j11) {
        Z1.D.b bVar = aVar.f9380d;
        if (bVar != null) {
            String strB = this.f9297c.b(aVar.f9378b, (Z1.D.b) AbstractC0879a.e(bVar));
            Long l10 = (Long) this.f9303i.get(strB);
            Long l11 = (Long) this.f9302h.get(strB);
            this.f9303i.put(strB, Long.valueOf((l10 == null ? 0L : l10.longValue()) + j10));
            this.f9302h.put(strB, Long.valueOf((l11 != null ? l11.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // M1.InterfaceC0981b
    public void y(InterfaceC0981b.a aVar, Z1.B b10) {
        if (aVar.f9380d == null) {
            return;
        }
        b bVar = new b((C0739v) AbstractC0879a.e(b10.f19088c), b10.f19089d, this.f9297c.b(aVar.f9378b, (Z1.D.b) AbstractC0879a.e(aVar.f9380d)));
        int i10 = b10.f19087b;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f9311q = bVar;
                return;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f9312r = bVar;
                return;
            }
        }
        this.f9310p = bVar;
    }

    @Override // M1.H1.a
    public void Q(InterfaceC0981b.a aVar, String str) {
    }

    @Override // M1.H1.a
    public void P(InterfaceC0981b.a aVar, String str, String str2) {
    }
}
