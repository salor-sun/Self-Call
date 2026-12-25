package p308vc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p111hb.f;
import p111hb.g;
import p294uc.i;

/* JADX INFO: renamed from: vc.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3087e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f44791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function2 f44794d;

    /* JADX INFO: renamed from: vc.e$a */
    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f44795q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f44796r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f44797s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private f f44798t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f44799u;

        a() {
            int iM = g.m(C3087e.this.f44792b, 0, C3087e.this.f44791a.length());
            this.f44796r = iM;
            this.f44797s = iM;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:12:0x0030 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0097  */
        private final void a() {
            Pair pair;
            if (this.f44797s < 0) {
                this.f44795q = 0;
                this.f44798t = null;
                return;
            }
            if (C3087e.this.f44793c > 0) {
                int i10 = this.f44799u + 1;
                this.f44799u = i10;
                if (i10 >= C3087e.this.f44793c) {
                    this.f44798t = new f(this.f44796r, E.a0(C3087e.this.f44791a));
                    this.f44797s = -1;
                } else if (this.f44797s > C3087e.this.f44791a.length() && (pair = (Pair) C3087e.this.f44794d.w(C3087e.this.f44791a, Integer.valueOf(this.f44797s))) != null) {
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    int iIntValue2 = ((Number) pair.getSecond()).intValue();
                    this.f44798t = g.q(this.f44796r, iIntValue);
                    int i11 = iIntValue + iIntValue2;
                    this.f44796r = i11;
                    this.f44797s = i11 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f44798t = new f(this.f44796r, E.a0(C3087e.this.f44791a));
                    this.f44797s = -1;
                }
            } else if (this.f44797s > C3087e.this.f44791a.length()) {
                this.f44798t = new f(this.f44796r, E.a0(C3087e.this.f44791a));
                this.f44797s = -1;
            } else {
                int iIntValue3 = ((Number) pair.getFirst()).intValue();
                int iIntValue4 = ((Number) pair.getSecond()).intValue();
                this.f44798t = g.q(this.f44796r, iIntValue3);
                int i12 = iIntValue3 + iIntValue4;
                this.f44796r = i12;
                this.f44797s = i12 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f44795q = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f next() {
            if (this.f44795q == -1) {
                a();
            }
            if (this.f44795q == 0) {
                throw new NoSuchElementException();
            }
            f fVar = this.f44798t;
            n.e(fVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f44798t = null;
            this.f44795q = -1;
            return fVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f44795q == -1) {
                a();
            }
            return this.f44795q == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C3087e(CharSequence charSequence, int i10, int i11, Function2 function2) {
        n.g(charSequence, "input");
        n.g(function2, "getNextMatch");
        this.f44791a = charSequence;
        this.f44792b = i10;
        this.f44793c = i11;
        this.f44794d = function2;
    }

    @Override // p294uc.i
    public Iterator iterator() {
        return new a();
    }
}
