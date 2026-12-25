package p308vc;

import Ma.v;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p111hb.d;
import p111hb.f;
import p111hb.g;
import p294uc.i;
import p294uc.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class E extends B {

    public static final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f44781a;

        public a(CharSequence charSequence) {
            this.f44781a = charSequence;
        }

        @Override // p294uc.i
        public Iterator iterator() {
            return new i(this.f44781a);
        }
    }

    public static String A0(String str, CharSequence charSequence) {
        n.g(str, "<this>");
        n.g(charSequence, "suffix");
        if (!X(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String B0(String str, CharSequence charSequence) {
        n.g(str, "<this>");
        n.g(charSequence, "delimiter");
        return C0(str, charSequence, charSequence);
    }

    public static final String C0(String str, CharSequence charSequence, CharSequence charSequence2) {
        n.g(str, "<this>");
        n.g(charSequence, "prefix");
        n.g(charSequence2, "suffix");
        if (str.length() < charSequence.length() + charSequence2.length() || !N0(str, charSequence, false, 2, null) || !X(str, charSequence2, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length(), str.length() - charSequence2.length());
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final CharSequence D0(CharSequence charSequence, int i10, int i11, CharSequence charSequence2) {
        n.g(charSequence, "<this>");
        n.g(charSequence2, "replacement");
        if (i11 >= i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i10);
            n.f(sb2, "append(...)");
            sb2.append(charSequence2);
            sb2.append(charSequence, i11, charSequence.length());
            n.f(sb2, "append(...)");
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
    }

    public static final void E0(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
    }

    public static final List F0(CharSequence charSequence, char[] cArr, boolean z10, int i10) {
        n.g(charSequence, "<this>");
        n.g(cArr, "delimiters");
        if (cArr.length == 1) {
            return H0(charSequence, String.valueOf(cArr[0]), z10, i10);
        }
        Iterable iterableU = l.u(u0(charSequence, cArr, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterableU, 10));
        Iterator it = iterableU.iterator();
        while (it.hasNext()) {
            arrayList.add(O0(charSequence, (f) it.next()));
        }
        return arrayList;
    }

    public static final List G0(CharSequence charSequence, String[] strArr, boolean z10, int i10) {
        n.g(charSequence, "<this>");
        n.g(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return H0(charSequence, str, z10, i10);
            }
        }
        Iterable iterableU = l.u(v0(charSequence, strArr, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterableU, 10));
        Iterator it = iterableU.iterator();
        while (it.hasNext()) {
            arrayList.add(O0(charSequence, (f) it.next()));
        }
        return arrayList;
    }

    private static final List H0(CharSequence charSequence, String str, boolean z10, int i10) {
        E0(i10);
        int length = 0;
        int iC0 = c0(charSequence, str, 0, z10);
        if (iC0 == -1 || i10 == 1) {
            return AbstractC1199u.e(charSequence.toString());
        }
        boolean z11 = i10 > 0;
        ArrayList arrayList = new ArrayList(z11 ? g.i(i10, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iC0).toString());
            length = str.length() + iC0;
            if (z11 && arrayList.size() == i10 - 1) {
                break;
            }
            iC0 = c0(charSequence, str, length, z10);
        } while (iC0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List I0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return F0(charSequence, cArr, z10, i10);
    }

    public static /* synthetic */ List J0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return G0(charSequence, strArr, z10, i10);
    }

    public static final boolean K0(CharSequence charSequence, char c10, boolean z10) {
        n.g(charSequence, "<this>");
        return charSequence.length() > 0 && AbstractC3085c.d(charSequence.charAt(0), c10, z10);
    }

    public static final boolean L0(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        n.g(charSequence, "<this>");
        n.g(charSequence2, "prefix");
        return (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? B.N((String) charSequence, (String) charSequence2, false, 2, null) : y0(charSequence, 0, charSequence2, 0, charSequence2.length(), z10);
    }

    public static /* synthetic */ boolean M0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return K0(charSequence, c10, z10);
    }

    public static /* synthetic */ boolean N0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return L0(charSequence, charSequence2, z10);
    }

    public static final String O0(CharSequence charSequence, f fVar) {
        n.g(charSequence, "<this>");
        n.g(fVar, "range");
        return charSequence.subSequence(fVar.x().intValue(), fVar.s().intValue() + 1).toString();
    }

    public static final String P0(String str, char c10, String str2) {
        n.g(str, "<this>");
        n.g(str2, "missingDelimiterValue");
        int iF0 = f0(str, c10, 0, false, 6, null);
        if (iF0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iF0 + 1, str.length());
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean Q(CharSequence charSequence, char c10, boolean z10) {
        n.g(charSequence, "<this>");
        return f0(charSequence, c10, 0, z10, 2, null) >= 0;
    }

    public static String Q0(String str, String str2, String str3) {
        n.g(str, "<this>");
        n.g(str2, "delimiter");
        n.g(str3, "missingDelimiterValue");
        int iG0 = g0(str, str2, 0, false, 6, null);
        if (iG0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(iG0 + str2.length(), str.length());
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean R(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        n.g(charSequence, "<this>");
        n.g(charSequence2, "other");
        if (charSequence2 instanceof String) {
            return g0(charSequence, (String) charSequence2, 0, z10, 2, null) >= 0;
        }
        return e0(charSequence, charSequence2, 0, charSequence.length(), z10, false, 16, null) >= 0;
    }

    public static /* synthetic */ String R0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return P0(str, c10, str2);
    }

    public static /* synthetic */ boolean S(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return Q(charSequence, c10, z10);
    }

    public static /* synthetic */ String S0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return Q0(str, str2, str3);
    }

    public static /* synthetic */ boolean T(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return R(charSequence, charSequence2, z10);
    }

    public static String T0(String str, char c10, String str2) {
        n.g(str, "<this>");
        n.g(str2, "missingDelimiterValue");
        int iL0 = l0(str, c10, 0, false, 6, null);
        if (iL0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iL0 + 1, str.length());
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean U(CharSequence charSequence, char c10, boolean z10) {
        n.g(charSequence, "<this>");
        return charSequence.length() > 0 && AbstractC3085c.d(charSequence.charAt(a0(charSequence)), c10, z10);
    }

    public static final String U0(String str, String str2, String str3) {
        n.g(str, "<this>");
        n.g(str2, "delimiter");
        n.g(str3, "missingDelimiterValue");
        int iM0 = m0(str, str2, 0, false, 6, null);
        if (iM0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(iM0 + str2.length(), str.length());
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean V(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        n.g(charSequence, "<this>");
        n.g(charSequence2, "suffix");
        return (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? B.x((String) charSequence, (String) charSequence2, false, 2, null) : y0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z10);
    }

    public static /* synthetic */ String V0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return T0(str, c10, str2);
    }

    public static /* synthetic */ boolean W(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return U(charSequence, c10, z10);
    }

    public static /* synthetic */ String W0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return U0(str, str2, str3);
    }

    public static /* synthetic */ boolean X(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return V(charSequence, charSequence2, z10);
    }

    public static final String X0(String str, char c10, String str2) {
        n.g(str, "<this>");
        n.g(str2, "missingDelimiterValue");
        int iF0 = f0(str, c10, 0, false, 6, null);
        if (iF0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iF0);
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    private static final Pair Y(CharSequence charSequence, Collection collection, int i10, boolean z10, boolean z11) {
        CharSequence charSequence2;
        Object next;
        boolean z12;
        Object next2;
        if (!z10 && collection.size() == 1) {
            String str = (String) AbstractC1199u.H0(collection);
            int iG0 = !z11 ? g0(charSequence, str, i10, false, 4, null) : m0(charSequence, str, i10, false, 4, null);
            if (iG0 < 0) {
                return null;
            }
            return v.a(Integer.valueOf(iG0), str);
        }
        CharSequence charSequence3 = charSequence;
        d fVar = !z11 ? new f(g.e(i10, 0), charSequence3.length()) : g.o(g.i(i10, a0(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iN = fVar.n();
            int iO = fVar.o();
            int iP = fVar.p();
            if ((iP > 0 && iN <= iO) || (iP < 0 && iO <= iN)) {
                int i11 = iN;
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z12 = z10;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z12 = z10;
                        if (B.B(str2, 0, (String) charSequence3, i11, str2.length(), z12)) {
                            break;
                        }
                        z10 = z12;
                    }
                    String str3 = (String) next2;
                    if (str3 != null) {
                        return v.a(Integer.valueOf(i11), str3);
                    }
                    if (i11 != iO) {
                        i11 += iP;
                        z10 = z12;
                    }
                }
            }
        } else {
            boolean z13 = z10;
            int iN2 = fVar.n();
            int iO2 = fVar.o();
            int iP2 = fVar.p();
            if ((iP2 > 0 && iN2 <= iO2) || (iP2 < 0 && iO2 <= iN2)) {
                int i12 = iN2;
                while (true) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z14 = z13;
                        charSequence2 = charSequence3;
                        z13 = z14;
                        if (y0(str4, 0, charSequence2, i12, str4.length(), z14)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 != null) {
                        return v.a(Integer.valueOf(i12), str5);
                    }
                    if (i12 != iO2) {
                        i12 += iP2;
                        charSequence3 = charSequence2;
                    }
                }
            }
        }
        return null;
    }

    public static final String Y0(String str, String str2, String str3) {
        n.g(str, "<this>");
        n.g(str2, "delimiter");
        n.g(str3, "missingDelimiterValue");
        int iG0 = g0(str, str2, 0, false, 6, null);
        if (iG0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iG0);
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static f Z(CharSequence charSequence) {
        n.g(charSequence, "<this>");
        return new f(0, charSequence.length() - 1);
    }

    public static /* synthetic */ String Z0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return X0(str, c10, str2);
    }

    public static int a0(CharSequence charSequence) {
        n.g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static /* synthetic */ String a1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return Y0(str, str2, str3);
    }

    public static final int b0(CharSequence charSequence, char c10, int i10, boolean z10) {
        n.g(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? h0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).indexOf(c10, i10);
    }

    public static String b1(String str, char c10, String str2) {
        n.g(str, "<this>");
        n.g(str2, "missingDelimiterValue");
        int iL0 = l0(str, c10, 0, false, 6, null);
        if (iL0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iL0);
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int c0(CharSequence charSequence, String str, int i10, boolean z10) {
        n.g(charSequence, "<this>");
        n.g(str, "string");
        return (z10 || !(charSequence instanceof String)) ? e0(charSequence, str, i10, charSequence.length(), z10, false, 16, null) : ((String) charSequence).indexOf(str, i10);
    }

    public static String c1(String str, String str2, String str3) {
        n.g(str, "<this>");
        n.g(str2, "delimiter");
        n.g(str3, "missingDelimiterValue");
        int iM0 = m0(str, str2, 0, false, 6, null);
        if (iM0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iM0);
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    private static final int d0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        d fVar = !z11 ? new f(g.e(i10, 0), g.i(i11, charSequence.length())) : g.o(g.i(i10, a0(charSequence)), g.e(i11, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iN = fVar.n();
            int iO = fVar.o();
            int iP = fVar.p();
            if ((iP <= 0 || iN > iO) && (iP >= 0 || iO > iN)) {
                return -1;
            }
            int i12 = iN;
            while (true) {
                String str = (String) charSequence2;
                boolean z12 = z10;
                if (B.B(str, 0, (String) charSequence, i12, str.length(), z12)) {
                    return i12;
                }
                if (i12 == iO) {
                    return -1;
                }
                i12 += iP;
                z10 = z12;
            }
        } else {
            boolean z13 = z10;
            int iN2 = fVar.n();
            int iO2 = fVar.o();
            int iP2 = fVar.p();
            if ((iP2 <= 0 || iN2 > iO2) && (iP2 >= 0 || iO2 > iN2)) {
                return -1;
            }
            int i13 = iN2;
            while (true) {
                boolean z14 = z13;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z13 = z14;
                if (y0(charSequence4, 0, charSequence3, i13, charSequence2.length(), z14)) {
                    return i13;
                }
                if (i13 == iO2) {
                    return -1;
                }
                i13 += iP2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    public static /* synthetic */ String d1(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return b1(str, c10, str2);
    }

    static /* synthetic */ int e0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        return d0(charSequence, charSequence2, i10, i11, z10, z11);
    }

    public static /* synthetic */ String e1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return c1(str, str2, str3);
    }

    public static /* synthetic */ int f0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return b0(charSequence, c10, i10, z10);
    }

    public static CharSequence f1(CharSequence charSequence) {
        n.g(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zC = AbstractC3084b.c(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static /* synthetic */ int g0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return c0(charSequence, str, i10, z10);
    }

    public static String g1(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        n.g(str, "<this>");
        n.g(cArr, "chars");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i10 = length - 1;
            if (!AbstractC1193n.K(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i10 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i10;
        }
        return charSequenceSubSequence.toString();
    }

    public static final int h0(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        n.g(charSequence, "<this>");
        n.g(cArr, "chars");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC1193n.u0(cArr), i10);
        }
        int iE = g.e(i10, 0);
        int iA0 = a0(charSequence);
        if (iE > iA0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iE);
            for (char c10 : cArr) {
                if (AbstractC3085c.d(c10, cCharAt, z10)) {
                    return iE;
                }
            }
            if (iE == iA0) {
                return -1;
            }
            iE++;
        }
    }

    public static String h1(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        n.g(str, "<this>");
        n.g(cArr, "chars");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!AbstractC1193n.K(cArr, str.charAt(i10))) {
                charSequenceSubSequence = str.subSequence(i10, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    public static boolean i0(CharSequence charSequence) {
        n.g(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!AbstractC3084b.c(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final int j0(CharSequence charSequence, char c10, int i10, boolean z10) {
        n.g(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? n0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    public static final int k0(CharSequence charSequence, String str, int i10, boolean z10) {
        n.g(charSequence, "<this>");
        n.g(str, "string");
        return (z10 || !(charSequence instanceof String)) ? d0(charSequence, str, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(str, i10);
    }

    public static /* synthetic */ int l0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = a0(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return j0(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int m0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = a0(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return k0(charSequence, str, i10, z10);
    }

    public static final int n0(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        n.g(charSequence, "<this>");
        n.g(cArr, "chars");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(AbstractC1193n.u0(cArr), i10);
        }
        for (int i11 = g.i(i10, a0(charSequence)); -1 < i11; i11--) {
            char cCharAt = charSequence.charAt(i11);
            for (char c10 : cArr) {
                if (AbstractC3085c.d(c10, cCharAt, z10)) {
                    return i11;
                }
            }
        }
        return -1;
    }

    public static final i o0(CharSequence charSequence) {
        n.g(charSequence, "<this>");
        return new a(charSequence);
    }

    public static final List p0(CharSequence charSequence) {
        n.g(charSequence, "<this>");
        return l.R(o0(charSequence));
    }

    public static final CharSequence q0(CharSequence charSequence, int i10, char c10) {
        n.g(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    public static String r0(String str, int i10, char c10) {
        n.g(str, "<this>");
        return q0(str, i10, c10).toString();
    }

    private static final i s0(CharSequence charSequence, final char[] cArr, int i10, final boolean z10, int i11) {
        E0(i11);
        return new C3087e(charSequence, i10, i11, new Function2() { // from class: vc.C
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return E.w0(cArr, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    private static final i t0(CharSequence charSequence, String[] strArr, int i10, final boolean z10, int i11) {
        E0(i11);
        final List listE = AbstractC1193n.e(strArr);
        return new C3087e(charSequence, i10, i11, new Function2() { // from class: vc.D
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return E.x0(listE, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    static /* synthetic */ i u0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return s0(charSequence, cArr, i10, z10, i11);
    }

    static /* synthetic */ i v0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return t0(charSequence, strArr, i10, z10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair w0(char[] cArr, boolean z10, CharSequence charSequence, int i10) {
        n.g(charSequence, "$this$DelimitedRangesSequence");
        int iH0 = h0(charSequence, cArr, i10, z10);
        if (iH0 < 0) {
            return null;
        }
        return v.a(Integer.valueOf(iH0), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair x0(List list, boolean z10, CharSequence charSequence, int i10) {
        n.g(charSequence, "$this$DelimitedRangesSequence");
        Pair pairY = Y(charSequence, list, i10, z10, false);
        if (pairY != null) {
            return v.a(pairY.c(), Integer.valueOf(((String) pairY.d()).length()));
        }
        return null;
    }

    public static final boolean y0(CharSequence charSequence, int i10, CharSequence charSequence2, int i11, int i12, boolean z10) {
        n.g(charSequence, "<this>");
        n.g(charSequence2, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > charSequence2.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!AbstractC3085c.d(charSequence.charAt(i10 + i13), charSequence2.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String z0(String str, CharSequence charSequence) {
        n.g(str, "<this>");
        n.g(charSequence, "prefix");
        if (!N0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }
}
