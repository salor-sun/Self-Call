package p017b2;

import D1.C0739v;
import D1.I;
import E2.a;
import E2.d;
import E2.j;
import E2.k;
import E2.l;
import E2.o;
import E2.p;
import F1.e;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.Y;
import K1.f;
import L1.F;
import Z1.D;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.AbstractC1830h;
import androidx.media3.exoplayer.O0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractC1830h implements Handler.Callback {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final a f26481I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final f f26482J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private a f26483K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final g f26484L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f26485M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f26486N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private k f26487O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private o f26488P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private p f26489Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private p f26490R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f26491S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final Handler f26492T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final h f26493U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final F f26494V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f26495W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f26496X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private C0739v f26497Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private long f26498Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private long f26499a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f26500b0;

    public i(h hVar, Looper looper) {
        this(hVar, looper, g.f26479a);
    }

    private void A0(e eVar) {
        this.f26493U.n(eVar.f5051a);
        this.f26493U.m(eVar);
    }

    private static boolean B0(C0739v c0739v) {
        return Objects.equals(c0739v.f3357o, "application/x-media3-cues");
    }

    private boolean C0(long j10) {
        if (this.f26495W || p0(this.f26494V, this.f26482J, 0) != -4) {
            return false;
        }
        if (this.f26482J.o()) {
            this.f26495W = true;
            return false;
        }
        this.f26482J.z();
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC0879a.e(this.f26482J.f8131t);
        d dVarA = this.f26481I.a(this.f26482J.f8133v, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f26482J.l();
        return this.f26483K.b(dVarA, j10);
    }

    private void D0() {
        this.f26488P = null;
        this.f26491S = -1;
        p pVar = this.f26489Q;
        if (pVar != null) {
            pVar.x();
            this.f26489Q = null;
        }
        p pVar2 = this.f26490R;
        if (pVar2 != null) {
            pVar2.x();
            this.f26490R = null;
        }
    }

    private void E0() {
        D0();
        ((k) AbstractC0879a.e(this.f26487O)).a();
        this.f26487O = null;
        this.f26486N = 0;
    }

    private void F0(long j10) {
        boolean zC0 = C0(j10);
        long jD = this.f26483K.d(this.f26498Z);
        if (jD == Long.MIN_VALUE && this.f26495W && !zC0) {
            this.f26496X = true;
        }
        if (jD != Long.MIN_VALUE && jD <= j10) {
            zC0 = true;
        }
        if (zC0) {
            AbstractC1937u abstractC1937uA = this.f26483K.a(j10);
            long jC = this.f26483K.c(j10);
            J0(new e(abstractC1937uA, w0(jC)));
            this.f26483K.e(jC);
        }
        this.f26498Z = j10;
    }

    private void G0(long j10) {
        boolean z10;
        this.f26498Z = j10;
        if (this.f26490R == null) {
            ((k) AbstractC0879a.e(this.f26487O)).c(j10);
            try {
                this.f26490R = (p) ((k) AbstractC0879a.e(this.f26487O)).b();
            } catch (l e10) {
                x0(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f26489Q != null) {
            long jV0 = v0();
            z10 = false;
            while (jV0 <= j10) {
                this.f26491S++;
                jV0 = v0();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        p pVar = this.f26490R;
        if (pVar != null) {
            if (pVar.o()) {
                if (!z10 && v0() == Long.MAX_VALUE) {
                    if (this.f26486N == 2) {
                        H0();
                    } else {
                        D0();
                        this.f26496X = true;
                    }
                }
            } else if (pVar.f8139r <= j10) {
                p pVar2 = this.f26489Q;
                if (pVar2 != null) {
                    pVar2.x();
                }
                this.f26491S = pVar.a(j10);
                this.f26489Q = pVar;
                this.f26490R = null;
                z10 = true;
            }
        }
        if (z10) {
            AbstractC0879a.e(this.f26489Q);
            J0(new e(this.f26489Q.f(j10), w0(u0(j10))));
        }
        if (this.f26486N == 2) {
            return;
        }
        while (!this.f26495W) {
            try {
                o oVar = this.f26488P;
                if (oVar == null) {
                    oVar = (o) ((k) AbstractC0879a.e(this.f26487O)).g();
                    if (oVar == null) {
                        return;
                    } else {
                        this.f26488P = oVar;
                    }
                }
                if (this.f26486N == 1) {
                    oVar.w(4);
                    ((k) AbstractC0879a.e(this.f26487O)).d(oVar);
                    this.f26488P = null;
                    this.f26486N = 2;
                    return;
                }
                int iP0 = p0(this.f26494V, oVar, 0);
                if (iP0 == -4) {
                    if (oVar.o()) {
                        this.f26495W = true;
                        this.f26485M = false;
                    } else {
                        C0739v c0739v = this.f26494V.f8466b;
                        if (c0739v == null) {
                            return;
                        }
                        oVar.f4532z = c0739v.f3362t;
                        oVar.z();
                        this.f26485M &= !oVar.q();
                    }
                    if (!this.f26485M) {
                        ((k) AbstractC0879a.e(this.f26487O)).d(oVar);
                        this.f26488P = null;
                    }
                } else if (iP0 == -3) {
                    return;
                }
            } catch (l e11) {
                x0(e11);
                return;
            }
        }
    }

    private void H0() {
        E0();
        z0();
    }

    private void J0(e eVar) {
        Handler handler = this.f26492T;
        if (handler != null) {
            handler.obtainMessage(1, eVar).sendToTarget();
        } else {
            A0(eVar);
        }
    }

    private void s0() {
        AbstractC0879a.h(this.f26500b0 || Objects.equals(this.f26497Y.f3357o, "application/cea-608") || Objects.equals(this.f26497Y.f3357o, "application/x-mp4-cea-608") || Objects.equals(this.f26497Y.f3357o, "application/cea-708"), "Legacy decoding is disabled, can't handle " + this.f26497Y.f3357o + " samples (expected application/x-media3-cues).");
    }

    private void t0() {
        J0(new e(AbstractC1937u.F(), w0(this.f26498Z)));
    }

    private long u0(long j10) {
        int iA = this.f26489Q.a(j10);
        if (iA == 0 || this.f26489Q.h() == 0) {
            return this.f26489Q.f8139r;
        }
        if (iA != -1) {
            return this.f26489Q.g(iA - 1);
        }
        p pVar = this.f26489Q;
        return pVar.g(pVar.h() - 1);
    }

    private long v0() {
        if (this.f26491S == -1) {
            return Long.MAX_VALUE;
        }
        AbstractC0879a.e(this.f26489Q);
        if (this.f26491S >= this.f26489Q.h()) {
            return Long.MAX_VALUE;
        }
        return this.f26489Q.g(this.f26491S);
    }

    private long w0(long j10) {
        AbstractC0879a.g(j10 != -9223372036854775807L);
        return j10 - b0();
    }

    private void x0(l lVar) {
        AbstractC0899v.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f26497Y, lVar);
        t0();
        H0();
    }

    private static boolean y0(j jVar, long j10) {
        return jVar != null && jVar.h() > 0 && jVar.g(jVar.h() - 1) > j10;
    }

    private void z0() {
        this.f26485M = true;
        k kVarA = this.f26484L.a((C0739v) AbstractC0879a.e(this.f26497Y));
        this.f26487O = kVarA;
        kVarA.f(Y());
    }

    public void I0(long j10) {
        AbstractC0879a.g(z());
        this.f26499a0 = j10;
    }

    @Override // androidx.media3.exoplayer.O0
    public int b(C0739v c0739v) {
        if (B0(c0739v) || this.f26484L.b(c0739v)) {
            return O0.t(c0739v.f3341P == 0 ? 4 : 2);
        }
        return I.s(c0739v.f3357o) ? O0.t(1) : O0.t(0);
    }

    @Override // androidx.media3.exoplayer.N0
    public boolean c() {
        return this.f26496X;
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void e0() {
        this.f26497Y = null;
        this.f26499a0 = -9223372036854775807L;
        t0();
        this.f26498Z = -9223372036854775807L;
        if (this.f26487O != null) {
            E0();
        }
    }

    @Override // androidx.media3.exoplayer.N0
    public boolean g() {
        C0739v c0739v = this.f26497Y;
        if (c0739v == null) {
            return true;
        }
        if (!B0((C0739v) AbstractC0879a.e(c0739v))) {
            return !this.f26496X && (!this.f26495W || y0(this.f26489Q, this.f26498Z) || y0(this.f26490R, this.f26498Z) || this.f26488P == null);
        }
        if (((a) AbstractC0879a.e(this.f26483K)).d(this.f26498Z) != Long.MIN_VALUE) {
            return true;
        }
        try {
            w();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // androidx.media3.exoplayer.N0, androidx.media3.exoplayer.O0
    public String getName() {
        return "TextRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void h0(long j10, boolean z10) {
        this.f26498Z = j10;
        a aVar = this.f26483K;
        if (aVar != null) {
            aVar.clear();
        }
        t0();
        this.f26495W = false;
        this.f26496X = false;
        this.f26499a0 = -9223372036854775807L;
        C0739v c0739v = this.f26497Y;
        if (c0739v == null || B0(c0739v)) {
            return;
        }
        if (this.f26486N != 0) {
            H0();
            return;
        }
        D0();
        k kVar = (k) AbstractC0879a.e(this.f26487O);
        kVar.flush();
        kVar.f(Y());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        A0((e) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.N0
    public void i(long j10, long j11) {
        if (z()) {
            long j12 = this.f26499a0;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                D0();
                this.f26496X = true;
            }
        }
        if (this.f26496X) {
            return;
        }
        if (B0((C0739v) AbstractC0879a.e(this.f26497Y))) {
            AbstractC0879a.e(this.f26483K);
            F0(j10);
        } else {
            s0();
            G0(j10);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void n0(C0739v[] c0739vArr, long j10, long j11, D.b bVar) {
        C0739v c0739v = c0739vArr[0];
        this.f26497Y = c0739v;
        if (B0(c0739v)) {
            this.f26483K = this.f26497Y.f3338M == 1 ? new e() : new f();
            return;
        }
        s0();
        if (this.f26487O != null) {
            this.f26486N = 1;
        } else {
            z0();
        }
    }

    public i(h hVar, Looper looper, g gVar) {
        super(3);
        this.f26493U = (h) AbstractC0879a.e(hVar);
        this.f26492T = looper == null ? null : Y.B(looper, this);
        this.f26484L = gVar;
        this.f26481I = new a();
        this.f26482J = new f(1);
        this.f26494V = new F();
        this.f26499a0 = -9223372036854775807L;
        this.f26498Z = -9223372036854775807L;
        this.f26500b0 = false;
    }
}
