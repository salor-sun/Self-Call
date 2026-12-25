package p192n8;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p150k8.d;
import p150k8.q;
import p150k8.r;
import p178m8.b;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f39721c = new C0529a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f39722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f39723b;

    /* JADX INFO: renamed from: n8.a$a, reason: collision with other inner class name */
    class C0529a implements r {
        C0529a() {
        }

        @Override // p150k8.r
        public q c(d dVar, p248r8.a aVar) {
            Type typeD = aVar.d();
            if (!(typeD instanceof GenericArrayType) && (!(typeD instanceof Class) || !((Class) typeD).isArray())) {
                return null;
            }
            Type typeG = b.g(typeD);
            return new a(dVar, dVar.m(p248r8.a.b(typeG)), b.k(typeG));
        }
    }

    public a(d dVar, q qVar, Class cls) {
        this.f39723b = new l(dVar, qVar, cls);
        this.f39722a = cls;
    }

    @Override // p150k8.q
    public Object b(p262s8.a aVar) throws IOException {
        if (aVar.x0() == p262s8.b.NULL) {
            aVar.o0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.J()) {
            arrayList.add(this.f39723b.b(aVar));
        }
        aVar.o();
        int size = arrayList.size();
        if (!this.f39722a.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f39722a, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.f39722a, size);
        for (int i10 = 0; i10 < size; i10++) {
            Array.set(objNewInstance, i10, arrayList.get(i10));
        }
        return objNewInstance;
    }

    @Override // p150k8.q
    public void d(c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.P();
            return;
        }
        cVar.e();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f39723b.d(cVar, Array.get(obj, i10));
        }
        cVar.o();
    }
}
