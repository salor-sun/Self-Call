package Wc;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Wc.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1580o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18386a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC1580o f18387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Q f18388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AbstractC1580o f18389d;

    /* JADX INFO: renamed from: Wc.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        AbstractC1580o c1588x;
        try {
            Class.forName("java.nio.file.Files");
            c1588x = new J();
        } catch (ClassNotFoundException unused) {
            c1588x = new C1588x();
        }
        f18387b = c1588x;
        Q.a aVar = Q.f18287r;
        String property = System.getProperty("java.io.tmpdir");
        p026bb.n.f(property, "getProperty(...)");
        f18388c = Q.a.e(aVar, property, false, 1, null);
        ClassLoader classLoader = Xc.h.class.getClassLoader();
        p026bb.n.f(classLoader, "getClassLoader(...)");
        f18389d = new Xc.h(classLoader, false, null, 4, null);
    }

    public final Y a(Q q10) {
        p026bb.n.g(q10, "file");
        return b(q10, false);
    }

    public abstract Y b(Q q10, boolean z10);

    public abstract void c(Q q10, Q q11);

    public final void d(Q q10) {
        p026bb.n.g(q10, "dir");
        e(q10, false);
    }

    public final void e(Q q10, boolean z10) {
        p026bb.n.g(q10, "dir");
        Xc.c.a(this, q10, z10);
    }

    public final void f(Q q10) {
        p026bb.n.g(q10, "dir");
        g(q10, false);
    }

    public abstract void g(Q q10, boolean z10);

    public final void h(Q q10) {
        p026bb.n.g(q10, "path");
        i(q10, false);
    }

    public abstract void i(Q q10, boolean z10);

    public final boolean j(Q q10) {
        p026bb.n.g(q10, "path");
        return Xc.c.b(this, q10);
    }

    public abstract List k(Q q10);

    public final C1579n l(Q q10) {
        p026bb.n.g(q10, "path");
        return Xc.c.c(this, q10);
    }

    public abstract C1579n m(Q q10);

    public abstract AbstractC1578m n(Q q10);

    public final Y o(Q q10) {
        p026bb.n.g(q10, "file");
        return p(q10, false);
    }

    public abstract Y p(Q q10, boolean z10);

    public abstract a0 q(Q q10);
}
