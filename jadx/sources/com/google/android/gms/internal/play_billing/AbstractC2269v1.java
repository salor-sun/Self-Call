package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC2269v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f31814a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f31815b = 0;

    static int a(byte[] bArr, int i10, C2264u1 c2264u1) throws C2226m2 {
        int i11 = i(bArr, i10, c2264u1);
        int i12 = c2264u1.f31801a;
        if (i12 < 0) {
            throw new C2226m2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i12 > bArr.length - i11) {
            throw new C2226m2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i12 == 0) {
            c2264u1.f31803c = F1.f31501r;
            return i11;
        }
        c2264u1.f31803c = F1.r(bArr, i11, i12);
        return i11 + i12;
    }

    static int b(byte[] bArr, int i10) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    static int c(L2 l10, byte[] bArr, int i10, int i11, int i12, C2264u1 c2264u1) throws C2226m2 {
        Object objE = l10.e();
        int iM = m(objE, l10, bArr, i10, i11, i12, c2264u1);
        l10.b(objE);
        c2264u1.f31803c = objE;
        return iM;
    }

    static int d(L2 l10, byte[] bArr, int i10, int i11, C2264u1 c2264u1) throws C2226m2 {
        Object objE = l10.e();
        int iN = n(objE, l10, bArr, i10, i11, c2264u1);
        l10.b(objE);
        c2264u1.f31803c = objE;
        return iN;
    }

    static int e(L2 l10, int i10, byte[] bArr, int i11, int i12, InterfaceC2200h2 interfaceC2200h2, C2264u1 c2264u1) throws C2226m2 {
        int iD = d(l10, bArr, i11, i12, c2264u1);
        interfaceC2200h2.add(c2264u1.f31803c);
        while (iD < i12) {
            int i13 = i(bArr, iD, c2264u1);
            if (i10 != c2264u1.f31801a) {
                break;
            }
            iD = d(l10, bArr, i13, i12, c2264u1);
            interfaceC2200h2.add(c2264u1.f31803c);
        }
        return iD;
    }

    static int f(byte[] bArr, int i10, InterfaceC2200h2 interfaceC2200h2, C2264u1 c2264u1) throws C2226m2 {
        C2176d2 c2176d2 = (C2176d2) interfaceC2200h2;
        int i11 = i(bArr, i10, c2264u1);
        int i12 = c2264u1.f31801a;
        if (i12 < 0) {
            throw new C2226m2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i12 > bArr.length - i11) {
            throw new C2226m2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i13 = i12 + i11;
        while (i11 < i13) {
            i11 = i(bArr, i11, c2264u1);
            c2176d2.c(c2264u1.f31801a);
        }
        if (i11 == i13) {
            return i11;
        }
        throw new C2226m2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int g(byte[] bArr, int i10, C2264u1 c2264u1) throws C2226m2 {
        int i11;
        int i12 = i(bArr, i10, c2264u1);
        int i13 = c2264u1.f31801a;
        if (i13 < 0) {
            throw new C2226m2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i13 == 0) {
            c2264u1.f31803c = "";
            return i12;
        }
        int i14 = AbstractC2222l3.f31711a;
        int length = bArr.length;
        if ((((length - i12) - i13) | i12 | i13) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i12), Integer.valueOf(i13)));
        }
        int i15 = i12 + i13;
        char[] cArr = new char[i13];
        int i16 = 0;
        while (i12 < i15) {
            byte b10 = bArr[i12];
            if (!AbstractC2201h3.d(b10)) {
                break;
            }
            i12++;
            cArr[i16] = (char) b10;
            i16++;
        }
        int i17 = i16;
        while (i12 < i15) {
            int i18 = i12 + 1;
            byte b11 = bArr[i12];
            if (AbstractC2201h3.d(b11)) {
                cArr[i17] = (char) b11;
                i17++;
                i12 = i18;
                while (i12 < i15) {
                    byte b12 = bArr[i12];
                    if (!AbstractC2201h3.d(b12)) {
                        break;
                    }
                    i12++;
                    cArr[i17] = (char) b12;
                    i17++;
                }
            } else {
                if (b11 < -32) {
                    if (i18 >= i15) {
                        throw new C2226m2("Protocol message had invalid UTF-8.");
                    }
                    i11 = i17 + 1;
                    i12 += 2;
                    AbstractC2201h3.c(b11, bArr[i18], cArr, i17);
                } else if (b11 < -16) {
                    if (i18 >= i15 - 1) {
                        throw new C2226m2("Protocol message had invalid UTF-8.");
                    }
                    i11 = i17 + 1;
                    int i19 = i12 + 2;
                    i12 += 3;
                    AbstractC2201h3.b(b11, bArr[i18], bArr[i19], cArr, i17);
                } else {
                    if (i18 >= i15 - 2) {
                        throw new C2226m2("Protocol message had invalid UTF-8.");
                    }
                    byte b13 = bArr[i18];
                    int i20 = i12 + 3;
                    byte b14 = bArr[i12 + 2];
                    i12 += 4;
                    AbstractC2201h3.a(b11, b13, b14, bArr[i20], cArr, i17);
                    i17 += 2;
                }
                i17 = i11;
            }
        }
        c2264u1.f31803c = new String(cArr, 0, i17);
        return i15;
    }

    static int h(int i10, byte[] bArr, int i11, int i12, C2159a3 c2159a3, C2264u1 c2264u1) throws C2226m2 {
        if ((i10 >>> 3) == 0) {
            throw new C2226m2("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iL = l(bArr, i11, c2264u1);
            c2159a3.j(i10, Long.valueOf(c2264u1.f31802b));
            return iL;
        }
        if (i13 == 1) {
            c2159a3.j(i10, Long.valueOf(p(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int i14 = i(bArr, i11, c2264u1);
            int i15 = c2264u1.f31801a;
            if (i15 < 0) {
                throw new C2226m2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i15 > bArr.length - i14) {
                throw new C2226m2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i15 == 0) {
                c2159a3.j(i10, F1.f31501r);
            } else {
                c2159a3.j(i10, F1.r(bArr, i14, i15));
            }
            return i14 + i15;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C2226m2("Protocol message contained an invalid tag (zero).");
            }
            c2159a3.j(i10, Integer.valueOf(b(bArr, i11)));
            return i11 + 4;
        }
        int i16 = (i10 & (-8)) | 4;
        C2159a3 c2159a3F = C2159a3.f();
        int i17 = c2264u1.f31805e + 1;
        c2264u1.f31805e = i17;
        q(i17);
        int i18 = 0;
        while (i11 < i12) {
            int i19 = i(bArr, i11, c2264u1);
            int i20 = c2264u1.f31801a;
            if (i20 == i16) {
                i18 = i20;
                i11 = i19;
                break;
            }
            i11 = h(i20, bArr, i19, i12, c2159a3F, c2264u1);
            i18 = i20;
        }
        c2264u1.f31805e--;
        if (i11 > i12 || i18 != i16) {
            throw new C2226m2("Failed to parse the message.");
        }
        c2159a3.j(i10, c2159a3F);
        return i11;
    }

    static int i(byte[] bArr, int i10, C2264u1 c2264u1) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return j(b10, bArr, i11, c2264u1);
        }
        c2264u1.f31801a = b10;
        return i11;
    }

    static int j(int i10, byte[] bArr, int i11, C2264u1 c2264u1) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            c2264u1.f31801a = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            c2264u1.f31801a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            c2264u1.f31801a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            c2264u1.f31801a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                c2264u1.f31801a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int k(int i10, byte[] bArr, int i11, int i12, InterfaceC2200h2 interfaceC2200h2, C2264u1 c2264u1) {
        C2176d2 c2176d2 = (C2176d2) interfaceC2200h2;
        int i13 = i(bArr, i11, c2264u1);
        c2176d2.c(c2264u1.f31801a);
        while (i13 < i12) {
            int i14 = i(bArr, i13, c2264u1);
            if (i10 != c2264u1.f31801a) {
                break;
            }
            i13 = i(bArr, i14, c2264u1);
            c2176d2.c(c2264u1.f31801a);
        }
        return i13;
    }

    static int l(byte[] bArr, int i10, C2264u1 c2264u1) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            c2264u1.f31802b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            b10 = b11;
            i12 = i14;
        }
        c2264u1.f31802b = j11;
        return i12;
    }

    static int m(Object obj, L2 l10, byte[] bArr, int i10, int i11, int i12, C2264u1 c2264u1) throws C2226m2 {
        int i13 = c2264u1.f31805e + 1;
        c2264u1.f31805e = i13;
        q(i13);
        int iZ = ((D2) l10).z(obj, bArr, i10, i11, i12, c2264u1);
        c2264u1.f31805e--;
        c2264u1.f31803c = obj;
        return iZ;
    }

    static int n(Object obj, L2 l10, byte[] bArr, int i10, int i11, C2264u1 c2264u1) throws C2226m2 {
        int iJ = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iJ = j(i12, bArr, iJ, c2264u1);
            i12 = c2264u1.f31801a;
        }
        int i13 = iJ;
        if (i12 < 0 || i12 > i11 - i13) {
            throw new C2226m2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = c2264u1.f31805e + 1;
        c2264u1.f31805e = i14;
        q(i14);
        int i15 = i13 + i12;
        l10.i(obj, bArr, i13, i15, c2264u1);
        c2264u1.f31805e--;
        c2264u1.f31803c = obj;
        return i15;
    }

    static int o(int i10, byte[] bArr, int i11, int i12, C2264u1 c2264u1) throws C2226m2 {
        if ((i10 >>> 3) == 0) {
            throw new C2226m2("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return l(bArr, i11, c2264u1);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return i(bArr, i11, c2264u1) + c2264u1.f31801a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new C2226m2("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = c2264u1.f31805e + 1;
        c2264u1.f31805e = i15;
        q(i15);
        int i16 = 0;
        while (i11 < i12) {
            i11 = i(bArr, i11, c2264u1);
            i16 = c2264u1.f31801a;
            if (i16 == i14) {
                break;
            }
            i11 = o(i16, bArr, i11, i12, c2264u1);
        }
        c2264u1.f31805e--;
        if (i11 > i12 || i16 != i14) {
            throw new C2226m2("Failed to parse the message.");
        }
        return i11;
    }

    static long p(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    private static void q(int i10) throws C2226m2 {
        if (i10 >= f31814a) {
            throw new C2226m2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
