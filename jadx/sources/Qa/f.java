package Qa;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public interface f extends i.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f13808c = b.f13809q;

    public static final class a {
        public static i.b a(f fVar, i.c cVar) {
            i.b bVarB;
            n.g(cVar, "key");
            if (!(cVar instanceof Qa.b)) {
                if (f.f13808c != cVar) {
                    return null;
                }
                n.e(fVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return fVar;
            }
            Qa.b bVar = (Qa.b) cVar;
            if (!bVar.a(fVar.getKey()) || (bVarB = bVar.b(fVar)) == null) {
                return null;
            }
            return bVarB;
        }

        public static i b(f fVar, i.c cVar) {
            n.g(cVar, "key");
            if (!(cVar instanceof Qa.b)) {
                return f.f13808c == cVar ? j.f13810q : fVar;
            }
            Qa.b bVar = (Qa.b) cVar;
            return (!bVar.a(fVar.getKey()) || bVar.b(fVar) == null) ? fVar : j.f13810q;
        }
    }

    public static final class b implements i.c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final /* synthetic */ b f13809q = new b();

        private b() {
        }
    }

    void Q0(e eVar);

    e T(e eVar);
}
