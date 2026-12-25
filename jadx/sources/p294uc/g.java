package p294uc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f44100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f44101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f44102c;

    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Iterator f44103q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Iterator f44104r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f44105s;

        a() {
            this.f44103q = g.this.f44100a.iterator();
        }

        private final boolean a() {
            Iterator it = this.f44104r;
            if (it != null && it.hasNext()) {
                this.f44105s = 1;
                return true;
            }
            while (this.f44103q.hasNext()) {
                Iterator it2 = (Iterator) g.this.f44102c.c(g.this.f44101b.c(this.f44103q.next()));
                if (it2.hasNext()) {
                    this.f44104r = it2;
                    this.f44105s = 1;
                    return true;
                }
            }
            this.f44105s = 2;
            this.f44104r = null;
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f44105s;
            if (i10 == 1) {
                return true;
            }
            if (i10 == 2) {
                return false;
            }
            return a();
        }

        @Override // java.util.Iterator
        public Object next() {
            int i10 = this.f44105s;
            if (i10 == 2) {
                throw new NoSuchElementException();
            }
            if (i10 == 0 && !a()) {
                throw new NoSuchElementException();
            }
            this.f44105s = 0;
            Iterator it = this.f44104r;
            n.d(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g(i iVar, Function1 function1, Function1 function2) {
        n.g(iVar, "sequence");
        n.g(function1, "transformer");
        n.g(function2, "iterator");
        this.f44100a = iVar;
        this.f44101b = function1;
        this.f44102c = function2;
    }

    @Override // p294uc.i
    public Iterator iterator() {
        return new a();
    }
}
