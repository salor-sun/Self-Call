package p088g2;

import G1.G;
import G1.H;
import G1.Y;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
abstract class f {
    public static e a(byte[] bArr, int i10) {
        ArrayList arrayListF;
        H h10 = new H(bArr);
        try {
            arrayListF = c(h10) ? f(h10) : e(h10);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListF = null;
        }
        if (arrayListF == null) {
            return null;
        }
        int size = arrayListF.size();
        if (size == 1) {
            return new e((e.a) arrayListF.get(0), i10);
        }
        if (size != 2) {
            return null;
        }
        return new e((e.a) arrayListF.get(0), (e.a) arrayListF.get(1), i10);
    }

    private static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >> 1);
    }

    private static boolean c(H h10) {
        h10.c0(4);
        int iV = h10.v();
        h10.b0(0);
        return iV == 1886547818;
    }

    private static e.a d(H h10) {
        int iV = h10.v();
        e.a aVar = null;
        if (iV > 10000) {
            return null;
        }
        float[] fArr = new float[iV];
        for (int i10 = 0; i10 < iV; i10++) {
            fArr[i10] = h10.u();
        }
        int iV2 = h10.v();
        if (iV2 > 32000) {
            return null;
        }
        double d10 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iV) * 2.0d) / dLog);
        G g10 = new G(h10.f());
        int i11 = 8;
        g10.p(h10.g() * 8);
        float[] fArr2 = new float[iV2 * 5];
        int[] iArr = new int[5];
        int i12 = 0;
        int i13 = 0;
        while (i12 < iV2) {
            e.a aVar2 = aVar;
            int i14 = 0;
            while (i14 < 5) {
                int iB = iArr[i14] + b(g10.h(iCeil));
                if (iB >= iV || iB < 0) {
                    return aVar2;
                }
                fArr2[i13] = fArr[iB];
                iArr[i14] = iB;
                i14++;
                i13++;
            }
            i12++;
            aVar = aVar2;
        }
        e.a aVar3 = aVar;
        g10.p((g10.e() + 7) & (-8));
        int i15 = 32;
        int iH = g10.h(32);
        e.b[] bVarArr = new e.b[iH];
        int i16 = 0;
        while (i16 < iH) {
            int iH2 = g10.h(i11);
            int iH3 = g10.h(i11);
            int iH4 = g10.h(i15);
            if (iH4 > 128000) {
                return aVar3;
            }
            int i17 = iH;
            int iCeil2 = (int) Math.ceil(Math.log(((double) iV2) * d10) / dLog);
            float[] fArr3 = new float[iH4 * 3];
            float[] fArr4 = new float[iH4 * 2];
            int i18 = 0;
            int i19 = 0;
            while (i18 < iH4) {
                int iB2 = i19 + b(g10.h(iCeil2));
                if (iB2 < 0 || iB2 >= iV2) {
                    return aVar3;
                }
                int i20 = i18 * 3;
                int i21 = iB2 * 5;
                fArr3[i20] = fArr2[i21];
                fArr3[i20 + 1] = fArr2[i21 + 1];
                fArr3[i20 + 2] = fArr2[i21 + 2];
                int i22 = i18 * 2;
                fArr4[i22] = fArr2[i21 + 3];
                fArr4[i22 + 1] = fArr2[i21 + 4];
                i18++;
                i19 = iB2;
            }
            bVarArr[i16] = new e.b(iH2, fArr3, fArr4, iH3);
            i16++;
            iH = i17;
            i15 = 32;
            d10 = 2.0d;
            i11 = 8;
        }
        return new e.a(bVarArr);
    }

    private static ArrayList e(H h10) {
        if (h10.M() != 0) {
            return null;
        }
        h10.c0(7);
        int iV = h10.v();
        if (iV == 1684433976) {
            H h11 = new H();
            Inflater inflater = new Inflater(true);
            try {
                if (!Y.F0(h10, h11, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                h10 = h11;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iV != 1918990112) {
            return null;
        }
        return g(h10);
    }

    private static ArrayList f(H h10) {
        int iV;
        h10.c0(8);
        int iG = h10.g();
        int iJ = h10.j();
        while (iG < iJ && (iV = h10.v() + iG) > iG && iV <= iJ) {
            int iV2 = h10.v();
            if (iV2 == 2037673328 || iV2 == 1836279920) {
                h10.a0(iV);
                return e(h10);
            }
            h10.b0(iV);
            iG = iV;
        }
        return null;
    }

    private static ArrayList g(H h10) {
        ArrayList arrayList = new ArrayList();
        int iG = h10.g();
        int iJ = h10.j();
        while (iG < iJ) {
            int iV = h10.v() + iG;
            if (iV <= iG || iV > iJ) {
                return null;
            }
            if (h10.v() == 1835365224) {
                e.a aVarD = d(h10);
                if (aVarD == null) {
                    return null;
                }
                arrayList.add(aVarD);
            }
            h10.b0(iV);
            iG = iV;
        }
        return arrayList;
    }
}
