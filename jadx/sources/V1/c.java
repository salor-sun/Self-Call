package V1;

import D1.C0739v;
import D1.H;
import G1.AbstractC0879a;
import G1.Y;
import L1.F;
import Z1.D;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.AbstractC1830h;
import androidx.media3.exoplayer.O0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC1830h implements Handler.Callback {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final a f17592I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final b f17593J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Handler f17594K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final p228q2.b f17595L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final boolean f17596M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private p228q2.a f17597N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f17598O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f17599P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f17600Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private H f17601R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private long f17602S;

    public c(b bVar, Looper looper) {
        this(bVar, looper, a.f17591a);
    }

    private void s0(H h10, List list) {
        for (int i10 = 0; i10 < h10.e(); i10++) {
            C0739v c0739vA = h10.d(i10).a();
            if (c0739vA == null || !this.f17592I.b(c0739vA)) {
                list.add(h10.d(i10));
            } else {
                p228q2.a aVarA = this.f17592I.a(c0739vA);
                byte[] bArr = (byte[]) AbstractC0879a.e(h10.d(i10).c());
                this.f17595L.l();
                this.f17595L.y(bArr.length);
                ((ByteBuffer) Y.l(this.f17595L.f8131t)).put(bArr);
                this.f17595L.z();
                H hA = aVarA.a(this.f17595L);
                if (hA != null) {
                    s0(hA, list);
                }
            }
        }
    }

    private long t0(long j10) {
        AbstractC0879a.g(j10 != -9223372036854775807L);
        AbstractC0879a.g(this.f17602S != -9223372036854775807L);
        return j10 - this.f17602S;
    }

    private void u0(H h10) {
        Handler handler = this.f17594K;
        if (handler != null) {
            handler.obtainMessage(1, h10).sendToTarget();
        } else {
            v0(h10);
        }
    }

    private void v0(H h10) {
        this.f17593J.z(h10);
    }

    private boolean w0(long j10) {
        boolean z10;
        H h10 = this.f17601R;
        if (h10 == null || (!this.f17596M && h10.f2921b > t0(j10))) {
            z10 = false;
        } else {
            u0(this.f17601R);
            this.f17601R = null;
            z10 = true;
        }
        if (this.f17598O && this.f17601R == null) {
            this.f17599P = true;
        }
        return z10;
    }

    private void x0() {
        if (this.f17598O || this.f17601R != null) {
            return;
        }
        this.f17595L.l();
        F fW = W();
        int iP0 = p0(fW, this.f17595L, 0);
        if (iP0 != -4) {
            if (iP0 == -5) {
                this.f17600Q = ((C0739v) AbstractC0879a.e(fW.f8466b)).f3362t;
                return;
            }
            return;
        }
        if (this.f17595L.o()) {
            this.f17598O = true;
            return;
        }
        if (this.f17595L.f8133v >= Y()) {
            p228q2.b bVar = this.f17595L;
            bVar.f41896z = this.f17600Q;
            bVar.z();
            H hA = ((p228q2.a) Y.l(this.f17597N)).a(this.f17595L);
            if (hA != null) {
                ArrayList arrayList = new ArrayList(hA.e());
                s0(hA, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f17601R = new H(t0(this.f17595L.f8133v), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.O0
    public int b(C0739v c0739v) {
        if (this.f17592I.b(c0739v)) {
            return O0.t(c0739v.f3341P == 0 ? 4 : 2);
        }
        return O0.t(0);
    }

    @Override // androidx.media3.exoplayer.N0
    public boolean c() {
        return this.f17599P;
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void e0() {
        this.f17601R = null;
        this.f17597N = null;
        this.f17602S = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.N0
    public boolean g() {
        return true;
    }

    @Override // androidx.media3.exoplayer.N0, androidx.media3.exoplayer.O0
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void h0(long j10, boolean z10) {
        this.f17601R = null;
        this.f17598O = false;
        this.f17599P = false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        v0((H) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.N0
    public void i(long j10, long j11) {
        boolean zW0 = true;
        while (zW0) {
            x0();
            zW0 = w0(j10);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void n0(C0739v[] c0739vArr, long j10, long j11, D.b bVar) {
        this.f17597N = this.f17592I.a(c0739vArr[0]);
        H h10 = this.f17601R;
        if (h10 != null) {
            this.f17601R = h10.c((h10.f2921b + this.f17602S) - j11);
        }
        this.f17602S = j11;
    }

    public c(b bVar, Looper looper, a aVar) {
        this(bVar, looper, aVar, false);
    }

    public c(b bVar, Looper looper, a aVar, boolean z10) {
        super(5);
        this.f17593J = (b) AbstractC0879a.e(bVar);
        this.f17594K = looper == null ? null : Y.B(looper, this);
        this.f17592I = (a) AbstractC0879a.e(aVar);
        this.f17596M = z10;
        this.f17595L = new p228q2.b();
        this.f17602S = -9223372036854775807L;
    }
}
