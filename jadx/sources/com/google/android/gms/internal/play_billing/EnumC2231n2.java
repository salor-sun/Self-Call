package com.google.android.gms.internal.play_billing;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 's' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2231n2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final EnumC2231n2 f31721A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final /* synthetic */ EnumC2231n2[] f31722B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final EnumC2231n2 f31723r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final EnumC2231n2 f31724s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final EnumC2231n2 f31725t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final EnumC2231n2 f31726u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final EnumC2231n2 f31727v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final EnumC2231n2 f31728w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final EnumC2231n2 f31729x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final EnumC2231n2 f31730y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final EnumC2231n2 f31731z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Class f31732q;

    static {
        EnumC2231n2 enumC2231n2 = new EnumC2231n2("VOID", 0, Void.class, Void.class, null);
        f31723r = enumC2231n2;
        Class cls = Integer.TYPE;
        EnumC2231n2 enumC2231n3 = new EnumC2231n2("INT", 1, cls, Integer.class, 0);
        f31724s = enumC2231n3;
        EnumC2231n2 enumC2231n4 = new EnumC2231n2("LONG", 2, Long.TYPE, Long.class, 0L);
        f31725t = enumC2231n4;
        EnumC2231n2 enumC2231n5 = new EnumC2231n2("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f31726u = enumC2231n5;
        EnumC2231n2 enumC2231n6 = new EnumC2231n2("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f31727v = enumC2231n6;
        EnumC2231n2 enumC2231n7 = new EnumC2231n2("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f31728w = enumC2231n7;
        EnumC2231n2 enumC2231n8 = new EnumC2231n2("STRING", 6, String.class, String.class, "");
        f31729x = enumC2231n8;
        EnumC2231n2 enumC2231n9 = new EnumC2231n2("BYTE_STRING", 7, F1.class, F1.class, F1.f31501r);
        f31730y = enumC2231n9;
        EnumC2231n2 enumC2231n10 = new EnumC2231n2("ENUM", 8, cls, Integer.class, null);
        f31731z = enumC2231n10;
        EnumC2231n2 enumC2231n11 = new EnumC2231n2("MESSAGE", 9, Object.class, Object.class, null);
        f31721A = enumC2231n11;
        f31722B = new EnumC2231n2[]{enumC2231n2, enumC2231n3, enumC2231n4, enumC2231n5, enumC2231n6, enumC2231n7, enumC2231n8, enumC2231n9, enumC2231n10, enumC2231n11};
    }

    private EnumC2231n2(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f31732q = cls2;
    }

    public static EnumC2231n2[] values() {
        return (EnumC2231n2[]) f31722B.clone();
    }

    public final Class a() {
        return this.f31732q;
    }
}
