package Wb;

import Na.AbstractC1199u;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p126ic.AbstractC2530d0;
import p126ic.D0;
import p126ic.F0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.r0;
import p126ic.v0;
import p251rb.H;
import p251rb.InterfaceC2934h;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements v0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f18265f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f18267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f18268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC2530d0 f18269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f18270e;

    public static final class a {

        /* JADX INFO: renamed from: Wb.q$a$a, reason: collision with other inner class name */
        private enum EnumC0266a {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE;


            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private static final /* synthetic */ EnumEntries f18274t = Ta.a.a(a());
        }

        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f18275a;

            static {
                int[] iArr = new int[EnumC0266a.values().length];
                try {
                    iArr[EnumC0266a.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC0266a.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f18275a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final AbstractC2530d0 a(Collection collection, EnumC0266a enumC0266a) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator it = collection.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) it.next();
                next = q.f18265f.e((AbstractC2530d0) next, abstractC2530d0, enumC0266a);
            }
            return (AbstractC2530d0) next;
        }

        private final AbstractC2530d0 c(q qVar, q qVar2, EnumC0266a enumC0266a) {
            Set setP0;
            int i10 = b.f18275a[enumC0266a.ordinal()];
            if (i10 == 1) {
                setP0 = AbstractC1199u.p0(qVar.g(), qVar2.g());
            } else {
                if (i10 != 2) {
                    throw new Ma.n();
                }
                setP0 = AbstractC1199u.Z0(qVar.g(), qVar2.g());
            }
            return V.f(r0.f37907r.k(), new q(qVar.f18266a, qVar.f18267b, setP0, null), false);
        }

        private final AbstractC2530d0 d(q qVar, AbstractC2530d0 abstractC2530d0) {
            if (qVar.g().contains(abstractC2530d0)) {
                return abstractC2530d0;
            }
            return null;
        }

        private final AbstractC2530d0 e(AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1, EnumC0266a enumC0266a) {
            if (abstractC2530d0 != null && abstractC2530d1 != null) {
                v0 v0VarU0 = abstractC2530d0.U0();
                v0 v0VarU1 = abstractC2530d1.U0();
                boolean z10 = v0VarU0 instanceof q;
                if (z10 && (v0VarU1 instanceof q)) {
                    return c((q) v0VarU0, (q) v0VarU1, enumC0266a);
                }
                if (z10) {
                    return d((q) v0VarU0, abstractC2530d1);
                }
                if (v0VarU1 instanceof q) {
                    return d((q) v0VarU1, abstractC2530d0);
                }
            }
            return null;
        }

        public final AbstractC2530d0 b(Collection collection) {
            p026bb.n.g(collection, "types");
            return a(collection, EnumC0266a.INTERSECTION_TYPE);
        }

        private a() {
        }
    }

    public /* synthetic */ q(long j10, H h10, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, h10, set);
    }

    private final List h() {
        return (List) this.f18270e.getValue();
    }

    private final boolean i() {
        Collection collectionA = v.a(this.f18267b);
        if ((collectionA instanceof Collection) && collectionA.isEmpty()) {
            return true;
        }
        Iterator it = collectionA.iterator();
        while (it.hasNext()) {
            if (this.f18268c.contains((S) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(q qVar) {
        AbstractC2530d0 abstractC2530d0R = qVar.p().y().r();
        p026bb.n.f(abstractC2530d0R, "getDefaultType(...)");
        List listR = AbstractC1199u.r(F0.f(abstractC2530d0R, AbstractC1199u.e(new D0(N0.IN_VARIANCE, qVar.f18269d)), null, 2, null));
        if (!qVar.i()) {
            listR.add(qVar.p().M());
        }
        return listR;
    }

    private final String k() {
        return '[' + AbstractC1199u.t0(this.f18268c, ",", null, null, 0, null, p.f18264q, 30, null) + ']';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(S s10) {
        p026bb.n.g(s10, "it");
        return s10.toString();
    }

    @Override // p126ic.v0
    public List b() {
        return AbstractC1199u.l();
    }

    public final Set g() {
        return this.f18268c;
    }

    @Override // p126ic.v0
    public Collection m() {
        return h();
    }

    @Override // p126ic.v0
    public p209ob.i p() {
        return this.f18267b.p();
    }

    @Override // p126ic.v0
    public v0 q(p140jc.g gVar) {
        p026bb.n.g(gVar, "kotlinTypeRefiner");
        return this;
    }

    @Override // p126ic.v0
    public InterfaceC2934h r() {
        return null;
    }

    @Override // p126ic.v0
    public boolean s() {
        return false;
    }

    public String toString() {
        return "IntegerLiteralType" + k();
    }

    private q(long j10, H h10, Set set) {
        this.f18269d = V.f(r0.f37907r.k(), this, false);
        this.f18270e = Ma.j.b(new o(this));
        this.f18266a = j10;
        this.f18267b = h10;
        this.f18268c = set;
    }
}
