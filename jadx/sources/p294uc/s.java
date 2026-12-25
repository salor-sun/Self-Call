package p294uc;

import Na.AbstractC1193n;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s extends n {

    public static final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f44119a;

        public a(Iterator it) {
            this.f44119a = it;
        }

        @Override // p294uc.i
        public Iterator iterator() {
            return this.f44119a;
        }
    }

    public static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f44120a;

        public b(Object obj) {
            this.f44120a = obj;
        }

        @Override // p294uc.i
        public Iterator iterator() {
            return new c(this.f44120a);
        }
    }

    public static final class c implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f44121q = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Object f44122r;

        c(Object obj) {
            this.f44122r = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f44121q;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f44121q) {
                throw new NoSuchElementException();
            }
            this.f44121q = false;
            return this.f44122r;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static i g(Iterator it) {
        n.g(it, "<this>");
        return h(new a(it));
    }

    public static final i h(i iVar) {
        n.g(iVar, "<this>");
        return iVar instanceof p294uc.a ? iVar : new p294uc.a(iVar);
    }

    public static i i() {
        return e.f44092a;
    }

    public static final i j(i iVar) {
        n.g(iVar, "<this>");
        return k(iVar, new Function1() { // from class: uc.q
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return s.l((i) obj);
            }
        });
    }

    private static final i k(i iVar, Function1 function1) {
        return iVar instanceof x ? ((x) iVar).d(function1) : new g(iVar, new Function1() { // from class: uc.r
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return s.m(obj);
            }
        }, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator l(i iVar) {
        n.g(iVar, "it");
        return iVar.iterator();
    }

    public static i n(final p012ab.a aVar) {
        n.g(aVar, "nextFunction");
        return h(new h(aVar, new Function1() { // from class: uc.p
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return s.p(aVar, obj);
            }
        }));
    }

    public static i o(final Object obj, Function1 function1) {
        n.g(function1, "nextFunction");
        return obj == null ? e.f44092a : new h(new p012ab.a() { // from class: uc.o
            @Override // p012ab.a
            public final Object invoke() {
                return s.q(obj);
            }
        }, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object p(p012ab.a aVar, Object obj) {
        n.g(obj, "it");
        return aVar.invoke();
    }

    public static final i r(Object obj) {
        return new b(obj);
    }

    public static i s(Object... objArr) {
        n.g(objArr, "elements");
        return AbstractC1193n.J(objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q(Object obj) {
        return obj;
    }
}
