package p337y;

import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import java.util.List;
import p026bb.n;
import p170m0.r;
import p170m0.t;
import p351z.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class H {
    public static final t a(G g10, int i10, int i11, int i12, int i13, int i14, j jVar, List list, m[] mVarArr, int i15, int i16, int[] iArr, int i17) {
        int i18;
        char c10;
        char c11;
        int i19;
        int iMax;
        int iMax2;
        G g11;
        int i20;
        int i21 = i13;
        long j10 = i14;
        int i22 = i16 - i15;
        int[] iArr2 = new int[i22];
        int i23 = 0;
        int i24 = i15;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        float f10 = 0.0f;
        while (true) {
            int i30 = 1;
            if (i24 >= i16) {
                break;
            }
            r rVar = (r) list.get(i24);
            I iD = F.d(rVar);
            float fE = F.e(iD);
            if (i27 == 0 && !F.f(iD)) {
                i30 = i23;
            }
            if (fE > 0.0f) {
                f10 += fE;
                i28++;
                i24 = i24;
                j10 = j10;
            } else {
                if (i21 != Integer.MAX_VALUE && iD != null) {
                    iD.c();
                }
                int i31 = i12 - i29;
                m mVarU = mVarArr[i24];
                if (mVarU == null) {
                    int i32 = i12 != Integer.MAX_VALUE ? i31 < 0 ? i23 : i31 : Integer.MAX_VALUE;
                    g11 = g10;
                    i20 = i26;
                    mVarU = rVar.U(G.a(g11, 0, 0, i32, i21, false, 16, null));
                } else {
                    g11 = g10;
                    i20 = i26;
                }
                int iF = g11.f(mVarU);
                int iG = g11.g(mVarU);
                iArr2[i24 - i15] = iF;
                int i33 = i31 - iF;
                if (i33 < 0) {
                    i33 = 0;
                }
                int iMin = Math.min(i14, i33);
                i29 += iF + iMin;
                int iMax3 = Math.max(i20, iG);
                mVarArr[i24] = mVarU;
                i26 = iMax3;
                i25 = iMin;
            }
            i24++;
            i27 = i30;
            j10 = j10;
            i23 = 0;
        }
        G g12 = g10;
        long j11 = j10;
        int i34 = i26;
        if (i28 == 0) {
            i29 -= i25;
            i18 = 0;
        } else {
            long j12 = j11 * ((long) (i28 - 1));
            long jRound = ((long) ((i12 != Integer.MAX_VALUE ? i12 : i10) - i29)) - j12;
            if (jRound < 0) {
                jRound = 0;
            }
            float f11 = jRound / f10;
            for (int i35 = i15; i35 < i16; i35++) {
                jRound -= (long) Math.round(F.e(F.d((r) list.get(i35))) * f11);
            }
            int i36 = i15;
            int i37 = 0;
            while (i36 < i16) {
                if (mVarArr[i36] == null) {
                    r rVar2 = (r) list.get(i36);
                    I iD2 = F.d(rVar2);
                    float fE2 = F.e(iD2);
                    if (i21 != Integer.MAX_VALUE && iD2 != null) {
                        iD2.c();
                    }
                    if (!(fE2 > 0.0f)) {
                        a.b("All weights <= 0 should have placeables");
                    }
                    int iA = p055db.a.a(jRound);
                    long j13 = jRound - ((long) iA);
                    int iMax4 = Math.max(0, Math.round(fE2 * f11) + iA);
                    if (F.b(iD2)) {
                        c10 = 65535;
                        if (iMax4 != Integer.MAX_VALUE) {
                            c11 = 65535;
                            i19 = iMax4;
                        }
                        g12 = g10;
                        m mVarU2 = rVar2.U(g12.b(i19, 0, iMax4, i21, true));
                        int iF2 = g12.f(mVarU2);
                        int iG2 = g12.g(mVarU2);
                        iArr2[i36 - i15] = iF2;
                        i37 += iF2;
                        int iMax5 = Math.max(i34, iG2);
                        mVarArr[i36] = mVarU2;
                        i34 = iMax5;
                        jRound = j13;
                    } else {
                        c10 = 65535;
                    }
                    c11 = c10;
                    i19 = 0;
                    g12 = g10;
                    m mVarU3 = rVar2.U(g12.b(i19, 0, iMax4, i21, true));
                    int iF3 = g12.f(mVarU3);
                    int iG3 = g12.g(mVarU3);
                    iArr2[i36 - i15] = iF3;
                    i37 += iF3;
                    int iMax6 = Math.max(i34, iG3);
                    mVarArr[i36] = mVarU3;
                    i34 = iMax6;
                    jRound = j13;
                }
                i36++;
                i21 = i13;
            }
            i18 = (int) (((long) i37) + j12);
            int i38 = i12 - i29;
            if (i18 < 0) {
                i18 = 0;
            }
            if (i18 > i38) {
                i18 = i38;
            }
        }
        int i39 = i34;
        if (i27 != 0) {
            iMax = 0;
            iMax2 = 0;
            for (int i40 = i15; i40 < i16; i40++) {
                m mVar = mVarArr[i40];
                n.d(mVar);
                v vVarA = F.a(F.c(mVar));
                Integer numB = vVarA != null ? vVarA.b(mVar) : null;
                if (numB != null) {
                    int iIntValue = numB.intValue();
                    int iG4 = g12.g(mVar);
                    iMax = Math.max(iMax, iIntValue != Integer.MIN_VALUE ? numB.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = iG4;
                    }
                    iMax2 = Math.max(iMax2, iG4 - iIntValue);
                }
            }
        } else {
            iMax = 0;
            iMax2 = 0;
        }
        int i41 = i29 + i18;
        if (i41 < 0) {
            i41 = 0;
        }
        int iMax7 = Math.max(i41, i10);
        int iMax8 = Math.max(i39, Math.max(i11, iMax2 + iMax));
        int[] iArr3 = new int[i22];
        g12.c(iMax7, iArr2, iArr3, jVar);
        return g12.e(mVarArr, jVar, iMax, iArr3, iMax7, iMax8, iArr, i17, i15, i16);
    }
}
