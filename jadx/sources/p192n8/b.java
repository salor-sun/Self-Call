package p192n8;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import p150k8.d;
import p150k8.q;
import p150k8.r;
import p178m8.c;
import p178m8.i;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f39724q;

    private static final class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f39725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f39726b;

        public a(d dVar, Type type, q qVar, i iVar) {
            this.f39725a = new l(dVar, qVar, type);
            this.f39726b = iVar;
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection b(p262s8.a aVar) throws IOException {
            if (aVar.x0() == p262s8.b.NULL) {
                aVar.o0();
                return null;
            }
            Collection collection = (Collection) this.f39726b.a();
            aVar.a();
            while (aVar.J()) {
                collection.add(this.f39725a.b(aVar));
            }
            aVar.o();
            return collection;
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p262s8.c cVar, Collection collection) throws IOException {
            if (collection == null) {
                cVar.P();
                return;
            }
            cVar.e();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                this.f39725a.d(cVar, it.next());
            }
            cVar.o();
        }
    }

    public b(c cVar) {
        this.f39724q = cVar;
    }

    @Override // p150k8.r
    public q c(d dVar, p248r8.a aVar) {
        Type typeD = aVar.d();
        Class clsC = aVar.c();
        if (!Collection.class.isAssignableFrom(clsC)) {
            return null;
        }
        Type typeH = p178m8.b.h(typeD, clsC);
        return new a(dVar, typeH, dVar.m(p248r8.a.b(typeH)), this.f39724q.b(aVar));
    }
}
