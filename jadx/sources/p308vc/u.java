package p308vc;

import Na.AbstractC1199u;
import Na.F;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u extends r {
    private static final Function1 d(final String str) {
        return str.length() == 0 ? new Function1() { // from class: vc.s
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return u.e((String) obj);
            }
        } : new Function1() { // from class: vc.t
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return u.f(str, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e(String str) {
        n.g(str, "line");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(String str, String str2) {
        n.g(str2, "line");
        return str + str2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    private static final int g(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (!AbstractC3084b.c(str.charAt(i10))) {
                if (i10 == -1) {
                    return str.length();
                }
                return i10;
            }
            i10++;
        }
        i10 = -1;
        if (i10 == -1) {
            return str.length();
        }
        return i10;
    }

    public static final String h(String str, String str2) {
        String str3;
        n.g(str, "<this>");
        n.g(str2, "newIndent");
        List listP0 = E.p0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listP0) {
            if (!E.i0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(g((String) it.next())));
        }
        Integer num = (Integer) AbstractC1199u.A0(arrayList2);
        int i10 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listP0.size());
        Function1 function1D = d(str2);
        int iN = AbstractC1199u.n(listP0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listP0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            String str4 = (String) obj2;
            if ((i10 == 0 || i10 == iN) && E.i0(str4)) {
                str4 = null;
            } else {
                String strI1 = G.i1(str4, iIntValue);
                if (strI1 != null && (str3 = (String) function1D.c(strI1)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i10 = i11;
        }
        return ((StringBuilder) F.q0(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
    }

    public static final String i(String str, String str2, String str3) {
        String str4;
        String str5;
        n.g(str, "<this>");
        n.g(str2, "newIndent");
        n.g(str3, "marginPrefix");
        if (E.i0(str3)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listP0 = E.p0(str);
        int length = str.length() + (str2.length() * listP0.size());
        Function1 function1D = d(str2);
        int iN = AbstractC1199u.n(listP0);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listP0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            String str6 = (String) obj;
            String strSubstring = null;
            if ((i10 == 0 || i10 == iN) && E.i0(str6)) {
                str4 = str3;
                str6 = null;
            } else {
                int length2 = str6.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!AbstractC3084b.c(str6.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 == -1) {
                    str4 = str3;
                } else {
                    int i13 = i12;
                    str4 = str3;
                    if (B.M(str6, str4, i13, false, 4, null)) {
                        int length3 = str4.length() + i13;
                        n.e(str6, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str6.substring(length3);
                        n.f(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str5 = (String) function1D.c(strSubstring)) != null) {
                    str6 = str5;
                }
            }
            if (str6 != null) {
                arrayList.add(str6);
            }
            i10 = i11;
            str3 = str4;
        }
        return ((StringBuilder) F.q0(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
    }

    public static String j(String str) {
        n.g(str, "<this>");
        return h(str, "");
    }

    public static final String k(String str, String str2) {
        n.g(str, "<this>");
        n.g(str2, "marginPrefix");
        return i(str, "", str2);
    }

    public static /* synthetic */ String l(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "|";
        }
        return k(str, str2);
    }
}
