package N8;

import M8.T;
import Ma.D;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p336xc.C3157o;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f11489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p012ab.a f11490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f11491c;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f11494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f11495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Function1 f11496c;

        public b(Object obj, long j10, Function1 function1) {
            p026bb.n.g(obj, "client");
            p026bb.n.g(function1, "disconnect");
            this.f11494a = obj;
            this.f11495b = j10;
            this.f11496c = function1;
        }

        public final Object a() {
            return this.f11494a;
        }

        public final Function1 b() {
            return this.f11496c;
        }

        public final long c() {
            return this.f11495b;
        }
    }

    static final class c implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b f11498r;

        c(b bVar) {
            this.f11498r = bVar;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(h.this.l(this.f11498r));
        }
    }

    static final class d implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b f11500r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ m f11501s;

        d(b bVar, m mVar) {
            this.f11500r = bVar;
            this.f11501s = mVar;
        }

        public final void a(Object obj, p012ab.a aVar) {
            p026bb.n.g(aVar, "beforeResume");
            a aVarH = h.this.h(this.f11500r, aVar);
            if (aVarH.a()) {
                Throwable thB = aVarH.b();
                if (thB != null) {
                    this.f11501s.e(thB);
                } else {
                    this.f11501s.d(obj);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a(obj, (p012ab.a) obj2);
            return D.f10906a;
        }
    }

    static final class e implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b f11503r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ m f11504s;

        e(b bVar, m mVar) {
            this.f11503r = bVar;
            this.f11504s = mVar;
        }

        public final void a(Throwable th, p012ab.a aVar) {
            p026bb.n.g(th, "error");
            p026bb.n.g(aVar, "beforeResume");
            a aVarH = h.this.h(this.f11503r, aVar);
            if (aVarH.a()) {
                m mVar = this.f11504s;
                Throwable thB = aVarH.b();
                if (thB != null) {
                    th = thB;
                }
                mVar.e(th);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Throwable) obj, (p012ab.a) obj2);
            return D.f10906a;
        }
    }

    static final class f implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m f11505q;

        f(m mVar) {
            this.f11505q = mVar;
        }

        public final void a(T t10) {
            p026bb.n.g(t10, "error");
            this.f11505q.e(t10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((T) obj);
            return D.f10906a;
        }
    }

    static final class g implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AtomicReference f11506q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ h f11507r;

        g(AtomicReference atomicReference, h hVar) {
            this.f11506q = atomicReference;
            this.f11507r = hVar;
        }

        public final void a() {
            b bVar = (b) this.f11506q.get();
            if (bVar != null) {
                this.f11507r.g(bVar);
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public h(Object obj, p012ab.a aVar) {
        p026bb.n.g(obj, "lock");
        p026bb.n.g(aVar, "current");
        this.f11489a = obj;
        this.f11490b = aVar;
        this.f11491c = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(b bVar) {
        synchronized (this.f11489a) {
            this.f11491c.remove(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final a h(b bVar, p012ab.a aVar) {
        a aVar2;
        Object objB;
        synchronized (this.f11489a) {
            try {
                int i10 = 2;
                boolean z10 = false;
                Throwable th = null;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object[] objArr3 = 0;
                if (this.f11491c.contains(bVar)) {
                    N8.a aVar3 = (N8.a) this.f11490b.invoke();
                    if (aVar3.a() == bVar.a() && aVar3.b() == bVar.c()) {
                        this.f11491c.remove(bVar);
                        try {
                            Ma.q.a aVar4 = Ma.q.f10928r;
                            objB = Ma.q.b(aVar.invoke());
                        } catch (Throwable th2) {
                            Ma.q.a aVar5 = Ma.q.f10928r;
                            objB = Ma.q.b(Ma.r.a(th2));
                        }
                        aVar2 = new a(true, Ma.q.d(objB));
                    } else {
                        aVar2 = new a(z10, objArr2 == true ? 1 : 0, i10, objArr == true ? 1 : 0);
                    }
                } else {
                    aVar2 = new a(z10, th, i10, objArr3 == true ? 1 : 0);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return aVar2;
    }

    public static /* synthetic */ List j(h hVar, Object obj, p012ab.a aVar, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        return hVar.i(obj, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D k(b bVar, p012ab.a aVar) {
        bVar.b().c(aVar.invoke());
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l(b bVar) {
        boolean z10;
        synchronized (this.f11489a) {
            N8.a aVar = (N8.a) this.f11490b.invoke();
            z10 = this.f11491c.contains(bVar) && aVar.a() == bVar.a() && aVar.b() == bVar.c();
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b m(Object obj, Function1 function1) {
        b bVar;
        synchronized (this.f11489a) {
            N8.a aVar = (N8.a) this.f11490b.invoke();
            if (aVar.a() != obj) {
                bVar = null;
            } else {
                b bVar2 = new b(obj, aVar.b(), function1);
                this.f11491c.add(bVar2);
                bVar = bVar2;
            }
        }
        return bVar;
    }

    public final Object f(Object obj, Function1 function1, Qa.e eVar) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        AtomicReference atomicReference = new AtomicReference(null);
        m mVarA = n.a(c3157o, new g(atomicReference, this));
        b bVarM = m(obj, new f(mVarA));
        if (bVarM == null) {
            mVarA.e(new T.x("Billing connection changed before the operation could start"));
        } else {
            atomicReference.set(bVarM);
            if (c3157o.b()) {
                N8.f fVar = new N8.f(new c(bVarM), new d(bVarM, mVarA), new e(bVarM, mVarA));
                try {
                    function1.c(fVar);
                } catch (Throwable th) {
                    if (th instanceof Error) {
                        g(bVarM);
                        throw th;
                    }
                    N8.f.d(fVar, th, null, 2, null);
                }
            } else {
                g(bVarM);
            }
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW;
    }

    public final List i(Object obj, final p012ab.a aVar) {
        ArrayList arrayList;
        p026bb.n.g(aVar, "error");
        synchronized (this.f11489a) {
            try {
                Set set = this.f11491c;
                ArrayList<b> arrayList2 = new ArrayList();
                for (Object obj2 : set) {
                    b bVar = (b) obj2;
                    if (obj == null || bVar.a() == obj) {
                        arrayList2.add(obj2);
                    }
                }
                this.f11491c.removeAll(arrayList2);
                arrayList = new ArrayList(AbstractC1199u.w(arrayList2, 10));
                for (final b bVar2 : arrayList2) {
                    arrayList.add(new p012ab.a() { // from class: N8.g
                        @Override // p012ab.a
                        public final Object invoke() {
                            return h.k(bVar2, aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f11492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f11493b;

        public a(boolean z10, Throwable th) {
            this.f11492a = z10;
            this.f11493b = th;
        }

        public final boolean a() {
            return this.f11492a;
        }

        public final Throwable b() {
            return this.f11493b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11492a == aVar.f11492a && p026bb.n.c(this.f11493b, aVar.f11493b);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.f11492a) * 31;
            Throwable th = this.f11493b;
            return iHashCode + (th == null ? 0 : th.hashCode());
        }

        public String toString() {
            return "CompletionClaim(claimed=" + this.f11492a + ", error=" + this.f11493b + ")";
        }

        public /* synthetic */ a(boolean z10, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, (i10 & 2) != 0 ? null : th);
        }
    }
}
