package Hc;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f7066j = new b(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f7067k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f7068l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f7069m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f7070n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f7073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f7075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f7077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f7078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f7079i;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7081b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f7083d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7085f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f7086g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f7087h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f7088i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f7082c = 253402300799999L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f7084e = "/";

        private final a c(String str, boolean z10) {
            String strE = Ic.a.e(str);
            if (strE != null) {
                this.f7083d = strE;
                this.f7088i = z10;
                return this;
            }
            throw new IllegalArgumentException("unexpected domain: " + str);
        }

        public final m a() {
            String str = this.f7080a;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.f7081b;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j10 = this.f7082c;
            String str3 = this.f7083d;
            if (str3 != null) {
                return new m(str, str2, j10, str3, this.f7084e, this.f7085f, this.f7086g, this.f7087h, this.f7088i, null);
            }
            throw new NullPointerException("builder.domain == null");
        }

        public final a b(String str) {
            p026bb.n.g(str, "domain");
            return c(str, false);
        }

        public final a d(String str) {
            p026bb.n.g(str, "name");
            if (!p026bb.n.c(p308vc.q.f1(str).toString(), str)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.f7080a = str;
            return this;
        }

        public final a e(String str) {
            p026bb.n.g(str, "value");
            if (!p026bb.n.c(p308vc.q.f1(str).toString(), str)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.f7081b = str;
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int a(String str, int i10, int i11, boolean z10) {
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z10)) {
                    return i10;
                }
                i10++;
            }
            return i11;
        }

        private final boolean b(String str, String str2) {
            if (p026bb.n.c(str, str2)) {
                return true;
            }
            return p308vc.q.x(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !Ic.e.i(str);
        }

        private final String f(String str) {
            if (p308vc.q.x(str, ".", false, 2, null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strE = Ic.a.e(p308vc.q.z0(str, "."));
            if (strE != null) {
                return strE;
            }
            throw new IllegalArgumentException();
        }

        private final long g(String str, int i10, int i11) {
            int iA = a(str, i10, i11, false);
            Matcher matcher = m.f7070n.matcher(str);
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int iG0 = -1;
            int i15 = -1;
            int i16 = -1;
            while (iA < i11) {
                int iA2 = a(str, iA + 1, i11, true);
                matcher.region(iA, iA2);
                if (i13 == -1 && matcher.usePattern(m.f7070n).matches()) {
                    String strGroup = matcher.group(1);
                    p026bb.n.f(strGroup, "matcher.group(1)");
                    i13 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    p026bb.n.f(strGroup2, "matcher.group(2)");
                    i15 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    p026bb.n.f(strGroup3, "matcher.group(3)");
                    i16 = Integer.parseInt(strGroup3);
                } else if (i14 == -1 && matcher.usePattern(m.f7069m).matches()) {
                    String strGroup4 = matcher.group(1);
                    p026bb.n.f(strGroup4, "matcher.group(1)");
                    i14 = Integer.parseInt(strGroup4);
                } else if (iG0 == -1 && matcher.usePattern(m.f7068l).matches()) {
                    String strGroup5 = matcher.group(1);
                    p026bb.n.f(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    p026bb.n.f(locale, "US");
                    String lowerCase = strGroup5.toLowerCase(locale);
                    p026bb.n.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = m.f7068l.pattern();
                    p026bb.n.f(strPattern, "MONTH_PATTERN.pattern()");
                    iG0 = p308vc.q.g0(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i12 == -1 && matcher.usePattern(m.f7067k).matches()) {
                    String strGroup6 = matcher.group(1);
                    p026bb.n.f(strGroup6, "matcher.group(1)");
                    i12 = Integer.parseInt(strGroup6);
                }
                iA = a(str, iA2 + 1, i11, false);
            }
            if (70 <= i12 && i12 < 100) {
                i12 += 1900;
            }
            if (i12 >= 0 && i12 < 70) {
                i12 += 2000;
            }
            if (i12 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iG0 == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i14 || i14 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i13 < 0 || i13 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i15 < 0 || i15 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i16 < 0 || i16 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(Ic.e.f7746f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i12);
            gregorianCalendar.set(2, iG0 - 1);
            gregorianCalendar.set(5, i14);
            gregorianCalendar.set(11, i13);
            gregorianCalendar.set(12, i15);
            gregorianCalendar.set(13, i16);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long h(String str) {
            try {
                long j10 = Long.parseLong(str);
                if (j10 <= 0) {
                    return Long.MIN_VALUE;
                }
                return j10;
            } catch (NumberFormatException e10) {
                if (new p308vc.o("-?\\d+").d(str)) {
                    return p308vc.q.N(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e10;
            }
        }

        public final m c(u uVar, String str) {
            p026bb.n.g(uVar, "url");
            p026bb.n.g(str, "setCookie");
            return d(System.currentTimeMillis(), uVar, str);
        }

        public final m d(long j10, u uVar, String str) {
            long j11;
            p026bb.n.g(uVar, "url");
            p026bb.n.g(str, "setCookie");
            int iR = Ic.e.r(str, ';', 0, 0, 6, null);
            int iR2 = Ic.e.r(str, '=', 0, iR, 2, null);
            m mVar = null;
            if (iR2 == iR) {
                return null;
            }
            String strA0 = Ic.e.a0(str, 0, iR2, 1, null);
            if (strA0.length() == 0 || Ic.e.y(strA0) != -1) {
                return null;
            }
            String strZ = Ic.e.Z(str, iR2 + 1, iR);
            if (Ic.e.y(strZ) != -1) {
                return null;
            }
            int i10 = iR + 1;
            int length = str.length();
            String strF = null;
            String str2 = null;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = true;
            long jH = -1;
            long jG = 253402300799999L;
            while (i10 < length) {
                int iP = Ic.e.p(str, ';', i10, length);
                int iP2 = Ic.e.p(str, '=', i10, iP);
                String strZ2 = Ic.e.Z(str, i10, iP2);
                String strZ3 = iP2 < iP ? Ic.e.Z(str, iP2 + 1, iP) : "";
                m mVar2 = mVar;
                if (p308vc.q.y(strZ2, "expires", true)) {
                    try {
                        jG = g(strZ3, 0, strZ3.length());
                        z11 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (p308vc.q.y(strZ2, "max-age", true)) {
                    jH = h(strZ3);
                    z11 = true;
                } else if (p308vc.q.y(strZ2, "domain", true)) {
                    strF = f(strZ3);
                    z13 = false;
                } else if (p308vc.q.y(strZ2, "path", true)) {
                    str2 = strZ3;
                } else if (p308vc.q.y(strZ2, "secure", true)) {
                    z12 = true;
                } else if (p308vc.q.y(strZ2, "httponly", true)) {
                    z10 = true;
                }
                i10 = iP + 1;
                mVar = mVar2;
            }
            m mVar3 = mVar;
            if (jH == Long.MIN_VALUE) {
                j11 = Long.MIN_VALUE;
            } else if (jH != -1) {
                long j12 = j10 + (jH <= 9223372036854775L ? jH * ((long) 1000) : Long.MAX_VALUE);
                j11 = (j12 < j10 || j12 > 253402300799999L) ? 253402300799999L : j12;
            } else {
                j11 = jG;
            }
            String strH = uVar.h();
            if (strF == null) {
                strF = strH;
            } else if (!b(strH, strF)) {
                return mVar3;
            }
            if (strH.length() != strF.length() && PublicSuffixDatabase.INSTANCE.c().c(strF) == null) {
                return mVar3;
            }
            String strSubstring = "/";
            if (str2 == null || !p308vc.q.N(str2, "/", false, 2, mVar3)) {
                String strD = uVar.d();
                int iL0 = p308vc.q.l0(strD, '/', 0, false, 6, null);
                if (iL0 != 0) {
                    strSubstring = strD.substring(0, iL0);
                    p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                str2 = strSubstring;
            }
            return new m(strA0, strZ, j11, strF, str2, z12, z10, z11, z13, null);
        }

        public final List e(u uVar, t tVar) {
            p026bb.n.g(uVar, "url");
            p026bb.n.g(tVar, "headers");
            List listS = tVar.s("Set-Cookie");
            int size = listS.size();
            ArrayList arrayList = null;
            for (int i10 = 0; i10 < size; i10++) {
                m mVarC = c(uVar, (String) listS.get(i10));
                if (mVarC != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(mVarC);
                }
            }
            if (arrayList == null) {
                return AbstractC1199u.l();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            p026bb.n.f(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }

        private b() {
        }
    }

    public /* synthetic */ m(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j10, str3, str4, z10, z11, z12, z13);
    }

    public final String a() {
        return this.f7071a;
    }

    public final String b() {
        return this.f7072b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return p026bb.n.c(mVar.f7071a, this.f7071a) && p026bb.n.c(mVar.f7072b, this.f7072b) && mVar.f7073c == this.f7073c && p026bb.n.c(mVar.f7074d, this.f7074d) && p026bb.n.c(mVar.f7075e, this.f7075e) && mVar.f7076f == this.f7076f && mVar.f7077g == this.f7077g && mVar.f7078h == this.f7078h && mVar.f7079i == this.f7079i;
    }

    public final String g() {
        return this.f7071a;
    }

    public final String h(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f7071a);
        sb2.append('=');
        sb2.append(this.f7072b);
        if (this.f7078h) {
            if (this.f7073c == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                sb2.append(Nc.c.b(new Date(this.f7073c)));
            }
        }
        if (!this.f7079i) {
            sb2.append("; domain=");
            if (z10) {
                sb2.append(".");
            }
            sb2.append(this.f7074d);
        }
        sb2.append("; path=");
        sb2.append(this.f7075e);
        if (this.f7076f) {
            sb2.append("; secure");
        }
        if (this.f7077g) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        p026bb.n.f(string, "toString()");
        return string;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f7071a.hashCode()) * 31) + this.f7072b.hashCode()) * 31) + Long.hashCode(this.f7073c)) * 31) + this.f7074d.hashCode()) * 31) + this.f7075e.hashCode()) * 31) + Boolean.hashCode(this.f7076f)) * 31) + Boolean.hashCode(this.f7077g)) * 31) + Boolean.hashCode(this.f7078h)) * 31) + Boolean.hashCode(this.f7079i);
    }

    public final String i() {
        return this.f7072b;
    }

    public String toString() {
        return h(false);
    }

    private m(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f7071a = str;
        this.f7072b = str2;
        this.f7073c = j10;
        this.f7074d = str3;
        this.f7075e = str4;
        this.f7076f = z10;
        this.f7077g = z11;
        this.f7078h = z12;
        this.f7079i = z13;
    }
}
