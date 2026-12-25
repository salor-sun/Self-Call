package p102h2;

import D1.C0734p;
import D1.C0739v;
import G1.G;
import G1.H;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: h2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2458b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f36918a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f36919b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f36920c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f36921d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f36922e = {32, 40, 48, 56, 64, 80, 96, 112, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, 160, 192, 224, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, 320, 384, 448, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f36923f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: h2.b$b, reason: collision with other inner class name */
    public static final class C0479b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f36924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f36927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f36928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f36929f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f36930g;

        private C0479b(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f36924a = str;
            this.f36925b = i10;
            this.f36927d = i11;
            this.f36926c = i12;
            this.f36928e = i13;
            this.f36929f = i14;
            this.f36930g = i15;
        }
    }

    private static int a(int i10, int i11, int i12) {
        return (i10 * i11) / (i12 * 32);
    }

    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i10 = iPosition; i10 <= iLimit; i10++) {
            if ((Y.S(byteBuffer, i10 + 4) & (-2)) == -126718022) {
                return i10 - iPosition;
            }
        }
        return -1;
    }

    private static int c(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = f36919b;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = f36923f;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return (iArr2[i12] + (i11 % 2)) * 2;
        }
        int i14 = f36922e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    public static C0739v d(H h10, String str, String str2, C0734p c0734p) {
        G g10 = new G();
        g10.m(h10);
        int i10 = f36919b[g10.h(2)];
        g10.r(8);
        int i11 = f36921d[g10.h(3)];
        if (g10.h(1) != 0) {
            i11++;
        }
        int i12 = f36922e[g10.h(5)] * 1000;
        g10.c();
        h10.b0(g10.d());
        return new C0739v.b().j0(str).y0("audio/ac3").T(i11).z0(i10).c0(c0734p).n0(str2).S(i12).t0(i12).P();
    }

    public static int e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f36918a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
        }
        return 1536;
    }

    public static C0479b f(G g10) {
        int iC;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iE = g10.e();
        g10.r(40);
        boolean z10 = g10.h(5) > 10;
        g10.p(iE);
        int i19 = -1;
        if (z10) {
            g10.r(16);
            int iH = g10.h(2);
            if (iH == 0) {
                i19 = 0;
            } else if (iH == 1) {
                i19 = 1;
            } else if (iH == 2) {
                i19 = 2;
            }
            g10.r(3);
            iC = (g10.h(11) + 1) * 2;
            int iH2 = g10.h(2);
            if (iH2 == 3) {
                i10 = f36920c[g10.h(2)];
                i14 = 3;
                i15 = 6;
            } else {
                int iH3 = g10.h(2);
                int i20 = f36918a[iH3];
                i14 = iH3;
                i10 = f36919b[iH2];
                i15 = i20;
            }
            i12 = i15 * IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            int iA = a(iC, i10, i15);
            int iH4 = g10.h(3);
            boolean zG = g10.g();
            i11 = f36921d[iH4] + (zG ? 1 : 0);
            g10.r(10);
            if (g10.g()) {
                g10.r(8);
            }
            if (iH4 == 0) {
                g10.r(5);
                if (g10.g()) {
                    g10.r(8);
                }
            }
            if (i19 == 1 && g10.g()) {
                g10.r(16);
            }
            if (g10.g()) {
                if (iH4 > 2) {
                    g10.r(2);
                }
                if ((iH4 & 1) == 0 || iH4 <= 2) {
                    i17 = 6;
                } else {
                    i17 = 6;
                    g10.r(6);
                }
                if ((iH4 & 4) != 0) {
                    g10.r(i17);
                }
                if (zG && g10.g()) {
                    g10.r(5);
                }
                if (i19 == 0) {
                    if (g10.g()) {
                        i18 = 6;
                        g10.r(6);
                    } else {
                        i18 = 6;
                    }
                    if (iH4 == 0 && g10.g()) {
                        g10.r(i18);
                    }
                    if (g10.g()) {
                        g10.r(i18);
                    }
                    int iH5 = g10.h(2);
                    if (iH5 == 1) {
                        g10.r(5);
                    } else if (iH5 == 2) {
                        g10.r(12);
                    } else if (iH5 == 3) {
                        int iH6 = g10.h(5);
                        if (g10.g()) {
                            g10.r(5);
                            if (g10.g()) {
                                g10.r(4);
                            }
                            if (g10.g()) {
                                g10.r(4);
                            }
                            if (g10.g()) {
                                g10.r(4);
                            }
                            if (g10.g()) {
                                g10.r(4);
                            }
                            if (g10.g()) {
                                g10.r(4);
                            }
                            if (g10.g()) {
                                g10.r(4);
                            }
                            if (g10.g()) {
                                g10.r(4);
                            }
                            if (g10.g()) {
                                if (g10.g()) {
                                    g10.r(4);
                                }
                                if (g10.g()) {
                                    g10.r(4);
                                }
                            }
                        }
                        if (g10.g()) {
                            g10.r(5);
                            if (g10.g()) {
                                g10.r(7);
                                if (g10.g()) {
                                    g10.r(8);
                                }
                            }
                        }
                        g10.r((iH6 + 2) * 8);
                        g10.c();
                    }
                    if (iH4 < 2) {
                        if (g10.g()) {
                            g10.r(14);
                        }
                        if (iH4 == 0 && g10.g()) {
                            g10.r(14);
                        }
                    }
                    if (g10.g()) {
                        if (i14 == 0) {
                            g10.r(5);
                        } else {
                            for (int i21 = 0; i21 < i15; i21++) {
                                if (g10.g()) {
                                    g10.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (g10.g()) {
                g10.r(5);
                if (iH4 == 2) {
                    g10.r(4);
                }
                if (iH4 >= 6) {
                    g10.r(2);
                }
                if (g10.g()) {
                    g10.r(8);
                }
                if (iH4 == 0 && g10.g()) {
                    g10.r(8);
                }
                if (iH2 < 3) {
                    g10.q();
                }
            }
            if (i19 == 0 && i14 != 3) {
                g10.q();
            }
            if (i19 == 2 && (i14 == 3 || g10.g())) {
                i16 = 6;
                g10.r(6);
            } else {
                i16 = 6;
            }
            str = (g10.g() && g10.h(i16) == 1 && g10.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i13 = iA;
        } else {
            g10.r(32);
            int iH7 = g10.h(2);
            String str2 = iH7 == 3 ? null : "audio/ac3";
            int iH8 = g10.h(6);
            int i22 = f36922e[iH8 / 2] * 1000;
            iC = c(iH7, iH8);
            g10.r(8);
            int iH9 = g10.h(3);
            if ((iH9 & 1) != 0 && iH9 != 1) {
                g10.r(2);
            }
            if ((iH9 & 4) != 0) {
                g10.r(2);
            }
            if (iH9 == 2) {
                g10.r(2);
            }
            int[] iArr = f36919b;
            i10 = iH7 < iArr.length ? iArr[iH7] : -1;
            i11 = f36921d[iH9] + (g10.g() ? 1 : 0);
            i12 = 1536;
            str = str2;
            i13 = i22;
        }
        return new C0479b(str, i19, i11, i10, iC, i12, i13);
    }

    public static int g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b10 = bArr[4];
        return c((b10 & 192) >> 6, b10 & 63);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static C0739v h(H h10, String str, String str2, C0734p c0734p) {
        String str3;
        G g10 = new G();
        g10.m(h10);
        int iH = g10.h(13) * 1000;
        g10.r(3);
        int i10 = f36919b[g10.h(2)];
        g10.r(10);
        int i11 = f36921d[g10.h(3)];
        if (g10.h(1) != 0) {
            i11++;
        }
        g10.r(3);
        int iH2 = g10.h(4);
        g10.r(1);
        if (iH2 > 0) {
            g10.r(6);
            if (g10.h(1) != 0) {
                i11 += 2;
            }
            g10.r(1);
        }
        if (g10.b() > 7) {
            g10.r(7);
            if (g10.h(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        g10.c();
        h10.b0(g10.d());
        return new C0739v.b().j0(str).y0(str3).T(i11).z0(i10).c0(c0734p).n0(str2).t0(iH).P();
    }

    public static int i(ByteBuffer byteBuffer, int i10) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                return 40 << ((bArr[(b10 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
