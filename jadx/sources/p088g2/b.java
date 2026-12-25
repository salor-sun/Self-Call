package p088g2;

import D1.C0739v;
import G1.H;
import G1.Y;
import K1.f;
import androidx.media3.exoplayer.AbstractC1830h;
import androidx.media3.exoplayer.O0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC1830h {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final f f35663I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final H f35664J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private a f35665K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f35666L;

    public b() {
        super(6);
        this.f35663I = new f(1);
        this.f35664J = new H();
    }

    private float[] s0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f35664J.Z(byteBuffer.array(), byteBuffer.limit());
        this.f35664J.b0(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.f35664J.z());
        }
        return fArr;
    }

    private void t0() {
        a aVar = this.f35665K;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // androidx.media3.exoplayer.O0
    public int b(C0739v c0739v) {
        return "application/x-camera-motion".equals(c0739v.f3357o) ? O0.t(4) : O0.t(0);
    }

    @Override // androidx.media3.exoplayer.N0
    public boolean c() {
        return j();
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void e0() {
        t0();
    }

    @Override // androidx.media3.exoplayer.N0
    public boolean g() {
        return true;
    }

    @Override // androidx.media3.exoplayer.N0, androidx.media3.exoplayer.O0
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h
    protected void h0(long j10, boolean z10) {
        this.f35666L = Long.MIN_VALUE;
        t0();
    }

    @Override // androidx.media3.exoplayer.N0
    public void i(long j10, long j11) {
        while (!j() && this.f35666L < 100000 + j10) {
            this.f35663I.l();
            if (p0(W(), this.f35663I, 0) != -4 || this.f35663I.o()) {
                return;
            }
            long j12 = this.f35663I.f8133v;
            this.f35666L = j12;
            boolean z10 = j12 < Y();
            if (this.f35665K != null && !z10) {
                this.f35663I.z();
                float[] fArrS0 = s0((ByteBuffer) Y.l(this.f35663I.f8131t));
                if (fArrS0 != null) {
                    ((a) Y.l(this.f35665K)).b(this.f35666L - b0(), fArrS0);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1830h, androidx.media3.exoplayer.L0.b
    public void v(int i10, Object obj) {
        if (i10 == 8) {
            this.f35665K = (a) obj;
        } else {
            super.v(i10, obj);
        }
    }
}
