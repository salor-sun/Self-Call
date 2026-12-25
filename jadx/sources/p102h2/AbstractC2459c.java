package p102h2;

import D1.C0734p;
import D1.C0739v;
import D1.J;
import G1.AbstractC0899v;
import G1.G;
import G1.H;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: h2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2459c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f36931a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX INFO: renamed from: h2.c$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f36932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f36935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f36936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36937f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f36938g;

        private b() {
            this.f36932a = true;
            this.f36933b = -1;
            this.f36934c = -1;
            this.f36935d = true;
            this.f36936e = 2;
            this.f36937f = 1;
            this.f36938g = 0;
        }
    }

    /* JADX INFO: renamed from: h2.c$c, reason: collision with other inner class name */
    public static final class C0480c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f36942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f36943e;

        private C0480c(int i10, int i11, int i12, int i13, int i14) {
            this.f36939a = i10;
            this.f36941c = i11;
            this.f36940b = i12;
            this.f36942d = i13;
            this.f36943e = i14;
        }
    }

    private static String a(int i10, int i11, int i12) {
        return Y.J("ac-4.%02d.%02d.%02d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public static void b(int i10, H h10) {
        h10.X(7);
        byte[] bArrF = h10.f();
        bArrF[0] = -84;
        bArrF[1] = 64;
        bArrF[2] = -1;
        bArrF[3] = -1;
        bArrF[4] = (byte) ((i10 >> 16) & 255);
        bArrF[5] = (byte) ((i10 >> 8) & 255);
        bArrF[6] = (byte) (i10 & 255);
    }

    private static int c(int i10, boolean z10, int i11) {
        int iD = d(i10);
        if (i10 != 11 && i10 != 12 && i10 != 13 && i10 != 14) {
            return iD;
        }
        if (!z10) {
            iD -= 2;
        }
        if (i11 != 0) {
            return i11 != 1 ? iD : iD - 2;
        }
        return iD - 4;
    }

    private static int d(int i10) {
        switch (i10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 5;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return 6;
            case 5:
            case 7:
            case 9:
                return 7;
            case 6:
            case 8:
            case 10:
                return 8;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 24;
            default:
                return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x011e  */
    /* JADX WARN: Code duplicated, block: B:73:0x013f  */
    public static C0739v e(H h10, String str, String str2, C0734p c0734p) throws J {
        int i10;
        int i11;
        int iC;
        boolean zG;
        int iH;
        int iH2;
        int iH3;
        int i12;
        boolean z10;
        boolean zG2;
        int i13;
        int iH4;
        G g10 = new G();
        g10.m(h10);
        int iB = g10.b();
        int iH5 = g10.h(3);
        if (iH5 > 1) {
            throw J.d("Unsupported AC-4 DSI version: " + iH5);
        }
        int iH6 = g10.h(7);
        int i14 = g10.g() ? 48000 : 44100;
        g10.r(4);
        int iH7 = g10.h(9);
        if (iH6 > 1) {
            if (iH5 == 0) {
                throw J.d("Invalid AC-4 DSI version: " + iH5);
            }
            if (g10.g()) {
                g10.r(16);
                if (g10.g()) {
                    g10.r(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                }
            }
        }
        if (iH5 == 1) {
            if (!l(g10)) {
                throw J.d("Invalid AC-4 DSI bitrate.");
            }
            g10.c();
        }
        b bVar = new b();
        int i15 = 0;
        while (true) {
            if (i15 < iH7) {
                if (iH5 == 0) {
                    zG = g10.g();
                    iH = g10.h(5);
                    iH2 = g10.h(5);
                    iH3 = 0;
                    i12 = 0;
                    z10 = false;
                } else {
                    int iH8 = g10.h(8);
                    iH3 = g10.h(8);
                    if (iH3 == 255) {
                        iH3 += g10.h(16);
                    }
                    if (iH8 > 2) {
                        g10.r(iH3 * 8);
                        i15++;
                    } else {
                        int iB2 = (iB - g10.b()) / 8;
                        int iH9 = g10.h(5);
                        iH2 = iH8;
                        iH = iH9;
                        z10 = iH9 == 31;
                        i12 = iB2;
                        zG = false;
                    }
                }
                bVar.f36937f = iH2;
                if (zG || z10 || iH != 6) {
                    bVar.f36938g = g10.h(3);
                    if (g10.g()) {
                        g10.r(5);
                    }
                    g10.r(2);
                    int i16 = 1;
                    if (iH5 == 1 && (iH2 == 1 || iH2 == 2)) {
                        g10.r(2);
                    }
                    g10.r(5);
                    g10.r(10);
                    if (iH5 == 1) {
                        if (iH2 > 0) {
                            bVar.f36932a = g10.g();
                        }
                        if (bVar.f36932a) {
                            if (iH2 != 1) {
                                i13 = 2;
                                if (iH2 == 2) {
                                    iH4 = g10.h(5);
                                    if (iH4 >= 0 && iH4 <= 15) {
                                        bVar.f36933b = iH4;
                                    }
                                    if (iH4 >= 11 || iH4 > 14) {
                                        i13 = 2;
                                    } else {
                                        bVar.f36935d = g10.g();
                                        i13 = 2;
                                        bVar.f36936e = g10.h(2);
                                    }
                                }
                            } else {
                                iH4 = g10.h(5);
                                if (iH4 >= 0) {
                                    bVar.f36933b = iH4;
                                }
                                if (iH4 >= 11) {
                                    i13 = 2;
                                } else {
                                    i13 = 2;
                                }
                            }
                            g10.r(24);
                            i16 = 1;
                        } else {
                            i13 = 2;
                        }
                        if (iH2 == i16 || iH2 == i13) {
                            if (g10.g() && g10.g()) {
                                g10.r(i13);
                            }
                            if (g10.g()) {
                                g10.q();
                                int i17 = 8;
                                int iH10 = g10.h(8);
                                int i18 = 0;
                                while (i18 < iH10) {
                                    g10.r(i17);
                                    i18++;
                                    i17 = 8;
                                }
                            }
                        }
                    }
                    if (!zG && !z10) {
                        g10.q();
                        if (iH == 0 || iH == 1 || iH == 2) {
                            if (iH2 == 0) {
                                for (int i19 = 0; i19 < 2; i19++) {
                                    i(g10, bVar);
                                }
                            } else {
                                for (int i20 = 0; i20 < 2; i20++) {
                                    j(g10, bVar);
                                }
                            }
                        } else if (iH == 3 || iH == 4) {
                            if (iH2 == 0) {
                                for (int i21 = 0; i21 < 3; i21++) {
                                    i(g10, bVar);
                                }
                            } else {
                                for (int i22 = 0; i22 < 3; i22++) {
                                    j(g10, bVar);
                                }
                            }
                        } else if (iH != 5) {
                            int iH11 = g10.h(7);
                            for (int i23 = 0; i23 < iH11; i23++) {
                                g10.r(8);
                            }
                        } else if (iH2 == 0) {
                            i(g10, bVar);
                        } else {
                            int iH12 = g10.h(3);
                            for (int i24 = 0; i24 < iH12 + 2; i24++) {
                                j(g10, bVar);
                            }
                        }
                    } else if (iH2 == 0) {
                        i(g10, bVar);
                    } else {
                        j(g10, bVar);
                    }
                    g10.q();
                    zG2 = g10.g();
                } else {
                    zG2 = true;
                }
                if (zG2) {
                    int iH13 = g10.h(7);
                    for (int i25 = 0; i25 < iH13; i25++) {
                        g10.r(15);
                    }
                }
                if (iH2 > 0) {
                    if (g10.g() && !l(g10)) {
                        throw J.d("Can't parse bitrate DSI.");
                    }
                    if (g10.g()) {
                        g10.c();
                        g10.s(g10.h(16));
                        int iH14 = g10.h(5);
                        for (int i26 = 0; i26 < iH14; i26++) {
                            g10.r(3);
                            g10.r(8);
                        }
                    }
                }
                i10 = 8;
                g10.c();
                if (iH5 == 1) {
                    int iB3 = ((iB - g10.b()) / 8) - i12;
                    if (iH3 < iB3) {
                        throw J.d("pres_bytes is smaller than presentation bytes read.");
                    }
                    g10.s(iH3 - iB3);
                }
                if (bVar.f36932a && bVar.f36933b == -1) {
                    throw J.d("Can't determine channel mode of presentation " + i15);
                }
            } else {
                i10 = 8;
            }
            if (bVar.f36932a) {
                iC = c(bVar.f36933b, bVar.f36935d, bVar.f36936e);
            } else {
                int i27 = bVar.f36934c;
                if (i27 > 0) {
                    int i28 = i27 + 1;
                    if (bVar.f36938g == 4 && i28 == 17) {
                        i28 = 21;
                    }
                    iC = i28;
                } else {
                    int i29 = bVar.f36938g;
                    if (i29 == 0) {
                        i11 = 2;
                    } else if (i29 != 1) {
                        i11 = 2;
                        if (i29 == 2) {
                            iC = i10;
                        } else if (i29 == 3) {
                            iC = 10;
                        } else if (i29 != 4) {
                            AbstractC0899v.i("Ac4Util", "AC-4 level " + bVar.f36938g + " has not been defined.");
                        } else {
                            iC = 12;
                        }
                    } else {
                        iC = 6;
                    }
                    iC = i11;
                }
            }
            if (iC > 0) {
                return new C0739v.b().j0(str).y0("audio/ac4").T(iC).z0(i14).c0(c0734p).n0(str2).U(a(iH6, bVar.f36937f, bVar.f36938g)).P();
            }
            throw J.d("Cannot determine channel count of presentation.");
        }
    }

    public static int f(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return g(new G(bArr)).f36943e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    public static C0480c g(G g10) {
        int i10;
        int i11;
        int i12;
        int iH = g10.h(16);
        int iH2 = g10.h(16);
        if (iH2 == 65535) {
            iH2 = g10.h(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i13 = iH2 + i10;
        if (iH == 44097) {
            i13 += 2;
        }
        int i14 = i13;
        int iH3 = g10.h(2);
        if (iH3 == 3) {
            iH3 += k(g10, 2);
        }
        int i15 = iH3;
        int iH4 = g10.h(10);
        if (g10.g() && g10.h(3) > 0) {
            g10.r(2);
        }
        int i16 = 48000;
        if (!g10.g()) {
            i16 = 44100;
        }
        int iH5 = g10.h(4);
        if (i16 != 44100 || iH5 != 13) {
            if (i16 == 48000) {
                int[] iArr = f36931a;
                if (iH5 < iArr.length) {
                    int i17 = iArr[iH5];
                    int i18 = iH4 % 5;
                    if (i18 == 1) {
                        if (iH5 != 3 || iH5 == 8) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (i18 != 2) {
                        if (i18 == 3) {
                            if (iH5 != 3) {
                            }
                            i11 = i17 + 1;
                        } else if (i18 == 4 && (iH5 == 3 || iH5 == 8 || iH5 == 11)) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (iH5 == 8 || iH5 == 11) {
                        i11 = i17 + 1;
                    } else {
                        i12 = i17;
                    }
                } else {
                    i11 = 0;
                }
            } else {
                i11 = 0;
            }
            return new C0480c(i15, 2, i16, i14, i12);
        }
        i11 = f36931a[iH5];
        i12 = i11;
        return new C0480c(i15, 2, i16, i14, i12);
    }

    public static int h(byte[] bArr, int i10) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i12 == 65535) {
            i12 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    private static void i(G g10, b bVar) throws J {
        int iH = g10.h(5);
        g10.r(2);
        if (g10.g()) {
            g10.r(5);
        }
        if (iH >= 7 && iH <= 10) {
            g10.q();
        }
        if (g10.g()) {
            int iH2 = g10.h(3);
            if (bVar.f36933b == -1 && iH >= 0 && iH <= 15 && (iH2 == 0 || iH2 == 1)) {
                bVar.f36933b = iH;
            }
            if (g10.g()) {
                m(g10);
            }
        }
    }

    private static void j(G g10, b bVar) throws J {
        g10.r(2);
        boolean zG = g10.g();
        int iH = g10.h(8);
        for (int i10 = 0; i10 < iH; i10++) {
            g10.r(2);
            if (g10.g()) {
                g10.r(5);
            }
            if (zG) {
                g10.r(24);
            } else {
                if (g10.g()) {
                    if (!g10.g()) {
                        g10.r(4);
                    }
                    bVar.f36934c = g10.h(6) + 1;
                }
                g10.r(4);
            }
        }
        if (g10.g()) {
            g10.r(3);
            if (g10.g()) {
                m(g10);
            }
        }
    }

    private static int k(G g10, int i10) {
        int i11 = 0;
        while (true) {
            int iH = i11 + g10.h(i10);
            if (!g10.g()) {
                return iH;
            }
            i11 = (iH + 1) << i10;
        }
    }

    private static boolean l(G g10) {
        if (g10.b() < 66) {
            return false;
        }
        g10.r(66);
        return true;
    }

    private static void m(G g10) throws J {
        int iH = g10.h(6);
        if (iH < 2 || iH > 42) {
            throw J.d(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iH)));
        }
        g10.r(iH * 8);
    }
}
