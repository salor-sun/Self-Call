package W2;

import android.os.Bundle;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y2.b f18200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private W2.b.C0264b f18201b;

    public interface a {
        void a(i iVar);
    }

    public interface b {
        Bundle a();
    }

    public f(Y2.b bVar) {
        n.g(bVar, "impl");
        this.f18200a = bVar;
    }

    public final Bundle a(String str) {
        n.g(str, "key");
        return this.f18200a.c(str);
    }

    public final b b(String str) {
        n.g(str, "key");
        return this.f18200a.d(str);
    }

    public final void c(String str, b bVar) {
        n.g(str, "key");
        n.g(bVar, "provider");
        this.f18200a.j(str, bVar);
    }

    public final void d(Class cls) {
        n.g(cls, "clazz");
        if (!this.f18200a.e()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        W2.b.C0264b c0264b = this.f18201b;
        if (c0264b == null) {
            c0264b = new W2.b.C0264b(this);
        }
        this.f18201b = c0264b;
        try {
            cls.getDeclaredConstructor(null);
            W2.b.C0264b c0264b2 = this.f18201b;
            if (c0264b2 != null) {
                String name = cls.getName();
                n.f(name, "getName(...)");
                c0264b2.b(name);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }

    public final void e(String str) {
        n.g(str, "key");
        this.f18200a.k(str);
    }
}
