package N2;

import G1.AbstractC0879a;
import G1.AbstractC0889k;
import G1.AbstractC0899v;
import G1.H;
import G1.Y;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f11390c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f11391d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f11392a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f11393b = new StringBuilder();

    private void a(c cVar, String str) {
        if (str.isEmpty()) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f11390c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                cVar.z((String) AbstractC0879a.e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrT1 = Y.t1(str, "\\.");
        String str2 = strArrT1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            cVar.y(str2.substring(0, iIndexOf2));
            cVar.x(str2.substring(iIndexOf2 + 1));
        } else {
            cVar.y(str2);
        }
        if (strArrT1.length > 1) {
            cVar.w((String[]) Y.b1(strArrT1, 1, strArrT1.length));
        }
    }

    private static boolean b(H h10) {
        int iG = h10.g();
        int iJ = h10.j();
        byte[] bArrF = h10.f();
        if (iG + 2 > iJ) {
            return false;
        }
        int i10 = iG + 1;
        if (bArrF[iG] != 47) {
            return false;
        }
        int i11 = iG + 2;
        if (bArrF[i10] != 42) {
            return false;
        }
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iJ) {
                h10.c0(iJ - h10.g());
                return true;
            }
            if (((char) bArrF[i11]) == '*' && ((char) bArrF[i12]) == '/') {
                i11 += 2;
                iJ = i11;
            } else {
                i11 = i12;
            }
        }
    }

    private static boolean c(H h10) {
        char cK = k(h10, h10.g());
        if (cK != '\t' && cK != '\n' && cK != '\f' && cK != '\r' && cK != ' ') {
            return false;
        }
        h10.c0(1);
        return true;
    }

    private static void e(String str, c cVar) {
        Matcher matcher = f11391d.matcher(p009a8.b.e(str));
        if (!matcher.matches()) {
            AbstractC0899v.i("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) AbstractC0879a.e(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                cVar.t(3);
                break;
            case "em":
                cVar.t(2);
                break;
            case "px":
                cVar.t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        cVar.s(Float.parseFloat((String) AbstractC0879a.e(matcher.group(1))));
    }

    private static String f(H h10, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int iG = h10.g();
        int iJ = h10.j();
        while (iG < iJ && !z10) {
            char c10 = (char) h10.f()[iG];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                iG++;
                sb2.append(c10);
            }
        }
        h10.c0(iG - h10.g());
        return sb2.toString();
    }

    static String g(H h10, StringBuilder sb2) {
        n(h10);
        if (h10.a() == 0) {
            return null;
        }
        String strF = f(h10, sb2);
        if (!strF.isEmpty()) {
            return strF;
        }
        return "" + ((char) h10.M());
    }

    private static String h(H h10, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int iG = h10.g();
            String strG = g(h10, sb2);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                h10.b0(iG);
                z10 = true;
            } else {
                sb3.append(strG);
            }
        }
        return sb3.toString();
    }

    private static String i(H h10, StringBuilder sb2) {
        n(h10);
        if (h10.a() < 5 || !"::cue".equals(h10.J(5))) {
            return null;
        }
        int iG = h10.g();
        String strG = g(h10, sb2);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            h10.b0(iG);
            return "";
        }
        String strL = "(".equals(strG) ? l(h10) : null;
        if (")".equals(g(h10, sb2))) {
            return strL;
        }
        return null;
    }

    private static void j(H h10, c cVar, StringBuilder sb2) {
        n(h10);
        String strF = f(h10, sb2);
        if (!strF.isEmpty() && ":".equals(g(h10, sb2))) {
            n(h10);
            String strH = h(h10, sb2);
            if (strH == null || strH.isEmpty()) {
                return;
            }
            int iG = h10.g();
            String strG = g(h10, sb2);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    h10.b0(iG);
                }
            }
            if ("color".equals(strF)) {
                cVar.q(AbstractC0889k.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                cVar.n(AbstractC0889k.b(strH));
                return;
            }
            boolean z10 = true;
            if ("ruby-position".equals(strF)) {
                if ("over".equals(strH)) {
                    cVar.v(1);
                    return;
                } else {
                    if ("under".equals(strH)) {
                        cVar.v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strF)) {
                if (!"all".equals(strH) && !strH.startsWith("digits")) {
                    z10 = false;
                }
                cVar.p(z10);
                return;
            }
            if ("text-decoration".equals(strF)) {
                if ("underline".equals(strH)) {
                    cVar.A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strF)) {
                cVar.r(strH);
                return;
            }
            if ("font-weight".equals(strF)) {
                if ("bold".equals(strH)) {
                    cVar.o(true);
                }
            } else if ("font-style".equals(strF)) {
                if ("italic".equals(strH)) {
                    cVar.u(true);
                }
            } else if ("font-size".equals(strF)) {
                e(strH, cVar);
            }
        }
    }

    private static char k(H h10, int i10) {
        return (char) h10.f()[i10];
    }

    private static String l(H h10) {
        int iG = h10.g();
        int iJ = h10.j();
        boolean z10 = false;
        while (iG < iJ && !z10) {
            int i10 = iG + 1;
            z10 = ((char) h10.f()[iG]) == ')';
            iG = i10;
        }
        return h10.J((iG - 1) - h10.g()).trim();
    }

    static void m(H h10) {
        while (!TextUtils.isEmpty(h10.x())) {
        }
    }

    static void n(H h10) {
        while (true) {
            for (boolean z10 = true; h10.a() > 0 && z10; z10 = false) {
                if (!c(h10) && !b(h10)) {
                }
            }
            return;
        }
    }

    public List d(H h10) {
        this.f11393b.setLength(0);
        int iG = h10.g();
        m(h10);
        this.f11392a.Z(h10.f(), h10.g());
        this.f11392a.b0(iG);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.f11392a, this.f11393b);
            if (strI == null || !"{".equals(g(this.f11392a, this.f11393b))) {
                break;
            }
            c cVar = new c();
            a(cVar, strI);
            String str = null;
            boolean z10 = false;
            while (!z10) {
                int iG2 = this.f11392a.g();
                String strG = g(this.f11392a, this.f11393b);
                boolean z11 = strG == null || "}".equals(strG);
                if (!z11) {
                    this.f11392a.b0(iG2);
                    j(this.f11392a, cVar, this.f11393b);
                }
                str = strG;
                z10 = z11;
            }
            if ("}".equals(str)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }
}
