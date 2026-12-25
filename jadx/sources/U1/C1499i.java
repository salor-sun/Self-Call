package U1;

import G1.AbstractC0879a;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: U1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1499i extends K1.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f17302A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f17303B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f17304z;

    public C1499i() {
        super(2);
        this.f17303B = 32;
    }

    private boolean E(K1.f fVar) {
        ByteBuffer byteBuffer;
        if (!I()) {
            return true;
        }
        if (this.f17302A >= this.f17303B) {
            return false;
        }
        ByteBuffer byteBuffer2 = fVar.f8131t;
        return byteBuffer2 == null || (byteBuffer = this.f8131t) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public boolean D(K1.f fVar) {
        AbstractC0879a.a(!fVar.A());
        AbstractC0879a.a(!fVar.n());
        AbstractC0879a.a(!fVar.o());
        if (!E(fVar)) {
            return false;
        }
        int i10 = this.f17302A;
        this.f17302A = i10 + 1;
        if (i10 == 0) {
            this.f8133v = fVar.f8133v;
            if (fVar.q()) {
                w(1);
            }
        }
        ByteBuffer byteBuffer = fVar.f8131t;
        if (byteBuffer != null) {
            y(byteBuffer.remaining());
            this.f8131t.put(byteBuffer);
        }
        this.f17304z = fVar.f8133v;
        return true;
    }

    public long F() {
        return this.f8133v;
    }

    public long G() {
        return this.f17304z;
    }

    public int H() {
        return this.f17302A;
    }

    public boolean I() {
        return this.f17302A > 0;
    }

    public void J(int i10) {
        AbstractC0879a.a(i10 > 0);
        this.f17303B = i10;
    }

    @Override // K1.f, K1.a
    public void l() {
        super.l();
        this.f17302A = 0;
    }
}
