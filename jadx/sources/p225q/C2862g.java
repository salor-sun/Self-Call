package p225q;

import Ma.D;
import Qa.e;
import Sa.k;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1949g;
import p026bb.n;
import p294uc.l;

/* JADX INFO: renamed from: q.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C2862g implements Set, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Z f41739q;

    /* JADX INFO: renamed from: q.g$a */
    static final class a extends k implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private /* synthetic */ Object f41740A;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f41742s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f41743t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f41744u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f41745v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f41746w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f41747x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        long f41748y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f41749z;

        a(e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = C2862g.this.new a(eVar);
            aVar.f41740A = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0059  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:27:0x00bb  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:14:0x006a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0073 -> B:20:0x00a8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a5 -> B:21:0x00aa). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b8 -> B:26:0x00b9). Please report as a decompilation issue!!! */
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
                int r2 = r0.f41749z
                r4 = 8
                r5 = 1
                if (r2 == 0) goto L32
                if (r2 != r5) goto L2a
                int r2 = r0.f41747x
                int r6 = r0.f41746w
                long r7 = r0.f41748y
                int r9 = r0.f41745v
                int r10 = r0.f41744u
                java.lang.Object r11 = r0.f41743t
                long[] r11 = (long[]) r11
                java.lang.Object r12 = r0.f41742s
                q.g r12 = (p225q.C2862g) r12
                java.lang.Object r13 = r0.f41740A
                uc.k r13 = (p294uc.k) r13
                Ma.r.b(r21)
                goto La8
            L2a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L32:
                Ma.r.b(r21)
                java.lang.Object r2 = r0.f41740A
                uc.k r2 = (p294uc.k) r2
                q.g r6 = p225q.C2862g.this
                q.Z r6 = p225q.C2862g.a(r6)
                q.g r7 = p225q.C2862g.this
                long[] r6 = r6.f41700a
                int r8 = r6.length
                int r8 = r8 + (-2)
                if (r8 < 0) goto Lbf
                r9 = 0
            L49:
                r10 = r6[r9]
                long r12 = ~r10
                r14 = 7
                long r12 = r12 << r14
                long r12 = r12 & r10
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r12 = r12 & r14
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 == 0) goto Lb8
                int r12 = r9 - r8
                int r12 = ~r12
                int r12 = r12 >>> 31
                int r12 = 8 - r12
                r13 = r2
                r2 = 0
                r18 = r10
                r11 = r6
                r10 = r8
                r6 = r12
                r12 = r7
                r7 = r18
            L6a:
                if (r2 >= r6) goto Lb0
                r14 = 255(0xff, double:1.26E-321)
                long r14 = r14 & r7
                r16 = 128(0x80, double:6.32E-322)
                int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r14 >= 0) goto La8
                int r14 = r9 << 3
                int r14 = r14 + r2
                q.A r15 = new q.A
                q.Z r3 = p225q.C2862g.a(r12)
                java.lang.Object[] r3 = r3.f41701b
                r3 = r3[r14]
                r17 = r4
                q.Z r4 = p225q.C2862g.a(r12)
                java.lang.Object[] r4 = r4.f41702c
                r4 = r4[r14]
                r15.<init>(r3, r4)
                r0.f41740A = r13
                r0.f41742s = r12
                r0.f41743t = r11
                r0.f41744u = r10
                r0.f41745v = r9
                r0.f41748y = r7
                r0.f41746w = r6
                r0.f41747x = r2
                r0.f41749z = r5
                java.lang.Object r3 = r13.d(r15, r0)
                if (r3 != r1) goto Laa
                return r1
            La8:
                r17 = r4
            Laa:
                long r7 = r7 >> r17
                int r2 = r2 + r5
                r4 = r17
                goto L6a
            Lb0:
                r3 = r4
                if (r6 != r3) goto Lbf
                r8 = r10
                r6 = r11
                r7 = r12
                r2 = r13
                goto Lb9
            Lb8:
                r3 = r4
            Lb9:
                if (r9 == r8) goto Lbf
                int r9 = r9 + 1
                r4 = r3
                goto L49
            Lbf:
                Ma.D r1 = Ma.D.f10906a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p225q.C2862g.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object w(p294uc.k kVar, e eVar) {
            return ((a) m(kVar, eVar)).t(D.f10906a);
        }
    }

    public C2862g(Z z10) {
        n.g(z10, "parent");
        this.f41739q = z10;
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean b(Map.Entry entry) {
        n.g(entry, "element");
        return n.c(this.f41739q.e(entry.getKey()), entry.getValue());
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return b((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        n.g(collection, "elements");
        Collection<Map.Entry> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : collection2) {
            if (!n.c(this.f41739q.e(entry.getKey()), entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f41739q.h();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return l.a(new a(null));
    }

    public int n() {
        return this.f41739q.f41704e;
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
        return n();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return AbstractC1949g.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        n.g(objArr, "array");
        return AbstractC1949g.b(this, objArr);
    }
}
