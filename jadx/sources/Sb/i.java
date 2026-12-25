package Sb;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends Sb.a implements Serializable {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16308a;

        static {
            int[] iArr = new int[y.c.values().length];
            f16308a = iArr;
            try {
                iArr[y.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16308a[y.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class b extends Sb.a.AbstractC0236a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Sb.d f16309q = Sb.d.f16273q;

        protected b() {
        }

        public final Sb.d j() {
            return this.f16309q;
        }

        public abstract b k(i iVar);

        public final b l(Sb.d dVar) {
            this.f16309q = dVar;
            return this;
        }
    }

    public static abstract class c extends b implements q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private h f16310r = h.g();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f16311s;

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public h n() {
            this.f16310r.q();
            this.f16311s = false;
            return this.f16310r;
        }

        private void o() {
            if (this.f16311s) {
                return;
            }
            this.f16310r = this.f16310r.clone();
            this.f16311s = true;
        }

        protected final void p(d dVar) {
            o();
            this.f16310r.r(dVar.f16312r);
        }
    }

    static final class e implements h.b {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final j.b f16317q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final int f16318r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final y.b f16319s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final boolean f16320t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final boolean f16321u;

        e(j.b bVar, int i10, y.b bVar2, boolean z10, boolean z11) {
            this.f16317q = bVar;
            this.f16318r = i10;
            this.f16319s = bVar2;
            this.f16320t = z10;
            this.f16321u = z11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return this.f16318r - eVar.f16318r;
        }

        @Override // Sb.h.b
        public int b() {
            return this.f16318r;
        }

        public j.b f() {
            return this.f16317q;
        }

        @Override // Sb.h.b
        public boolean i() {
            return this.f16320t;
        }

        @Override // Sb.h.b
        public y.b k() {
            return this.f16319s;
        }

        @Override // Sb.h.b
        public y.c t() {
            return this.f16319s.a();
        }

        @Override // Sb.h.b
        public boolean u() {
            return this.f16321u;
        }

        @Override // Sb.h.b
        public p.a v(p.a aVar, p pVar) {
            return ((b) aVar).k((i) pVar);
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p f16322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f16323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final p f16324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final e f16325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Class f16326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Method f16327f;

        f(p pVar, Object obj, p pVar2, e eVar, Class cls) {
            if (pVar == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.k() == y.b.f16381C && pVar2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f16322a = pVar;
            this.f16323b = obj;
            this.f16324c = pVar2;
            this.f16325d = eVar;
            this.f16326e = cls;
            if (j.a.class.isAssignableFrom(cls)) {
                this.f16327f = i.j(cls, "valueOf", Integer.TYPE);
            } else {
                this.f16327f = null;
            }
        }

        Object a(Object obj) {
            if (!this.f16325d.i()) {
                return e(obj);
            }
            if (this.f16325d.t() != y.c.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(e(it.next()));
            }
            return arrayList;
        }

        public p b() {
            return this.f16322a;
        }

        public p c() {
            return this.f16324c;
        }

        public int d() {
            return this.f16325d.b();
        }

        Object e(Object obj) {
            return this.f16325d.t() == y.c.ENUM ? i.k(this.f16327f, null, (Integer) obj) : obj;
        }

        Object f(Object obj) {
            return this.f16325d.t() == y.c.ENUM ? Integer.valueOf(((j.a) obj).b()) : obj;
        }
    }

    protected i() {
    }

    static Method j(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb2 = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb2.append("Generated message class \"");
            sb2.append(name);
            sb2.append("\" missing method \"");
            sb2.append(strValueOf);
            sb2.append("\".");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    static Object k(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static f m(p pVar, p pVar2, j.b bVar, int i10, y.b bVar2, boolean z10, Class cls) {
        return new f(pVar, Collections.EMPTY_LIST, pVar2, new e(bVar, i10, bVar2, true, z10), cls);
    }

    public static f n(p pVar, Object obj, p pVar2, j.b bVar, int i10, y.b bVar2, Class cls) {
        return new f(pVar, obj, pVar2, new e(bVar, i10, bVar2, false, false), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    public static boolean p(h hVar, p pVar, Sb.e eVar, Sb.f fVar, g gVar, int i10) throws k {
        boolean z10;
        boolean z11;
        Object objBuild;
        p pVar2;
        int iB = y.b(i10);
        f fVarB = gVar.b(pVar, y.a(i10));
        if (fVarB == null) {
            z11 = true;
            z10 = false;
        } else if (iB == h.l(fVarB.f16325d.k(), false)) {
            z11 = false;
            z10 = false;
        } else {
            e eVar2 = fVarB.f16325d;
            if (eVar2.f16320t && eVar2.f16319s.g() && iB == h.l(fVarB.f16325d.k(), true)) {
                z10 = true;
                z11 = false;
            } else {
                z11 = true;
                z10 = false;
            }
        }
        if (z11) {
            return eVar.O(i10, fVar);
        }
        if (z10) {
            int i11 = eVar.i(eVar.z());
            if (fVarB.f16325d.k() == y.b.f16384F) {
                while (eVar.e() > 0) {
                    j.a aVarA = fVarB.f16325d.f().a(eVar.m());
                    if (aVarA == null) {
                        return true;
                    }
                    hVar.a(fVarB.f16325d, fVarB.f(aVarA));
                }
            } else {
                while (eVar.e() > 0) {
                    hVar.a(fVarB.f16325d, h.u(eVar, fVarB.f16325d.k(), false));
                }
            }
            eVar.h(i11);
        } else {
            int i12 = a.f16308a[fVarB.f16325d.t().ordinal()];
            if (i12 == 1) {
                p.a aVarC = (fVarB.f16325d.i() || (pVar2 = (p) hVar.h(fVarB.f16325d)) == null) ? null : pVar2.c();
                if (aVarC == null) {
                    aVarC = fVarB.c().g();
                }
                if (fVarB.f16325d.k() == y.b.f16380B) {
                    eVar.q(fVarB.d(), aVarC, gVar);
                } else {
                    eVar.u(aVarC, gVar);
                }
                objBuild = aVarC.build();
            } else if (i12 != 2) {
                objBuild = h.u(eVar, fVarB.f16325d.k(), false);
            } else {
                int iM = eVar.m();
                j.a aVarA2 = fVarB.f16325d.f().a(iM);
                if (aVarA2 == null) {
                    fVar.n0(i10);
                    fVar.x0(iM);
                    return true;
                }
                objBuild = aVarA2;
            }
            if (fVarB.f16325d.i()) {
                hVar.a(fVarB.f16325d, fVarB.f(objBuild));
            } else {
                hVar.v(fVarB.f16325d, fVarB.f(objBuild));
            }
        }
        return true;
    }

    protected boolean o(Sb.e eVar, Sb.f fVar, g gVar, int i10) {
        return eVar.O(i10, fVar);
    }

    public static abstract class d extends i implements q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final h f16312r;

        protected class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator f16313a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry f16314b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean f16315c;

            /* synthetic */ a(d dVar, boolean z10, a aVar) {
                this(z10);
            }

            public void a(int i10, Sb.f fVar) {
                while (true) {
                    Map.Entry entry = this.f16314b;
                    if (entry == null || ((e) entry.getKey()).b() >= i10) {
                        return;
                    }
                    e eVar = (e) this.f16314b.getKey();
                    if (this.f16315c && eVar.t() == y.c.MESSAGE && !eVar.i()) {
                        fVar.e0(eVar.b(), (p) this.f16314b.getValue());
                    } else {
                        h.z(eVar, this.f16314b.getValue(), fVar);
                    }
                    if (this.f16313a.hasNext()) {
                        this.f16314b = (Map.Entry) this.f16313a.next();
                    } else {
                        this.f16314b = null;
                    }
                }
            }

            private a(boolean z10) {
                Iterator itP = d.this.f16312r.p();
                this.f16313a = itP;
                if (itP.hasNext()) {
                    this.f16314b = (Map.Entry) itP.next();
                }
                this.f16315c = z10;
            }
        }

        protected d() {
            this.f16312r = h.t();
        }

        private void z(f fVar) {
            if (fVar.b() != h()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // Sb.i
        protected void l() {
            this.f16312r.q();
        }

        @Override // Sb.i
        protected boolean o(Sb.e eVar, Sb.f fVar, g gVar, int i10) {
            return i.p(this.f16312r, h(), eVar, fVar, gVar, i10);
        }

        protected boolean r() {
            return this.f16312r.n();
        }

        protected int t() {
            return this.f16312r.k();
        }

        public final Object u(f fVar) {
            z(fVar);
            Object objH = this.f16312r.h(fVar.f16325d);
            return objH == null ? fVar.f16323b : fVar.a(objH);
        }

        public final Object v(f fVar, int i10) {
            z(fVar);
            return fVar.e(this.f16312r.i(fVar.f16325d, i10));
        }

        public final int w(f fVar) {
            z(fVar);
            return this.f16312r.j(fVar.f16325d);
        }

        public final boolean x(f fVar) {
            z(fVar);
            return this.f16312r.m(fVar.f16325d);
        }

        protected a y() {
            return new a(this, false, null);
        }

        protected d(c cVar) {
            this.f16312r = cVar.n();
        }
    }

    protected i(b bVar) {
    }

    protected void l() {
    }
}
