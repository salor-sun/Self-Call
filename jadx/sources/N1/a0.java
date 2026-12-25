package N1;

import D1.C0720b;
import D1.C0724f;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0888j;
import G1.AbstractC0899v;
import G1.AbstractC0902y;
import L1.C0966c;
import U1.C1505o;
import U1.InterfaceC1507q;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.media3.exoplayer.C1851s;
import androidx.media3.exoplayer.N0;
import androidx.media3.exoplayer.O0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends U1.A implements L1.H {

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private final Context f11265Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private final InterfaceC1178y.a f11266a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final InterfaceC1179z f11267b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final C1505o f11268c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f11269d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private boolean f11270e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private boolean f11271f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private C0739v f11272g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private C0739v f11273h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f11274i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private boolean f11275j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private boolean f11276k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private boolean f11277l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private int f11278m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private boolean f11279n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private long f11280o1;

    private static final class b {
        public static void a(InterfaceC1179z interfaceC1179z, Object obj) {
            interfaceC1179z.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    private final class c implements InterfaceC1179z.d {
        private c() {
        }

        @Override // N1.InterfaceC1179z.d
        public void a(long j10) {
            a0.this.f11266a1.x(j10);
        }

        @Override // N1.InterfaceC1179z.d
        public void b() {
            a0.this.f11277l1 = true;
        }

        @Override // N1.InterfaceC1179z.d
        public void c(int i10) {
            if (Build.VERSION.SDK_INT >= 35 && a0.this.f11268c1 != null) {
                a0.this.f11268c1.e(i10);
            }
            a0.this.f11266a1.o(i10);
        }

        @Override // N1.InterfaceC1179z.d
        public void d(InterfaceC1179z.a aVar) {
            a0.this.f11266a1.r(aVar);
        }

        @Override // N1.InterfaceC1179z.d
        public void e(InterfaceC1179z.a aVar) {
            a0.this.f11266a1.q(aVar);
        }

        @Override // N1.InterfaceC1179z.d
        public void f(boolean z10) {
            a0.this.f11266a1.y(z10);
        }

        @Override // N1.InterfaceC1179z.d
        public void g(Exception exc) {
            AbstractC0899v.e("MediaCodecAudioRenderer", "Audio sink error", exc);
            a0.this.f11266a1.p(exc);
        }

        @Override // N1.InterfaceC1179z.d
        public void h() {
            N0.a aVarC1 = a0.this.c1();
            if (aVarC1 != null) {
                aVarC1.a();
            }
        }

        @Override // N1.InterfaceC1179z.d
        public void i(int i10, long j10, long j11) {
            a0.this.f11266a1.z(i10, j10, j11);
        }

        @Override // N1.InterfaceC1179z.d
        public void j() {
            a0.this.j0();
        }

        @Override // N1.InterfaceC1179z.d
        public void k() {
            a0.this.v2();
        }

        @Override // N1.InterfaceC1179z.d
        public void l() {
            N0.a aVarC1 = a0.this.c1();
            if (aVarC1 != null) {
                aVarC1.b();
            }
        }
    }

    public a0(Context context, InterfaceC1507q.b bVar, U1.E e10, boolean z10, Handler handler, InterfaceC1178y interfaceC1178y, InterfaceC1179z interfaceC1179z) {
        this(context, bVar, e10, z10, handler, interfaceC1178y, interfaceC1179z, Build.VERSION.SDK_INT >= 35 ? new C1505o() : null);
    }

    private static boolean n2(String str) {
        return false;
    }

    private static boolean o2(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    private static boolean p2() {
        return false;
    }

    private int q2(C0739v c0739v) {
        C1165k c1165kP = this.f11267b1.p(c0739v);
        if (!c1165kP.f11335a) {
            return 0;
        }
        int i10 = c1165kP.f11336b ? 1536 : IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
        return c1165kP.f11337c ? i10 | 2048 : i10;
    }

    private int r2(U1.t tVar, C0739v c0739v) {
        "OMX.google.raw.decoder".equals(tVar.f17325a);
        return c0739v.f3358p;
    }

    private static List t2(U1.E e10, C0739v c0739v, boolean z10, InterfaceC1179z interfaceC1179z) {
        U1.t tVarP;
        if (c0739v.f3357o == null) {
            return AbstractC1937u.F();
        }
        return (!interfaceC1179z.b(c0739v) || (tVarP = U1.N.p()) == null) ? U1.N.m(e10, c0739v, z10, false) : AbstractC1937u.G(tVarP);
    }

    private void w2(int i10) {
        C1505o c1505o;
        this.f11267b1.h(i10);
        if (Build.VERSION.SDK_INT < 35 || (c1505o = this.f11268c1) == null) {
            return;
        }
        c1505o.e(i10);
    }

    private void x2() {
        InterfaceC1507q interfaceC1507qO0 = O0();
        if (interfaceC1507qO0 != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f11278m1));
            interfaceC1507qO0.d(bundle);
        }
    }

    private void y2() {
        long jW = this.f11267b1.w(c());
        if (jW != Long.MIN_VALUE) {
            if (!this.f11275j1) {
                jW = Math.max(this.f11274i1, jW);
            }
            this.f11274i1 = jW;
            this.f11275j1 = false;
        }
    }

    @Override // U1.A
    protected boolean C1(long j10, long j11, InterfaceC1507q interfaceC1507q, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C0739v c0739v) throws C1851s {
        AbstractC0879a.e(byteBuffer);
        this.f11280o1 = -9223372036854775807L;
        if (this.f11273h1 != null && (i11 & 2) != 0) {
            ((InterfaceC1507q) AbstractC0879a.e(interfaceC1507q)).o(i10, false);
            return true;
        }
        if (z10) {
            if (interfaceC1507q != null) {
                interfaceC1507q.o(i10, false);
            }
            this.f17188Q0.f8510f += i12;
            this.f11267b1.z();
            return true;
        }
        try {
            if (!this.f11267b1.q(byteBuffer, j12, i12)) {
                this.f11280o1 = j12;
                return false;
            }
            if (interfaceC1507q != null) {
                interfaceC1507q.o(i10, false);
            }
            this.f17188Q0.f8509e += i12;
            return true;
        } catch (InterfaceC1179z.c e10) {
            throw T(e10, this.f11272g1, e10.f11382r, (!k1() || V().f8472a == 0) ? 5001 : 5004);
        } catch (InterfaceC1179z.f e11) {
            throw T(e11, c0739v, e11.f11387r, (!k1() || V().f8472a == 0) ? 5002 : 5003);
        }
    }

    @Override // U1.A
    protected void H1() throws C1851s {
        try {
            this.f11267b1.r();
            if (X0() != -9223372036854775807L) {
                this.f11280o1 = X0();
            }
        } catch (InterfaceC1179z.f e10) {
            throw T(e10, e10.f11388s, e10.f11387r, k1() ? 5003 : 5002);
        }
    }

    @Override // L1.H
    public long I() {
        if (getState() == 2) {
            y2();
        }
        return this.f11274i1;
    }

    @Override // U1.A
    protected float T0(float f10, C0739v c0739v, C0739v[] c0739vArr) {
        int iMax = -1;
        for (C0739v c0739v2 : c0739vArr) {
            int i10 = c0739v2.f3333H;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f10;
    }

    @Override // U1.A
    protected List V0(U1.E e10, C0739v c0739v, boolean z10) {
        return U1.N.n(t2(e10, c0739v, z10, this.f11267b1), c0739v);
    }

    @Override // U1.A
    protected long W0(long j10, long j11, boolean z10) {
        boolean z11 = this.f11280o1 != -9223372036854775807L;
        if (!this.f11279n1) {
            return (z11 || super.c()) ? 1000000L : 10000L;
        }
        long j12 = this.f11267b1.j();
        if (!z11 || j12 == -9223372036854775807L) {
            return 10000L;
        }
        return Math.max(10000L, ((long) ((Math.min(j12, this.f11280o1 - j10) / (e() != null ? e().f2942a : 1.0f)) / 2.0f)) - (G1.Y.U0(U().e()) - j11));
    }

    @Override // U1.A
    protected InterfaceC1507q.a Y0(U1.t tVar, C0739v c0739v, MediaCrypto mediaCrypto, float f10) {
        this.f11269d1 = s2(tVar, c0739v, a0());
        this.f11270e1 = n2(tVar.f17325a);
        this.f11271f1 = o2(tVar.f17325a);
        MediaFormat mediaFormatU2 = u2(c0739v, tVar.f17327c, this.f11269d1, f10);
        this.f11273h1 = (!"audio/raw".equals(tVar.f17326b) || "audio/raw".equals(c0739v.f3357o)) ? null : c0739v;
        return InterfaceC1507q.a.a(tVar, mediaFormatU2, c0739v, mediaCrypto, this.f11268c1);
    }

    @Override // U1.A
    protected boolean a2(C0739v c0739v) {
        if (V().f8472a != 0) {
            int iQ2 = q2(c0739v);
            if ((iQ2 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0) {
                if (V().f8472a == 2 || (iQ2 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0) {
                    return true;
                }
                if (c0739v.f3335J == 0 && c0739v.f3336K == 0) {
                    return true;
                }
            }
        }
        return this.f11267b1.b(c0739v);
    }

    @Override // U1.A
    protected int b2(U1.E e10, C0739v c0739v) {
        int iQ2;
        boolean z10;
        if (!D1.I.o(c0739v.f3357o)) {
            return O0.t(0);
        }
        boolean z11 = true;
        boolean z12 = c0739v.f3341P != 0;
        boolean zC2 = U1.A.c2(c0739v);
        int i10 = 8;
        if (!zC2 || (z12 && U1.N.p() == null)) {
            iQ2 = 0;
        } else {
            iQ2 = q2(c0739v);
            if (this.f11267b1.b(c0739v)) {
                return O0.p(4, 8, 32, iQ2);
            }
        }
        if ("audio/raw".equals(c0739v.f3357o) && !this.f11267b1.b(c0739v)) {
            return O0.t(1);
        }
        if (!this.f11267b1.b(G1.Y.o0(2, c0739v.f3332G, c0739v.f3333H))) {
            return O0.t(1);
        }
        List listT2 = t2(e10, c0739v, false, this.f11267b1);
        if (listT2.isEmpty()) {
            return O0.t(1);
        }
        if (!zC2) {
            return O0.t(2);
        }
        U1.t tVar = (U1.t) listT2.get(0);
        boolean zP = tVar.p(c0739v);
        if (!zP) {
            int i11 = 1;
            while (true) {
                if (i11 >= listT2.size()) {
                    z10 = true;
                    z11 = zP;
                    break;
                }
                U1.t tVar2 = (U1.t) listT2.get(i11);
                if (tVar2.p(c0739v)) {
                    z10 = false;
                    tVar = tVar2;
                    break;
                }
                i11++;
            }
        } else {
            z10 = true;
            z11 = zP;
            break;
        }
        int i12 = z11 ? 4 : 3;
        if (z11 && tVar.s(c0739v)) {
            i10 = 16;
        }
        return O0.B(i12, i10, 32, tVar.f17332h ? 64 : 0, z10 ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : 0, iQ2);
    }

    @Override // U1.A, androidx.media3.exoplayer.N0
    public boolean c() {
        return super.c() && this.f11267b1.c();
    }

    @Override // U1.A
    protected void d1(K1.f fVar) {
        C0739v c0739v;
        if (Build.VERSION.SDK_INT < 29 || (c0739v = fVar.f8129r) == null || !Objects.equals(c0739v.f3357o, "audio/opus") || !k1()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC0879a.e(fVar.f8134w);
        int i10 = ((C0739v) AbstractC0879a.e(fVar.f8129r)).f3335J;
        if (byteBuffer.remaining() == 8) {
            this.f11267b1.v(i10, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // L1.H
    public D1.M e() {
        return this.f11267b1.e();
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void e0() {
        this.f11276k1 = true;
        this.f11272g1 = null;
        this.f11280o1 = -9223372036854775807L;
        try {
            this.f11267b1.flush();
            try {
                super.e0();
            } finally {
                this.f11266a1.u(this.f17188Q0);
            }
        } catch (Throwable th) {
            try {
                super.e0();
                throw th;
            } finally {
                this.f11266a1.u(this.f17188Q0);
            }
        }
    }

    @Override // L1.H
    public void f(D1.M m10) {
        this.f11267b1.f(m10);
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void f0(boolean z10, boolean z11) {
        super.f0(z10, z11);
        this.f11266a1.v(this.f17188Q0);
        if (V().f8473b) {
            this.f11267b1.A();
        } else {
            this.f11267b1.n();
        }
        this.f11267b1.s(Z());
        this.f11267b1.x(U());
    }

    @Override // U1.A, androidx.media3.exoplayer.N0
    public boolean g() {
        return this.f11267b1.g() || super.g();
    }

    @Override // androidx.media3.exoplayer.N0, androidx.media3.exoplayer.O0
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void h0(long j10, boolean z10) throws C1851s {
        super.h0(j10, z10);
        this.f11267b1.flush();
        this.f11274i1 = j10;
        this.f11280o1 = -9223372036854775807L;
        this.f11277l1 = false;
        this.f11275j1 = true;
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void i0() {
        C1505o c1505o;
        this.f11267b1.a();
        if (Build.VERSION.SDK_INT < 35 || (c1505o = this.f11268c1) == null) {
            return;
        }
        c1505o.c();
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void k0() {
        this.f11277l1 = false;
        this.f11280o1 = -9223372036854775807L;
        try {
            super.k0();
        } finally {
            if (this.f11276k1) {
                this.f11276k1 = false;
                this.f11267b1.reset();
            }
        }
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void l0() {
        super.l0();
        this.f11267b1.i();
        this.f11279n1 = true;
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h
    protected void m0() {
        y2();
        this.f11279n1 = false;
        this.f11267b1.pause();
        super.m0();
    }

    @Override // U1.A
    protected void r1(Exception exc) {
        AbstractC0899v.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f11266a1.n(exc);
    }

    @Override // U1.A
    protected void s1(String str, InterfaceC1507q.a aVar, long j10, long j11) {
        this.f11266a1.s(str, j10, j11);
    }

    protected int s2(U1.t tVar, C0739v c0739v, C0739v[] c0739vArr) {
        int iR2 = r2(tVar, c0739v);
        if (c0739vArr.length == 1) {
            return iR2;
        }
        for (C0739v c0739v2 : c0739vArr) {
            if (tVar.e(c0739v, c0739v2).f8520d != 0) {
                iR2 = Math.max(iR2, r2(tVar, c0739v2));
            }
        }
        return iR2;
    }

    @Override // U1.A
    protected void t1(String str) {
        this.f11266a1.t(str);
    }

    @Override // L1.H
    public boolean u() {
        boolean z10 = this.f11277l1;
        this.f11277l1 = false;
        return z10;
    }

    @Override // U1.A
    protected C0966c u1(L1.F f10) throws C1851s {
        C0739v c0739v = (C0739v) AbstractC0879a.e(f10.f8466b);
        this.f11272g1 = c0739v;
        C0966c c0966cU1 = super.u1(f10);
        this.f11266a1.w(c0739v, c0966cU1);
        return c0966cU1;
    }

    protected MediaFormat u2(C0739v c0739v, String str, int i10, float f10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", c0739v.f3332G);
        mediaFormat.setInteger("sample-rate", c0739v.f3333H);
        AbstractC0902y.e(mediaFormat, c0739v.f3360r);
        AbstractC0902y.d(mediaFormat, "max-input-size", i10);
        int i11 = Build.VERSION.SDK_INT;
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f && !p2()) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        if ("audio/ac4".equals(c0739v.f3357o)) {
            Pair pairS = AbstractC0888j.s(c0739v);
            if (pairS != null) {
                AbstractC0902y.d(mediaFormat, "profile", ((Integer) pairS.first).intValue());
                AbstractC0902y.d(mediaFormat, "level", ((Integer) pairS.second).intValue());
            }
            if (i11 <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        if (this.f11267b1.k(G1.Y.o0(4, c0739v.f3332G, c0739v.f3333H)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i11 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i11 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f11278m1));
        }
        return mediaFormat;
    }

    @Override // U1.A, androidx.media3.exoplayer.AbstractC1830h, androidx.media3.exoplayer.L0.b
    public void v(int i10, Object obj) {
        if (i10 == 2) {
            this.f11267b1.m(((Float) AbstractC0879a.e(obj)).floatValue());
            return;
        }
        if (i10 == 3) {
            this.f11267b1.t((C0720b) AbstractC0879a.e((C0720b) obj));
            return;
        }
        if (i10 == 6) {
            this.f11267b1.d((C0724f) AbstractC0879a.e((C0724f) obj));
            return;
        }
        if (i10 == 12) {
            b.a(this.f11267b1, obj);
            return;
        }
        if (i10 == 16) {
            this.f11278m1 = ((Integer) AbstractC0879a.e(obj)).intValue();
            x2();
        } else if (i10 == 9) {
            this.f11267b1.B(((Boolean) AbstractC0879a.e(obj)).booleanValue());
        } else if (i10 != 10) {
            super.v(i10, obj);
        } else {
            w2(((Integer) AbstractC0879a.e(obj)).intValue());
        }
    }

    @Override // U1.A
    protected C0966c v0(U1.t tVar, C0739v c0739v, C0739v c0739v2) {
        C0966c c0966cE = tVar.e(c0739v, c0739v2);
        int i10 = c0966cE.f8521e;
        if (l1(c0739v2)) {
            i10 |= 32768;
        }
        if (r2(tVar, c0739v2) > this.f11269d1) {
            i10 |= 64;
        }
        int i11 = i10;
        return new C0966c(tVar.f17325a, c0739v, c0739v2, i11 != 0 ? 0 : c0966cE.f8520d, i11);
    }

    @Override // U1.A
    protected void v1(C0739v c0739v, MediaFormat mediaFormat) throws C1851s {
        int iM0;
        int i10;
        C0739v c0739v2 = this.f11273h1;
        int[] iArrA = null;
        if (c0739v2 != null) {
            c0739v = c0739v2;
        } else if (O0() != null) {
            AbstractC0879a.e(mediaFormat);
            if ("audio/raw".equals(c0739v.f3357o)) {
                iM0 = c0739v.f3334I;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iM0 = mediaFormat.getInteger("pcm-encoding");
            } else {
                iM0 = mediaFormat.containsKey("v-bits-per-sample") ? G1.Y.m0(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            }
            C0739v c0739vP = new C0739v.b().y0("audio/raw").s0(iM0).d0(c0739v.f3335J).e0(c0739v.f3336K).r0(c0739v.f3354l).Z(c0739v.f3355m).j0(c0739v.f3343a).l0(c0739v.f3344b).m0(c0739v.f3345c).n0(c0739v.f3346d).A0(c0739v.f3347e).w0(c0739v.f3348f).T(mediaFormat.getInteger("channel-count")).z0(mediaFormat.getInteger("sample-rate")).P();
            if (this.f11270e1 && c0739vP.f3332G == 6 && (i10 = c0739v.f3332G) < 6) {
                iArrA = new int[i10];
                for (int i11 = 0; i11 < c0739v.f3332G; i11++) {
                    iArrA[i11] = i11;
                }
            } else if (this.f11271f1) {
                iArrA = p102h2.S.a(c0739vP.f3332G);
            }
            c0739v = c0739vP;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                if (!k1() || V().f8472a == 0) {
                    this.f11267b1.l(0);
                } else {
                    this.f11267b1.l(V().f8472a);
                }
            }
            this.f11267b1.o(c0739v, 0, iArrA);
        } catch (InterfaceC1179z.b e10) {
            throw S(e10, e10.f11380q, 5001);
        }
    }

    protected void v2() {
        this.f11275j1 = true;
    }

    @Override // U1.A
    protected void w1(long j10) {
        this.f11267b1.y(j10);
    }

    @Override // U1.A
    protected void y1() {
        super.y1();
        this.f11267b1.z();
    }

    public a0(Context context, InterfaceC1507q.b bVar, U1.E e10, boolean z10, Handler handler, InterfaceC1178y interfaceC1178y, InterfaceC1179z interfaceC1179z, C1505o c1505o) {
        super(1, bVar, e10, z10, 44100.0f);
        this.f11265Z0 = context.getApplicationContext();
        this.f11267b1 = interfaceC1179z;
        this.f11268c1 = c1505o;
        this.f11278m1 = -1000;
        this.f11266a1 = new InterfaceC1178y.a(handler, interfaceC1178y);
        this.f11280o1 = -9223372036854775807L;
        interfaceC1179z.u(new c());
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h, androidx.media3.exoplayer.N0
    public L1.H P() {
        return this;
    }
}
