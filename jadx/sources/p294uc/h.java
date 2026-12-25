package p294uc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p012ab.a f44107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f44108b;

    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Object f44109q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f44110r = -2;

        a() {
        }

        private final void a() {
            Object objC;
            if (this.f44110r == -2) {
                objC = h.this.f44107a.invoke();
            } else {
                Function1 function1 = h.this.f44108b;
                Object obj = this.f44109q;
                n.d(obj);
                objC = function1.c(obj);
            }
            this.f44109q = objC;
            this.f44110r = objC == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f44110r < 0) {
                a();
            }
            return this.f44110r == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f44110r < 0) {
                a();
            }
            if (this.f44110r == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f44109q;
            n.e(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f44110r = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(p012ab.a aVar, Function1 function1) {
        n.g(aVar, "getInitialValue");
        n.g(function1, "getNextValue");
        this.f44107a = aVar;
        this.f44108b = function1;
    }

    @Override // p294uc.i
    public Iterator iterator() {
        return new a();
    }
}
