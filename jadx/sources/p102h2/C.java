package p102h2;

import D1.J;
import G1.AbstractC0888j;
import G1.H;
import H1.h;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f36836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f36837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f36838j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f36839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f36840l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f36841m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f36842n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f36843o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f36844p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final h.k f36845q;

    private C(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, float f10, int i22, String str, h.k kVar) {
        this.f36829a = list;
        this.f36830b = i10;
        this.f36831c = i11;
        this.f36832d = i12;
        this.f36833e = i13;
        this.f36834f = i14;
        this.f36835g = i15;
        this.f36836h = i16;
        this.f36837i = i17;
        this.f36838j = i18;
        this.f36839k = i19;
        this.f36840l = i20;
        this.f36841m = i21;
        this.f36842n = f10;
        this.f36843o = i22;
        this.f36844p = str;
        this.f36845q = kVar;
    }

    public static C a(H h10) {
        return b(h10, false, null);
    }

    private static C b(H h10, boolean z10, h.k kVar) throws J {
        boolean z11;
        int i10;
        h.g gVarT;
        try {
            if (z10) {
                h10.c0(4);
            } else {
                h10.c0(21);
            }
            int iM = h10.M() & 3;
            int iM2 = h10.M();
            int iG = h10.g();
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                z11 = true;
                if (i12 >= iM2) {
                    break;
                }
                h10.c0(1);
                int iU = h10.U();
                for (int i14 = 0; i14 < iU; i14++) {
                    int iU2 = h10.U();
                    i13 += iU2 + 4;
                    h10.c0(iU2);
                }
                i12++;
            }
            h10.b0(iG);
            byte[] bArr = new byte[i13];
            h.k kVar2 = kVar;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            int i22 = -1;
            int i23 = -1;
            int i24 = -1;
            int i25 = -1;
            int i26 = -1;
            float f10 = 1.0f;
            String strH = null;
            int i27 = 0;
            int i28 = 0;
            while (i27 < iM2) {
                int iM3 = h10.M() & 63;
                int iU3 = h10.U();
                int i29 = i11;
                h.k kVarY = kVar2;
                while (i29 < iU3) {
                    int iU4 = h10.U();
                    boolean z12 = z11;
                    byte[] bArr2 = h.f6546a;
                    int i30 = iM;
                    System.arraycopy(bArr2, i11, bArr, i28, bArr2.length);
                    int length = i28 + bArr2.length;
                    System.arraycopy(h10.f(), h10.g(), bArr, length, iU4);
                    if (iM3 == 32 && i29 == 0) {
                        kVarY = h.y(bArr, length, length + iU4);
                        i10 = iM2;
                    } else {
                        if (iM3 == 33 && i29 == 0) {
                            h.C0084h c0084hU = h.u(bArr, length, length + iU4, kVarY);
                            i15 = c0084hU.f6580b + 1;
                            i16 = c0084hU.f6586h;
                            int i31 = c0084hU.f6587i;
                            int i32 = c0084hU.f6588j;
                            i10 = iM2;
                            int i33 = c0084hU.f6589k;
                            i20 = c0084hU.f6583e + 8;
                            i21 = c0084hU.f6584f + 8;
                            int i34 = c0084hU.f6592n;
                            int i35 = c0084hU.f6593o;
                            int i36 = c0084hU.f6594p;
                            float f11 = c0084hU.f6590l;
                            int i37 = c0084hU.f6591m;
                            h.c cVar = c0084hU.f6581c;
                            if (cVar != null) {
                                strH = AbstractC0888j.h(cVar.f6555a, cVar.f6556b, cVar.f6557c, cVar.f6558d, cVar.f6559e, cVar.f6560f);
                            }
                            f10 = f11;
                            i26 = i37;
                            i23 = i35;
                            i24 = i36;
                            i19 = i33;
                            i22 = i34;
                            i18 = i32;
                            i17 = i31;
                        } else {
                            i10 = iM2;
                            if (iM3 == 39 && i29 == 0 && (gVarT = h.t(bArr, length, length + iU4)) != null && kVarY != null) {
                                i11 = 0;
                                i25 = gVarT.f6573d == ((h.a) kVarY.f6601b.get(0)).f6551b ? 4 : 5;
                            }
                        }
                        i11 = 0;
                    }
                    i28 = length + iU4;
                    h10.c0(iU4);
                    i29++;
                    z11 = z12;
                    iM = i30;
                    iM2 = i10;
                }
                i27++;
                kVar2 = kVarY;
            }
            return new C(i13 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iM + 1, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, f10, i26, strH, kVar2);
        } catch (ArrayIndexOutOfBoundsException e10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Error parsing");
            sb2.append(z10 ? "L-HEVC config" : "HEVC config");
            throw J.a(sb2.toString(), e10);
        }
    }

    public static C c(H h10, h.k kVar) {
        return b(h10, true, kVar);
    }
}
