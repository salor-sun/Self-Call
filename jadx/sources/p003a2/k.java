package p003a2;

import D1.C0739v;
import G1.Y;
import I1.f;
import I1.m;
import I1.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f19877j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f19878k;

    public k(f fVar, n nVar, int i10, C0739v c0739v, int i11, Object obj, byte[] bArr) {
        super(fVar, nVar, i10, c0739v, i11, obj, -9223372036854775807L, -9223372036854775807L);
        this.f19877j = bArr == null ? Y.f6145f : bArr;
    }

    private void i(int i10) {
        byte[] bArr = this.f19877j;
        if (bArr.length < i10 + 16384) {
            this.f19877j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // d2.m.e
    public final void b() {
        try {
            this.f19838i.g(this.f19831b);
            int i10 = 0;
            int i11 = 0;
            while (i10 != -1 && !this.f19878k) {
                i(i11);
                i10 = this.f19838i.read(this.f19877j, i11, 16384);
                if (i10 != -1) {
                    i11 += i10;
                }
            }
            if (!this.f19878k) {
                g(this.f19877j, i11);
            }
        } finally {
            m.a(this.f19838i);
        }
    }

    @Override // d2.m.e
    public final void c() {
        this.f19878k = true;
    }

    protected abstract void g(byte[] bArr, int i10);

    public byte[] h() {
        return this.f19877j;
    }
}
