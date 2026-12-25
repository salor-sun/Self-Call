package p152ka;

import Ma.q;
import Ma.r;
import Na.AbstractC1199u;
import android.text.TextUtils;
import java.util.List;
import java.util.Locale;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f38566a = AbstractC1199u.o("US", "LR", "MM");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f38567b = AbstractC1199u.o("AG", "BZ", "VG", "FM", "MH", "MS", "KN", "BS", "CY", "TC", "US", "LR", "PW", "KY");

    public static final String a(Locale locale) {
        Object objB;
        n.g(locale, "locale");
        try {
            q.a aVar = q.f10928r;
            String country = locale.getCountry();
            if (TextUtils.isEmpty(country)) {
                country = null;
            }
            objB = q.b(country);
        } catch (Throwable th) {
            q.a aVar2 = q.f10928r;
            objB = q.b(r.a(th));
        }
        return (String) (q.f(objB) ? null : objB);
    }

    public static final String b(Locale locale) {
        n.g(locale, "locale");
        String strC = c("ro.miui.region");
        return strC.length() == 0 ? a(locale) : strC;
    }

    public static final String c(String str) {
        Object objB;
        n.g(str, "key");
        try {
            q.a aVar = q.f10928r;
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object objInvoke = cls.getMethod("get", String.class).invoke(cls, str);
            n.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
            objB = q.b((String) objInvoke);
        } catch (Throwable th) {
            q.a aVar2 = q.f10928r;
            objB = q.b(r.a(th));
        }
        if (q.f(objB)) {
            objB = null;
        }
        String str2 = (String) objB;
        return str2 == null ? "" : str2;
    }

    public static final String d(Locale locale) {
        n.g(locale, "locale");
        String strB = b(locale);
        if (strB == null) {
            return null;
        }
        return f38567b.contains(strB) ? "fahrenheit" : "celsius";
    }

    public static final List e() {
        return f38566a;
    }
}
