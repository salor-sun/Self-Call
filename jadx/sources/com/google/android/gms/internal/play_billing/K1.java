package com.google.android.gms.internal.play_billing;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class K1 extends N1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f31528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31530d;

    K1(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.f31528b = bArr;
        this.f31530d = 0;
        this.f31529c = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final int b() {
        return this.f31529c - this.f31530d;
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void c(byte b10) throws L1 {
        int i10 = this.f31530d;
        try {
            int i11 = i10 + 1;
            try {
                this.f31528b[i10] = b10;
                this.f31530d = i11;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i10 = i11;
                throw new L1(i10, this.f31529c, 1, e);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void d(int i10, boolean z10) throws L1 {
        s(i10 << 3);
        c(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void e(byte[] bArr, int i10, int i11) throws L1 {
        s(i11);
        y(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void f(int i10, F1 f10) throws L1 {
        s((i10 << 3) | 2);
        g(f10);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void g(F1 f10) throws L1 {
        s(f10.f());
        f10.o(this);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void h(int i10, int i11) throws L1 {
        s((i10 << 3) | 5);
        i(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void i(int i10) throws L1 {
        int i11 = this.f31530d;
        try {
            byte[] bArr = this.f31528b;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f31530d = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new L1(i11, this.f31529c, 4, e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void j(int i10, long j10) throws L1 {
        s((i10 << 3) | 1);
        k(j10);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void k(long j10) throws L1 {
        int i10 = this.f31530d;
        try {
            byte[] bArr = this.f31528b;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f31530d = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new L1(i10, this.f31529c, 8, e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void l(int i10, int i11) throws L1 {
        s(i10 << 3);
        m(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void m(int i10) throws L1 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i10 >= 0) {
            s(i10);
            return;
        }
        int i11 = this.f31530d;
        try {
            byte[] bArr = this.f31528b;
            long j10 = i10;
            int i12 = i11 + 1;
            try {
                bArr[i11] = (byte) (((int) j10) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                int i13 = i11 + 2;
                try {
                    bArr[i12] = (byte) (((int) (j10 >>> 7)) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    int i14 = i11 + 3;
                    bArr[i13] = (byte) (((int) (j10 >>> 14)) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    i13 = i11 + 4;
                    bArr[i14] = (byte) (((int) (j10 >>> 21)) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    int i15 = i11 + 5;
                    bArr[i13] = (byte) (((int) (j10 >>> 28)) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    int i16 = i11 + 6;
                    try {
                        bArr[i15] = -1;
                        int i17 = i11 + 7;
                        bArr[i16] = -1;
                        i16 = i11 + 8;
                        bArr[i17] = -1;
                        i12 = i11 + 9;
                        bArr[i16] = -1;
                        i11 += 10;
                        bArr[i12] = 1;
                        this.f31530d = i11;
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i11 = i16;
                        throw new L1(i11, this.f31529c, 10, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i11 = i13;
                }
            } catch (IndexOutOfBoundsException e12) {
                i11 = i12;
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void n(A2 a10) throws L1 {
        s(a10.e());
        a10.f(this);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void o(int i10, String str) throws L1 {
        s((i10 << 3) | 2);
        p(str);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void p(String str) throws L1 {
        int i10 = this.f31530d;
        try {
            int iW = N1.w(str.length() * 3);
            int iW2 = N1.w(str.length());
            if (iW2 != iW) {
                int i11 = AbstractC2222l3.f31711a;
                s(AbstractC2207i3.b(str));
                byte[] bArr = this.f31528b;
                int i12 = this.f31530d;
                this.f31530d = AbstractC2222l3.a(str, bArr, i12, bArr.length - i12);
                return;
            }
            int i13 = i10 + iW2;
            this.f31530d = i13;
            byte[] bArr2 = this.f31528b;
            int iA = AbstractC2222l3.a(str, bArr2, i13, bArr2.length - i13);
            this.f31530d = i10;
            s((iA - i10) - iW2);
            this.f31530d = iA;
        } catch (IndexOutOfBoundsException e10) {
            throw new L1(e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void q(int i10, int i11) throws L1 {
        s((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void r(int i10, int i11) throws L1 {
        s(i10 << 3);
        s(i11);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0011: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:18), block:B:8:0x0010 */
    @Override // com.google.android.gms.internal.play_billing.N1
    public final void s(int i10) throws L1 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i11;
        int i12 = this.f31530d;
        try {
            try {
                if ((i10 & (-128)) == 0) {
                    int i13 = i12 + 1;
                    this.f31528b[i12] = (byte) i10;
                    this.f31530d = i13;
                    return;
                }
                byte[] bArr = this.f31528b;
                int i14 = i12 + 1;
                bArr[i12] = (byte) (i10 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                int i15 = i10 >>> 7;
                if ((i15 & (-128)) == 0) {
                    int i16 = i12 + 2;
                    bArr[i14] = (byte) i15;
                    this.f31530d = i16;
                    return;
                }
                int i17 = i12 + 2;
                try {
                    bArr[i14] = (byte) (i15 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    int i18 = i10 >>> 14;
                    if ((i18 & (-128)) == 0) {
                        int i19 = i12 + 3;
                        bArr[i17] = (byte) i18;
                        this.f31530d = i19;
                        return;
                    }
                    int i20 = i12 + 3;
                    try {
                        bArr[i17] = (byte) (i18 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                        int i21 = i10 >>> 21;
                        if ((i21 & (-128)) == 0) {
                            int i22 = i12 + 4;
                            bArr[i20] = (byte) i21;
                            this.f31530d = i22;
                            return;
                        } else {
                            i17 = i12 + 4;
                            bArr[i20] = (byte) (i21 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                            int i23 = i12 + 5;
                            bArr[i17] = (byte) (i10 >>> 28);
                            this.f31530d = i23;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i12 = i20;
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i12 = i17;
                }
                throw new L1(i12, this.f31529c, 1, indexOutOfBoundsException);
            } catch (IndexOutOfBoundsException e12) {
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
            i12 = i11;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void t(int i10, long j10) throws L1 {
        s(i10 << 3);
        u(j10);
    }

    @Override // com.google.android.gms.internal.play_billing.N1
    public final void u(long j10) throws L1 {
        long j11 = j10 & (-128);
        int i10 = this.f31530d;
        try {
            if (j11 == 0) {
                this.f31528b[i10] = (byte) j10;
                this.f31530d = i10 + 1;
                return;
            }
            byte[] bArr = this.f31528b;
            bArr[i10] = (byte) (((int) j10) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            int i11 = i10 + 1;
            long j12 = j10 >>> 7;
            long j13 = j12 & (-128);
            int i12 = (int) j12;
            if (j13 == 0) {
                bArr[i11] = (byte) i12;
                this.f31530d = i10 + 2;
                return;
            }
            bArr[i11] = (byte) (i12 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            int i13 = i10 + 2;
            long j14 = j10 >>> 14;
            long j15 = j14 & (-128);
            int i14 = (int) j14;
            if (j15 == 0) {
                bArr[i13] = (byte) i14;
                this.f31530d = i10 + 3;
                return;
            }
            bArr[i13] = (byte) (i14 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            int i15 = i10 + 3;
            long j16 = j10 >>> 21;
            long j17 = j16 & (-128);
            int i16 = (int) j16;
            if (j17 == 0) {
                bArr[i15] = (byte) i16;
                this.f31530d = i10 + 4;
                return;
            }
            bArr[i15] = (byte) (i16 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            int i17 = i10 + 4;
            long j18 = j10 >>> 28;
            long j19 = j18 & (-128);
            int i18 = (int) j18;
            if (j19 == 0) {
                bArr[i17] = (byte) i18;
                this.f31530d = i10 + 5;
                return;
            }
            bArr[i17] = (byte) (i18 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            int i19 = i10 + 5;
            long j20 = j10 >>> 35;
            long j21 = j20 & (-128);
            int i20 = (int) j20;
            if (j21 == 0) {
                bArr[i19] = (byte) i20;
                this.f31530d = i10 + 6;
                return;
            }
            bArr[i19] = (byte) (i20 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            int i21 = i10 + 6;
            long j22 = j10 >>> 42;
            long j23 = j22 & (-128);
            int i22 = (int) j22;
            if (j23 == 0) {
                bArr[i21] = (byte) i22;
                this.f31530d = i10 + 7;
                return;
            }
            bArr[i21] = (byte) (i22 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            int i23 = i10 + 7;
            long j24 = j10 >>> 49;
            long j25 = j24 & (-128);
            int i24 = (int) j24;
            if (j25 == 0) {
                bArr[i23] = (byte) i24;
                this.f31530d = i10 + 8;
                return;
            }
            bArr[i23] = (byte) (i24 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            int i25 = i10 + 8;
            long j26 = j10 >>> 56;
            int i26 = (int) j26;
            if (((-128) & j26) == 0) {
                bArr[i25] = (byte) i26;
                this.f31530d = i10 + 9;
            } else {
                bArr[i25] = (byte) (i26 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                bArr[i10 + 9] = (byte) (j10 >>> 63);
                this.f31530d = i10 + 10;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new L1(i10, this.f31529c, 1, e10);
        }
    }

    public final void y(byte[] bArr, int i10, int i11) throws L1 {
        try {
            System.arraycopy(bArr, i10, this.f31528b, this.f31530d, i11);
            this.f31530d += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new L1(this.f31530d, this.f31529c, i11, e10);
        }
    }
}
