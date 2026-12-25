package p321wb;

import Ma.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p070ec.C2372n;
import p251rb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f45084c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2372n f45085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p321wb.a f45086b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(ClassLoader classLoader) {
            n.g(classLoader, "classLoader");
            g gVar = new g(classLoader);
            Jb.k.a aVar = Jb.k.f7991b;
            ClassLoader classLoader2 = D.class.getClassLoader();
            n.f(classLoader2, "getClassLoader(...)");
            Jb.k.a.C0123a c0123aA = aVar.a(gVar, new g(classLoader2), new d(classLoader), "runtime module for " + classLoader, j.f45083b, l.f45087a);
            return new k(c0123aA.a().a(), new p321wb.a(c0123aA.b(), gVar), null);
        }

        private a() {
        }
    }

    public /* synthetic */ k(C2372n c2372n, p321wb.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2372n, aVar);
    }

    public final C2372n a() {
        return this.f45085a;
    }

    public final H b() {
        return this.f45085a.q();
    }

    public final p321wb.a c() {
        return this.f45086b;
    }

    private k(C2372n c2372n, p321wb.a aVar) {
        this.f45085a = c2372n;
        this.f45086b = aVar;
    }
}
