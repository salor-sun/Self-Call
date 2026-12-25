package p198o0;

import Na.AbstractC1193n;
import androidx.compose.ui.layout.s;
import java.util.Arrays;
import p026bb.n;
import p225q.O;
import p225q.P;
import p225q.c0;

/* JADX INFO: loaded from: classes.dex */
final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f40353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s[] f40354b = new s[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f40355c = new float[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f40356d = new byte[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private P f40357e = c0.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final P f40358f = c0.b();

    public final void a() {
        int i10 = this.f40353a;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f40354b[i11] = null;
            this.f40355c[i11] = Float.NaN;
            this.f40356d[i11] = 0;
        }
        this.f40353a = 0;
    }

    public final boolean b(s sVar) {
        return AbstractC1193n.M(this.f40354b, sVar);
    }

    public final float c(s sVar, float f10) {
        int iD0 = AbstractC1193n.d0(this.f40354b, sVar);
        return iD0 < 0 ? f10 : this.f40355c[iD0];
    }

    /* JADX WARN: Code duplicated, block: B:64:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x012c A[LOOP:5: B:51:0x00f1->B:65:0x012c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x012f A[EDGE_INSN: B:84:0x012f->B:66:0x012f BREAK  A[LOOP:5: B:51:0x00f1->B:65:0x012c], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(boolean z10, S s10, O o10) {
        char c10;
        char c11;
        long j10;
        long j11;
        I i10;
        char c12;
        int i11 = this.f40353a;
        for (int i12 = 0; i12 < i11; i12++) {
            byte b10 = this.f40356d[i12];
            if (b10 == 3) {
                P p10 = this.f40358f;
                s sVar = this.f40354b[i12];
                n.d(sVar);
                p10.w(sVar);
            } else if (b10 != 0 && o10 != null) {
                s sVar2 = this.f40354b[i12];
                n.d(sVar2);
                P p11 = (P) o10.u(sVar2);
                if (p11 != null) {
                    this.f40357e.x(p11);
                }
            }
        }
        int i13 = this.f40353a;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            c10 = 2;
            if (i14 >= i13) {
                break;
            }
            byte[] bArr = this.f40356d;
            if (bArr[i14] == 2) {
                i15++;
            } else if (i15 > 0) {
                s[] sVarArr = this.f40354b;
                sVarArr[i14 - i15] = sVarArr[i14];
            }
            bArr[i14] = 2;
            i14++;
        }
        int i16 = this.f40353a;
        for (int i17 = i16 - i15; i17 < i16; i17++) {
            this.f40354b[i17] = null;
        }
        this.f40353a -= i15;
        S sR1 = s10.r1();
        P p12 = this.f40358f;
        Object[] objArr = p12.f41724b;
        long[] jArr = p12.f41723a;
        int length = jArr.length - 2;
        char c13 = 7;
        if (length >= 0) {
            int i18 = 0;
            j10 = 128;
            while (true) {
                long j12 = jArr[i18];
                j11 = 255;
                if ((((~j12) << c13) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i19 = 8 - ((~(i18 - length)) >>> 31);
                    int i20 = 0;
                    while (i20 < i19) {
                        if ((j12 & 255) < 128) {
                            (sR1 == null ? s10 : sR1).w1((s) objArr[(i18 << 3) + i20]);
                        }
                        j12 >>= 8;
                        i20++;
                        c10 = c10;
                        c13 = c13;
                    }
                    c12 = c10;
                    c11 = c13;
                    if (i19 != 8) {
                        break;
                    }
                } else {
                    c12 = c10;
                    c11 = c13;
                }
                if (i18 == length) {
                    break;
                }
                i18++;
                c10 = c12;
                c13 = c11;
            }
        } else {
            c11 = 7;
            j10 = 128;
            j11 = 255;
        }
        this.f40358f.m();
        P p13 = this.f40357e;
        Object[] objArr2 = p13.f41724b;
        long[] jArr2 = p13.f41723a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i21 = 0;
            while (true) {
                long j13 = jArr2[i21];
                if ((((~j13) << c11) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i21 != length2) {
                        break;
                        break;
                    }
                    i21++;
                } else {
                    int i22 = 8 - ((~(i21 - length2)) >>> 31);
                    for (int i23 = 0; i23 < i22; i23++) {
                        if ((j13 & j11) < j10 && (i10 = (I) ((I0) objArr2[(i21 << 3) + i23]).get()) != null) {
                            if (z10) {
                                i10.p1(false);
                            } else {
                                i10.t1(false);
                            }
                        }
                        j13 >>= 8;
                    }
                    if (i22 != 8) {
                        break;
                    } else if (i21 != length2) {
                        break;
                    } else {
                        i21++;
                    }
                }
            }
        }
        this.f40357e.m();
    }

    public final void e(s sVar, float f10) {
        int iD0 = AbstractC1193n.d0(this.f40354b, sVar);
        if (iD0 >= 0) {
            float[] fArr = this.f40355c;
            if (fArr[iD0] != f10) {
                fArr[iD0] = f10;
                this.f40356d[iD0] = 1;
                return;
            } else {
                byte[] bArr = this.f40356d;
                if (bArr[iD0] == 2) {
                    bArr[iD0] = 0;
                    return;
                }
                return;
            }
        }
        int i10 = this.f40353a;
        s[] sVarArr = this.f40354b;
        if (i10 == sVarArr.length) {
            int i11 = i10 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(sVarArr, i11);
            n.f(objArrCopyOf, "copyOf(...)");
            this.f40354b = (s[]) objArrCopyOf;
            float[] fArrCopyOf = Arrays.copyOf(this.f40355c, i11);
            n.f(fArrCopyOf, "copyOf(...)");
            this.f40355c = fArrCopyOf;
            byte[] bArrCopyOf = Arrays.copyOf(this.f40356d, i11);
            n.f(bArrCopyOf, "copyOf(...)");
            this.f40356d = bArrCopyOf;
        }
        this.f40354b[i10] = sVar;
        this.f40356d[i10] = 3;
        this.f40355c[i10] = f10;
        this.f40353a++;
    }
}
