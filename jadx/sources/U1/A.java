package U1;

import D1.AbstractC0728j;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.Y;
import L1.C0965b;
import L1.C0966c;
import M1.K1;
import N1.b0;
import Q1.InterfaceC1257m;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import androidx.media3.exoplayer.AbstractC1830h;
import androidx.media3.exoplayer.C1851s;
import androidx.media3.exoplayer.N0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class A extends AbstractC1830h {

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private static final byte[] f17162Y0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private boolean f17163A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private boolean f17164B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private boolean f17165C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private int f17166D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f17167E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private int f17168F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f17169G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private boolean f17170H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final InterfaceC1507q.b f17171I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private boolean f17172I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final E f17173J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private long f17174J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final boolean f17175K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private long f17176K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final float f17177L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private boolean f17178L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final K1.f f17179M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private boolean f17180M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final K1.f f17181N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f17182N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final K1.f f17183O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private boolean f17184O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final C1499i f17185P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private C1851s f17186P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final MediaCodec.BufferInfo f17187Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    protected C0965b f17188Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final ArrayDeque f17189R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private e f17190R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final b0 f17191S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private long f17192S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private C0739v f17193T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private boolean f17194T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private C0739v f17195U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private boolean f17196U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private InterfaceC1257m f17197V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private boolean f17198V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private InterfaceC1257m f17199W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private long f17200W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private N0.a f17201X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private long f17202X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private MediaCrypto f17203Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private long f17204Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f17205a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f17206b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private InterfaceC1507q f17207c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private C0739v f17208d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private MediaFormat f17209e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f17210f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f17211g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ArrayDeque f17212h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private c f17213i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private t f17214j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f17215k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f17216l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f17217m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f17218n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f17219o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f17220p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f17221q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private long f17222r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f17223s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private long f17224t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f17225u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f17226v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private ByteBuffer f17227w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f17228x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f17229y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f17230z0;

    private static final class b {
        public static void a(InterfaceC1507q.a aVar, K1 k10) {
            LogSessionId logSessionIdA = k10.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f17316b.setString("log-session-id", logSessionIdA.getStringId());
        }
    }

    private final class d implements InterfaceC1507q.c {
        private d() {
        }

        @Override // U1.InterfaceC1507q.c
        public void a() {
            if (A.this.f17201X != null) {
                A.this.f17201X.b();
            }
        }

        @Override // U1.InterfaceC1507q.c
        public void b() {
            if (A.this.f17201X != null) {
                A.this.f17201X.b();
            }
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f17237e = new e(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f17238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f17239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f17240c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final G1.L f17241d = new G1.L();

        public e(long j10, long j11, long j12) {
            this.f17238a = j10;
            this.f17239b = j11;
            this.f17240c = j12;
        }
    }

    public A(int i10, InterfaceC1507q.b bVar, E e10, boolean z10, float f10) {
        super(i10);
        this.f17171I = bVar;
        this.f17173J = (E) AbstractC0879a.e(e10);
        this.f17175K = z10;
        this.f17177L = f10;
        this.f17179M = K1.f.B();
        this.f17181N = new K1.f(0);
        this.f17183O = new K1.f(2);
        C1499i c1499i = new C1499i();
        this.f17185P = c1499i;
        this.f17187Q = new MediaCodec.BufferInfo();
        this.f17205a0 = 1.0f;
        this.f17206b0 = 1.0f;
        this.f17204Z = -9223372036854775807L;
        this.f17189R = new ArrayDeque();
        this.f17190R0 = e.f17237e;
        c1499i.y(0);
        c1499i.f8131t.order(ByteOrder.nativeOrder());
        this.f17191S = new b0();
        this.f17211g0 = -1.0f;
        this.f17215k0 = 0;
        this.f17166D0 = 0;
        this.f17225u0 = -1;
        this.f17226v0 = -1;
        this.f17224t0 = -9223372036854775807L;
        this.f17174J0 = -9223372036854775807L;
        this.f17176K0 = -9223372036854775807L;
        this.f17192S0 = -9223372036854775807L;
        this.f17222r0 = -9223372036854775807L;
        this.f17167E0 = 0;
        this.f17168F0 = 0;
        this.f17188Q0 = new C0965b();
        this.f17200W0 = -9223372036854775807L;
        this.f17202X0 = -9223372036854775807L;
    }

    private static boolean A0(String str) {
        return Build.VERSION.SDK_INT == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void A1() {
        if (this.f17202X0 != -9223372036854775807L) {
            long jY = Y();
            long j10 = this.f17202X0;
            if (jY > j10 || this.f17192S0 >= j10) {
                return;
            }
            this.f17198V0 = true;
            this.f17202X0 = -9223372036854775807L;
        }
    }

    private void B1() throws C1851s {
        int i10 = this.f17168F0;
        if (i10 == 1) {
            K0();
            return;
        }
        if (i10 == 2) {
            K0();
            f2();
        } else if (i10 == 3) {
            F1();
        } else {
            this.f17180M0 = true;
            H1();
        }
    }

    private void C0() {
        this.f17230z0 = false;
        I1();
    }

    private boolean D0() {
        if (this.f17169G0) {
            this.f17167E0 = 1;
            if (this.f17217m0) {
                this.f17168F0 = 3;
                return false;
            }
            this.f17168F0 = 1;
        }
        return true;
    }

    private void D1() {
        this.f17172I0 = true;
        MediaFormat mediaFormatE = ((InterfaceC1507q) AbstractC0879a.e(this.f17207c0)).e();
        if (this.f17215k0 != 0 && mediaFormatE.getInteger(Snapshot.WIDTH) == 32 && mediaFormatE.getInteger(Snapshot.HEIGHT) == 32) {
            this.f17220p0 = true;
        } else {
            this.f17209e0 = mediaFormatE;
            this.f17210f0 = true;
        }
    }

    private void E0() throws C1851s {
        if (!this.f17169G0) {
            F1();
        } else {
            this.f17167E0 = 1;
            this.f17168F0 = 3;
        }
    }

    private boolean E1(int i10) throws C1851s {
        L1.F fW = W();
        this.f17179M.l();
        int iP0 = p0(fW, this.f17179M, i10 | 4);
        if (iP0 == -5) {
            u1(fW);
            return true;
        }
        if (iP0 != -4 || !this.f17179M.o()) {
            return false;
        }
        this.f17178L0 = true;
        B1();
        return false;
    }

    private boolean F0() throws C1851s {
        if (this.f17169G0) {
            this.f17167E0 = 1;
            if (this.f17217m0) {
                this.f17168F0 = 3;
                return false;
            }
            this.f17168F0 = 2;
        } else {
            f2();
        }
        return true;
    }

    private void F1() throws C1851s {
        G1();
        o1();
    }

    private boolean G0(long j10, long j11) throws C1851s {
        boolean z10;
        boolean zC1;
        int iN;
        InterfaceC1507q interfaceC1507q = (InterfaceC1507q) AbstractC0879a.e(this.f17207c0);
        if (!e1()) {
            if (this.f17218n0 && this.f17170H0) {
                try {
                    iN = interfaceC1507q.n(this.f17187Q);
                } catch (IllegalStateException unused) {
                    B1();
                    if (this.f17180M0) {
                        G1();
                    }
                    return false;
                }
            } else {
                iN = interfaceC1507q.n(this.f17187Q);
            }
            if (iN < 0) {
                if (iN == -2) {
                    D1();
                    return true;
                }
                if (this.f17221q0 && (this.f17178L0 || this.f17167E0 == 2)) {
                    B1();
                }
                long j12 = this.f17222r0;
                if (j12 != -9223372036854775807L && j12 + 100 < U().b()) {
                    B1();
                }
                return false;
            }
            if (this.f17220p0) {
                this.f17220p0 = false;
                interfaceC1507q.o(iN, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f17187Q;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                B1();
                return false;
            }
            this.f17226v0 = iN;
            ByteBuffer byteBufferQ = interfaceC1507q.q(iN);
            this.f17227w0 = byteBufferQ;
            if (byteBufferQ != null) {
                byteBufferQ.position(this.f17187Q.offset);
                ByteBuffer byteBuffer = this.f17227w0;
                MediaCodec.BufferInfo bufferInfo2 = this.f17187Q;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            g2(this.f17187Q.presentationTimeUs);
        }
        this.f17228x0 = this.f17187Q.presentationTimeUs < Y();
        long j13 = this.f17176K0;
        this.f17229y0 = j13 != -9223372036854775807L && j13 <= this.f17187Q.presentationTimeUs;
        if (this.f17198V0) {
            long j14 = this.f17200W0;
            if (j14 == -9223372036854775807L || this.f17187Q.presentationTimeUs > j14) {
                this.f17200W0 = this.f17187Q.presentationTimeUs;
                this.f17228x0 = true;
                this.f17229y0 = false;
            } else {
                this.f17198V0 = false;
                this.f17200W0 = -9223372036854775807L;
            }
        }
        if (this.f17218n0 && this.f17170H0) {
            try {
                ByteBuffer byteBuffer2 = this.f17227w0;
                int i10 = this.f17226v0;
                MediaCodec.BufferInfo bufferInfo3 = this.f17187Q;
                z10 = false;
                try {
                    zC1 = C1(j10, j11, interfaceC1507q, byteBuffer2, i10, bufferInfo3.flags, 1, bufferInfo3.presentationTimeUs, this.f17228x0, this.f17229y0, (C0739v) AbstractC0879a.e(this.f17195U));
                } catch (IllegalStateException unused2) {
                    B1();
                    if (this.f17180M0) {
                        G1();
                    }
                    return z10;
                }
            } catch (IllegalStateException unused3) {
                z10 = false;
            }
        } else {
            z10 = false;
            ByteBuffer byteBuffer3 = this.f17227w0;
            int i11 = this.f17226v0;
            MediaCodec.BufferInfo bufferInfo4 = this.f17187Q;
            zC1 = C1(j10, j11, interfaceC1507q, byteBuffer3, i11, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f17228x0, this.f17229y0, (C0739v) AbstractC0879a.e(this.f17195U));
        }
        if (zC1) {
            x1(this.f17187Q.presentationTimeUs);
            boolean z11 = (this.f17187Q.flags & 4) != 0 ? true : z10;
            if (!z11 && this.f17170H0 && this.f17229y0) {
                this.f17222r0 = U().b();
            }
            N1();
            if (!z11) {
                return true;
            }
            B1();
        }
        return z10;
    }

    private boolean H0(t tVar, C0739v c0739v, InterfaceC1257m interfaceC1257m, InterfaceC1257m interfaceC1257m2) {
        K1.b bVarG;
        K1.b bVarG2;
        if (interfaceC1257m == interfaceC1257m2) {
            return false;
        }
        if (interfaceC1257m2 != null && interfaceC1257m != null && (bVarG = interfaceC1257m2.g()) != null && (bVarG2 = interfaceC1257m.g()) != null && bVarG.getClass().equals(bVarG2.getClass())) {
            if (!(bVarG instanceof Q1.B)) {
                return false;
            }
            if (!interfaceC1257m2.b().equals(interfaceC1257m.b())) {
                return true;
            }
            UUID uuid = AbstractC0728j.f3240e;
            if (!uuid.equals(interfaceC1257m.b()) && !uuid.equals(interfaceC1257m2.b())) {
                return !tVar.f17331g && (interfaceC1257m2.getState() == 2 || ((interfaceC1257m2.getState() == 3 || interfaceC1257m2.getState() == 4) && interfaceC1257m2.i((String) AbstractC0879a.e(c0739v.f3357o))));
            }
        }
        return true;
    }

    private void I1() {
        L1();
        this.f17164B0 = false;
        this.f17185P.l();
        this.f17183O.l();
        this.f17163A0 = false;
        this.f17191S.d();
    }

    private boolean J0() throws C1851s {
        int i10;
        if (this.f17207c0 == null || (i10 = this.f17167E0) == 2 || this.f17178L0) {
            return false;
        }
        if (i10 == 0 && X1()) {
            E0();
        }
        InterfaceC1507q interfaceC1507q = (InterfaceC1507q) AbstractC0879a.e(this.f17207c0);
        if (this.f17225u0 < 0) {
            int iM = interfaceC1507q.m();
            this.f17225u0 = iM;
            if (iM < 0) {
                return false;
            }
            this.f17181N.f8131t = interfaceC1507q.i(iM);
            this.f17181N.l();
        }
        if (this.f17167E0 == 1) {
            if (!this.f17221q0) {
                this.f17170H0 = true;
                interfaceC1507q.c(this.f17225u0, 0, 0, 0L, 4);
                M1();
            }
            this.f17167E0 = 2;
            return false;
        }
        if (this.f17219o0) {
            this.f17219o0 = false;
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC0879a.e(this.f17181N.f8131t);
            byte[] bArr = f17162Y0;
            byteBuffer.put(bArr);
            interfaceC1507q.c(this.f17225u0, 0, bArr.length, 0L, 0);
            M1();
            this.f17169G0 = true;
            return true;
        }
        if (this.f17166D0 == 1) {
            for (int i11 = 0; i11 < ((C0739v) AbstractC0879a.e(this.f17208d0)).f3360r.size(); i11++) {
                ((ByteBuffer) AbstractC0879a.e(this.f17181N.f8131t)).put((byte[]) this.f17208d0.f3360r.get(i11));
            }
            this.f17166D0 = 2;
        }
        int iPosition = ((ByteBuffer) AbstractC0879a.e(this.f17181N.f8131t)).position();
        L1.F fW = W();
        try {
            int iP0 = p0(fW, this.f17181N, 0);
            if (iP0 == -3) {
                if (j()) {
                    this.f17176K0 = this.f17174J0;
                }
                return false;
            }
            if (iP0 == -5) {
                if (this.f17166D0 == 2) {
                    this.f17181N.l();
                    this.f17166D0 = 1;
                }
                u1(fW);
                return true;
            }
            if (this.f17181N.o()) {
                this.f17176K0 = this.f17174J0;
                if (this.f17166D0 == 2) {
                    this.f17181N.l();
                    this.f17166D0 = 1;
                }
                this.f17178L0 = true;
                if (!this.f17169G0) {
                    B1();
                    return false;
                }
                if (!this.f17221q0) {
                    this.f17170H0 = true;
                    interfaceC1507q.c(this.f17225u0, 0, 0, 0L, 4);
                    M1();
                }
                return false;
            }
            if (!this.f17169G0 && !this.f17181N.q()) {
                this.f17181N.l();
                if (this.f17166D0 == 2) {
                    this.f17166D0 = 1;
                }
                return true;
            }
            if (U1(this.f17181N)) {
                return true;
            }
            boolean zA = this.f17181N.A();
            if (zA) {
                this.f17181N.f8130s.b(iPosition);
            }
            long j10 = this.f17181N.f8133v;
            if (this.f17182N0) {
                if (this.f17189R.isEmpty()) {
                    this.f17190R0.f17241d.a(j10, (C0739v) AbstractC0879a.e(this.f17193T));
                } else {
                    ((e) this.f17189R.peekLast()).f17241d.a(j10, (C0739v) AbstractC0879a.e(this.f17193T));
                }
                this.f17182N0 = false;
            }
            this.f17174J0 = Math.max(this.f17174J0, j10);
            if (j() || this.f17181N.r()) {
                this.f17176K0 = this.f17174J0;
            }
            this.f17181N.z();
            if (this.f17181N.n()) {
                d1(this.f17181N);
            }
            z1(this.f17181N);
            int iP1 = P0(this.f17181N);
            if ((Build.VERSION.SDK_INT < 34 || (iP1 & 32) == 0) && !V().f8473b) {
                this.f17202X0 = Math.max(this.f17202X0, this.f17181N.f8133v);
            }
            if (zA) {
                ((InterfaceC1507q) AbstractC0879a.e(interfaceC1507q)).b(this.f17225u0, 0, this.f17181N.f8130s, j10, iP1);
            } else {
                ((InterfaceC1507q) AbstractC0879a.e(interfaceC1507q)).c(this.f17225u0, 0, ((ByteBuffer) AbstractC0879a.e(this.f17181N.f8131t)).limit(), j10, iP1);
            }
            M1();
            this.f17169G0 = true;
            this.f17166D0 = 0;
            this.f17188Q0.f8507c++;
            return true;
        } catch (K1.f.a e10) {
            r1(e10);
            E1(0);
            K0();
            return true;
        }
    }

    private void K0() {
        try {
            ((InterfaceC1507q) AbstractC0879a.i(this.f17207c0)).flush();
        } finally {
            J1();
        }
    }

    private void L1() {
        this.f17174J0 = -9223372036854775807L;
        this.f17176K0 = -9223372036854775807L;
        this.f17192S0 = -9223372036854775807L;
    }

    private boolean M0() {
        if (this.f17207c0 == null) {
            return false;
        }
        if (Y1()) {
            G1();
            return true;
        }
        if (V1()) {
            K0();
        } else {
            A1();
        }
        return false;
    }

    private void M1() {
        this.f17225u0 = -1;
        this.f17181N.f8131t = null;
    }

    private List N0(boolean z10) {
        C0739v c0739v = (C0739v) AbstractC0879a.e(this.f17193T);
        List listV0 = V0(this.f17173J, c0739v, z10);
        if (!listV0.isEmpty() || !z10) {
            return listV0;
        }
        List listV1 = V0(this.f17173J, c0739v, false);
        if (!listV1.isEmpty()) {
            AbstractC0899v.i("MediaCodecRenderer", "Drm session requires secure decoder for " + c0739v.f3357o + ", but no secure decoder available. Trying to proceed with " + listV1 + ".");
        }
        return listV1;
    }

    private void N1() {
        this.f17226v0 = -1;
        this.f17227w0 = null;
    }

    private void O1(InterfaceC1257m interfaceC1257m) {
        InterfaceC1257m.c(this.f17197V, interfaceC1257m);
        this.f17197V = interfaceC1257m;
    }

    private void P1(e eVar) {
        this.f17190R0 = eVar;
        long j10 = eVar.f17240c;
        if (j10 != -9223372036854775807L) {
            this.f17194T0 = true;
            w1(j10);
        }
    }

    private void S1(InterfaceC1257m interfaceC1257m) {
        InterfaceC1257m.c(this.f17199W, interfaceC1257m);
        this.f17199W = interfaceC1257m;
    }

    private boolean T1(long j10) {
        return this.f17204Z == -9223372036854775807L || U().e() - j10 < this.f17204Z;
    }

    protected static boolean c2(C0739v c0739v) {
        int i10 = c0739v.f3341P;
        return i10 == 0 || i10 == 2;
    }

    private boolean e1() {
        return this.f17226v0 >= 0;
    }

    private boolean e2(C0739v c0739v) throws C1851s {
        if (this.f17207c0 != null && this.f17168F0 != 3 && getState() != 0) {
            float fT0 = T0(this.f17206b0, (C0739v) AbstractC0879a.e(c0739v), a0());
            float f10 = this.f17211g0;
            if (f10 == fT0) {
                return true;
            }
            if (fT0 == -1.0f) {
                E0();
                return false;
            }
            if (f10 == -1.0f && fT0 <= this.f17177L) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fT0);
            ((InterfaceC1507q) AbstractC0879a.e(this.f17207c0)).d(bundle);
            this.f17211g0 = fT0;
        }
        return true;
    }

    private void f2() throws C1851s {
        K1.b bVarG = ((InterfaceC1257m) AbstractC0879a.e(this.f17199W)).g();
        if (bVarG instanceof Q1.B) {
            try {
                ((MediaCrypto) AbstractC0879a.e(this.f17203Y)).setMediaDrmSession(((Q1.B) bVarG).f13496b);
            } catch (MediaCryptoException e10) {
                throw S(e10, this.f17193T, 6006);
            }
        }
        O1(this.f17199W);
        this.f17167E0 = 0;
        this.f17168F0 = 0;
    }

    private boolean g1() {
        if (!this.f17185P.I()) {
            return true;
        }
        long jY = Y();
        return m1(jY, this.f17185P.G()) == m1(jY, this.f17183O.f8133v);
    }

    private void h1(C0739v c0739v) {
        C0();
        String str = c0739v.f3357o;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f17185P.J(32);
        } else {
            this.f17185P.J(1);
        }
        this.f17230z0 = true;
    }

    private void i1(t tVar, MediaCrypto mediaCrypto) {
        this.f17214j0 = tVar;
        C0739v c0739v = (C0739v) AbstractC0879a.e(this.f17193T);
        String str = tVar.f17325a;
        int i10 = Build.VERSION.SDK_INT;
        float fT0 = T0(this.f17206b0, c0739v, a0());
        if (fT0 <= this.f17177L) {
            fT0 = -1.0f;
        }
        long jE = U().e();
        InterfaceC1507q.a aVarY0 = Y0(tVar, c0739v, mediaCrypto, fT0);
        if (i10 >= 31) {
            b.a(aVarY0, Z());
        }
        try {
            G1.N.a("createCodec:" + str);
            InterfaceC1507q interfaceC1507qB = this.f17171I.b(aVarY0);
            this.f17207c0 = interfaceC1507qB;
            this.f17223s0 = interfaceC1507qB.h(new d());
            G1.N.b();
            long jE2 = U().e();
            if (!tVar.p(c0739v)) {
                AbstractC0899v.i("MediaCodecRenderer", Y.J("Format exceeds selected codec's capabilities [%s, %s]", C0739v.l(c0739v), str));
            }
            this.f17211g0 = fT0;
            this.f17208d0 = c0739v;
            this.f17215k0 = w0(str);
            this.f17216l0 = A0(str);
            this.f17217m0 = x0(str);
            this.f17218n0 = y0(str);
            this.f17221q0 = z0(tVar) || S0();
            if (((InterfaceC1507q) AbstractC0879a.e(this.f17207c0)).k()) {
                this.f17165C0 = true;
                this.f17166D0 = 1;
                this.f17219o0 = this.f17215k0 != 0;
            }
            if (getState() == 2) {
                this.f17224t0 = U().e() + 1000;
            }
            this.f17188Q0.f8505a++;
            s1(str, aVarY0, jE2, jE2 - jE);
        } catch (Throwable th) {
            G1.N.b();
            throw th;
        }
    }

    private boolean j1() throws C1851s {
        AbstractC0879a.g(this.f17203Y == null);
        InterfaceC1257m interfaceC1257m = this.f17197V;
        K1.b bVarG = interfaceC1257m.g();
        if (Q1.B.f13494d && (bVarG instanceof Q1.B)) {
            int state = interfaceC1257m.getState();
            if (state == 1) {
                InterfaceC1257m.a aVar = (InterfaceC1257m.a) AbstractC0879a.e(interfaceC1257m.f());
                throw S(aVar, this.f17193T, aVar.f13600q);
            }
            if (state != 4) {
                return false;
            }
        }
        if (bVarG == null) {
            return interfaceC1257m.f() != null;
        }
        if (bVarG instanceof Q1.B) {
            Q1.B b10 = (Q1.B) bVarG;
            try {
                this.f17203Y = new MediaCrypto(b10.f13495a, b10.f13496b);
            } catch (MediaCryptoException e10) {
                throw S(e10, this.f17193T, 6006);
            }
        }
        return true;
    }

    private boolean m1(long j10, long j11) {
        if (j11 >= j10) {
            return false;
        }
        C0739v c0739v = this.f17195U;
        return (c0739v != null && Objects.equals(c0739v.f3357o, "audio/opus") && p102h2.H.g(j10, j11)) ? false : true;
    }

    private static boolean n1(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private void p1(MediaCrypto mediaCrypto, boolean z10) throws c {
        C0739v c0739v = (C0739v) AbstractC0879a.e(this.f17193T);
        if (this.f17212h0 == null) {
            try {
                List listN0 = N0(z10);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.f17212h0 = arrayDeque;
                if (this.f17175K) {
                    arrayDeque.addAll(listN0);
                } else if (!listN0.isEmpty()) {
                    this.f17212h0.add((t) listN0.get(0));
                }
                this.f17213i0 = null;
            } catch (N.c e10) {
                throw new c(c0739v, e10, z10, -49998);
            }
        }
        if (this.f17212h0.isEmpty()) {
            throw new c(c0739v, (Throwable) null, z10, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) AbstractC0879a.e(this.f17212h0);
        while (this.f17207c0 == null) {
            t tVar = (t) AbstractC0879a.e((t) arrayDeque2.peekFirst());
            if (!q1(c0739v) || !W1(tVar)) {
                return;
            }
            try {
                i1(tVar, mediaCrypto);
            } catch (Exception e11) {
                AbstractC0899v.j("MediaCodecRenderer", "Failed to initialize decoder: " + tVar, e11);
                arrayDeque2.removeFirst();
                c cVar = new c(c0739v, e11, z10, tVar);
                r1(cVar);
                if (this.f17213i0 == null) {
                    this.f17213i0 = cVar;
                } else {
                    this.f17213i0 = this.f17213i0.c(cVar);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f17213i0;
                }
            }
        }
        this.f17212h0 = null;
    }

    private void t0() throws C1851s {
        AbstractC0879a.g(!this.f17178L0);
        L1.F fW = W();
        this.f17183O.l();
        do {
            this.f17183O.l();
            int iP0 = p0(fW, this.f17183O, 0);
            if (iP0 == -5) {
                u1(fW);
                return;
            }
            if (iP0 == -4) {
                if (!this.f17183O.o()) {
                    this.f17174J0 = Math.max(this.f17174J0, this.f17183O.f8133v);
                    if (j() || this.f17181N.r()) {
                        this.f17176K0 = this.f17174J0;
                    }
                    if (this.f17182N0) {
                        C0739v c0739v = (C0739v) AbstractC0879a.e(this.f17193T);
                        this.f17195U = c0739v;
                        if (Objects.equals(c0739v.f3357o, "audio/opus") && !this.f17195U.f3360r.isEmpty()) {
                            this.f17195U = this.f17195U.b().d0(p102h2.H.f((byte[]) this.f17195U.f3360r.get(0))).P();
                        }
                        v1(this.f17195U, null);
                        this.f17182N0 = false;
                    }
                    this.f17183O.z();
                    C0739v c0739v2 = this.f17195U;
                    if (c0739v2 != null && Objects.equals(c0739v2.f3357o, "audio/opus")) {
                        if (this.f17183O.n()) {
                            K1.f fVar = this.f17183O;
                            fVar.f8129r = this.f17195U;
                            d1(fVar);
                        }
                        if (p102h2.H.g(Y(), this.f17183O.f8133v)) {
                            this.f17191S.a(this.f17183O, this.f17195U.f3360r);
                        }
                    }
                    if (!g1()) {
                        break;
                    }
                } else {
                    this.f17178L0 = true;
                    this.f17176K0 = this.f17174J0;
                    return;
                }
            } else {
                if (iP0 != -3) {
                    throw new IllegalStateException();
                }
                if (j()) {
                    this.f17176K0 = this.f17174J0;
                    return;
                }
                return;
            }
        } while (this.f17185P.D(this.f17183O));
        this.f17163A0 = true;
    }

    private boolean u0(long j10, long j11) throws C1851s {
        boolean z10;
        AbstractC0879a.g(!this.f17180M0);
        if (this.f17185P.I()) {
            C1499i c1499i = this.f17185P;
            z10 = false;
            if (!C1(j10, j11, null, c1499i.f8131t, this.f17226v0, 0, c1499i.H(), this.f17185P.F(), m1(Y(), this.f17185P.G()), this.f17185P.o(), (C0739v) AbstractC0879a.e(this.f17195U))) {
                return false;
            }
            x1(this.f17185P.G());
            this.f17185P.l();
        } else {
            z10 = false;
        }
        if (this.f17178L0) {
            this.f17180M0 = true;
            return z10;
        }
        if (this.f17163A0) {
            AbstractC0879a.g(this.f17185P.D(this.f17183O));
            this.f17163A0 = z10;
        }
        if (this.f17164B0) {
            if (this.f17185P.I()) {
                return true;
            }
            C0();
            this.f17164B0 = z10;
            o1();
            if (!this.f17230z0) {
                return z10;
            }
        }
        t0();
        if (this.f17185P.I()) {
            this.f17185P.z();
        }
        if (this.f17185P.I() || this.f17178L0 || this.f17164B0) {
            return true;
        }
        return z10;
    }

    private int w0(String str) {
        if (Build.VERSION.SDK_INT > 25 || !"OMX.Exynos.avc.dec.secure".equals(str)) {
            return 0;
        }
        String str2 = Build.MODEL;
        return (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) ? 2 : 0;
    }

    private static boolean x0(String str) {
        return false;
    }

    private static boolean y0(String str) {
        return false;
    }

    private static boolean z0(t tVar) {
        String str = tVar.f17325a;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) {
            return true;
        }
        if (i10 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && tVar.f17331g;
        }
        return true;
    }

    protected s B0(Throwable th, t tVar) {
        return new s(th, tVar);
    }

    @Override // androidx.media3.exoplayer.N0
    public final long C(long j10, long j11) {
        return W0(j10, j11, this.f17223s0);
    }

    protected abstract boolean C1(long j10, long j11, InterfaceC1507q interfaceC1507q, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C0739v c0739v);

    /* JADX WARN: Multi-variable type inference failed */
    protected void G1() {
        try {
            InterfaceC1507q interfaceC1507q = this.f17207c0;
            if (interfaceC1507q != null) {
                interfaceC1507q.a();
                this.f17188Q0.f8506b++;
                t1(((t) AbstractC0879a.e(this.f17214j0)).f17325a);
            }
            this.f17207c0 = null;
            try {
                MediaCrypto mediaCrypto = this.f17203Y;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f17203Y = null;
                O1(null);
                K1();
            }
        } catch (Throwable th) {
            this.f17207c0 = null;
            try {
                MediaCrypto mediaCrypto2 = this.f17203Y;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f17203Y = null;
                O1(null);
                K1();
            }
        }
    }

    protected abstract void H1();

    public void I0() {
        this.f17196U0 = true;
    }

    @Override // androidx.media3.exoplayer.N0
    public void J(float f10, float f11) throws C1851s {
        this.f17205a0 = f10;
        this.f17206b0 = f11;
        e2(this.f17208d0);
    }

    protected void J1() {
        M1();
        N1();
        L1();
        this.f17224t0 = -9223372036854775807L;
        this.f17170H0 = false;
        this.f17222r0 = -9223372036854775807L;
        this.f17169G0 = false;
        this.f17219o0 = false;
        this.f17220p0 = false;
        this.f17228x0 = false;
        this.f17229y0 = false;
        this.f17167E0 = 0;
        this.f17168F0 = 0;
        this.f17166D0 = this.f17165C0 ? 1 : 0;
        this.f17198V0 = false;
        this.f17200W0 = -9223372036854775807L;
        this.f17202X0 = -9223372036854775807L;
    }

    protected void K1() {
        J1();
        this.f17186P0 = null;
        this.f17212h0 = null;
        this.f17214j0 = null;
        this.f17208d0 = null;
        this.f17209e0 = null;
        this.f17210f0 = false;
        this.f17172I0 = false;
        this.f17211g0 = -1.0f;
        this.f17215k0 = 0;
        this.f17216l0 = false;
        this.f17217m0 = false;
        this.f17218n0 = false;
        this.f17221q0 = false;
        this.f17223s0 = false;
        this.f17165C0 = false;
        this.f17166D0 = 0;
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h, androidx.media3.exoplayer.O0
    public final int L() {
        return 8;
    }

    protected final boolean L0() throws C1851s {
        boolean zM0 = M0();
        if (zM0) {
            o1();
        }
        return zM0;
    }

    protected final InterfaceC1507q O0() {
        return this.f17207c0;
    }

    protected int P0(K1.f fVar) {
        return 0;
    }

    protected final t Q0() {
        return this.f17214j0;
    }

    protected final void Q1() {
        this.f17184O0 = true;
    }

    protected final C0739v R0() {
        return this.f17208d0;
    }

    protected final void R1(C1851s c1851s) {
        this.f17186P0 = c1851s;
    }

    protected boolean S0() {
        return false;
    }

    protected abstract float T0(float f10, C0739v c0739v, C0739v[] c0739vArr);

    protected final MediaFormat U0() {
        return this.f17209e0;
    }

    protected boolean U1(K1.f fVar) {
        if (!Z1(fVar)) {
            return false;
        }
        fVar.l();
        this.f17188Q0.f8508d++;
        return true;
    }

    protected abstract List V0(E e10, C0739v c0739v, boolean z10);

    protected boolean V1() {
        return true;
    }

    protected long W0(long j10, long j11, boolean z10) {
        return super.C(j10, j11);
    }

    protected boolean W1(t tVar) {
        return true;
    }

    protected long X0() {
        return this.f17176K0;
    }

    protected boolean X1() {
        return false;
    }

    protected abstract InterfaceC1507q.a Y0(t tVar, C0739v c0739v, MediaCrypto mediaCrypto, float f10);

    protected boolean Y1() {
        int i10 = this.f17168F0;
        if (i10 == 3 || ((this.f17216l0 && !this.f17172I0) || (this.f17217m0 && this.f17170H0))) {
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        AbstractC0879a.g(true);
        try {
            f2();
            return false;
        } catch (C1851s e10) {
            AbstractC0899v.j("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
            return true;
        }
    }

    protected final long Z0() {
        return this.f17190R0.f17240c;
    }

    protected boolean Z1(K1.f fVar) {
        return false;
    }

    protected final long a1() {
        return this.f17190R0.f17239b;
    }

    protected boolean a2(C0739v c0739v) {
        return false;
    }

    @Override // androidx.media3.exoplayer.O0
    public final int b(C0739v c0739v) throws C1851s {
        try {
            return b2(this.f17173J, c0739v);
        } catch (N.c e10) {
            throw S(e10, c0739v, 4002);
        }
    }

    protected float b1() {
        return this.f17205a0;
    }

    protected abstract int b2(E e10, C0739v c0739v);

    @Override // androidx.media3.exoplayer.N0
    public boolean c() {
        return this.f17180M0;
    }

    protected final N0.a c1() {
        return this.f17201X;
    }

    protected abstract void d1(K1.f fVar);

    protected final boolean d2() {
        return e2(this.f17208d0);
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void e0() {
        this.f17193T = null;
        P1(e.f17237e);
        this.f17189R.clear();
        if (this.f17230z0) {
            C0();
        } else {
            M0();
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void f0(boolean z10, boolean z11) {
        this.f17188Q0 = new C0965b();
    }

    protected boolean f1() {
        return this.f17198V0;
    }

    @Override // androidx.media3.exoplayer.N0
    public boolean g() {
        if (this.f17193T == null) {
            return false;
        }
        if (d0() || e1()) {
            return true;
        }
        return this.f17224t0 != -9223372036854775807L && U().e() < this.f17224t0;
    }

    protected final void g2(long j10) {
        C0739v c0739v = (C0739v) this.f17190R0.f17241d.j(j10);
        if (c0739v == null && this.f17194T0 && this.f17209e0 != null) {
            c0739v = (C0739v) this.f17190R0.f17241d.i();
        }
        if (c0739v != null) {
            this.f17195U = c0739v;
        } else if (!this.f17210f0 || this.f17195U == null) {
            return;
        }
        v1((C0739v) AbstractC0879a.e(this.f17195U), this.f17209e0);
        this.f17210f0 = false;
        this.f17194T0 = false;
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void h0(long j10, boolean z10) throws C1851s {
        this.f17178L0 = false;
        this.f17180M0 = false;
        this.f17184O0 = false;
        if (this.f17230z0) {
            I1();
        } else {
            L0();
        }
        if (this.f17190R0.f17241d.l() > 0) {
            this.f17182N0 = true;
        }
        this.f17190R0.f17241d.c();
        this.f17189R.clear();
    }

    @Override // androidx.media3.exoplayer.N0
    public void i(long j10, long j11) throws C1851s {
        boolean z10 = false;
        if (this.f17184O0) {
            this.f17184O0 = false;
            B1();
        }
        C1851s c1851s = this.f17186P0;
        if (c1851s != null) {
            this.f17186P0 = null;
            throw c1851s;
        }
        try {
            if (this.f17180M0) {
                H1();
                return;
            }
            if (this.f17193T != null || E1(2)) {
                o1();
                if (this.f17230z0) {
                    G1.N.a("bypassRender");
                    while (u0(j10, j11)) {
                    }
                    G1.N.b();
                } else if (this.f17207c0 != null) {
                    long jE = U().e();
                    G1.N.a("drainAndFeed");
                    while (G0(j10, j11) && T1(jE)) {
                    }
                    while (J0() && T1(jE)) {
                    }
                    G1.N.b();
                } else {
                    this.f17188Q0.f8508d += r0(j10);
                    E1(1);
                }
                this.f17188Q0.c();
            }
        } catch (MediaCodec.CryptoException e10) {
            throw S(e10, this.f17193T, Y.e0(e10.getErrorCode()));
        } catch (IllegalStateException e11) {
            if (!n1(e11)) {
                throw e11;
            }
            r1(e11);
            if ((e11 instanceof MediaCodec.CodecException) && ((MediaCodec.CodecException) e11).isRecoverable()) {
                z10 = true;
            }
            if (z10) {
                G1();
            }
            s sVarB0 = B0(e11, Q0());
            throw T(sVarB0, this.f17193T, z10, sVarB0.f17324s == 1101 ? 4006 : 4003);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void k0() {
        try {
            C0();
            G1();
        } finally {
            S1(null);
        }
    }

    protected final boolean k1() {
        return this.f17230z0;
    }

    protected final boolean l1(C0739v c0739v) {
        return this.f17199W == null && a2(c0739v);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // androidx.media3.exoplayer.AbstractC1830h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void n0(D1.C0739v[] r12, long r13, long r15, Z1.D.b r17) {
        /*
            r11 = this;
            U1.A$e r12 = r11.f17190R0
            long r0 = r12.f17240c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 != 0) goto L24
            U1.A$e r4 = new U1.A$e
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.P1(r4)
            boolean r12 = r11.f17196U0
            if (r12 == 0) goto L56
            r11.y1()
            return
        L24:
            java.util.ArrayDeque r12 = r11.f17189R
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L57
            long r0 = r11.f17174J0
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 == 0) goto L3c
            long r4 = r11.f17192S0
            int r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r12 == 0) goto L57
            int r12 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r12 < 0) goto L57
        L3c:
            U1.A$e r4 = new U1.A$e
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.P1(r4)
            U1.A$e r12 = r11.f17190R0
            long r12 = r12.f17240c
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L56
            r11.y1()
        L56:
            return
        L57:
            java.util.ArrayDeque r12 = r11.f17189R
            U1.A$e r0 = new U1.A$e
            long r1 = r11.f17174J0
            r3 = r13
            r5 = r15
            r0.<init>(r1, r3, r5)
            r12.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: U1.A.n0(D1.v[], long, long, Z1.D$b):void");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    protected final void o1() throws C1851s {
        C0739v c0739v;
        boolean z10;
        if (this.f17207c0 != null || this.f17230z0 || (c0739v = this.f17193T) == null) {
            return;
        }
        if (l1(c0739v)) {
            h1(c0739v);
            return;
        }
        O1(this.f17199W);
        if (this.f17197V == null || j1()) {
            try {
                InterfaceC1257m interfaceC1257m = this.f17197V;
                if (interfaceC1257m == null || !(interfaceC1257m.getState() == 3 || this.f17197V.getState() == 4)) {
                    z10 = false;
                } else if (this.f17197V.i((String) AbstractC0879a.i(c0739v.f3357o))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                p1(this.f17203Y, z10);
            } catch (c e10) {
                throw S(e10, c0739v, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.f17203Y;
        if (mediaCrypto == null || this.f17207c0 != null) {
            return;
        }
        mediaCrypto.release();
        this.f17203Y = null;
    }

    protected boolean q1(C0739v c0739v) {
        return true;
    }

    protected abstract void r1(Exception exc);

    protected abstract void s1(String str, InterfaceC1507q.a aVar, long j10, long j11);

    protected abstract void t1(String str);

    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    protected C0966c u1(L1.F f10) throws C1851s {
        int i10;
        boolean z10 = true;
        this.f17182N0 = true;
        C0739v c0739vP = (C0739v) AbstractC0879a.e(f10.f8466b);
        String str = c0739vP.f3357o;
        if (str == null) {
            throw S(new IllegalArgumentException("Sample MIME type is null."), c0739vP, 4005);
        }
        if ((Objects.equals(str, "video/av01") || Objects.equals(c0739vP.f3357o, "video/x-vnd.on2.vp9")) && !c0739vP.f3360r.isEmpty()) {
            c0739vP = c0739vP.b().k0(null).P();
        }
        C0739v c0739v = c0739vP;
        S1(f10.f8465a);
        this.f17193T = c0739v;
        if (this.f17230z0) {
            this.f17164B0 = true;
            return null;
        }
        InterfaceC1507q interfaceC1507q = this.f17207c0;
        if (interfaceC1507q == null) {
            this.f17212h0 = null;
            o1();
            return null;
        }
        t tVar = (t) AbstractC0879a.e(this.f17214j0);
        C0739v c0739v2 = (C0739v) AbstractC0879a.e(this.f17208d0);
        if (H0(tVar, c0739v, this.f17197V, this.f17199W)) {
            E0();
            return new C0966c(tVar.f17325a, c0739v2, c0739v, 0, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        }
        boolean z11 = this.f17199W != this.f17197V;
        AbstractC0879a.g(true);
        C0966c c0966cV0 = v0(tVar, c0739v2, c0739v);
        int i11 = c0966cV0.f8520d;
        if (i11 != 0) {
            i10 = 16;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (e2(c0739v)) {
                        this.f17208d0 = c0739v;
                        if (z11 && !F0()) {
                            i10 = 2;
                        }
                    }
                } else if (e2(c0739v)) {
                    this.f17165C0 = true;
                    this.f17166D0 = 1;
                    int i12 = this.f17215k0;
                    if (i12 != 2 && (i12 != 1 || c0739v.f3364v != c0739v2.f3364v || c0739v.f3365w != c0739v2.f3365w)) {
                        z10 = false;
                    }
                    this.f17219o0 = z10;
                    this.f17208d0 = c0739v;
                    if (z11 && !F0()) {
                        i10 = 2;
                    }
                }
            } else if (e2(c0739v)) {
                this.f17208d0 = c0739v;
                if (!z11 ? !D0() : !F0()) {
                    i10 = 2;
                }
            }
            return (c0966cV0.f8520d != 0 || (this.f17207c0 == interfaceC1507q && this.f17168F0 != 3)) ? c0966cV0 : new C0966c(tVar.f17325a, c0739v2, c0739v, 0, i10);
        }
        E0();
        i10 = 0;
        if (c0966cV0.f8520d != 0) {
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h, androidx.media3.exoplayer.L0.b
    public void v(int i10, Object obj) {
        if (i10 == 11) {
            this.f17201X = (N0.a) AbstractC0879a.e((N0.a) obj);
        } else {
            super.v(i10, obj);
        }
    }

    protected abstract C0966c v0(t tVar, C0739v c0739v, C0739v c0739v2);

    protected abstract void v1(C0739v c0739v, MediaFormat mediaFormat);

    protected void x1(long j10) {
        this.f17192S0 = j10;
        while (!this.f17189R.isEmpty() && j10 >= ((e) this.f17189R.peek()).f17238a) {
            P1((e) AbstractC0879a.e((e) this.f17189R.poll()));
            y1();
        }
    }

    public static class c extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final String f17231q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final boolean f17232r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final t f17233s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final String f17234t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final c f17235u;

        public c(C0739v c0739v, Throwable th, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + c0739v, th, c0739v.f3357o, z10, null, b(i10), null);
        }

        private static String b(int i10) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public c c(c cVar) {
            return new c(getMessage(), getCause(), this.f17231q, this.f17232r, this.f17233s, this.f17234t, cVar);
        }

        public c(C0739v c0739v, Throwable th, boolean z10, t tVar) {
            this("Decoder init failed: " + tVar.f17325a + ", " + c0739v, th, c0739v.f3357o, z10, tVar, th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null, null);
        }

        private c(String str, Throwable th, String str2, boolean z10, t tVar, String str3, c cVar) {
            super(str, th);
            this.f17231q = str2;
            this.f17232r = z10;
            this.f17233s = tVar;
            this.f17234t = str3;
            this.f17235u = cVar;
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void l0() {
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void m0() {
    }

    protected void y1() {
    }

    protected void w1(long j10) {
    }

    protected void z1(K1.f fVar) {
    }
}
