package E1;

import G1.AbstractC0879a;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f4472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f4473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f4474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final short[] f4478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short[] f4479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4480k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private short[] f4481l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f4482m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short[] f4483n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f4484o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4485p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f4486q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4487r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f4488s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f4489t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f4490u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4491v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private double f4492w;

    public r(int i10, int i11, float f10, float f11, int i12) {
        this.f4470a = i10;
        this.f4471b = i11;
        this.f4472c = f10;
        this.f4473d = f11;
        this.f4474e = i10 / i12;
        this.f4475f = i10 / 400;
        int i13 = i10 / 65;
        this.f4476g = i13;
        int i14 = i13 * 2;
        this.f4477h = i14;
        this.f4478i = new short[i14];
        this.f4479j = new short[i14 * i11];
        this.f4481l = new short[i14 * i11];
        this.f4483n = new short[i14 * i11];
    }

    private void a(float f10, int i10) {
        int i11;
        int i12;
        if (this.f4482m == i10) {
            return;
        }
        int i13 = this.f4470a;
        long j10 = (long) (i13 / f10);
        long j11 = i13;
        while (j10 != 0 && j11 != 0 && j10 % 2 == 0 && j11 % 2 == 0) {
            j10 /= 2;
            j11 /= 2;
        }
        o(i10);
        int i14 = 0;
        while (true) {
            int i15 = this.f4484o;
            if (i14 >= i15 - 1) {
                u(i15 - 1);
                return;
            }
            while (true) {
                i11 = this.f4485p;
                long j12 = ((long) (i11 + 1)) * j10;
                i12 = this.f4486q;
                if (j12 <= ((long) i12) * j11) {
                    break;
                }
                this.f4481l = f(this.f4481l, this.f4482m, 1);
                int i16 = 0;
                while (true) {
                    int i17 = this.f4471b;
                    if (i16 < i17) {
                        this.f4481l[(this.f4482m * i17) + i16] = n(this.f4483n, (i17 * i14) + i16, j11, j10);
                        i16++;
                    }
                }
                this.f4486q++;
                this.f4482m++;
            }
            int i18 = i11 + 1;
            this.f4485p = i18;
            if (i18 == j11) {
                this.f4485p = 0;
                AbstractC0879a.g(((long) i12) == j10);
                this.f4486q = 0;
            }
            i14++;
        }
    }

    private void b(double d10) {
        r rVar;
        double d11;
        int i10 = this.f4480k;
        if (i10 < this.f4477h) {
            return;
        }
        int iM = 0;
        while (true) {
            if (this.f4487r > 0) {
                iM += c(iM);
                rVar = this;
                d11 = d10;
            } else {
                int iG = g(this.f4479j, iM);
                if (d10 > 1.0d) {
                    rVar = this;
                    d11 = d10;
                    iM += iG + rVar.w(this.f4479j, iM, d11, iG);
                } else {
                    rVar = this;
                    d11 = d10;
                    iM += rVar.m(rVar.f4479j, iM, d11, iG);
                }
            }
            if (rVar.f4477h + iM > i10) {
                v(iM);
                return;
            }
            d10 = d11;
        }
    }

    private int c(int i10) {
        int iMin = Math.min(this.f4477h, this.f4487r);
        d(this.f4479j, i10, iMin);
        this.f4487r -= iMin;
        return iMin;
    }

    private void d(short[] sArr, int i10, int i11) {
        short[] sArrF = f(this.f4481l, this.f4482m, i11);
        this.f4481l = sArrF;
        int i12 = this.f4471b;
        System.arraycopy(sArr, i10 * i12, sArrF, this.f4482m * i12, i12 * i11);
        this.f4482m += i11;
    }

    private void e(short[] sArr, int i10, int i11) {
        int i12 = this.f4477h / i11;
        int i13 = this.f4471b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.f4478i[i16] = (short) (i17 / i14);
        }
    }

    private short[] f(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.f4471b;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    private int g(short[] sArr, int i10) {
        int iH;
        int i11 = this.f4470a;
        int i12 = i11 > 4000 ? i11 / 4000 : 1;
        if (this.f4471b == 1 && i12 == 1) {
            iH = h(sArr, i10, this.f4475f, this.f4476g);
        } else {
            e(sArr, i10, i12);
            int iH2 = h(this.f4478i, 0, this.f4475f / i12, this.f4476g / i12);
            if (i12 != 1) {
                int i13 = iH2 * i12;
                int i14 = i12 * 4;
                int i15 = i13 - i14;
                int i16 = i13 + i14;
                int i17 = this.f4475f;
                if (i15 < i17) {
                    i15 = i17;
                }
                int i18 = this.f4476g;
                if (i16 > i18) {
                    i16 = i18;
                }
                if (this.f4471b == 1) {
                    iH = h(sArr, i10, i15, i16);
                } else {
                    e(sArr, i10, 1);
                    iH = h(this.f4478i, 0, i15, i16);
                }
            } else {
                iH = iH2;
            }
        }
        int i19 = q(this.f4490u, this.f4491v) ? this.f4488s : iH;
        this.f4489t = this.f4490u;
        this.f4488s = iH;
        return i19;
    }

    private int h(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.f4471b;
        int i14 = 255;
        int i15 = 1;
        int i16 = 0;
        int i17 = 0;
        while (i11 <= i12) {
            int iAbs = 0;
            for (int i18 = 0; i18 < i11; i18++) {
                iAbs += Math.abs(sArr[i13 + i18] - sArr[(i13 + i11) + i18]);
            }
            if (iAbs * i16 < i15 * i11) {
                i16 = i11;
                i15 = iAbs;
            }
            if (iAbs * i14 > i17 * i11) {
                i14 = i11;
                i17 = iAbs;
            }
            i11++;
        }
        this.f4490u = i15 / i16;
        this.f4491v = i17 / i14;
        return i16;
    }

    private int m(short[] sArr, int i10, double d10, int i11) {
        int i12;
        if (d10 < 0.5d) {
            double d11 = ((((double) i11) * d10) / (1.0d - d10)) + this.f4492w;
            int iRound = (int) Math.round(d11);
            this.f4492w = d11 - ((double) iRound);
            i12 = iRound;
        } else {
            double d12 = ((((double) i11) * ((2.0d * d10) - 1.0d)) / (1.0d - d10)) + this.f4492w;
            int iRound2 = (int) Math.round(d12);
            this.f4487r = iRound2;
            this.f4492w = d12 - ((double) iRound2);
            i12 = i11;
        }
        int i13 = i11 + i12;
        short[] sArrF = f(this.f4481l, this.f4482m, i13);
        this.f4481l = sArrF;
        int i14 = this.f4471b;
        System.arraycopy(sArr, i10 * i14, sArrF, this.f4482m * i14, i14 * i11);
        p(i12, this.f4471b, this.f4481l, this.f4482m + i11, sArr, i10 + i11, sArr, i10);
        this.f4482m += i13;
        return i12;
    }

    private short n(short[] sArr, int i10, long j10, long j11) {
        short s10 = sArr[i10];
        short s11 = sArr[i10 + this.f4471b];
        long j12 = ((long) this.f4486q) * j10;
        int i11 = this.f4485p;
        long j13 = ((long) i11) * j11;
        long j14 = ((long) (i11 + 1)) * j11;
        long j15 = j14 - j12;
        long j16 = j14 - j13;
        return (short) (((((long) s10) * j15) + ((j16 - j15) * ((long) s11))) / j16);
    }

    private void o(int i10) {
        int i11 = this.f4482m - i10;
        short[] sArrF = f(this.f4483n, this.f4484o, i11);
        this.f4483n = sArrF;
        short[] sArr = this.f4481l;
        int i12 = this.f4471b;
        System.arraycopy(sArr, i10 * i12, sArrF, this.f4484o * i12, i12 * i11);
        this.f4482m = i10;
        this.f4484o += i11;
    }

    private static void p(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i12 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i13 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                sArr[i16] = (short) (((sArr2[i18] * (i10 - i19)) + (sArr3[i17] * i19)) / i10);
                i16 += i11;
                i18 += i11;
                i17 += i11;
            }
        }
    }

    private boolean q(int i10, int i11) {
        return i10 != 0 && this.f4488s != 0 && i11 <= i10 * 3 && i10 * 2 > this.f4489t * 3;
    }

    private void r() {
        int i10 = this.f4482m;
        float f10 = this.f4472c;
        float f11 = this.f4473d;
        double d10 = f10 / f11;
        float f12 = this.f4474e * f11;
        if (d10 > 1.0000100135803223d || d10 < 0.9999899864196777d) {
            b(d10);
        } else {
            d(this.f4479j, 0, this.f4480k);
            this.f4480k = 0;
        }
        if (f12 != 1.0f) {
            a(f12, i10);
        }
    }

    private void u(int i10) {
        if (i10 == 0) {
            return;
        }
        short[] sArr = this.f4483n;
        int i11 = this.f4471b;
        System.arraycopy(sArr, i10 * i11, sArr, 0, (this.f4484o - i10) * i11);
        this.f4484o -= i10;
    }

    private void v(int i10) {
        int i11 = this.f4480k - i10;
        short[] sArr = this.f4479j;
        int i12 = this.f4471b;
        System.arraycopy(sArr, i10 * i12, sArr, 0, i12 * i11);
        this.f4480k = i11;
    }

    private int w(short[] sArr, int i10, double d10, int i11) {
        int i12;
        if (d10 >= 2.0d) {
            double d11 = (((double) i11) / (d10 - 1.0d)) + this.f4492w;
            int iRound = (int) Math.round(d11);
            this.f4492w = d11 - ((double) iRound);
            i12 = iRound;
        } else {
            double d12 = ((((double) i11) * (2.0d - d10)) / (d10 - 1.0d)) + this.f4492w;
            int iRound2 = (int) Math.round(d12);
            this.f4487r = iRound2;
            this.f4492w = d12 - ((double) iRound2);
            i12 = i11;
        }
        short[] sArrF = f(this.f4481l, this.f4482m, i12);
        this.f4481l = sArrF;
        p(i12, this.f4471b, sArrF, this.f4482m, sArr, i10, sArr, i10 + i11);
        this.f4482m += i12;
        return i12;
    }

    public void i() {
        this.f4480k = 0;
        this.f4482m = 0;
        this.f4484o = 0;
        this.f4485p = 0;
        this.f4486q = 0;
        this.f4487r = 0;
        this.f4488s = 0;
        this.f4489t = 0;
        this.f4490u = 0;
        this.f4491v = 0;
        this.f4492w = 0.0d;
    }

    public void j(ShortBuffer shortBuffer) {
        AbstractC0879a.g(this.f4482m >= 0);
        int iMin = Math.min(shortBuffer.remaining() / this.f4471b, this.f4482m);
        shortBuffer.put(this.f4481l, 0, this.f4471b * iMin);
        int i10 = this.f4482m - iMin;
        this.f4482m = i10;
        short[] sArr = this.f4481l;
        int i11 = this.f4471b;
        System.arraycopy(sArr, iMin * i11, sArr, 0, i10 * i11);
    }

    public int k() {
        AbstractC0879a.g(this.f4482m >= 0);
        return this.f4482m * this.f4471b * 2;
    }

    public int l() {
        return this.f4480k * this.f4471b * 2;
    }

    public void s() {
        int i10;
        int i11 = this.f4480k;
        float f10 = this.f4472c;
        float f11 = this.f4473d;
        double d10 = f10 / f11;
        double d11 = this.f4474e * f11;
        int i12 = this.f4487r;
        int i13 = this.f4482m + ((int) ((((((((double) (i11 - i12)) / d10) + ((double) i12)) + this.f4492w) + ((double) this.f4484o)) / d11) + 0.5d));
        this.f4492w = 0.0d;
        this.f4479j = f(this.f4479j, i11, (this.f4477h * 2) + i11);
        int i14 = 0;
        while (true) {
            i10 = this.f4477h;
            int i15 = this.f4471b;
            if (i14 >= i10 * 2 * i15) {
                break;
            }
            this.f4479j[(i15 * i11) + i14] = 0;
            i14++;
        }
        this.f4480k += i10 * 2;
        r();
        if (this.f4482m > i13) {
            this.f4482m = Math.max(i13, 0);
        }
        this.f4480k = 0;
        this.f4487r = 0;
        this.f4484o = 0;
    }

    public void t(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i10 = this.f4471b;
        int i11 = iRemaining / i10;
        short[] sArrF = f(this.f4479j, this.f4480k, i11);
        this.f4479j = sArrF;
        shortBuffer.get(sArrF, this.f4480k * this.f4471b, ((i10 * i11) * 2) / 2);
        this.f4480k += i11;
        r();
    }
}
