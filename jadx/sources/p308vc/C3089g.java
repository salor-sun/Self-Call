package p308vc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: renamed from: vc.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3089g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f44805d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C3089g f44806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C3089g f44807f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f44808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f44809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f44810c;

    /* JADX INFO: renamed from: vc.g$a */
    public static final class a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final C0607a f44811j = new C0607a(null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final a f44812k = new a(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f44814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f44815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f44816d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f44817e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f44818f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f44819g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f44820h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f44821i;

        /* JADX INFO: renamed from: vc.g$a$a, reason: collision with other inner class name */
        public static final class C0607a {
            public /* synthetic */ C0607a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a() {
                return a.f44812k;
            }

            private C0607a() {
            }
        }

        public a(int i10, int i11, String str, String str2, String str3, String str4) {
            n.g(str, "groupSeparator");
            n.g(str2, "byteSeparator");
            n.g(str3, "bytePrefix");
            n.g(str4, "byteSuffix");
            this.f44813a = i10;
            this.f44814b = i11;
            this.f44815c = str;
            this.f44816d = str2;
            this.f44817e = str3;
            this.f44818f = str4;
            this.f44819g = i10 == Integer.MAX_VALUE && i11 == Integer.MAX_VALUE;
            this.f44820h = str3.length() == 0 && str4.length() == 0 && str2.length() <= 1;
            this.f44821i = h.b(str) || h.b(str2) || h.b(str3) || h.b(str4);
        }

        public final StringBuilder b(StringBuilder sb2, String str) {
            n.g(sb2, "sb");
            n.g(str, "indent");
            sb2.append(str);
            sb2.append("bytesPerLine = ");
            sb2.append(this.f44813a);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("bytesPerGroup = ");
            sb2.append(this.f44814b);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("groupSeparator = \"");
            sb2.append(this.f44815c);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("byteSeparator = \"");
            sb2.append(this.f44816d);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("bytePrefix = \"");
            sb2.append(this.f44817e);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("byteSuffix = \"");
            sb2.append(this.f44818f);
            sb2.append("\"");
            return sb2;
        }

        public final String c() {
            return this.f44817e;
        }

        public final String d() {
            return this.f44816d;
        }

        public final String e() {
            return this.f44818f;
        }

        public final int f() {
            return this.f44814b;
        }

        public final int g() {
            return this.f44813a;
        }

        public final String h() {
            return this.f44815c;
        }

        public final boolean i() {
            return this.f44819g;
        }

        public final boolean j() {
            return this.f44820h;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BytesHexFormat(");
            sb2.append('\n');
            b(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: vc.g$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C3089g a() {
            return C3089g.f44806e;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: vc.g$c */
    public static final class c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f44822h = new a(null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final c f44823i = new c("", "", false, 1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f44824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f44825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f44826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f44827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f44828e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f44829f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f44830g;

        /* JADX INFO: renamed from: vc.g$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a() {
                return c.f44823i;
            }

            private a() {
            }
        }

        public c(String str, String str2, boolean z10, int i10) {
            n.g(str, "prefix");
            n.g(str2, "suffix");
            this.f44824a = str;
            this.f44825b = str2;
            this.f44826c = z10;
            this.f44827d = i10;
            boolean z11 = str.length() == 0 && str2.length() == 0;
            this.f44828e = z11;
            this.f44829f = z11 && i10 == 1;
            this.f44830g = h.b(str) || h.b(str2);
        }

        public final StringBuilder b(StringBuilder sb2, String str) {
            n.g(sb2, "sb");
            n.g(str, "indent");
            sb2.append(str);
            sb2.append("prefix = \"");
            sb2.append(this.f44824a);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("suffix = \"");
            sb2.append(this.f44825b);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("removeLeadingZeros = ");
            sb2.append(this.f44826c);
            sb2.append(',');
            sb2.append('\n');
            sb2.append(str);
            sb2.append("minLength = ");
            sb2.append(this.f44827d);
            return sb2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NumberHexFormat(");
            sb2.append('\n');
            b(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    static {
        a.C0607a c0607a = a.f44811j;
        a aVarA = c0607a.a();
        c.a aVar = c.f44822h;
        f44806e = new C3089g(false, aVarA, aVar.a());
        f44807f = new C3089g(true, c0607a.a(), aVar.a());
    }

    public C3089g(boolean z10, a aVar, c cVar) {
        n.g(aVar, "bytes");
        n.g(cVar, "number");
        this.f44808a = z10;
        this.f44809b = aVar;
        this.f44810c = cVar;
    }

    public final a b() {
        return this.f44809b;
    }

    public final boolean c() {
        return this.f44808a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HexFormat(");
        sb2.append('\n');
        sb2.append("    upperCase = ");
        sb2.append(this.f44808a);
        sb2.append(",");
        sb2.append('\n');
        sb2.append("    bytes = BytesHexFormat(");
        sb2.append('\n');
        this.f44809b.b(sb2, "        ").append('\n');
        sb2.append("    ),");
        sb2.append('\n');
        sb2.append("    number = NumberHexFormat(");
        sb2.append('\n');
        this.f44810c.b(sb2, "        ").append('\n');
        sb2.append("    )");
        sb2.append('\n');
        sb2.append(")");
        return sb2.toString();
    }
}
