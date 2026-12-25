package p294uc;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f44086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f44087b;

    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Iterator f44088q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f44089r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Object f44090s;

        a() {
            this.f44088q = d.this.f44086a.iterator();
        }

        private final void a() {
            while (this.f44088q.hasNext()) {
                Object next = this.f44088q.next();
                if (!((Boolean) d.this.f44087b.c(next)).booleanValue()) {
                    this.f44090s = next;
                    this.f44089r = 1;
                    return;
                }
            }
            this.f44089r = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f44089r == -1) {
                a();
            }
            return this.f44089r == 1 || this.f44088q.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f44089r == -1) {
                a();
            }
            if (this.f44089r != 1) {
                return this.f44088q.next();
            }
            Object obj = this.f44090s;
            this.f44090s = null;
            this.f44089r = 0;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(i iVar, Function1 function1) {
        n.g(iVar, "sequence");
        n.g(function1, "predicate");
        this.f44086a = iVar;
        this.f44087b = function1;
    }

    @Override // p294uc.i
    public Iterator iterator() {
        return new a();
    }
}
