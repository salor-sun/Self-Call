package p294uc;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f44131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f44132b;

    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Iterator f44133q;

        a() {
            this.f44133q = x.this.f44131a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f44133q.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return x.this.f44132b.c(this.f44133q.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public x(i iVar, Function1 function1) {
        n.g(iVar, "sequence");
        n.g(function1, "transformer");
        this.f44131a = iVar;
        this.f44132b = function1;
    }

    public final i d(Function1 function1) {
        n.g(function1, "iterator");
        return new g(this.f44131a, this.f44132b, function1);
    }

    @Override // p294uc.i
    public Iterator iterator() {
        return new a();
    }
}
