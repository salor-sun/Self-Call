package Hc;

import Na.AbstractC1199u;
import Wc.C1573h;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f7116k = new b(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final char[] f7117l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f7123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f7124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f7126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f7127j;

    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final C0100a f7128i = new C0100a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7129a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f7132d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f7134f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List f7135g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f7136h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7130b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7131c = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f7133e = -1;

        /* JADX INFO: renamed from: Hc.u$a$a, reason: collision with other inner class name */
        public static final class C0100a {
            public /* synthetic */ C0100a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int e(String str, int i10, int i11) {
                try {
                    int i12 = Integer.parseInt(b.b(u.f7116k, str, i10, i11, "", false, false, false, false, null, 248, null));
                    if (1 > i12 || i12 >= 65536) {
                        return -1;
                    }
                    return i12;
                } catch (NumberFormatException unused) {
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int f(String str, int i10, int i11) {
                while (i10 < i11) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt == '[') {
                        do {
                            i10++;
                            if (i10 >= i11) {
                                break;
                            }
                        } while (str.charAt(i10) != ']');
                    } else if (cCharAt == ':') {
                        return i10;
                    }
                    i10++;
                }
                return i11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int g(String str, int i10, int i11) {
                if (i11 - i10 < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i10);
                if ((p026bb.n.h(cCharAt, 97) >= 0 && p026bb.n.h(cCharAt, 122) <= 0) || (p026bb.n.h(cCharAt, 65) >= 0 && p026bb.n.h(cCharAt, 90) <= 0)) {
                    while (true) {
                        i10++;
                        if (i10 >= i11) {
                            break;
                        }
                        char cCharAt2 = str.charAt(i10);
                        if ('a' > cCharAt2 || cCharAt2 >= '{') {
                            if ('A' > cCharAt2 || cCharAt2 >= '[') {
                                if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                    if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                        if (cCharAt2 == ':') {
                                            return i10;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int h(String str, int i10, int i11) {
                int i12 = 0;
                while (i10 < i11) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i12++;
                    i10++;
                }
                return i12;
            }

            private C0100a() {
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f7134f = arrayList;
            arrayList.add("");
        }

        private final int b() {
            int i10 = this.f7133e;
            if (i10 != -1) {
                return i10;
            }
            b bVar = u.f7116k;
            String str = this.f7129a;
            p026bb.n.d(str);
            return bVar.c(str);
        }

        private final boolean f(String str) {
            return p026bb.n.c(str, ".") || p308vc.q.y(str, "%2e", true);
        }

        private final boolean g(String str) {
            return p026bb.n.c(str, "..") || p308vc.q.y(str, "%2e.", true) || p308vc.q.y(str, ".%2e", true) || p308vc.q.y(str, "%2e%2e", true);
        }

        private final void j() {
            List list = this.f7134f;
            if (((String) list.remove(list.size() - 1)).length() != 0 || this.f7134f.isEmpty()) {
                this.f7134f.add("");
            } else {
                List list2 = this.f7134f;
                list2.set(list2.size() - 1, "");
            }
        }

        private final void l(String str, int i10, int i11, boolean z10, boolean z11) {
            String strB = b.b(u.f7116k, str, i10, i11, " \"<>^`{}|/\\?#", z11, false, false, false, null, 240, null);
            if (f(strB)) {
                return;
            }
            if (g(strB)) {
                j();
                return;
            }
            List list = this.f7134f;
            if (((CharSequence) list.get(list.size() - 1)).length() == 0) {
                List list2 = this.f7134f;
                list2.set(list2.size() - 1, strB);
            } else {
                this.f7134f.add(strB);
            }
            if (z10) {
                this.f7134f.add("");
            }
        }

        private final void n(String str, int i10, int i11) {
            if (i10 == i11) {
                return;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f7134f.clear();
                this.f7134f.add("");
                i10++;
            } else {
                List list = this.f7134f;
                list.set(list.size() - 1, "");
            }
            int i12 = i10;
            while (i12 < i11) {
                int iQ = Ic.e.q(str, "/\\", i12, i11);
                boolean z10 = iQ < i11;
                str = str;
                l(str, i12, iQ, z10, true);
                i12 = z10 ? iQ + 1 : iQ;
            }
        }

        public final u a() {
            ArrayList arrayList;
            String str = this.f7129a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = u.f7116k;
            String strH = b.h(bVar, this.f7130b, 0, 0, false, 7, null);
            String strH2 = b.h(bVar, this.f7131c, 0, 0, false, 7, null);
            String str2 = this.f7132d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iB = b();
            List list = this.f7134f;
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.h(u.f7116k, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.f7135g;
            if (list2 != null) {
                ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(list2, 10));
                for (String str3 : list2) {
                    arrayList3.add(str3 != null ? b.h(u.f7116k, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.f7136h;
            return new u(str, strH, strH2, str2, iB, arrayList2, arrayList, str4 != null ? b.h(u.f7116k, str4, 0, 0, false, 7, null) : null, toString());
        }

        public final a c(String str) {
            b bVar;
            String strB;
            this.f7135g = (str == null || (strB = b.b((bVar = u.f7116k), str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null)) == null) ? null : bVar.j(strB);
            return this;
        }

        public final List d() {
            return this.f7134f;
        }

        public final a e(String str) {
            p026bb.n.g(str, "host");
            String strE = Ic.a.e(b.h(u.f7116k, str, 0, 0, false, 7, null));
            if (strE != null) {
                this.f7132d = strE;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        public final a h(u uVar, String str) {
            String str2;
            int iQ;
            int i10;
            boolean z10;
            int i11;
            int i12;
            int i13;
            char c10;
            int i14;
            String str3 = str;
            p026bb.n.g(str3, "input");
            int iA = Ic.e.A(str3, 0, 0, 3, null);
            int iC = Ic.e.C(str3, iA, 0, 2, null);
            C0100a c0100a = f7128i;
            int iG = c0100a.g(str3, iA, iC);
            String str4 = "this as java.lang.String…ing(startIndex, endIndex)";
            boolean z11 = true;
            int i15 = -1;
            if (iG != -1) {
                if (p308vc.q.K(str3, "https:", iA, true)) {
                    this.f7129a = "https";
                    iA += 6;
                } else {
                    if (!p308vc.q.K(str3, "http:", iA, true)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = str3.substring(0, iG);
                        p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb2.append(strSubstring);
                        sb2.append('\'');
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    this.f7129a = "http";
                    iA += 5;
                }
            } else {
                if (uVar == null) {
                    if (str3.length() > 6) {
                        str2 = p308vc.q.m1(str3, 6) + "...";
                    } else {
                        str2 = str3;
                    }
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + str2);
                }
                this.f7129a = uVar.q();
            }
            int iH = c0100a.h(str3, iA, iC);
            int i16 = 63;
            int i17 = 35;
            if (iH >= 2 || uVar == null || !p026bb.n.c(uVar.q(), this.f7129a)) {
                int i18 = iA + iH;
                boolean z12 = false;
                boolean z13 = false;
                while (true) {
                    iQ = Ic.e.q(str3, "@/\\?#", i18, iC);
                    int iCharAt = iQ != iC ? str3.charAt(iQ) : i15;
                    if (iCharAt == i15 || iCharAt == i17 || iCharAt == 47 || iCharAt == 92 || iCharAt == i16) {
                        break;
                    }
                    if (iCharAt == 64) {
                        if (z12) {
                            z10 = z11;
                            i11 = i15;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.f7131c);
                            sb3.append("%40");
                            str3 = str;
                            i12 = iQ;
                            sb3.append(b.b(u.f7116k, str3, i18, iQ, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f7131c = sb3.toString();
                        } else {
                            int iP = Ic.e.p(str3, ':', i18, iQ);
                            b bVar = u.f7116k;
                            i11 = i15;
                            z10 = z11;
                            String strB = b.b(bVar, str3, i18, iP, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z13) {
                                strB = this.f7130b + "%40" + strB;
                            }
                            this.f7130b = strB;
                            if (iP != iQ) {
                                i13 = iQ;
                                this.f7131c = b.b(bVar, str, iP + 1, i13, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z12 = z10;
                            } else {
                                i13 = iQ;
                            }
                            str3 = str;
                            i12 = i13;
                            z13 = z10;
                        }
                        i18 = i12 + 1;
                        i15 = i11;
                        iC = iC;
                        str4 = str4;
                        z11 = z10;
                        i16 = 63;
                        i17 = 35;
                    }
                }
                i10 = iC;
                String str5 = str4;
                int i19 = i15;
                C0100a c0100a2 = f7128i;
                int iF = c0100a2.f(str3, i18, iQ);
                int i20 = iF + 1;
                if (i20 < iQ) {
                    this.f7132d = Ic.a.e(b.h(u.f7116k, str3, i18, iF, false, 4, null));
                    int iE = c0100a2.e(str3, i20, iQ);
                    this.f7133e = iE;
                    if (iE == i19) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Invalid URL port: \"");
                        String strSubstring2 = str3.substring(i20, iQ);
                        p026bb.n.f(strSubstring2, str5);
                        sb4.append(strSubstring2);
                        sb4.append('\"');
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                } else {
                    b bVar2 = u.f7116k;
                    this.f7132d = Ic.a.e(b.h(bVar2, str3, i18, iF, false, 4, null));
                    String str6 = this.f7129a;
                    p026bb.n.d(str6);
                    this.f7133e = bVar2.c(str6);
                }
                if (this.f7132d == null) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Invalid URL host: \"");
                    String strSubstring3 = str3.substring(i18, iF);
                    p026bb.n.f(strSubstring3, str5);
                    sb5.append(strSubstring3);
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                iA = iQ;
            } else {
                this.f7130b = uVar.g();
                this.f7131c = uVar.c();
                this.f7132d = uVar.h();
                this.f7133e = uVar.m();
                this.f7134f.clear();
                this.f7134f.addAll(uVar.e());
                if (iA == iC || str3.charAt(iA) == '#') {
                    c(uVar.f());
                }
                i10 = iC;
            }
            int i21 = i10;
            int iQ2 = Ic.e.q(str3, "?#", iA, i21);
            n(str3, iA, iQ2);
            if (iQ2 >= i21 || str3.charAt(iQ2) != '?') {
                c10 = '#';
                i14 = iQ2;
            } else {
                c10 = '#';
                int iP2 = Ic.e.p(str3, '#', iQ2, i21);
                b bVar3 = u.f7116k;
                this.f7135g = bVar3.j(b.b(bVar3, str3, iQ2 + 1, iP2, " \"'<>#", true, false, true, false, null, 208, null));
                i14 = iP2;
            }
            if (i14 < i21 && str3.charAt(i14) == c10) {
                this.f7136h = b.b(u.f7116k, str3, i14 + 1, i21, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a i(String str) {
            p026bb.n.g(str, "password");
            this.f7131c = b.b(u.f7116k, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final a k(int i10) {
            if (1 <= i10 && i10 < 65536) {
                this.f7133e = i10;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i10).toString());
        }

        public final a m() {
            String str = this.f7132d;
            this.f7132d = str != null ? new p308vc.o("[\"<>^`{|}]").e(str, "") : null;
            int size = this.f7134f.size();
            for (int i10 = 0; i10 < size; i10++) {
                List list = this.f7134f;
                list.set(i10, b.b(u.f7116k, (String) list.get(i10), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List list2 = this.f7135g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String str2 = (String) list2.get(i11);
                    list2.set(i11, str2 != null ? b.b(u.f7116k, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = this.f7136h;
            this.f7136h = str3 != null ? b.b(u.f7116k, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return this;
        }

        public final a o(String str) {
            p026bb.n.g(str, "scheme");
            if (p308vc.q.y(str, "http", true)) {
                this.f7129a = "http";
                return this;
            }
            if (p308vc.q.y(str, "https", true)) {
                this.f7129a = "https";
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + str);
        }

        public final void p(String str) {
            this.f7136h = str;
        }

        public final void q(String str) {
            p026bb.n.g(str, "<set-?>");
            this.f7131c = str;
        }

        public final void r(String str) {
            p026bb.n.g(str, "<set-?>");
            this.f7130b = str;
        }

        public final void s(String str) {
            this.f7132d = str;
        }

        public final void t(int i10) {
            this.f7133e = i10;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0085  */
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = this.f7129a;
            if (str != null) {
                sb2.append(str);
                sb2.append("://");
            } else {
                sb2.append("//");
            }
            if (this.f7130b.length() > 0 || this.f7131c.length() > 0) {
                sb2.append(this.f7130b);
                if (this.f7131c.length() > 0) {
                    sb2.append(':');
                    sb2.append(this.f7131c);
                }
                sb2.append('@');
            }
            String str2 = this.f7132d;
            if (str2 != null) {
                p026bb.n.d(str2);
                if (p308vc.q.S(str2, ':', false, 2, null)) {
                    sb2.append('[');
                    sb2.append(this.f7132d);
                    sb2.append(']');
                } else {
                    sb2.append(this.f7132d);
                }
            }
            if (this.f7133e != -1 || this.f7129a != null) {
                int iB = b();
                String str3 = this.f7129a;
                if (str3 != null) {
                    b bVar = u.f7116k;
                    p026bb.n.d(str3);
                    if (iB != bVar.c(str3)) {
                        sb2.append(':');
                        sb2.append(iB);
                    }
                } else {
                    sb2.append(':');
                    sb2.append(iB);
                }
            }
            b bVar2 = u.f7116k;
            bVar2.i(this.f7134f, sb2);
            if (this.f7135g != null) {
                sb2.append('?');
                List list = this.f7135g;
                p026bb.n.d(list);
                bVar2.k(list, sb2);
            }
            if (this.f7136h != null) {
                sb2.append('#');
                sb2.append(this.f7136h);
            }
            String string = sb2.toString();
            p026bb.n.f(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }

        public final void u(String str) {
            this.f7129a = str;
        }

        public final a v(String str) {
            p026bb.n.g(str, "username");
            this.f7130b = b.b(u.f7116k, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String b(b bVar, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            if ((i12 & 8) != 0) {
                z10 = false;
            }
            if ((i12 & 16) != 0) {
                z11 = false;
            }
            if ((i12 & 32) != 0) {
                z12 = false;
            }
            if ((i12 & 64) != 0) {
                z13 = false;
            }
            if ((i12 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                charset = null;
            }
            return bVar.a(str, i10, i11, str2, z10, z11, z12, z13, charset);
        }

        private final boolean e(String str, int i10, int i11) {
            int i12 = i10 + 2;
            return i12 < i11 && str.charAt(i10) == '%' && Ic.e.I(str.charAt(i10 + 1)) != -1 && Ic.e.I(str.charAt(i12)) != -1;
        }

        public static /* synthetic */ String h(b bVar, String str, int i10, int i11, boolean z10, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            if ((i12 & 4) != 0) {
                z10 = false;
            }
            return bVar.g(str, i10, i11, z10);
        }

        private final void l(C1573h c1573h, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) throws EOFException {
            int iCharCount = i10;
            C1573h c1573h2 = null;
            while (iCharCount < i11) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z12) {
                        c1573h.O(z10 ? "+" : "%2B");
                    } else {
                        if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || z13)) {
                            if (!p308vc.q.S(str2, (char) iCodePointAt, false, 2, null) && (iCodePointAt != 37 || (z10 && (!z11 || e(str, iCharCount, i11))))) {
                                c1573h.e1(iCodePointAt);
                            }
                        }
                        if (c1573h2 == null) {
                            c1573h2 = new C1573h();
                        }
                        if (charset == null || p026bb.n.c(charset, StandardCharsets.UTF_8)) {
                            c1573h2.e1(iCodePointAt);
                        } else {
                            c1573h2.a1(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!c1573h2.t0()) {
                            byte b10 = c1573h2.readByte();
                            c1573h.writeByte(37);
                            c1573h.writeByte(u.f7117l[((b10 & 255) >> 4) & 15]);
                            c1573h.writeByte(u.f7117l[b10 & 15]);
                        }
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        private final void m(C1573h c1573h, String str, int i10, int i11, boolean z10) {
            int i12;
            while (i10 < i11) {
                int iCodePointAt = str.codePointAt(i10);
                if (iCodePointAt == 37 && (i12 = i10 + 2) < i11) {
                    int I10 = Ic.e.I(str.charAt(i10 + 1));
                    int I11 = Ic.e.I(str.charAt(i12));
                    if (I10 == -1 || I11 == -1) {
                        c1573h.e1(iCodePointAt);
                        i10 += Character.charCount(iCodePointAt);
                    } else {
                        c1573h.writeByte((I10 << 4) + I11);
                        i10 = Character.charCount(iCodePointAt) + i12;
                    }
                } else if (iCodePointAt == 43 && z10) {
                    c1573h.writeByte(32);
                    i10++;
                } else {
                    c1573h.e1(iCodePointAt);
                    i10 += Character.charCount(iCodePointAt);
                }
            }
        }

        public final String a(String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) throws EOFException {
            p026bb.n.g(str, "<this>");
            p026bb.n.g(str2, "encodeSet");
            int iCharCount = i10;
            while (iCharCount < i11) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || p308vc.q.S(str2, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z10 || (z11 && !e(str, iCharCount, i11)))) || (iCodePointAt == 43 && z12)))) {
                    C1573h c1573h = new C1573h();
                    c1573h.d1(str, i10, iCharCount);
                    l(c1573h, str, iCharCount, i11, str2, z10, z11, z12, z13, charset);
                    return c1573h.J0();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i10, i11);
            p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final int c(String str) {
            p026bb.n.g(str, "scheme");
            if (p026bb.n.c(str, "http")) {
                return 80;
            }
            return p026bb.n.c(str, "https") ? 443 : -1;
        }

        public final u d(String str) {
            p026bb.n.g(str, "<this>");
            return new a().h(null, str).a();
        }

        public final u f(String str) {
            p026bb.n.g(str, "<this>");
            try {
                return d(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final String g(String str, int i10, int i11, boolean z10) {
            p026bb.n.g(str, "<this>");
            for (int i12 = i10; i12 < i11; i12++) {
                char cCharAt = str.charAt(i12);
                if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                    C1573h c1573h = new C1573h();
                    c1573h.d1(str, i10, i12);
                    m(c1573h, str, i12, i11, z10);
                    return c1573h.J0();
                }
            }
            String strSubstring = str.substring(i10, i11);
            p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final void i(List list, StringBuilder sb2) {
            p026bb.n.g(list, "<this>");
            p026bb.n.g(sb2, "out");
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append('/');
                sb2.append((String) list.get(i10));
            }
        }

        public final List j(String str) {
            p026bb.n.g(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 <= str.length()) {
                String str2 = str;
                int iF0 = p308vc.q.f0(str2, '&', i10, false, 4, null);
                if (iF0 == -1) {
                    iF0 = str2.length();
                }
                int iF1 = p308vc.q.f0(str2, '=', i10, false, 4, null);
                if (iF1 == -1 || iF1 > iF0) {
                    String strSubstring = str2.substring(i10, iF0);
                    p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str2.substring(i10, iF1);
                    p026bb.n.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str2.substring(iF1 + 1, iF0);
                    p026bb.n.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i10 = iF0 + 1;
                str = str2;
            }
            return arrayList;
        }

        public final void k(List list, StringBuilder sb2) {
            p026bb.n.g(list, "<this>");
            p026bb.n.g(sb2, "out");
            p111hb.d dVarP = p111hb.g.p(p111hb.g.q(0, list.size()), 2);
            int iN = dVarP.n();
            int iO = dVarP.o();
            int iP = dVarP.p();
            if ((iP <= 0 || iN > iO) && (iP >= 0 || iO > iN)) {
                return;
            }
            while (true) {
                String str = (String) list.get(iN);
                String str2 = (String) list.get(iN + 1);
                if (iN > 0) {
                    sb2.append('&');
                }
                sb2.append(str);
                if (str2 != null) {
                    sb2.append('=');
                    sb2.append(str2);
                }
                if (iN == iO) {
                    return;
                } else {
                    iN += iP;
                }
            }
        }

        private b() {
        }
    }

    public u(String str, String str2, String str3, String str4, int i10, List list, List list2, String str5, String str6) {
        p026bb.n.g(str, "scheme");
        p026bb.n.g(str2, "username");
        p026bb.n.g(str3, "password");
        p026bb.n.g(str4, "host");
        p026bb.n.g(list, "pathSegments");
        p026bb.n.g(str6, "url");
        this.f7118a = str;
        this.f7119b = str2;
        this.f7120c = str3;
        this.f7121d = str4;
        this.f7122e = i10;
        this.f7123f = list;
        this.f7124g = list2;
        this.f7125h = str5;
        this.f7126i = str6;
        this.f7127j = p026bb.n.c(str, "https");
    }

    public static final u l(String str) {
        return f7116k.f(str);
    }

    public final String b() {
        if (this.f7125h == null) {
            return null;
        }
        String strSubstring = this.f7126i.substring(p308vc.q.f0(this.f7126i, '#', 0, false, 6, null) + 1);
        p026bb.n.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final String c() {
        if (this.f7120c.length() == 0) {
            return "";
        }
        String strSubstring = this.f7126i.substring(p308vc.q.f0(this.f7126i, ':', this.f7118a.length() + 3, false, 4, null) + 1, p308vc.q.f0(this.f7126i, '@', 0, false, 6, null));
        p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String d() {
        int iF0 = p308vc.q.f0(this.f7126i, '/', this.f7118a.length() + 3, false, 4, null);
        String str = this.f7126i;
        String strSubstring = this.f7126i.substring(iF0, Ic.e.q(str, "?#", iF0, str.length()));
        p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final List e() {
        int iF0 = p308vc.q.f0(this.f7126i, '/', this.f7118a.length() + 3, false, 4, null);
        String str = this.f7126i;
        int iQ = Ic.e.q(str, "?#", iF0, str.length());
        ArrayList arrayList = new ArrayList();
        while (iF0 < iQ) {
            int i10 = iF0 + 1;
            int iP = Ic.e.p(this.f7126i, '/', i10, iQ);
            String strSubstring = this.f7126i.substring(i10, iP);
            p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iF0 = iP;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof u) && p026bb.n.c(((u) obj).f7126i, this.f7126i);
    }

    public final String f() {
        if (this.f7124g == null) {
            return null;
        }
        int iF0 = p308vc.q.f0(this.f7126i, '?', 0, false, 6, null) + 1;
        String str = this.f7126i;
        String strSubstring = this.f7126i.substring(iF0, Ic.e.p(str, '#', iF0, str.length()));
        p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String g() {
        if (this.f7119b.length() == 0) {
            return "";
        }
        int length = this.f7118a.length() + 3;
        String str = this.f7126i;
        String strSubstring = this.f7126i.substring(length, Ic.e.q(str, ":@", length, str.length()));
        p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String h() {
        return this.f7121d;
    }

    public int hashCode() {
        return this.f7126i.hashCode();
    }

    public final boolean i() {
        return this.f7127j;
    }

    public final a j() {
        a aVar = new a();
        aVar.u(this.f7118a);
        aVar.r(g());
        aVar.q(c());
        aVar.s(this.f7121d);
        aVar.t(this.f7122e != f7116k.c(this.f7118a) ? this.f7122e : -1);
        aVar.d().clear();
        aVar.d().addAll(e());
        aVar.c(f());
        aVar.p(b());
        return aVar;
    }

    public final a k(String str) {
        p026bb.n.g(str, "link");
        try {
            return new a().h(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final int m() {
        return this.f7122e;
    }

    public final String n() {
        if (this.f7124g == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        f7116k.k(this.f7124g, sb2);
        return sb2.toString();
    }

    public final String o() {
        a aVarK = k("/...");
        p026bb.n.d(aVarK);
        return aVarK.v("").i("").a().toString();
    }

    public final u p(String str) {
        p026bb.n.g(str, "link");
        a aVarK = k(str);
        if (aVarK != null) {
            return aVarK.a();
        }
        return null;
    }

    public final String q() {
        return this.f7118a;
    }

    public final URI r() {
        String string = j().m().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e10) {
            try {
                URI uriCreate = URI.create(new p308vc.o("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").e(string, ""));
                p026bb.n.f(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final URL s() {
        try {
            return new URL(this.f7126i);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    public String toString() {
        return this.f7126i;
    }
}
