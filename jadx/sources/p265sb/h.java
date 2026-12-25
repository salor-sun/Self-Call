package p265sb;

import Na.AbstractC1199u;
import Qb.c;
import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public interface h extends Iterable, p040cb.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f43060m = a.f43061a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f43061a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final h f43062b = new C0579a();

        /* JADX INFO: renamed from: sb.h$a$a, reason: collision with other inner class name */
        public static final class C0579a implements h {
            C0579a() {
            }

            public Void a(c cVar) {
                n.g(cVar, "fqName");
                return null;
            }

            @Override // p265sb.h
            public /* bridge */ /* synthetic */ c h(c cVar) {
                return (c) a(cVar);
            }

            @Override // p265sb.h
            public boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return AbstractC1199u.l().iterator();
            }

            @Override // p265sb.h
            public boolean k(c cVar) {
                return b.b(this, cVar);
            }

            public String toString() {
                return "EMPTY";
            }
        }

        private a() {
        }

        public final h a(List list) {
            n.g(list, "annotations");
            return list.isEmpty() ? f43062b : new i(list);
        }

        public final h b() {
            return f43062b;
        }
    }

    public static final class b {
        public static c a(h hVar, c cVar) {
            Object next;
            n.g(cVar, "fqName");
            Iterator it = hVar.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (n.c(((c) next).f(), cVar)) {
                    return (c) next;
                }
            }
            next = null;
            return (c) next;
        }

        public static boolean b(h hVar, c cVar) {
            n.g(cVar, "fqName");
            return hVar.h(cVar) != null;
        }
    }

    c h(c cVar);

    boolean isEmpty();

    boolean k(c cVar);
}
