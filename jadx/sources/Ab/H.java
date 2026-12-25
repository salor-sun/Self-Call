package Ab;

/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f503a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Qb.c f504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Qb.b f505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Qb.b f506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Qb.b f507e;

    static {
        Qb.c cVar = new Qb.c("kotlin.jvm.JvmField");
        f504b = cVar;
        Qb.b.a aVar = Qb.b.f13822d;
        f505c = aVar.c(cVar);
        f506d = aVar.c(new Qb.c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f507e = Qb.b.a.b(aVar, "kotlin/jvm/internal/RepeatableContainer", false, 2, null);
    }

    private H() {
    }

    public static final String b(String str) {
        p026bb.n.g(str, "propertyName");
        if (f(str)) {
            return str;
        }
        return "get" + p238qc.a.a(str);
    }

    public static final boolean c(String str) {
        p026bb.n.g(str, "name");
        return p308vc.q.N(str, "get", false, 2, null) || p308vc.q.N(str, "is", false, 2, null);
    }

    public static final boolean d(String str) {
        p026bb.n.g(str, "name");
        return p308vc.q.N(str, "set", false, 2, null);
    }

    public static final String e(String str) {
        String strA;
        p026bb.n.g(str, "propertyName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("set");
        if (f(str)) {
            strA = str.substring(2);
            p026bb.n.f(strA, "substring(...)");
        } else {
            strA = p238qc.a.a(str);
        }
        sb2.append(strA);
        return sb2.toString();
    }

    public static final boolean f(String str) {
        p026bb.n.g(str, "name");
        if (!p308vc.q.N(str, "is", false, 2, null) || str.length() == 2) {
            return false;
        }
        char cCharAt = str.charAt(2);
        return p026bb.n.h(97, cCharAt) > 0 || p026bb.n.h(cCharAt, 122) > 0;
    }

    public final Qb.b a() {
        return f507e;
    }
}
