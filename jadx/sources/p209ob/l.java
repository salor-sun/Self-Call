package p209ob;

import Ma.j;
import Ma.m;
import Na.X;
import Qb.c;
import Qb.f;
import java.util.Set;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 ob.l, still in use, count: 1, list:
  (r4v0 ob.l) from 0x0074: FILLED_NEW_ARRAY (r4v0 ob.l), (r5v0 ob.l), (r6v0 ob.l), (r7v0 ob.l), (r8v0 ob.l), (r9v0 ob.l), (r10v0 ob.l) A[WRAPPED] (LINE:117) elemType: ob.l
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class l {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");


    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f40814F = Ta.a.a(a());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f40815u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Set f40816v = X.g(new l("Char"), new l("Byte"), new l("Short"), new l("Int"), new l("Float"), new l("Long"), new l("Double"));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f40821q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f40822r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Lazy f40823s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Lazy f40824t;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
    }

    private l(String str) {
        super(str, i);
        f fVarL = f.l(str);
        n.f(fVarL, "identifier(...)");
        this.f40821q = fVarL;
        f fVarL2 = f.l(str + "Array");
        n.f(fVarL2, "identifier(...)");
        this.f40822r = fVarL2;
        m mVar = m.PUBLICATION;
        this.f40823s = j.a(mVar, new j(this));
        this.f40824t = j.a(mVar, new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c h(l lVar) {
        return o.f40839A.b(lVar.f40822r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c o(l lVar) {
        return o.f40839A.b(lVar.f40821q);
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f40813E.clone();
    }

    public final c j() {
        return (c) this.f40824t.getValue();
    }

    public final f l() {
        return this.f40822r;
    }

    public final c m() {
        return (c) this.f40823s.getValue();
    }

    public final f n() {
        return this.f40821q;
    }
}
