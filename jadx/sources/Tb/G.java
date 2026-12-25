package Tb;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class G {
    public static final String a(Qb.d dVar) {
        p026bb.n.g(dVar, "<this>");
        return c(dVar.h());
    }

    public static final String b(Qb.f fVar) {
        p026bb.n.g(fVar, "<this>");
        if (!e(fVar)) {
            String strF = fVar.f();
            p026bb.n.f(strF, "asString(...)");
            return strF;
        }
        StringBuilder sb2 = new StringBuilder();
        String strF2 = fVar.f();
        p026bb.n.f(strF2, "asString(...)");
        sb2.append('`' + strF2);
        sb2.append('`');
        return sb2.toString();
    }

    public static final String c(List list) {
        p026bb.n.g(list, "pathSegments");
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Qb.f fVar = (Qb.f) it.next();
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(b(fVar));
        }
        return sb2.toString();
    }

    public static final String d(String str, String str2, String str3, String str4, String str5) {
        p026bb.n.g(str, "lowerRendered");
        p026bb.n.g(str2, "lowerPrefix");
        p026bb.n.g(str3, "upperRendered");
        p026bb.n.g(str4, "upperPrefix");
        p026bb.n.g(str5, "foldedPrefix");
        if (p308vc.q.N(str, str2, false, 2, null) && p308vc.q.N(str3, str4, false, 2, null)) {
            String strSubstring = str.substring(str2.length());
            p026bb.n.f(strSubstring, "substring(...)");
            String strSubstring2 = str3.substring(str4.length());
            p026bb.n.f(strSubstring2, "substring(...)");
            String str6 = str5 + strSubstring;
            if (p026bb.n.c(strSubstring, strSubstring2)) {
                return str6;
            }
            if (f(strSubstring, strSubstring2)) {
                return str6 + '!';
            }
        }
        return null;
    }

    private static final boolean e(Qb.f fVar) {
        String strF = fVar.f();
        p026bb.n.f(strF, "asString(...)");
        if (B.f16838a.contains(strF)) {
            return true;
        }
        for (int i10 = 0; i10 < strF.length(); i10++) {
            char cCharAt = strF.charAt(i10);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                return true;
            }
        }
        return strF.length() == 0 || !Character.isJavaIdentifierStart(strF.codePointAt(0));
    }

    public static final boolean f(String str, String str2) {
        p026bb.n.g(str, "lower");
        p026bb.n.g(str2, "upper");
        if (p026bb.n.c(str, p308vc.q.H(str2, "?", "", false, 4, null))) {
            return true;
        }
        if (p308vc.q.x(str2, "?", false, 2, null)) {
            if (p026bb.n.c(str + '?', str2)) {
                return true;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        sb2.append(str);
        sb2.append(")?");
        return p026bb.n.c(sb2.toString(), str2);
    }
}
