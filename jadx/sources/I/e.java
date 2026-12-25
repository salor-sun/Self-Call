package I;

import Ma.D;
import Sa.k;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1949g;
import p225q.b0;
import p294uc.l;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Set, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final b0 f7239q;

    static final class a extends k implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private /* synthetic */ Object f7240A;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f7242s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f7243t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f7244u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f7245v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f7246w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f7247x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        long f7248y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f7249z;

        a(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = e.this.new a(eVar);
            aVar.f7240A = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x005a  */
        /* JADX WARN: Code duplicated, block: B:21:0x0097 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:22:0x0099  */
        /* JADX WARN: Code duplicated, block: B:24:0x009f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0058 -> B:23:0x009d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005a -> B:14:0x006b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0074 -> B:20:0x0094). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0091 -> B:20:0x0094). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // Sa.a
        public final java.lang.Object t(java.lang.Object r21) {
            /*
                r20 = this;
                r0 = r20
                java.lang.Object r1 = Ra.b.e()
                int r2 = r0.f7249z
                r3 = 0
                r4 = 8
                r5 = 1
                if (r2 == 0) goto L33
                if (r2 != r5) goto L2b
                int r2 = r0.f7247x
                int r6 = r0.f7246w
                long r7 = r0.f7248y
                int r9 = r0.f7245v
                int r10 = r0.f7244u
                java.lang.Object r11 = r0.f7243t
                long[] r11 = (long[]) r11
                java.lang.Object r12 = r0.f7242s
                java.lang.Object[] r12 = (java.lang.Object[]) r12
                java.lang.Object r13 = r0.f7240A
                uc.k r13 = (p294uc.k) r13
                Ma.r.b(r21)
                goto L94
            L2b:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L33:
                Ma.r.b(r21)
                java.lang.Object r2 = r0.f7240A
                uc.k r2 = (p294uc.k) r2
                I.e r6 = I.e.this
                q.b0 r6 = r6.a()
                java.lang.Object[] r7 = r6.f41724b
                long[] r6 = r6.f41723a
                int r8 = r6.length
                int r8 = r8 + (-2)
                if (r8 < 0) goto La2
                r9 = r3
            L4a:
                r10 = r6[r9]
                long r12 = ~r10
                r14 = 7
                long r12 = r12 << r14
                long r12 = r12 & r10
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r12 = r12 & r14
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 == 0) goto L9d
                int r12 = r9 - r8
                int r12 = ~r12
                int r12 = r12 >>> 31
                int r12 = 8 - r12
                r13 = r2
                r2 = r3
                r18 = r10
                r11 = r6
                r10 = r8
                r6 = r12
                r12 = r7
                r7 = r18
            L6b:
                if (r2 >= r6) goto L97
                r14 = 255(0xff, double:1.26E-321)
                long r14 = r14 & r7
                r16 = 128(0x80, double:6.32E-322)
                int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r14 >= 0) goto L94
                int r14 = r9 << 3
                int r14 = r14 + r2
                r14 = r12[r14]
                r0.f7240A = r13
                r0.f7242s = r12
                r0.f7243t = r11
                r0.f7244u = r10
                r0.f7245v = r9
                r0.f7248y = r7
                r0.f7246w = r6
                r0.f7247x = r2
                r0.f7249z = r5
                java.lang.Object r14 = r13.d(r14, r0)
                if (r14 != r1) goto L94
                return r1
            L94:
                long r7 = r7 >> r4
                int r2 = r2 + r5
                goto L6b
            L97:
                if (r6 != r4) goto La2
                r8 = r10
                r6 = r11
                r7 = r12
                r2 = r13
            L9d:
                if (r9 == r8) goto La2
                int r9 = r9 + 1
                goto L4a
            La2:
                Ma.D r1 = Ma.D.f10906a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: I.e.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object w(p294uc.k kVar, Qa.e eVar) {
            return ((a) m(kVar, eVar)).t(D.f10906a);
        }
    }

    public e(b0 b0Var) {
        this.f7239q = b0Var;
    }

    public final b0 a() {
        return this.f7239q;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public int b() {
        return this.f7239q.c();
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f7239q.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!this.f7239q.a(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f7239q.d();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return l.a(new a(null));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return b();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return AbstractC1949g.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return AbstractC1949g.b(this, objArr);
    }
}
