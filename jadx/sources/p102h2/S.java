package p102h2;

import D1.H;
import D1.J;
import G1.AbstractC0899v;
import G1.Y;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f36896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f36897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36898c;

        public a(String str, String[] strArr, int i10) {
            this.f36896a = str;
            this.f36897b = strArr;
            this.f36898c = i10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f36899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36901c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f36902d;

        public b(boolean z10, int i10, int i11, int i12) {
            this.f36899a = z10;
            this.f36900b = i10;
            this.f36901c = i11;
            this.f36902d = i12;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36905c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f36906d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f36907e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f36908f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f36909g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f36910h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f36911i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final byte[] f36912j;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, byte[] bArr) {
            this.f36903a = i10;
            this.f36904b = i11;
            this.f36905c = i12;
            this.f36906d = i13;
            this.f36907e = i14;
            this.f36908f = i15;
            this.f36909g = i16;
            this.f36910h = i17;
            this.f36911i = z10;
            this.f36912j = bArr;
        }
    }

    public static int[] a(int i10) {
        if (i10 == 3) {
            return new int[]{0, 2, 1};
        }
        if (i10 == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i10 == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i10 == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i10 != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    public static int b(int i10) {
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    private static long c(long j10, long j11) {
        return (long) Math.floor(Math.pow(j10, 1.0d / j11));
    }

    public static H d(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = (String) list.get(i10);
            String[] strArrU1 = Y.u1(str, "=");
            if (strArrU1.length != 2) {
                AbstractC0899v.i("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrU1[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(p270t2.a.d(new G1.H(Base64.decode(strArrU1[1], 0))));
                } catch (RuntimeException e10) {
                    AbstractC0899v.j("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new p340y2.a(strArrU1[0], strArrU1[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new H(arrayList);
    }

    public static AbstractC1937u e(byte[] bArr) {
        G1.H h10 = new G1.H(bArr);
        h10.c0(1);
        int i10 = 0;
        while (h10.a() > 0 && h10.n() == 255) {
            i10 += 255;
            h10.c0(1);
        }
        int iM = i10 + h10.M();
        int i11 = 0;
        while (h10.a() > 0 && h10.n() == 255) {
            i11 += 255;
            h10.c0(1);
        }
        int iM2 = i11 + h10.M();
        byte[] bArr2 = new byte[iM];
        int iG = h10.g();
        System.arraycopy(bArr, iG, bArr2, 0, iM);
        int i12 = iG + iM + iM2;
        int length = bArr.length - i12;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i12, bArr3, 0, length);
        return AbstractC1937u.H(bArr2, bArr3);
    }

    private static void f(Q q10) throws J {
        int iD = q10.d(6) + 1;
        for (int i10 = 0; i10 < iD; i10++) {
            int iD2 = q10.d(16);
            if (iD2 == 0) {
                q10.e(8);
                q10.e(16);
                q10.e(16);
                q10.e(6);
                q10.e(8);
                int iD3 = q10.d(4) + 1;
                for (int i11 = 0; i11 < iD3; i11++) {
                    q10.e(8);
                }
            } else {
                if (iD2 != 1) {
                    throw J.a("floor type greater than 1 not decodable: " + iD2, null);
                }
                int iD4 = q10.d(5);
                int[] iArr = new int[iD4];
                int i12 = -1;
                for (int i13 = 0; i13 < iD4; i13++) {
                    int iD5 = q10.d(4);
                    iArr[i13] = iD5;
                    if (iD5 > i12) {
                        i12 = iD5;
                    }
                }
                int i14 = i12 + 1;
                int[] iArr2 = new int[i14];
                for (int i15 = 0; i15 < i14; i15++) {
                    iArr2[i15] = q10.d(3) + 1;
                    int iD6 = q10.d(2);
                    if (iD6 > 0) {
                        q10.e(8);
                    }
                    for (int i16 = 0; i16 < (1 << iD6); i16++) {
                        q10.e(8);
                    }
                }
                q10.e(2);
                int iD7 = q10.d(4);
                int i17 = 0;
                int i18 = 0;
                for (int i19 = 0; i19 < iD4; i19++) {
                    i17 += iArr2[iArr[i19]];
                    while (i18 < i17) {
                        q10.e(iD7);
                        i18++;
                    }
                }
            }
        }
    }

    private static void g(int i10, Q q10) throws J {
        int iD = q10.d(6) + 1;
        for (int i11 = 0; i11 < iD; i11++) {
            int iD2 = q10.d(16);
            if (iD2 != 0) {
                AbstractC0899v.d("VorbisUtil", "mapping type other than 0 not supported: " + iD2);
            } else {
                int iD3 = q10.c() ? q10.d(4) + 1 : 1;
                if (q10.c()) {
                    int iD4 = q10.d(8) + 1;
                    for (int i12 = 0; i12 < iD4; i12++) {
                        int i13 = i10 - 1;
                        q10.e(b(i13));
                        q10.e(b(i13));
                    }
                }
                if (q10.d(2) != 0) {
                    throw J.a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iD3 > 1) {
                    for (int i14 = 0; i14 < i10; i14++) {
                        q10.e(4);
                    }
                }
                for (int i15 = 0; i15 < iD3; i15++) {
                    q10.e(8);
                    q10.e(8);
                    q10.e(8);
                }
            }
        }
    }

    private static b[] h(Q q10) {
        int iD = q10.d(6) + 1;
        b[] bVarArr = new b[iD];
        for (int i10 = 0; i10 < iD; i10++) {
            bVarArr[i10] = new b(q10.c(), q10.d(16), q10.d(16), q10.d(8));
        }
        return bVarArr;
    }

    private static void i(Q q10) throws J {
        int iD = q10.d(6) + 1;
        for (int i10 = 0; i10 < iD; i10++) {
            if (q10.d(16) > 2) {
                throw J.a("residueType greater than 2 is not decodable", null);
            }
            q10.e(24);
            q10.e(24);
            q10.e(24);
            int iD2 = q10.d(6) + 1;
            q10.e(8);
            int[] iArr = new int[iD2];
            for (int i11 = 0; i11 < iD2; i11++) {
                iArr[i11] = ((q10.c() ? q10.d(5) : 0) * 8) + q10.d(3);
            }
            for (int i12 = 0; i12 < iD2; i12++) {
                for (int i13 = 0; i13 < 8; i13++) {
                    if ((iArr[i12] & (1 << i13)) != 0) {
                        q10.e(8);
                    }
                }
            }
        }
    }

    public static a j(G1.H h10) {
        return k(h10, true, true);
    }

    public static a k(G1.H h10, boolean z10, boolean z11) throws J {
        if (z10) {
            o(3, h10, false);
        }
        String strJ = h10.J((int) h10.C());
        int length = strJ.length();
        long jC = h10.C();
        String[] strArr = new String[(int) jC];
        int length2 = length + 15;
        for (int i10 = 0; i10 < jC; i10++) {
            String strJ2 = h10.J((int) h10.C());
            strArr[i10] = strJ2;
            length2 = length2 + 4 + strJ2.length();
        }
        if (z11 && (h10.M() & 1) == 0) {
            throw J.a("framing bit expected to be set", null);
        }
        return new a(strJ, strArr, length2 + 1);
    }

    public static c l(G1.H h10) throws J {
        o(1, h10, false);
        int iD = h10.D();
        int iM = h10.M();
        int iD2 = h10.D();
        int iZ = h10.z();
        if (iZ <= 0) {
            iZ = -1;
        }
        int iZ2 = h10.z();
        if (iZ2 <= 0) {
            iZ2 = -1;
        }
        int iZ3 = h10.z();
        if (iZ3 <= 0) {
            iZ3 = -1;
        }
        int iM2 = h10.M();
        return new c(iD, iM, iD2, iZ, iZ2, iZ3, (int) Math.pow(2.0d, iM2 & 15), (int) Math.pow(2.0d, (iM2 & 240) >> 4), (h10.M() & 1) > 0, Arrays.copyOf(h10.f(), h10.j()));
    }

    public static b[] m(G1.H h10, int i10) throws J {
        o(5, h10, false);
        int iM = h10.M() + 1;
        Q q10 = new Q(h10.f());
        q10.e(h10.g() * 8);
        for (int i11 = 0; i11 < iM; i11++) {
            n(q10);
        }
        int iD = q10.d(6) + 1;
        for (int i12 = 0; i12 < iD; i12++) {
            if (q10.d(16) != 0) {
                throw J.a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        f(q10);
        i(q10);
        g(i10, q10);
        b[] bVarArrH = h(q10);
        if (q10.c()) {
            return bVarArrH;
        }
        throw J.a("framing bit after modes not set as expected", null);
    }

    private static void n(Q q10) throws J {
        long jC;
        if (q10.d(24) != 5653314) {
            throw J.a("expected code book to start with [0x56, 0x43, 0x42] at " + q10.b(), null);
        }
        int iD = q10.d(16);
        int iD2 = q10.d(24);
        int iD3 = 0;
        if (q10.c()) {
            q10.e(5);
            while (iD3 < iD2) {
                iD3 += q10.d(b(iD2 - iD3));
            }
        } else {
            boolean zC = q10.c();
            while (iD3 < iD2) {
                if (!zC) {
                    q10.e(5);
                } else if (q10.c()) {
                    q10.e(5);
                }
                iD3++;
            }
        }
        int iD4 = q10.d(4);
        if (iD4 > 2) {
            throw J.a("lookup type greater than 2 not decodable: " + iD4, null);
        }
        if (iD4 == 1 || iD4 == 2) {
            q10.e(32);
            q10.e(32);
            int iD5 = q10.d(4) + 1;
            q10.e(1);
            if (iD4 == 1) {
                jC = iD != 0 ? c(iD2, iD) : 0L;
            } else {
                jC = ((long) iD) * ((long) iD2);
            }
            q10.e((int) (jC * ((long) iD5)));
        }
    }

    public static boolean o(int i10, G1.H h10, boolean z10) throws J {
        if (h10.a() < 7) {
            if (z10) {
                return false;
            }
            throw J.a("too short header: " + h10.a(), null);
        }
        if (h10.M() != i10) {
            if (z10) {
                return false;
            }
            throw J.a("expected header type " + Integer.toHexString(i10), null);
        }
        if (h10.M() == 118 && h10.M() == 111 && h10.M() == 114 && h10.M() == 98 && h10.M() == 105 && h10.M() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw J.a("expected characters 'vorbis'", null);
    }
}
