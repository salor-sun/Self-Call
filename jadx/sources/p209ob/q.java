package p209ob;

import Qb.b;
import Qb.f;
import Ta.a;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 's' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final q f40976s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final q f40977t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final q f40978u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final q f40979v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ q[] f40980w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f40981x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b f40982q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f40983r;

    static {
        b.a aVar = b.f13822d;
        f40976s = new q("UBYTEARRAY", 0, b.a.b(aVar, "kotlin/UByteArray", false, 2, null));
        f40977t = new q("USHORTARRAY", 1, b.a.b(aVar, "kotlin/UShortArray", false, 2, null));
        f40978u = new q("UINTARRAY", 2, b.a.b(aVar, "kotlin/UIntArray", false, 2, null));
        f40979v = new q("ULONGARRAY", 3, b.a.b(aVar, "kotlin/ULongArray", false, 2, null));
        q[] qVarArrA = a();
        f40980w = qVarArrA;
        f40981x = a.a(qVarArrA);
    }

    private q(String str, int i10, b bVar) {
        super(str, i10);
        this.f40982q = bVar;
        this.f40983r = bVar.h();
    }

    private static final /* synthetic */ q[] a() {
        return new q[]{f40976s, f40977t, f40978u, f40979v};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f40980w.clone();
    }

    public final f f() {
        return this.f40983r;
    }
}
