package p026bb;

import Na.AbstractC1199u;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p125ib.d;
import p125ib.e;
import p125ib.n;
import p125ib.p;
import p125ib.q;

/* JADX INFO: loaded from: classes2.dex */
public final class M implements n {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f27325u = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e f27326q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f27327r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n f27328s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f27329t;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27330a;

        static {
            int[] iArr = new int[q.values().length];
            try {
                iArr[q.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27330a = iArr;
        }
    }

    public M(e eVar, List list, n nVar, int i10) {
        n.g(eVar, "classifier");
        n.g(list, "arguments");
        this.f27326q = eVar;
        this.f27327r = list;
        this.f27328s = nVar;
        this.f27329t = i10;
    }

    private final String g(p pVar) {
        String strValueOf;
        if (pVar.d() == null) {
            return "*";
        }
        n nVarC = pVar.c();
        M m10 = nVarC instanceof M ? (M) nVarC : null;
        if (m10 == null || (strValueOf = m10.o(true)) == null) {
            strValueOf = String.valueOf(pVar.c());
        }
        q qVarD = pVar.d();
        int i10 = qVarD == null ? -1 : b.f27330a[qVarD.ordinal()];
        if (i10 == 1) {
            return strValueOf;
        }
        if (i10 == 2) {
            return "in " + strValueOf;
        }
        if (i10 != 3) {
            throw new Ma.n();
        }
        return "out " + strValueOf;
    }

    private final String o(boolean z10) {
        String name;
        e eVarD = d();
        d dVar = eVarD instanceof d ? (d) eVarD : null;
        Class clsB = dVar != null ? Za.a.b(dVar) : null;
        if (clsB == null) {
            name = d().toString();
        } else if ((this.f27329t & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsB.isArray()) {
            name = q(clsB);
        } else if (z10 && clsB.isPrimitive()) {
            e eVarD2 = d();
            n.e(eVarD2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = Za.a.c((d) eVarD2).getName();
        } else {
            name = clsB.getName();
        }
        String str = name + (n().isEmpty() ? "" : AbstractC1199u.t0(n(), ", ", "<", ">", 0, null, new Function1() { // from class: bb.L
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return M.p(this.f27324q, (p) obj);
            }
        }, 24, null)) + (f() ? "?" : "");
        n nVar = this.f27328s;
        if (!(nVar instanceof M)) {
            return str;
        }
        String strO = ((M) nVar).o(true);
        if (n.c(strO, str)) {
            return str;
        }
        if (n.c(strO, str + '?')) {
            return str + '!';
        }
        return '(' + str + ".." + strO + ')';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence p(M m10, p pVar) {
        n.g(pVar, "it");
        return m10.g(pVar);
    }

    private final String q(Class cls) {
        if (n.c(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (n.c(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (n.c(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (n.c(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (n.c(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (n.c(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (n.c(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return n.c(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    @Override // p125ib.n
    public e d() {
        return this.f27326q;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof M)) {
            return false;
        }
        M m10 = (M) obj;
        return n.c(d(), m10.d()) && n.c(n(), m10.n()) && n.c(this.f27328s, m10.f27328s) && this.f27329t == m10.f27329t;
    }

    @Override // p125ib.n
    public boolean f() {
        return (this.f27329t & 1) != 0;
    }

    @Override // p125ib.b
    public List getAnnotations() {
        return AbstractC1199u.l();
    }

    public int hashCode() {
        return (((d().hashCode() * 31) + n().hashCode()) * 31) + Integer.hashCode(this.f27329t);
    }

    @Override // p125ib.n
    public List n() {
        return this.f27327r;
    }

    public String toString() {
        return o(false) + " (Kotlin reflection is not available)";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public M(e eVar, List list, boolean z10) {
        this(eVar, list, null, z10 ? 1 : 0);
        n.g(eVar, "classifier");
        n.g(list, "arguments");
    }
}
