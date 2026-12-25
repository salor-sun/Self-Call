package p294uc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f44093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f44094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f44095c;

    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Iterator f44096q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f44097r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Object f44098s;

        a() {
            this.f44096q = f.this.f44093a.iterator();
        }

        private final void a() {
            while (this.f44096q.hasNext()) {
                Object next = this.f44096q.next();
                if (((Boolean) f.this.f44095c.c(next)).booleanValue() == f.this.f44094b) {
                    this.f44098s = next;
                    this.f44097r = 1;
                    return;
                }
            }
            this.f44097r = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f44097r == -1) {
                a();
            }
            return this.f44097r == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f44097r == -1) {
                a();
            }
            if (this.f44097r == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f44098s;
            this.f44098s = null;
            this.f44097r = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(i iVar, boolean z10, Function1 function1) {
        n.g(iVar, "sequence");
        n.g(function1, "predicate");
        this.f44093a = iVar;
        this.f44094b = z10;
        this.f44095c = function1;
    }

    @Override // p294uc.i
    public Iterator iterator() {
        return new a();
    }
}
