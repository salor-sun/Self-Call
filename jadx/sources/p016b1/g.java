package p016b1;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f26466b = a(new Locale[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f26467a;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Locale[] f26468a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    static class b {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        static LocaleList b() {
            return LocaleList.getDefault();
        }
    }

    private g(h hVar) {
        this.f26467a = hVar;
    }

    public static g a(Locale... localeArr) {
        return i(b.a(localeArr));
    }

    public static g b(String str) {
        if (str == null || str.isEmpty()) {
            return e();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = a.a(strArrSplit[i10]);
        }
        return a(localeArr);
    }

    public static g d() {
        return i(b.b());
    }

    public static g e() {
        return f26466b;
    }

    public static g i(LocaleList localeList) {
        return new g(new i(localeList));
    }

    public Locale c(int i10) {
        return this.f26467a.get(i10);
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && this.f26467a.equals(((g) obj).f26467a);
    }

    public boolean f() {
        return this.f26467a.isEmpty();
    }

    public int g() {
        return this.f26467a.size();
    }

    public String h() {
        return this.f26467a.a();
    }

    public int hashCode() {
        return this.f26467a.hashCode();
    }

    public String toString() {
        return this.f26467a.toString();
    }
}
