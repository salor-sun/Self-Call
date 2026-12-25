package p209ob;

import Qb.b;
import Qb.c;
import Qb.f;
import Ta.a;
import kotlin.enums.EnumEntries;
import p026bb.n;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 't' uses external variables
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
public final class r {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final r f40984t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final r f40985u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final r f40986v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final r f40987w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ r[] f40988x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f40989y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b f40990q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f40991r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b f40992s;

    static {
        b.a aVar = b.f13822d;
        f40984t = new r("UBYTE", 0, b.a.b(aVar, "kotlin/UByte", false, 2, null));
        f40985u = new r("USHORT", 1, b.a.b(aVar, "kotlin/UShort", false, 2, null));
        f40986v = new r("UINT", 2, b.a.b(aVar, "kotlin/UInt", false, 2, null));
        f40987w = new r("ULONG", 3, b.a.b(aVar, "kotlin/ULong", false, 2, null));
        r[] rVarArrA = a();
        f40988x = rVarArrA;
        f40989y = a.a(rVarArrA);
    }

    private r(String str, int i10, b bVar) {
        super(str, i10);
        this.f40990q = bVar;
        f fVarH = bVar.h();
        this.f40991r = fVarH;
        c cVarF = bVar.f();
        f fVarL = f.l(fVarH.f() + "Array");
        n.f(fVarL, "identifier(...)");
        this.f40992s = new b(cVarF, fVarL);
    }

    private static final /* synthetic */ r[] a() {
        return new r[]{f40984t, f40985u, f40986v, f40987w};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f40988x.clone();
    }

    public final b f() {
        return this.f40992s;
    }

    public final b g() {
        return this.f40990q;
    }

    public final f h() {
        return this.f40991r;
    }
}
