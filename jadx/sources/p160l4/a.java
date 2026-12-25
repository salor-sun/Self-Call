package p160l4;

import Ma.v;
import Na.O;
import java.util.Locale;
import java.util.Map;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f38751a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f38752b = O.l(v.a("mkv", "video/x-matroska"), v.a("glb", "model/gltf-binary"));

    private a() {
    }

    private final String a(String str) {
        int iL0 = q.l0(str, '.', 0, false, 6, null);
        if (iL0 < 0 || iL0 == str.length() - 1) {
            return null;
        }
        String strSubstring = str.substring(iL0 + 1);
        n.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String b(String str) {
        n.g(str, "path");
        String strA = f38751a.a(str);
        if (strA == null) {
            return null;
        }
        Locale locale = Locale.US;
        n.f(locale, "US");
        String lowerCase = strA.toLowerCase(locale);
        n.f(lowerCase, "toLowerCase(...)");
        if (lowerCase == null) {
            return null;
        }
        String strA2 = b.a(lowerCase);
        return strA2 == null ? (String) f38752b.get(lowerCase) : strA2;
    }

    public static final boolean c(String str) {
        if (str != null) {
            return q.N(str, "video/", false, 2, null);
        }
        return false;
    }
}
