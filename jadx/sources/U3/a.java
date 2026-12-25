package U3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f17351a = new ArrayList();

    /* JADX INFO: renamed from: U3.a$a, reason: collision with other inner class name */
    private static final class C0247a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f17352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final D3.d f17353b;

        C0247a(Class cls, D3.d dVar) {
            this.f17352a = cls;
            this.f17353b = dVar;
        }

        boolean a(Class cls) {
            return this.f17352a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, D3.d dVar) {
        this.f17351a.add(new C0247a(cls, dVar));
    }

    public synchronized D3.d b(Class cls) {
        for (C0247a c0247a : this.f17351a) {
            if (c0247a.a(cls)) {
                return c0247a.f17353b;
            }
        }
        return null;
    }
}
