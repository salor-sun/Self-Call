package p192n8;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p150k8.d;
import p150k8.f;
import p150k8.k;
import p150k8.l;
import p150k8.q;
import p150k8.r;
import p178m8.c;
import p178m8.i;
import p178m8.m;
import p262s8.b;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f39737q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final boolean f39738r;

    private final class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f39739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q f39740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final i f39741c;

        public a(d dVar, Type type, q qVar, Type type2, q qVar2, i iVar) {
            this.f39739a = new l(dVar, qVar, type);
            this.f39740b = new l(dVar, qVar2, type2);
            this.f39741c = iVar;
        }

        private String e(f fVar) {
            if (!fVar.p()) {
                if (fVar.n()) {
                    return "null";
                }
                throw new AssertionError();
            }
            k kVarF = fVar.f();
            if (kVarF.z()) {
                return String.valueOf(kVarF.r());
            }
            if (kVarF.x()) {
                return Boolean.toString(kVarF.q());
            }
            if (kVarF.B()) {
                return kVarF.s();
            }
            throw new AssertionError();
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map b(p262s8.a aVar) throws IOException {
            b bVarX0 = aVar.x0();
            if (bVarX0 == b.NULL) {
                aVar.o0();
                return null;
            }
            Map map = (Map) this.f39741c.a();
            if (bVarX0 != b.BEGIN_ARRAY) {
                aVar.b();
                while (aVar.J()) {
                    p178m8.f.f39425a.a(aVar);
                    Object objB = this.f39739a.b(aVar);
                    if (map.put(objB, this.f39740b.b(aVar)) != null) {
                        throw new l("duplicate key: " + objB);
                    }
                }
                aVar.s();
                return map;
            }
            aVar.a();
            while (aVar.J()) {
                aVar.a();
                Object objB2 = this.f39739a.b(aVar);
                if (map.put(objB2, this.f39740b.b(aVar)) != null) {
                    throw new l("duplicate key: " + objB2);
                }
                aVar.o();
            }
            aVar.o();
            return map;
        }

        @Override // p150k8.q
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void d(p262s8.c cVar, Map map) throws IOException {
            if (map == null) {
                cVar.P();
                return;
            }
            if (!g.this.f39738r) {
                cVar.j();
                for (Map.Entry entry : map.entrySet()) {
                    cVar.J(String.valueOf(entry.getKey()));
                    this.f39740b.d(cVar, entry.getValue());
                }
                cVar.s();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i10 = 0;
            boolean z10 = false;
            for (Map.Entry entry2 : map.entrySet()) {
                f fVarC = this.f39739a.c(entry2.getKey());
                arrayList.add(fVarC);
                arrayList2.add(entry2.getValue());
                z10 |= fVarC.j() || fVarC.o();
            }
            if (!z10) {
                cVar.j();
                int size = arrayList.size();
                while (i10 < size) {
                    cVar.J(e((f) arrayList.get(i10)));
                    this.f39740b.d(cVar, arrayList2.get(i10));
                    i10++;
                }
                cVar.s();
                return;
            }
            cVar.e();
            int size2 = arrayList.size();
            while (i10 < size2) {
                cVar.e();
                m.a((f) arrayList.get(i10), cVar);
                this.f39740b.d(cVar, arrayList2.get(i10));
                cVar.o();
                i10++;
            }
            cVar.o();
        }
    }

    public g(c cVar, boolean z10) {
        this.f39737q = cVar;
        this.f39738r = z10;
    }

    private q a(d dVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? m.f39809f : dVar.m(p248r8.a.b(type));
    }

    @Override // p150k8.r
    public q c(d dVar, p248r8.a aVar) {
        Type typeD = aVar.d();
        Class clsC = aVar.c();
        if (!Map.class.isAssignableFrom(clsC)) {
            return null;
        }
        Type[] typeArrJ = p178m8.b.j(typeD, clsC);
        return new a(dVar, typeArrJ[0], a(dVar, typeArrJ[0]), typeArrJ[1], dVar.m(p248r8.a.b(typeArrJ[1])), this.f39737q.b(aVar));
    }
}
