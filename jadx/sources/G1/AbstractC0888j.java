package G1;

import D1.C0729k;
import D1.C0739v;
import android.util.Pair;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: G1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0888j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f6171a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f6172b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f6173c = Pattern.compile("^\\D?(\\d+)$");

    private static int A(int i10) {
        int i11 = 17;
        if (i10 != 17) {
            i11 = 20;
            if (i10 != 20) {
                i11 = 23;
                if (i10 != 23) {
                    i11 = 29;
                    if (i10 != 29) {
                        i11 = 39;
                        if (i10 != 39) {
                            i11 = 42;
                            if (i10 != 42) {
                                switch (i10) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i11;
    }

    public static Pair B(byte[] bArr) {
        H h10 = new H(bArr);
        h10.b0(9);
        int iM = h10.M();
        h10.b0(20);
        return Pair.create(Integer.valueOf(h10.Q()), Integer.valueOf(iM));
    }

    public static boolean C(List list) {
        return list.size() == 1 && ((byte[]) list.get(0)).length == 1 && ((byte[]) list.get(0))[0] == 1;
    }

    public static byte[][] D(byte[] bArr) {
        if (!z(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iN = 0;
        do {
            arrayList.add(Integer.valueOf(iN));
            iN = n(bArr, iN + f6171a.length);
        } while (iN != -1);
        byte[][] bArr2 = new byte[arrayList.size()][];
        int i10 = 0;
        while (i10 < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i10)).intValue();
            int iIntValue2 = (i10 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i10 + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr3 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr3, 0, iIntValue2);
            bArr2[i10] = bArr3;
            i10++;
        }
        return bArr2;
    }

    private static int E(int i10) {
        if (i10 == 10) {
            return 1;
        }
        if (i10 == 11) {
            return 2;
        }
        if (i10 == 20) {
            return 4;
        }
        if (i10 == 21) {
            return 8;
        }
        if (i10 == 30) {
            return 16;
        }
        if (i10 == 31) {
            return 32;
        }
        if (i10 == 40) {
            return 64;
        }
        if (i10 == 41) {
            return IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }
        if (i10 == 50) {
            return IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
        }
        if (i10 == 51) {
            return IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
        }
        switch (i10) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    private static int F(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? -1 : 8;
        }
        return 4;
    }

    private static int a(int i10, int i11) {
        if (i10 == 0) {
            return i11 == 0 ? 257 : -1;
        }
        if (i10 == 1) {
            if (i11 == 0) {
                return 513;
            }
            return i11 == 1 ? 514 : -1;
        }
        if (i10 != 2) {
            return -1;
        }
        if (i11 == 1) {
            return 1026;
        }
        return i11 == 2 ? 1028 : -1;
    }

    private static int b(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 4;
        }
        if (i10 != 3) {
            return i10 != 4 ? -1 : 16;
        }
        return 8;
    }

    private static int c(int i10) {
        switch (i10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
            case 8:
                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
            case 9:
                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
            case 10:
                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int d(int i10) {
        switch (i10) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i10) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
                    default:
                        switch (i10) {
                            case 30:
                                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                            case 31:
                                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
                            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                            default:
                                switch (i10) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i10) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    private static int e(int i10) {
        if (i10 == 66) {
            return 1;
        }
        if (i10 == 77) {
            return 2;
        }
        if (i10 == 88) {
            return 4;
        }
        if (i10 == 100) {
            return 8;
        }
        if (i10 == 110) {
            return 16;
        }
        if (i10 != 122) {
            return i10 != 244 ? -1 : 64;
        }
        return 32;
    }

    public static String f(int i10, int i11, int i12) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public static List g(boolean z10) {
        return Collections.singletonList(z10 ? new byte[]{1} : new byte[]{0});
    }

    public static String h(int i10, boolean z10, int i11, int i12, int[] iArr, int i13) {
        StringBuilder sb2 = new StringBuilder(Y.J("hvc1.%s%d.%X.%c%d", f6172b[i10], Integer.valueOf(i11), Integer.valueOf(i12), Character.valueOf(z10 ? 'H' : 'L'), Integer.valueOf(i13)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i14 = 0; i14 < length; i14++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i14])));
        }
        return sb2.toString();
    }

    public static String i(byte[] bArr) {
        H h10 = new H(bArr);
        h10.d0();
        h10.c0(4);
        int iM = h10.M();
        int iM2 = h10.M();
        h10.c0(1);
        h10.d0();
        h10.d0();
        String strJ = h10.J(4);
        if (strJ.equals("mp4a")) {
            h10.d0();
            h10.c0(2);
            G g10 = new G();
            g10.m(h10);
            int iH = g10.h(5);
            if (iH == 31) {
                iH = g10.h(6) + 32;
            }
            strJ = strJ + ".40." + iH;
        }
        return Y.J("iamf.%03X.%03X.%s", Integer.valueOf(iM), Integer.valueOf(iM2), strJ);
    }

    public static byte[] j(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = f6171a;
        byte[] bArr3 = new byte[bArr2.length + i11];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i10, bArr3, bArr2.length, i11);
        return bArr3;
    }

    public static AbstractC1937u k(byte b10, byte b11, byte b12, byte b13) {
        return AbstractC1937u.G(new byte[]{1, 1, b10, 2, 1, b11, 3, 1, b12, 4, 1, b13});
    }

    private static Integer l(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                return 16;
            case "06":
                return 32;
            case "07":
                return 64;
            case "08":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            case "09":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
            case "10":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
            case "11":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            case "12":
                return 2048;
            case "13":
                return 4096;
            default:
                return null;
        }
    }

    private static Integer m(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                return 16;
            case "05":
                return 32;
            case "06":
                return 64;
            case "07":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            case "08":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
            case "09":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
            case "10":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            default:
                return null;
        }
    }

    private static int n(byte[] bArr, int i10) {
        int length = bArr.length - f6171a.length;
        while (i10 <= length) {
            if (z(bArr, i10)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private static Pair o(String str, String[] strArr) {
        int iA;
        if (strArr.length != 3) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(D1.I.h(Integer.parseInt(strArr[1], 16))) && (iA = A(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair(Integer.valueOf(iA), 0);
            }
        } catch (NumberFormatException unused) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    private static Pair p(String str, String[] strArr) {
        if (strArr.length != 4) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int i12 = Integer.parseInt(strArr[3]);
            int iA = a(i10, i11);
            if (iA == -1) {
                AbstractC0899v.i("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i10 + "." + i11);
                return null;
            }
            int iB = b(i12);
            if (iB != -1) {
                return new Pair(Integer.valueOf(iA), Integer.valueOf(iB));
            }
            AbstractC0899v.i("CodecSpecificDataUtil", "Unknown AC-4 level: " + i12);
            return null;
        } catch (NumberFormatException unused) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
    }

    private static Pair q(String str, String[] strArr, C0729k c0729k) {
        int i10;
        if (strArr.length < 4) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i11 = 1;
        try {
            int i12 = Integer.parseInt(strArr[1]);
            int i13 = Integer.parseInt(strArr[2].substring(0, 2));
            int i14 = Integer.parseInt(strArr[3]);
            if (i12 != 0) {
                AbstractC0899v.i("CodecSpecificDataUtil", "Unknown AV1 profile: " + i12);
                return null;
            }
            if (i14 != 8 && i14 != 10) {
                AbstractC0899v.i("CodecSpecificDataUtil", "Unknown AV1 bit depth: " + i14);
                return null;
            }
            if (i14 != 8) {
                i11 = (c0729k == null || !(c0729k.f3252d != null || (i10 = c0729k.f3251c) == 7 || i10 == 6)) ? 2 : 4096;
            }
            int iC = c(i13);
            if (iC != -1) {
                return new Pair(Integer.valueOf(i11), Integer.valueOf(iC));
            }
            AbstractC0899v.i("CodecSpecificDataUtil", "Unknown AV1 level: " + i13);
            return null;
        } catch (NumberFormatException unused) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    private static Pair r(String str, String[] strArr) {
        int i10;
        int i11;
        if (strArr.length < 2) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i11 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i10 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i12 = Integer.parseInt(strArr[1]);
                i10 = Integer.parseInt(strArr[2]);
                i11 = i12;
            }
            int iE = e(i11);
            if (iE == -1) {
                AbstractC0899v.i("CodecSpecificDataUtil", "Unknown AVC profile: " + i11);
                return null;
            }
            int iD = d(i10);
            if (iD != -1) {
                return new Pair(Integer.valueOf(iE), Integer.valueOf(iD));
            }
            AbstractC0899v.i("CodecSpecificDataUtil", "Unknown AVC level: " + i10);
            return null;
        } catch (NumberFormatException unused) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    public static Pair s(C0739v c0739v) {
        String str = c0739v.f3353k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(c0739v.f3357o)) {
            return t(c0739v.f3353k, strArrSplit);
        }
        byte b10 = 0;
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 2986313:
                if (!str2.equals("ac-4")) {
                    b10 = -1;
                }
                break;
            case 3004662:
                b10 = !str2.equals("av01") ? (byte) -1 : (byte) 1;
                break;
            case 3006243:
                b10 = !str2.equals("avc1") ? (byte) -1 : (byte) 2;
                break;
            case 3006244:
                b10 = !str2.equals("avc2") ? (byte) -1 : (byte) 3;
                break;
            case 3199032:
                b10 = !str2.equals("hev1") ? (byte) -1 : (byte) 4;
                break;
            case 3214780:
                b10 = !str2.equals("hvc1") ? (byte) -1 : (byte) 5;
                break;
            case 3224753:
                b10 = !str2.equals("iamf") ? (byte) -1 : (byte) 6;
                break;
            case 3356560:
                b10 = !str2.equals("mp4a") ? (byte) -1 : (byte) 7;
                break;
            case 3475740:
                b10 = !str2.equals("s263") ? (byte) -1 : (byte) 8;
                break;
            case 3624515:
                b10 = !str2.equals("vp09") ? (byte) -1 : (byte) 9;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return p(c0739v.f3353k, strArrSplit);
            case 1:
                return q(c0739v.f3353k, strArrSplit, c0739v.f3330E);
            case 2:
            case 3:
                return r(c0739v.f3353k, strArrSplit);
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
                return v(c0739v.f3353k, strArrSplit, c0739v.f3330E);
            case 6:
                return w(c0739v.f3353k, strArrSplit);
            case 7:
                return o(c0739v.f3353k, strArrSplit);
            case 8:
                return u(c0739v.f3353k, strArrSplit);
            case 9:
                return x(c0739v.f3353k, strArrSplit);
            default:
                return null;
        }
    }

    private static Pair t(String str, String[] strArr) {
        if (strArr.length < 3) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f6173c.matcher(strArr[1]);
        if (!matcher.matches()) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numM = m(strGroup);
        if (numM == null) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numL = l(str2);
        if (numL != null) {
            return new Pair(numM, numL);
        }
        AbstractC0899v.i("CodecSpecificDataUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    private static Pair u(String str, String[] strArr) {
        Pair pair = new Pair(1, 1);
        if (strArr.length < 3) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: " + str);
            return pair;
        }
        try {
            return new Pair(Integer.valueOf(Integer.parseInt(strArr[1])), Integer.valueOf(Integer.parseInt(strArr[2])));
        } catch (NumberFormatException unused) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: " + str);
            return pair;
        }
    }

    public static Pair v(String str, String[] strArr, C0729k c0729k) {
        if (strArr.length < 4) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i10 = 1;
        Matcher matcher = f6173c.matcher(strArr[1]);
        if (!matcher.matches()) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            i10 = 6;
            if ("2".equals(strGroup)) {
                i10 = (c0729k == null || c0729k.f3251c != 6) ? 2 : 4096;
            } else if (!"6".equals(strGroup)) {
                AbstractC0899v.i("CodecSpecificDataUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
        }
        String str2 = strArr[3];
        Integer numY = y(str2);
        if (numY != null) {
            return new Pair(Integer.valueOf(i10), numY);
        }
        AbstractC0899v.i("CodecSpecificDataUtil", "Unknown HEVC level string: " + str2);
        return null;
    }

    private static Pair w(String str, String[] strArr) {
        int i10 = 4;
        if (strArr.length < 4) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed IAMF codec string: " + str);
            return null;
        }
        try {
            int i11 = 1 << (Integer.parseInt(strArr[1]) + 16);
            String str2 = strArr[3];
            str2.getClass();
            switch (str2) {
                case "Opus":
                    i10 = 1;
                    break;
                case "fLaC":
                    break;
                case "ipcm":
                    i10 = 8;
                    break;
                case "mp4a":
                    i10 = 2;
                    break;
                default:
                    AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArr[3]);
                    return null;
            }
            return new Pair(Integer.valueOf(16777216 | i11 | i10), 0);
        } catch (NumberFormatException e10) {
            AbstractC0899v.j("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + strArr[1], e10);
            return null;
        }
    }

    private static Pair x(String str, String[] strArr) {
        if (strArr.length < 3) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2]);
            int iF = F(i10);
            if (iF == -1) {
                AbstractC0899v.i("CodecSpecificDataUtil", "Unknown VP9 profile: " + i10);
                return null;
            }
            int iE = E(i11);
            if (iE != -1) {
                return new Pair(Integer.valueOf(iF), Integer.valueOf(iE));
            }
            AbstractC0899v.i("CodecSpecificDataUtil", "Unknown VP9 level: " + i11);
            return null;
        } catch (NumberFormatException unused) {
            AbstractC0899v.i("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    private static Integer y(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                return 32;
            case "H90":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            case "H93":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                return 64;
            case "L93":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
            case "H120":
                return 2048;
            case "H123":
                return 8192;
            case "H150":
                return 32768;
            case "H153":
                return 131072;
            case "H156":
                return 524288;
            case "H180":
                return 2097152;
            case "H183":
                return 8388608;
            case "H186":
                return 33554432;
            case "L120":
                return Integer.valueOf(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            case "L123":
                return 4096;
            case "L150":
                return 16384;
            case "L153":
                return 65536;
            case "L156":
                return 262144;
            case "L180":
                return 1048576;
            case "L183":
                return 4194304;
            case "L186":
                return 16777216;
            default:
                return null;
        }
    }

    private static boolean z(byte[] bArr, int i10) {
        if (bArr.length - i10 <= f6171a.length) {
            return false;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr2 = f6171a;
            if (i11 >= bArr2.length) {
                return true;
            }
            if (bArr[i10 + i11] != bArr2[i11]) {
                return false;
            }
            i11++;
        }
    }
}
