package R3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f15403a = new ArrayList();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class f15404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f15405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f15406c;

        a(Class cls, Class cls2, e eVar) {
            this.f15404a = cls;
            this.f15405b = cls2;
            this.f15406c = eVar;
        }

        public boolean a(Class cls, Class cls2) {
            return this.f15404a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f15405b);
        }
    }

    public synchronized e a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.b();
        }
        for (a aVar : this.f15403a) {
            if (aVar.a(cls, cls2)) {
                return aVar.f15406c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f15403a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f15405b)) {
                arrayList.add(aVar.f15405b);
            }
        }
        return arrayList;
    }

    public synchronized void c(Class cls, Class cls2, e eVar) {
        this.f15403a.add(new a(cls, cls2, eVar));
    }
}
