package p225q;

import Ma.z;
import Na.AbstractC1193n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p239r.d;

/* JADX INFO: loaded from: classes.dex */
public final class F extends AbstractC2869n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f41643f;

    public /* synthetic */ F(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    private final int i(int i10) {
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 >>> 7;
        int i13 = i11 & 127;
        int i14 = this.f41781d;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr = this.f41778a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            int i19 = 1;
            long j10 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j11 = i13;
            int i20 = i16;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L);
            while (j13 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i15) & i14;
                int i21 = i19;
                if (this.f41779b[iNumberOfTrailingZeros] == i10) {
                    return iNumberOfTrailingZeros;
                }
                j13 &= j13 - 1;
                i19 = i21;
            }
            int i22 = i19;
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iJ = j(i12);
                if (this.f41643f == 0 && ((this.f41778a[iJ >> 3] >> ((iJ & 7) << 3)) & 255) != 254) {
                    f();
                    iJ = j(i12);
                }
                this.f41782e++;
                int i23 = this.f41643f;
                long[] jArr2 = this.f41778a;
                int i24 = iJ >> 3;
                long j14 = jArr2[i24];
                int i25 = (iJ & 7) << 3;
                this.f41643f = i23 - (((j14 >> i25) & 255) == 128 ? i22 : 0);
                int i26 = this.f41781d;
                long j15 = ((~(255 << i25)) & j14) | (j11 << i25);
                jArr2[i24] = j15;
                jArr2[(((iJ - 7) & i26) + (i26 & 7)) >> 3] = j15;
                return iJ;
            }
            i16 = i20 + 8;
            i15 = (i15 + i16) & i14;
        }
    }

    private final int j(int i10) {
        int i11 = this.f41781d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f41778a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j11 = j10 & ((~j10) << 7) & (-9187201950435737472L);
            if (j11 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j11) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    private final void k() {
        this.f41643f = a0.a(c()) - this.f41782e;
    }

    private final void l(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = a0.f41717a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            AbstractC1193n.x(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f41778a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        k();
    }

    private final void m(int i10) {
        int iMax = i10 > 0 ? Math.max(7, a0.d(i10)) : 0;
        this.f41781d = iMax;
        l(iMax);
        this.f41779b = new int[iMax];
        this.f41780c = new Object[iMax];
    }

    public final void f() {
        if (this.f41781d <= 8 || Long.compare(z.f(z.f(this.f41782e) * 32) ^ Long.MIN_VALUE, z.f(z.f(this.f41781d) * 25) ^ Long.MIN_VALUE) > 0) {
            p(a0.c(this.f41781d));
        } else {
            h();
        }
    }

    public final void g() {
        this.f41782e = 0;
        long[] jArr = this.f41778a;
        if (jArr != a0.f41717a) {
            AbstractC1193n.x(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f41778a;
            int i10 = this.f41781d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        AbstractC1193n.v(this.f41780c, null, 0, this.f41781d);
        k();
    }

    public final void h() {
        long[] jArr = this.f41778a;
        int i10 = this.f41781d;
        int[] iArr = this.f41779b;
        Object[] objArr = this.f41780c;
        int i11 = (i10 + 7) >> 3;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            long j10 = jArr[i13] & (-9187201950435737472L);
            jArr[i13] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
        }
        int iW = AbstractC1193n.W(jArr);
        int i14 = iW - 1;
        long j11 = 72057594037927935L;
        jArr[i14] = (jArr[i14] & 72057594037927935L) | (-72057594037927936L);
        jArr[iW] = jArr[0];
        int i15 = 0;
        while (i15 != i10) {
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j12 = (jArr[i16] >> i17) & 255;
            if (j12 != 128 && j12 == 254) {
                int iHashCode = Integer.hashCode(iArr[i15]) * (-862048943);
                int i18 = iHashCode ^ (iHashCode << 16);
                int i19 = i18 >>> 7;
                int iJ = j(i19);
                int i20 = i19 & i10;
                int i21 = i12;
                if (((iJ - i20) & i10) / 8 == ((i15 - i20) & i10) / 8) {
                    jArr[i16] = (((long) (i18 & 127)) << i17) | ((~(255 << i17)) & jArr[i16]);
                    jArr[AbstractC1193n.W(jArr)] = (jArr[i21] & j11) | Long.MIN_VALUE;
                    i15++;
                    i12 = i21;
                } else {
                    int i22 = iJ >> 3;
                    long j13 = jArr[i22];
                    int i23 = (iJ & 7) << 3;
                    if (((j13 >> i23) & 255) == 128) {
                        jArr[i22] = (((long) (i18 & 127)) << i23) | (j13 & (~(255 << i23)));
                        jArr[i16] = (jArr[i16] & (~(255 << i17))) | (128 << i17);
                        iArr[iJ] = iArr[i15];
                        iArr[i15] = i21;
                        objArr[iJ] = objArr[i15];
                        objArr[i15] = null;
                    } else {
                        jArr[i22] = (((long) (i18 & 127)) << i23) | (j13 & (~(255 << i23)));
                        int i24 = iArr[iJ];
                        iArr[iJ] = iArr[i15];
                        iArr[i15] = i24;
                        Object obj = objArr[iJ];
                        objArr[iJ] = objArr[i15];
                        objArr[i15] = obj;
                        i15--;
                    }
                    jArr[AbstractC1193n.W(jArr)] = (jArr[i21] & j11) | Long.MIN_VALUE;
                    i15++;
                    i12 = i21;
                    j11 = j11;
                }
            } else {
                i15++;
            }
        }
        k();
    }

    public final Object n(int i10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f41781d;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f41778a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i14) & i13;
                if (this.f41779b[iNumberOfTrailingZeros] == i10) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return o(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final Object o(int i10) {
        this.f41782e--;
        long[] jArr = this.f41778a;
        int i11 = this.f41781d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        Object[] objArr = this.f41780c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    public final void p(int i10) {
        F f10 = this;
        long[] jArr = f10.f41778a;
        int[] iArr = f10.f41779b;
        Object[] objArr = f10.f41780c;
        int i11 = f10.f41781d;
        m(i10);
        long[] jArr2 = f10.f41778a;
        int[] iArr2 = f10.f41779b;
        Object[] objArr2 = f10.f41780c;
        int i12 = f10.f41781d;
        int i13 = 0;
        while (i13 < i11) {
            if (((jArr[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                int i14 = iArr[i13];
                int iHashCode = Integer.hashCode(i14) * (-862048943);
                int i15 = iHashCode ^ (iHashCode << 16);
                int iJ = f10.j(i15 >>> 7);
                long j10 = i15 & 127;
                int i16 = iJ >> 3;
                int i17 = (iJ & 7) << 3;
                long j11 = (jArr2[i16] & (~(255 << i17))) | (j10 << i17);
                jArr2[i16] = j11;
                jArr2[(((iJ - 7) & i12) + (i12 & 7)) >> 3] = j11;
                iArr2[iJ] = i14;
                objArr2[iJ] = objArr[i13];
            }
            i13++;
            f10 = this;
            jArr = jArr;
        }
    }

    public final void q(int i10, Object obj) {
        int i11 = i(i10);
        this.f41779b[i11] = i10;
        this.f41780c[i11] = obj;
    }

    public F(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            d.a("Capacity must be a positive value.");
        }
        m(a0.e(i10));
    }
}
