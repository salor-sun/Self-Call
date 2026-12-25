package p308vc;

import Na.AbstractC1183d;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.Comparator;
import p026bb.I;
import p026bb.n;
import p111hb.g;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class B extends A {
    public static Comparator A(I i10) {
        n.g(i10, "<this>");
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        n.f(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    public static final boolean B(String str, int i10, String str2, int i11, int i12, boolean z10) {
        n.g(str, "<this>");
        n.g(str2, "other");
        return !z10 ? str.regionMatches(i10, str2, i11, i12) : str.regionMatches(z10, i10, str2, i11, i12);
    }

    public static /* synthetic */ boolean C(String str, int i10, String str2, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z10 = false;
        }
        return B(str, i10, str2, i11, i12, z10);
    }

    public static String D(CharSequence charSequence, int i10) {
        n.g(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + '.').toString());
        }
        if (i10 == 0) {
            return "";
        }
        int i11 = 1;
        if (i10 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                cArr[i12] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() * i10);
        if (1 <= i10) {
            while (true) {
                sb2.append(charSequence);
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        String string = sb2.toString();
        n.d(string);
        return string;
    }

    public static final String E(String str, char c10, char c11, boolean z10) {
        n.g(str, "<this>");
        if (!z10) {
            String strReplace = str.replace(c10, c11);
            n.f(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (AbstractC3085c.d(cCharAt, c10, z10)) {
                cCharAt = c11;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    public static final String F(String str, String str2, String str3, boolean z10) {
        n.g(str, "<this>");
        n.g(str2, "oldValue");
        n.g(str3, "newValue");
        int i10 = 0;
        int iC0 = E.c0(str, str2, 0, z10);
        if (iC0 < 0) {
            return str;
        }
        int length = str2.length();
        int iE = g.e(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i10, iC0);
            sb2.append(str3);
            i10 = iC0 + length;
            if (iC0 >= str.length()) {
                break;
            }
            iC0 = E.c0(str, str2, iC0 + iE, z10);
        } while (iC0 > 0);
        sb2.append((CharSequence) str, i10, str.length());
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String G(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return E(str, c10, c11, z10);
    }

    public static /* synthetic */ String H(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return F(str, str2, str3, z10);
    }

    public static final String I(String str, String str2, String str3, boolean z10) {
        n.g(str, "<this>");
        n.g(str2, "oldValue");
        n.g(str3, "newValue");
        int iG0 = E.g0(str, str2, 0, z10, 2, null);
        return iG0 < 0 ? str : E.D0(str, iG0, str2.length() + iG0, str3).toString();
    }

    public static /* synthetic */ String J(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return I(str, str2, str3, z10);
    }

    public static boolean K(String str, String str2, int i10, boolean z10) {
        n.g(str, "<this>");
        n.g(str2, "prefix");
        return !z10 ? str.startsWith(str2, i10) : B(str, i10, str2, 0, str2.length(), z10);
    }

    public static boolean L(String str, String str2, boolean z10) {
        n.g(str, "<this>");
        n.g(str2, "prefix");
        return !z10 ? str.startsWith(str2) : B(str, 0, str2, 0, str2.length(), z10);
    }

    public static /* synthetic */ boolean M(String str, String str2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return K(str, str2, i10, z10);
    }

    public static /* synthetic */ boolean N(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return L(str, str2, z10);
    }

    public static int r(String str, String str2, boolean z10) {
        n.g(str, "<this>");
        n.g(str2, "other");
        return z10 ? str.compareToIgnoreCase(str2) : str.compareTo(str2);
    }

    public static String s(char[] cArr) {
        n.g(cArr, "<this>");
        return new String(cArr);
    }

    public static String t(char[] cArr, int i10, int i11) {
        n.g(cArr, "<this>");
        AbstractC1183d.f11663q.a(i10, i11, cArr.length);
        return new String(cArr, i10, i11 - i10);
    }

    public static final String u(byte[] bArr, int i10, int i11, boolean z10) {
        n.g(bArr, "<this>");
        AbstractC1183d.f11663q.a(i10, i11, bArr.length);
        if (!z10) {
            return new String(bArr, i10, i11 - i10, C3086d.f44783b);
        }
        CharsetDecoder charsetDecoderNewDecoder = C3086d.f44783b.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i10, i11 - i10)).toString();
        n.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String v(byte[] bArr, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return u(bArr, i10, i11, z10);
    }

    public static boolean w(String str, String str2, boolean z10) {
        n.g(str, "<this>");
        n.g(str2, "suffix");
        return !z10 ? str.endsWith(str2) : B(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean x(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return w(str, str2, z10);
    }

    public static boolean y(String str, String str2, boolean z10) {
        if (str == null) {
            return str2 == null;
        }
        return !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean z(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return y(str, str2, z10);
    }
}
