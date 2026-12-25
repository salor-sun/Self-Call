package Hc;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Hc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0920d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f6893n = new b(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0920d f6894o = new a().d().a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0920d f6895p = new a().f().c(Integer.MAX_VALUE, TimeUnit.SECONDS).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f6900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f6901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f6902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f6903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f6904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f6905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f6906k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f6907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f6908m;

    /* JADX INFO: renamed from: Hc.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6911c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6912d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6913e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f6914f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f6915g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f6916h;

        private final int b(long j10) {
            if (j10 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j10;
        }

        public final C0920d a() {
            return new C0920d(this.f6909a, this.f6910b, this.f6911c, -1, false, false, false, this.f6912d, this.f6913e, this.f6914f, this.f6915g, this.f6916h, null, null);
        }

        public final a c(int i10, TimeUnit timeUnit) {
            p026bb.n.g(timeUnit, "timeUnit");
            if (i10 >= 0) {
                this.f6912d = b(timeUnit.toSeconds(i10));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i10).toString());
        }

        public final a d() {
            this.f6909a = true;
            return this;
        }

        public final a e() {
            this.f6910b = true;
            return this;
        }

        public final a f() {
            this.f6914f = true;
            return this;
        }
    }

    /* JADX INFO: renamed from: Hc.d$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int a(String str, String str2, int i10) {
            int length = str.length();
            while (i10 < length) {
                if (p308vc.q.S(str2, str.charAt(i10), false, 2, null)) {
                    return i10;
                }
                i10++;
            }
            return str.length();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x004b  */
        /* JADX WARN: Code duplicated, block: B:17:0x006a  */
        /* JADX WARN: Code duplicated, block: B:28:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:37:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:41:0x0106  */
        /* JADX WARN: Code duplicated, block: B:43:0x010e  */
        /* JADX WARN: Code duplicated, block: B:44:0x0114  */
        /* JADX WARN: Code duplicated, block: B:46:0x011c  */
        /* JADX WARN: Code duplicated, block: B:47:0x0122  */
        /* JADX WARN: Code duplicated, block: B:49:0x012a  */
        /* JADX WARN: Code duplicated, block: B:50:0x0130  */
        /* JADX WARN: Code duplicated, block: B:52:0x0138  */
        /* JADX WARN: Code duplicated, block: B:53:0x013f  */
        /* JADX WARN: Code duplicated, block: B:55:0x0147  */
        /* JADX WARN: Code duplicated, block: B:56:0x014f  */
        /* JADX WARN: Code duplicated, block: B:58:0x0157  */
        /* JADX WARN: Code duplicated, block: B:59:0x015d  */
        /* JADX WARN: Code duplicated, block: B:61:0x0166  */
        /* JADX WARN: Code duplicated, block: B:62:0x016e  */
        /* JADX WARN: Code duplicated, block: B:64:0x0176  */
        /* JADX WARN: Code duplicated, block: B:65:0x017e  */
        /* JADX WARN: Code duplicated, block: B:67:0x0186  */
        public final C0920d b(t tVar) {
            int iA;
            int iA2;
            boolean z10;
            String string;
            int i10;
            String str;
            String string2;
            t tVar2 = tVar;
            p026bb.n.g(tVar2, "headers");
            int size = tVar2.size();
            boolean z11 = true;
            boolean z12 = true;
            int i11 = 0;
            String str2 = null;
            boolean z13 = false;
            boolean z14 = false;
            int iY = -1;
            int iY2 = -1;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            int iY3 = -1;
            int iY4 = -1;
            boolean z18 = false;
            boolean z19 = false;
            boolean z20 = false;
            while (i11 < size) {
                String strN = tVar2.n(i11);
                String strR = tVar2.r(i11);
                if (p308vc.q.y(strN, "Cache-Control", z11)) {
                    if (str2 == null) {
                        str2 = strR;
                    }
                    iA = 0;
                    while (iA < strR.length()) {
                        iA2 = a(strR, "=,;", iA);
                        String strSubstring = strR.substring(iA, iA2);
                        z10 = z11;
                        p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = p308vc.q.f1(strSubstring).toString();
                        if (iA2 != strR.length()) {
                            i10 = size;
                            if (strR.charAt(iA2) == ',' && strR.charAt(iA2) != ';') {
                                int iD = Ic.e.D(strR, iA2 + 1);
                                if (iD >= strR.length() || strR.charAt(iD) != '\"') {
                                    str = strR;
                                    iA = a(str, ",;", iD);
                                    String strSubstring2 = str.substring(iD, iA);
                                    p026bb.n.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    string2 = p308vc.q.f1(strSubstring2).toString();
                                } else {
                                    int i12 = iD + 1;
                                    String str3 = strR;
                                    int iF0 = p308vc.q.f0(str3, '\"', i12, false, 4, null);
                                    str = str3;
                                    String strSubstring3 = str.substring(i12, iF0);
                                    p026bb.n.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                    iA = iF0 + 1;
                                    string2 = strSubstring3;
                                }
                            }
                            if (p308vc.q.y("no-cache", string, z10)) {
                                z11 = z10;
                                z13 = z11;
                            } else if (p308vc.q.y("no-store", string, z10)) {
                                z11 = z10;
                                z14 = z11;
                            } else {
                                if (p308vc.q.y("max-age", string, z10)) {
                                    iY = Ic.e.Y(string2, -1);
                                } else if (p308vc.q.y("s-maxage", string, z10)) {
                                    iY2 = Ic.e.Y(string2, -1);
                                } else if (p308vc.q.y("private", string, z10)) {
                                    z11 = z10;
                                    z15 = z11;
                                } else if (p308vc.q.y("public", string, z10)) {
                                    z11 = z10;
                                    z16 = z11;
                                } else if (p308vc.q.y("must-revalidate", string, z10)) {
                                    z11 = z10;
                                    z17 = z11;
                                } else if (p308vc.q.y("max-stale", string, z10)) {
                                    iY3 = Ic.e.Y(string2, Integer.MAX_VALUE);
                                } else if (p308vc.q.y("min-fresh", string, z10)) {
                                    iY4 = Ic.e.Y(string2, -1);
                                } else if (p308vc.q.y("only-if-cached", string, z10)) {
                                    z11 = z10;
                                    z18 = z11;
                                } else if (p308vc.q.y("no-transform", string, z10)) {
                                    z11 = z10;
                                    z19 = z11;
                                } else if (p308vc.q.y("immutable", string, z10)) {
                                    z11 = z10;
                                    z20 = z11;
                                }
                                z11 = z10;
                            }
                            strR = str;
                            size = i10;
                        } else {
                            i10 = size;
                        }
                        str = strR;
                        iA = iA2 + 1;
                        string2 = null;
                        if (p308vc.q.y("no-cache", string, z10)) {
                            z11 = z10;
                            z13 = z11;
                        } else if (p308vc.q.y("no-store", string, z10)) {
                            z11 = z10;
                            z14 = z11;
                        } else {
                            if (p308vc.q.y("max-age", string, z10)) {
                                iY = Ic.e.Y(string2, -1);
                            } else if (p308vc.q.y("s-maxage", string, z10)) {
                                iY2 = Ic.e.Y(string2, -1);
                            } else if (p308vc.q.y("private", string, z10)) {
                                z11 = z10;
                                z15 = z11;
                            } else if (p308vc.q.y("public", string, z10)) {
                                z11 = z10;
                                z16 = z11;
                            } else if (p308vc.q.y("must-revalidate", string, z10)) {
                                z11 = z10;
                                z17 = z11;
                            } else if (p308vc.q.y("max-stale", string, z10)) {
                                iY3 = Ic.e.Y(string2, Integer.MAX_VALUE);
                            } else if (p308vc.q.y("min-fresh", string, z10)) {
                                iY4 = Ic.e.Y(string2, -1);
                            } else if (p308vc.q.y("only-if-cached", string, z10)) {
                                z11 = z10;
                                z18 = z11;
                            } else if (p308vc.q.y("no-transform", string, z10)) {
                                z11 = z10;
                                z19 = z11;
                            } else if (p308vc.q.y("immutable", string, z10)) {
                                z11 = z10;
                                z20 = z11;
                            }
                            z11 = z10;
                        }
                        strR = str;
                        size = i10;
                    }
                    i11++;
                    tVar2 = tVar;
                    z11 = z11;
                    size = size;
                } else {
                    if (p308vc.q.y(strN, "Pragma", z11)) {
                    }
                    i11++;
                    tVar2 = tVar;
                    z11 = z11;
                    size = size;
                }
                z12 = false;
                iA = 0;
                while (iA < strR.length()) {
                    iA2 = a(strR, "=,;", iA);
                    String strSubstring4 = strR.substring(iA, iA2);
                    z10 = z11;
                    p026bb.n.f(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = p308vc.q.f1(strSubstring4).toString();
                    if (iA2 != strR.length()) {
                        i10 = size;
                        if (strR.charAt(iA2) == ',') {
                        }
                        if (p308vc.q.y("no-cache", string, z10)) {
                            z11 = z10;
                            z13 = z11;
                        } else if (p308vc.q.y("no-store", string, z10)) {
                            z11 = z10;
                            z14 = z11;
                        } else {
                            if (p308vc.q.y("max-age", string, z10)) {
                                iY = Ic.e.Y(string2, -1);
                            } else if (p308vc.q.y("s-maxage", string, z10)) {
                                iY2 = Ic.e.Y(string2, -1);
                            } else if (p308vc.q.y("private", string, z10)) {
                                z11 = z10;
                                z15 = z11;
                            } else if (p308vc.q.y("public", string, z10)) {
                                z11 = z10;
                                z16 = z11;
                            } else if (p308vc.q.y("must-revalidate", string, z10)) {
                                z11 = z10;
                                z17 = z11;
                            } else if (p308vc.q.y("max-stale", string, z10)) {
                                iY3 = Ic.e.Y(string2, Integer.MAX_VALUE);
                            } else if (p308vc.q.y("min-fresh", string, z10)) {
                                iY4 = Ic.e.Y(string2, -1);
                            } else if (p308vc.q.y("only-if-cached", string, z10)) {
                                z11 = z10;
                                z18 = z11;
                            } else if (p308vc.q.y("no-transform", string, z10)) {
                                z11 = z10;
                                z19 = z11;
                            } else if (p308vc.q.y("immutable", string, z10)) {
                                z11 = z10;
                                z20 = z11;
                            }
                            z11 = z10;
                        }
                        strR = str;
                        size = i10;
                    } else {
                        i10 = size;
                    }
                    str = strR;
                    iA = iA2 + 1;
                    string2 = null;
                    if (p308vc.q.y("no-cache", string, z10)) {
                        z11 = z10;
                        z13 = z11;
                    } else if (p308vc.q.y("no-store", string, z10)) {
                        z11 = z10;
                        z14 = z11;
                    } else {
                        if (p308vc.q.y("max-age", string, z10)) {
                            iY = Ic.e.Y(string2, -1);
                        } else if (p308vc.q.y("s-maxage", string, z10)) {
                            iY2 = Ic.e.Y(string2, -1);
                        } else if (p308vc.q.y("private", string, z10)) {
                            z11 = z10;
                            z15 = z11;
                        } else if (p308vc.q.y("public", string, z10)) {
                            z11 = z10;
                            z16 = z11;
                        } else if (p308vc.q.y("must-revalidate", string, z10)) {
                            z11 = z10;
                            z17 = z11;
                        } else if (p308vc.q.y("max-stale", string, z10)) {
                            iY3 = Ic.e.Y(string2, Integer.MAX_VALUE);
                        } else if (p308vc.q.y("min-fresh", string, z10)) {
                            iY4 = Ic.e.Y(string2, -1);
                        } else if (p308vc.q.y("only-if-cached", string, z10)) {
                            z11 = z10;
                            z18 = z11;
                        } else if (p308vc.q.y("no-transform", string, z10)) {
                            z11 = z10;
                            z19 = z11;
                        } else if (p308vc.q.y("immutable", string, z10)) {
                            z11 = z10;
                            z20 = z11;
                        }
                        z11 = z10;
                    }
                    strR = str;
                    size = i10;
                }
                i11++;
                tVar2 = tVar;
                z11 = z11;
                size = size;
            }
            return new C0920d(z13, z14, iY, iY2, z15, z16, z17, iY3, iY4, z18, z19, z20, !z12 ? null : str2, null);
        }

        private b() {
        }
    }

    public /* synthetic */ C0920d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, i10, i11, z12, z13, z14, i12, i13, z15, z16, z17, str);
    }

    public final boolean a() {
        return this.f6900e;
    }

    public final boolean b() {
        return this.f6901f;
    }

    public final int c() {
        return this.f6898c;
    }

    public final int d() {
        return this.f6903h;
    }

    public final int e() {
        return this.f6904i;
    }

    public final boolean f() {
        return this.f6902g;
    }

    public final boolean g() {
        return this.f6896a;
    }

    public final boolean h() {
        return this.f6897b;
    }

    public final boolean i() {
        return this.f6905j;
    }

    public String toString() {
        String str = this.f6908m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f6896a) {
            sb2.append("no-cache, ");
        }
        if (this.f6897b) {
            sb2.append("no-store, ");
        }
        if (this.f6898c != -1) {
            sb2.append("max-age=");
            sb2.append(this.f6898c);
            sb2.append(", ");
        }
        if (this.f6899d != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.f6899d);
            sb2.append(", ");
        }
        if (this.f6900e) {
            sb2.append("private, ");
        }
        if (this.f6901f) {
            sb2.append("public, ");
        }
        if (this.f6902g) {
            sb2.append("must-revalidate, ");
        }
        if (this.f6903h != -1) {
            sb2.append("max-stale=");
            sb2.append(this.f6903h);
            sb2.append(", ");
        }
        if (this.f6904i != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.f6904i);
            sb2.append(", ");
        }
        if (this.f6905j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f6906k) {
            sb2.append("no-transform, ");
        }
        if (this.f6907l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        p026bb.n.f(string, "StringBuilder().apply(builderAction).toString()");
        this.f6908m = string;
        return string;
    }

    private C0920d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.f6896a = z10;
        this.f6897b = z11;
        this.f6898c = i10;
        this.f6899d = i11;
        this.f6900e = z12;
        this.f6901f = z13;
        this.f6902g = z14;
        this.f6903h = i12;
        this.f6904i = i13;
        this.f6905j = z15;
        this.f6906k = z16;
        this.f6907l = z17;
        this.f6908m = str;
    }
}
