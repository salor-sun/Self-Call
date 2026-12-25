package p294uc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f44125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f44126b;

    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Iterator f44127q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f44128r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Object f44129s;

        a() {
            this.f44127q = w.this.f44125a.iterator();
        }

        private final void a() {
            if (this.f44127q.hasNext()) {
                Object next = this.f44127q.next();
                if (((Boolean) w.this.f44126b.c(next)).booleanValue()) {
                    this.f44128r = 1;
                    this.f44129s = next;
                    return;
                }
            }
            this.f44128r = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f44128r == -1) {
                a();
            }
            return this.f44128r == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f44128r == -1) {
                a();
            }
            if (this.f44128r == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f44129s;
            this.f44129s = null;
            this.f44128r = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public w(i iVar, Function1 function1) {
        n.g(iVar, "sequence");
        n.g(function1, "predicate");
        this.f44125a = iVar;
        this.f44126b = function1;
    }

    @Override // p294uc.i
    public Iterator iterator() {
        return new a();
    }
}
