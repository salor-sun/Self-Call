package p167lb;

import java.lang.ref.WeakReference;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f39081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ClassLoader f39083c;

    public k1(ClassLoader classLoader) {
        n.g(classLoader, "classLoader");
        this.f39081a = new WeakReference(classLoader);
        this.f39082b = System.identityHashCode(classLoader);
        this.f39083c = classLoader;
    }

    public final void a(ClassLoader classLoader) {
        this.f39083c = classLoader;
    }

    public boolean equals(Object obj) {
        return (obj instanceof k1) && this.f39081a.get() == ((k1) obj).f39081a.get();
    }

    public int hashCode() {
        return this.f39082b;
    }

    public String toString() {
        String string;
        ClassLoader classLoader = (ClassLoader) this.f39081a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
