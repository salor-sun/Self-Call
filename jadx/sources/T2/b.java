package T2;

import D1.C0739v;
import D1.I;
import G1.AbstractC0879a;
import G1.Y;
import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f16667a;

    public b(Resources resources) {
        this.f16667a = (Resources) AbstractC0879a.e(resources);
    }

    private String b(C0739v c0739v) {
        int i10 = c0739v.f3332G;
        if (i10 == -1 || i10 < 1) {
            return "";
        }
        if (i10 == 1) {
            return this.f16667a.getString(d.f16671c);
        }
        if (i10 == 2) {
            return this.f16667a.getString(d.f16679k);
        }
        if (i10 == 6 || i10 == 7) {
            return this.f16667a.getString(d.f16681m);
        }
        return i10 != 8 ? this.f16667a.getString(d.f16680l) : this.f16667a.getString(d.f16682n);
    }

    private String c(C0739v c0739v) {
        int i10 = c0739v.f3352j;
        return i10 == -1 ? "" : this.f16667a.getString(d.f16670b, Float.valueOf(i10 / 1000000.0f));
    }

    private String d(C0739v c0739v) {
        return TextUtils.isEmpty(c0739v.f3344b) ? "" : c0739v.f3344b;
    }

    private String e(C0739v c0739v) {
        String strJ = j(f(c0739v), h(c0739v));
        return TextUtils.isEmpty(strJ) ? d(c0739v) : strJ;
    }

    private String f(C0739v c0739v) {
        String str = c0739v.f3346d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        Locale localeC0 = Y.c0();
        String displayName = localeForLanguageTag.getDisplayName(localeC0);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeC0) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    private String g(C0739v c0739v) {
        int i10 = c0739v.f3364v;
        int i11 = c0739v.f3365w;
        return (i10 == -1 || i11 == -1) ? "" : this.f16667a.getString(d.f16672d, Integer.valueOf(i10), Integer.valueOf(i11));
    }

    private String h(C0739v c0739v) {
        String string = (c0739v.f3348f & 2) != 0 ? this.f16667a.getString(d.f16673e) : "";
        if ((c0739v.f3348f & 4) != 0) {
            string = j(string, this.f16667a.getString(d.f16676h));
        }
        if ((c0739v.f3348f & 8) != 0) {
            string = j(string, this.f16667a.getString(d.f16675g));
        }
        return (c0739v.f3348f & 1088) != 0 ? j(string, this.f16667a.getString(d.f16674f)) : string;
    }

    private static int i(C0739v c0739v) {
        int iK = I.k(c0739v.f3357o);
        if (iK != -1) {
            return iK;
        }
        if (I.n(c0739v.f3353k) != null) {
            return 2;
        }
        if (I.c(c0739v.f3353k) != null) {
            return 1;
        }
        if (c0739v.f3364v == -1 && c0739v.f3365w == -1) {
            return (c0739v.f3332G == -1 && c0739v.f3333H == -1) ? -1 : 1;
        }
        return 2;
    }

    private String j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (!str.isEmpty()) {
                string = TextUtils.isEmpty(string) ? str : this.f16667a.getString(d.f16669a, string, str);
            }
        }
        return string;
    }

    @Override // T2.f
    public String a(C0739v c0739v) {
        String strJ;
        int i10 = i(c0739v);
        if (i10 == 2) {
            strJ = j(h(c0739v), g(c0739v), c(c0739v));
        } else {
            strJ = i10 == 1 ? j(e(c0739v), b(c0739v), c(c0739v)) : e(c0739v);
        }
        if (!strJ.isEmpty()) {
            return strJ;
        }
        String str = c0739v.f3346d;
        return (str == null || str.trim().isEmpty()) ? this.f16667a.getString(d.f16683o) : this.f16667a.getString(d.f16684p, str);
    }
}
