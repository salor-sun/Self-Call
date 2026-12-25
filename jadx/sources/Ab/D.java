package Ab;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1954l;

/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f490d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final D f491e = new D(B.b(null, 1, null), a.f495z);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f494c;

    /* synthetic */ class a extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f495z = new a();

        a() {
            super(1, B.class, "getDefaultReportLevelForAnnotation", "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final O c(Qb.c cVar) {
            p026bb.n.g(cVar, "p0");
            return B.d(cVar);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final D a() {
            return D.f491e;
        }

        private b() {
        }
    }

    public D(G g10, Function1 function1) {
        p026bb.n.g(g10, "jsr305");
        p026bb.n.g(function1, "getReportLevelForAnnotation");
        this.f492a = g10;
        this.f493b = function1;
        this.f494c = g10.f() || function1.c(B.e()) == O.IGNORE;
    }

    public final boolean b() {
        return this.f494c;
    }

    public final Function1 c() {
        return this.f493b;
    }

    public final G d() {
        return this.f492a;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f492a + ", getReportLevelForAnnotation=" + this.f493b + ')';
    }
}
