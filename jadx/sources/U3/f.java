package U3;

import D3.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f17365a = new ArrayList();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f17366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k f17367b;

        a(Class cls, k kVar) {
            this.f17366a = cls;
            this.f17367b = kVar;
        }

        boolean a(Class cls) {
            return this.f17366a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, k kVar) {
        this.f17365a.add(new a(cls, kVar));
    }

    public synchronized k b(Class cls) {
        int size = this.f17365a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) this.f17365a.get(i10);
            if (aVar.a(cls)) {
                return aVar.f17367b;
            }
        }
        return null;
    }
}
