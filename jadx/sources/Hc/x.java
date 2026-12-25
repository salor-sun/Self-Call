package Hc;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7138e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f7139f = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f7140g = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f7144d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x a(String str) {
            p026bb.n.g(str, "mediaType");
            return c(str);
        }

        public final x b(String str) {
            p026bb.n.g(str, "<this>");
            Matcher matcher = x.f7139f.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
            }
            String strGroup = matcher.group(1);
            p026bb.n.f(strGroup, "typeSubtype.group(1)");
            Locale locale = Locale.US;
            p026bb.n.f(locale, "US");
            String lowerCase = strGroup.toLowerCase(locale);
            p026bb.n.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String strGroup2 = matcher.group(2);
            p026bb.n.f(strGroup2, "typeSubtype.group(2)");
            p026bb.n.f(locale, "US");
            String lowerCase2 = strGroup2.toLowerCase(locale);
            p026bb.n.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = x.f7140g.matcher(str);
            int iEnd = matcher.end();
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Parameter is not formatted correctly: \"");
                    String strSubstring = str.substring(iEnd);
                    p026bb.n.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                    sb2.append(strSubstring);
                    sb2.append("\" for: \"");
                    sb2.append(str);
                    sb2.append('\"');
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (p308vc.q.N(strGroup4, "'", false, 2, null) && p308vc.q.x(strGroup4, "'", false, 2, null) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                        p026bb.n.f(strGroup4, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            return new x(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]), null);
        }

        public final x c(String str) {
            p026bb.n.g(str, "<this>");
            try {
                return b(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ x(String str, String str2, String str3, String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, strArr);
    }

    public static /* synthetic */ Charset d(x xVar, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = null;
        }
        return xVar.c(charset);
    }

    public final Charset c(Charset charset) {
        String strE = e("charset");
        if (strE == null) {
            return charset;
        }
        try {
            return Charset.forName(strE);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public final String e(String str) {
        p026bb.n.g(str, "name");
        int i10 = 0;
        int iB = Ua.c.b(0, this.f7144d.length - 1, 2);
        if (iB < 0) {
            return null;
        }
        while (!p308vc.q.y(this.f7144d[i10], str, true)) {
            if (i10 == iB) {
                return null;
            }
            i10 += 2;
        }
        return this.f7144d[i10 + 1];
    }

    public boolean equals(Object obj) {
        return (obj instanceof x) && p026bb.n.c(((x) obj).f7141a, this.f7141a);
    }

    public final String f() {
        return this.f7142b;
    }

    public int hashCode() {
        return this.f7141a.hashCode();
    }

    public String toString() {
        return this.f7141a;
    }

    private x(String str, String str2, String str3, String[] strArr) {
        this.f7141a = str;
        this.f7142b = str2;
        this.f7143c = str3;
        this.f7144d = strArr;
    }
}
