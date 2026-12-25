package p225q;

import Ma.D;
import Ma.r;
import Qa.e;
import Ra.b;
import Sa.k;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p040cb.f;
import p294uc.l;

/* JADX INFO: loaded from: classes.dex */
final class N extends Y implements Set, f {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final M f41649r;

    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f41650q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Iterator f41651r;

        /* JADX INFO: renamed from: q.N$a$a, reason: collision with other inner class name */
        static final class C0552a extends k implements Function2 {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f41653s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f41654t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f41655u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f41656v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f41657w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private /* synthetic */ Object f41658x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ N f41659y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ a f41660z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0552a(N n10, a aVar, e eVar) {
                super(2, eVar);
                this.f41659y = n10;
                this.f41660z = aVar;
            }

            @Override // Sa.a
            public final e m(Object obj, e eVar) {
                C0552a c0552a = new C0552a(this.f41659y, this.f41660z, eVar);
                c0552a.f41658x = obj;
                return c0552a;
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                N n10;
                int i10;
                a aVar;
                long[] jArr;
                p294uc.k kVar;
                Object objE = b.e();
                int i11 = this.f41657w;
                if (i11 == 0) {
                    r.b(obj);
                    p294uc.k kVar2 = (p294uc.k) this.f41658x;
                    M m10 = this.f41659y.f41649r;
                    a aVar2 = this.f41660z;
                    n10 = this.f41659y;
                    long[] jArr2 = m10.f41692c;
                    i10 = m10.f41694e;
                    aVar = aVar2;
                    jArr = jArr2;
                    kVar = kVar2;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f41656v;
                    jArr = (long[]) this.f41655u;
                    n10 = (N) this.f41654t;
                    aVar = (a) this.f41653s;
                    kVar = (p294uc.k) this.f41658x;
                    r.b(obj);
                }
                while (i10 != Integer.MAX_VALUE) {
                    int i12 = (int) ((jArr[i10] >> 31) & 2147483647L);
                    aVar.a(i10);
                    Object obj2 = n10.f41649r.f41691b[i10];
                    this.f41658x = kVar;
                    this.f41653s = aVar;
                    this.f41654t = n10;
                    this.f41655u = jArr;
                    this.f41656v = i12;
                    this.f41657w = 1;
                    if (kVar.d(obj2, this) == objE) {
                        return objE;
                    }
                    i10 = i12;
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public final Object w(p294uc.k kVar, e eVar) {
                return ((C0552a) m(kVar, eVar)).t(D.f10906a);
            }
        }

        a() {
            this.f41651r = l.a(new C0552a(N.this, this, null));
        }

        public final void a(int i10) {
            this.f41650q = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f41651r.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f41651r.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f41650q != -1) {
                N.this.f41649r.z(this.f41650q);
                this.f41650q = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(M m10) {
        super(m10);
        n.g(m10, "parent");
        this.f41649r = m10;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        return this.f41649r.g(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        n.g(collection, "elements");
        return this.f41649r.h(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f41649r.k();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return this.f41649r.x(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        n.g(collection, "elements");
        return this.f41649r.y(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        n.g(collection, "elements");
        return this.f41649r.B(collection);
    }
}
