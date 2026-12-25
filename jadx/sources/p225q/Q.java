package p225q;

import Ma.D;
import Qa.e;
import Sa.k;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p040cb.f;
import p294uc.l;

/* JADX INFO: loaded from: classes.dex */
final class Q extends d0 implements Set, f {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final P f41663r;

    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f41664q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Iterator f41665r;

        /* JADX INFO: renamed from: q.Q$a$a, reason: collision with other inner class name */
        static final class C0553a extends k implements Function2 {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            int f41667A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            private /* synthetic */ Object f41668B;

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            final /* synthetic */ Q f41669C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            final /* synthetic */ a f41670D;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f41671s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f41672t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f41673u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f41674v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f41675w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            int f41676x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            int f41677y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            long f41678z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0553a(Q q10, a aVar, e eVar) {
                super(2, eVar);
                this.f41669C = q10;
                this.f41670D = aVar;
            }

            @Override // Sa.a
            public final e m(Object obj, e eVar) {
                C0553a c0553a = new C0553a(this.f41669C, this.f41670D, eVar);
                c0553a.f41668B = obj;
                return c0553a;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x005f  */
            /* JADX WARN: Code duplicated, block: B:21:0x00aa A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:22:0x00ac  */
            /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005d -> B:23:0x00b3). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005f -> B:14:0x0073). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007c -> B:20:0x00a7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a4 -> B:20:0x00a7). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // Sa.a
            public final java.lang.Object t(java.lang.Object r22) {
                /*
                    r21 = this;
                    r0 = r21
                    java.lang.Object r1 = Ra.b.e()
                    int r2 = r0.f41667A
                    r4 = 8
                    r5 = 1
                    if (r2 == 0) goto L36
                    if (r2 != r5) goto L2e
                    int r2 = r0.f41677y
                    int r6 = r0.f41676x
                    long r7 = r0.f41678z
                    int r9 = r0.f41675w
                    int r10 = r0.f41674v
                    java.lang.Object r11 = r0.f41673u
                    long[] r11 = (long[]) r11
                    java.lang.Object r12 = r0.f41672t
                    q.Q r12 = (p225q.Q) r12
                    java.lang.Object r13 = r0.f41671s
                    q.Q$a r13 = (q.Q.a) r13
                    java.lang.Object r14 = r0.f41668B
                    uc.k r14 = (p294uc.k) r14
                    Ma.r.b(r22)
                    goto La7
                L2e:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r2)
                    throw r1
                L36:
                    Ma.r.b(r22)
                    java.lang.Object r2 = r0.f41668B
                    uc.k r2 = (p294uc.k) r2
                    q.Q r6 = r0.f41669C
                    q.P r6 = p225q.Q.b(r6)
                    q.Q$a r7 = r0.f41670D
                    q.Q r8 = r0.f41669C
                    long[] r6 = r6.f41723a
                    int r9 = r6.length
                    int r9 = r9 + (-2)
                    if (r9 < 0) goto Lb8
                    r10 = 0
                L4f:
                    r11 = r6[r10]
                    long r13 = ~r11
                    r15 = 7
                    long r13 = r13 << r15
                    long r13 = r13 & r11
                    r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                    long r13 = r13 & r15
                    int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                    if (r13 == 0) goto Lb3
                    int r13 = r10 - r9
                    int r13 = ~r13
                    int r13 = r13 >>> 31
                    int r13 = 8 - r13
                    r14 = r10
                    r10 = r9
                    r9 = r14
                    r14 = r2
                    r2 = 0
                    r19 = r11
                    r11 = r6
                    r12 = r8
                    r6 = r13
                    r13 = r7
                    r7 = r19
                L73:
                    if (r2 >= r6) goto Laa
                    r15 = 255(0xff, double:1.26E-321)
                    long r15 = r15 & r7
                    r17 = 128(0x80, double:6.32E-322)
                    int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                    if (r15 >= 0) goto La7
                    int r15 = r9 << 3
                    int r15 = r15 + r2
                    r13.a(r15)
                    q.P r3 = p225q.Q.b(r12)
                    java.lang.Object[] r3 = r3.f41724b
                    r3 = r3[r15]
                    r0.f41668B = r14
                    r0.f41671s = r13
                    r0.f41672t = r12
                    r0.f41673u = r11
                    r0.f41674v = r10
                    r0.f41675w = r9
                    r0.f41678z = r7
                    r0.f41676x = r6
                    r0.f41677y = r2
                    r0.f41667A = r5
                    java.lang.Object r3 = r14.d(r3, r0)
                    if (r3 != r1) goto La7
                    return r1
                La7:
                    long r7 = r7 >> r4
                    int r2 = r2 + r5
                    goto L73
                Laa:
                    if (r6 != r4) goto Lb8
                    r2 = r10
                    r10 = r9
                    r9 = r2
                    r6 = r11
                    r8 = r12
                    r7 = r13
                    r2 = r14
                Lb3:
                    if (r10 == r9) goto Lb8
                    int r10 = r10 + 1
                    goto L4f
                Lb8:
                    Ma.D r1 = Ma.D.f10906a
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: q.Q.a.C0553a.t(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
            public final Object w(p294uc.k kVar, e eVar) {
                return ((C0553a) m(kVar, eVar)).t(D.f10906a);
            }
        }

        a() {
            this.f41665r = l.a(new C0553a(Q.this, this, null));
        }

        public final void a(int i10) {
            this.f41664q = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f41665r.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f41665r.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f41664q != -1) {
                Q.this.f41663r.A(this.f41664q);
                this.f41664q = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(P p10) {
        super(p10);
        n.g(p10, "parent");
        this.f41663r = p10;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        return this.f41663r.h(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        n.g(collection, "elements");
        return this.f41663r.i(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f41663r.m();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return this.f41663r.y(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        n.g(collection, "elements");
        return this.f41663r.z(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        n.g(collection, "elements");
        return this.f41663r.C(collection);
    }
}
