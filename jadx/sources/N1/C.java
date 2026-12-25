package N1;

import G1.AbstractC0879a;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class C extends E1.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f11121i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f11122j;

    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    @Override // E1.o
    public void f(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) AbstractC0879a.e(this.f11122j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferL = l(((iLimit - iPosition) / this.f4463b.f4461d) * this.f4464c.f4461d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                int iT = (G1.Y.T(this.f4463b.f4460c) * i10) + iPosition;
                int i11 = this.f4463b.f4460c;
                if (i11 == 2) {
                    byteBufferL.putShort(byteBuffer.getShort(iT));
                } else if (i11 == 3) {
                    byteBufferL.put(byteBuffer.get(iT));
                } else if (i11 == 4) {
                    byteBufferL.putFloat(byteBuffer.getFloat(iT));
                } else if (i11 == 21) {
                    G1.Y.h1(byteBufferL, G1.Y.h0(byteBuffer, iT));
                } else {
                    if (i11 != 22) {
                        if (i11 == 268435456) {
                            byteBufferL.putShort(byteBuffer.getShort(iT));
                        } else if (i11 == 1342177280) {
                            G1.Y.h1(byteBufferL, G1.Y.h0(byteBuffer, iT));
                        } else if (i11 != 1610612736) {
                            throw new IllegalStateException("Unexpected encoding: " + this.f4463b.f4460c);
                        }
                    }
                    byteBufferL.putInt(byteBuffer.getInt(iT));
                }
            }
            iPosition += this.f4463b.f4461d;
        }
        byteBuffer.position(iLimit);
        byteBufferL.flip();
    }

    @Override // E1.q
    public E1.o.a h(E1.o.a aVar) throws E1.o.b {
        int[] iArr = this.f11121i;
        if (iArr == null) {
            return E1.o.a.f4457e;
        }
        if (!G1.Y.K0(aVar.f4460c)) {
            throw new E1.o.b(aVar);
        }
        boolean z10 = aVar.f4459b != iArr.length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= aVar.f4459b) {
                throw new E1.o.b("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", aVar);
            }
            z10 |= i11 != i10;
            i10++;
        }
        return z10 ? new E1.o.a(aVar.f4458a, iArr.length, aVar.f4460c) : E1.o.a.f4457e;
    }

    @Override // E1.q
    protected void i() {
        this.f11122j = this.f11121i;
    }

    @Override // E1.q
    protected void k() {
        this.f11122j = null;
        this.f11121i = null;
    }

    public void m(int[] iArr) {
        this.f11121i = iArr;
    }
}
