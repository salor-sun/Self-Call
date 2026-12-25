package Qa;

import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public interface i {

    public static final class a {
        public static i b(i iVar, i iVar2) {
            n.g(iVar2, "context");
            return iVar2 == j.f13810q ? iVar : (i) iVar2.M0(iVar, new Function2() { // from class: Qa.h
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return i.a.c((i) obj, (i.b) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static i c(i iVar, b bVar) {
            n.g(iVar, "acc");
            n.g(bVar, "element");
            i iVarP0 = iVar.p0(bVar.getKey());
            j jVar = j.f13810q;
            if (iVarP0 == jVar) {
                return bVar;
            }
            f.b bVar2 = f.f13808c;
            f fVar = (f) iVarP0.m(bVar2);
            if (fVar == null) {
                return new d(iVarP0, bVar);
            }
            i iVarP1 = iVarP0.p0(bVar2);
            return iVarP1 == jVar ? new d(bVar, fVar) : new d(new d(iVarP1, bVar), fVar);
        }
    }

    public interface b extends i {

        public static final class a {
            public static Object a(b bVar, Object obj, Function2 function2) {
                n.g(function2, "operation");
                return function2.w(obj, bVar);
            }

            public static b b(b bVar, c cVar) {
                n.g(cVar, "key");
                if (!n.c(bVar.getKey(), cVar)) {
                    return null;
                }
                n.e(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static i c(b bVar, c cVar) {
                n.g(cVar, "key");
                return n.c(bVar.getKey(), cVar) ? j.f13810q : bVar;
            }

            public static i d(b bVar, i iVar) {
                n.g(iVar, "context");
                return a.b(bVar, iVar);
            }
        }

        c getKey();

        @Override // Qa.i
        b m(c cVar);
    }

    public interface c {
    }

    Object M0(Object obj, Function2 function2);

    i R0(i iVar);

    b m(c cVar);

    i p0(c cVar);
}
