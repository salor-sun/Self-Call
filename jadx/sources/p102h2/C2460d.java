package p102h2;

import D1.J;
import G1.AbstractC0888j;
import G1.H;
import H1.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: h2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2460d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f36951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f36952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f36953j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f36954k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f36955l;

    private C2460d(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, String str) {
        this.f36944a = list;
        this.f36945b = i10;
        this.f36946c = i11;
        this.f36947d = i12;
        this.f36948e = i13;
        this.f36949f = i14;
        this.f36950g = i15;
        this.f36951h = i16;
        this.f36952i = i17;
        this.f36953j = i18;
        this.f36954k = f10;
        this.f36955l = str;
    }

    private static byte[] a(H h10) {
        int iU = h10.U();
        int iG = h10.g();
        h10.c0(iU);
        return AbstractC0888j.j(h10.f(), iG, iU);
    }

    public static C2460d b(H h10) throws J {
        String strF;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f10;
        int i16;
        int i17;
        try {
            h10.c0(4);
            int iM = (h10.M() & 3) + 1;
            if (iM == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM2 = h10.M() & 31;
            for (int i18 = 0; i18 < iM2; i18++) {
                arrayList.add(a(h10));
            }
            int iM3 = h10.M();
            for (int i19 = 0; i19 < iM3; i19++) {
                arrayList.add(a(h10));
            }
            if (iM2 > 0) {
                h.m mVarC = h.C((byte[]) arrayList.get(0), h.f6546a.length, ((byte[]) arrayList.get(0)).length);
                int i20 = mVarC.f6613f;
                int i21 = mVarC.f6614g;
                int i22 = mVarC.f6616i + 8;
                int i23 = mVarC.f6617j + 8;
                int i24 = mVarC.f6624q;
                int i25 = mVarC.f6625r;
                int i26 = mVarC.f6626s;
                int i27 = mVarC.f6627t;
                float f11 = mVarC.f6615h;
                strF = AbstractC0888j.f(mVarC.f6608a, mVarC.f6609b, mVarC.f6610c);
                i14 = i26;
                i15 = i27;
                f10 = f11;
                i13 = i23;
                i16 = i24;
                i17 = i25;
                i10 = i20;
                i11 = i21;
                i12 = i22;
            } else {
                strF = null;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = 16;
                f10 = 1.0f;
                i16 = -1;
                i17 = -1;
            }
            return new C2460d(arrayList, iM, i10, i11, i12, i13, i16, i17, i14, i15, f10, strF);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw J.a("Error parsing AVC config", e10);
        }
    }
}
