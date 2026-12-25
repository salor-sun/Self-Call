package Sb;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f16375a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f16376b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f16377c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f16378d = c(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'u' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final b f16379A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final b f16380B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static final b f16381C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final b f16382D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final b f16383E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public static final b f16384F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final b f16385G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static final b f16386H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public static final b f16387I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public static final b f16388J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private static final /* synthetic */ b[] f16389K;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final b f16390s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final b f16391t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final b f16392u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final b f16393v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final b f16394w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final b f16395x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final b f16396y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f16397z;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final c f16398q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f16399r;

        static enum a extends b {
            a(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }

            @Override // Sb.y.b
            public boolean g() {
                return false;
            }
        }

        /* JADX INFO: renamed from: Sb.y$b$b, reason: collision with other inner class name */
        static enum C0239b extends b {
            C0239b(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }

            @Override // Sb.y.b
            public boolean g() {
                return false;
            }
        }

        static enum c extends b {
            c(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }

            @Override // Sb.y.b
            public boolean g() {
                return false;
            }
        }

        static enum d extends b {
            d(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }

            @Override // Sb.y.b
            public boolean g() {
                return false;
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f16390s = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f16391t = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f16392u = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f16393v = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f16394w = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f16395x = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f16396y = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f16397z = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f16379A = aVar;
            c cVar3 = c.MESSAGE;
            C0239b c0239b = new C0239b("GROUP", 9, cVar3, 3);
            f16380B = c0239b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f16381C = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f16382D = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f16383E = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f16384F = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f16385G = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f16386H = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f16387I = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f16388J = bVar14;
            f16389K = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0239b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f16389K.clone();
        }

        public c a() {
            return this.f16398q;
        }

        public int f() {
            return this.f16399r;
        }

        public boolean g() {
            return true;
        }

        private b(String str, int i10, c cVar, int i11) {
            super(str, i10);
            this.f16398q = cVar;
            this.f16399r = i11;
        }
    }

    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(d.f16273q),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f16410q;

        c(Object obj) {
            this.f16410q = obj;
        }
    }

    public static int a(int i10) {
        return i10 >>> 3;
    }

    static int b(int i10) {
        return i10 & 7;
    }

    static int c(int i10, int i11) {
        return (i10 << 3) | i11;
    }
}
