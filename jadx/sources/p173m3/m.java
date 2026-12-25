package p173m3;

import Ma.AbstractC1151c;
import Ma.D;
import Ma.r;
import Wc.AbstractC1580o;
import Wc.C1573h;
import Wc.InterfaceC1575j;
import Wc.K;
import android.content.Context;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1954l;
import p026bb.n;
import p061e3.C;
import p075f3.EnumC2403j;
import p075f3.w;
import p075f3.x;
import p103h3.j;
import p229q3.o;
import p308vc.q;
import p313w3.u;

/* JADX INFO: loaded from: classes.dex */
public final class m implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f39255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f39256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f39257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f39258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p173m3.d f39259f;

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39264u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f39265v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function2 f39266w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function2 function2, Qa.e eVar) {
            super(2, eVar);
            this.f39266w = function2;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            b bVar = new b(this.f39266w, eVar);
            bVar.f39265v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f39264u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            q qVar = (q) this.f39265v;
            int iD = qVar.d();
            if ((200 > iD || iD >= 300) && qVar.d() != 304) {
                throw new p173m3.g(qVar);
            }
            Function2 function2 = this.f39266w;
            this.f39264u = 1;
            Object objW = function2.w(qVar, this);
            return objW == objE ? objE : objW;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(q qVar, Qa.e eVar) {
            return ((b) m(qVar, eVar)).t(D.f10906a);
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f39267t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f39268u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f39269v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f39270w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f39272y;

        c(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f39270w = obj;
            this.f39272y |= Integer.MIN_VALUE;
            return m.this.a(this);
        }
    }

    static final class d extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39273u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f39274v;

        d(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            d dVar = m.this.new d(eVar);
            dVar.f39274v = obj;
            return dVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            q qVar;
            Object objE = Ra.b.e();
            int i10 = this.f39273u;
            if (i10 == 0) {
                r.b(obj);
                q qVar2 = (q) this.f39274v;
                m mVar = m.this;
                r rVarF = p187n3.e.f(qVar2);
                this.f39274v = qVar2;
                this.f39273u = 1;
                Object objP = mVar.p(rVarF, this);
                if (objP == objE) {
                    return objE;
                }
                qVar = qVar2;
                obj = objP;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar = (q) this.f39274v;
                r.b(obj);
            }
            m mVar2 = m.this;
            return new p103h3.o((w) obj, mVar2.k(mVar2.f39254a, qVar.e().c("Content-Type")), EnumC2403j.NETWORK);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(q qVar, Qa.e eVar) {
            return ((d) m(qVar, eVar)).t(D.f10906a);
        }
    }

    static final class e extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ o f39276A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f39277u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f39278v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f39279w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p026bb.D f39280x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ m f39281y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ p026bb.D f39282z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(p026bb.D d10, m mVar, p026bb.D d11, o oVar, Qa.e eVar) {
            super(2, eVar);
            this.f39280x = d10;
            this.f39281y = mVar;
            this.f39282z = d11;
            this.f39276A = oVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            e eVar2 = new e(this.f39280x, this.f39281y, this.f39282z, this.f39276A, eVar);
            eVar2.f39279w = obj;
            return eVar2;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e1 A[RETURN] */
        @Override // Sa.a
        public final Object t(Object obj) throws Exception {
            p026bb.D d10;
            e eVar;
            q qVar;
            q qVar2;
            n nVarE;
            C1573h c1573h;
            Object objE = Ra.b.e();
            int i10 = this.f39278v;
            String strC = null;
            if (i10 == 0) {
                r.b(obj);
                q qVar3 = (q) this.f39279w;
                d10 = this.f39280x;
                m mVar = this.f39281y;
                g3.a.c cVar = (g3.a.c) d10.f27317q;
                q qVar4 = (q) this.f39282z.f27317q;
                o oVar = this.f39276A;
                this.f39279w = qVar3;
                this.f39277u = d10;
                this.f39278v = 1;
                eVar = this;
                obj = mVar.r(cVar, qVar4, oVar, qVar3, eVar);
                if (obj != objE) {
                    qVar = qVar3;
                }
                return objE;
            }
            if (i10 == 1) {
                d10 = (p026bb.D) this.f39277u;
                qVar = (q) this.f39279w;
                r.b(obj);
                eVar = this;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar2 = (q) this.f39279w;
                r.b(obj);
                eVar = this;
            }
            c1573h = (C1573h) obj;
            if (c1573h.size() > 0) {
                return null;
            }
            w wVarN = eVar.f39281y.n(c1573h);
            m mVar2 = eVar.f39281y;
            return new p103h3.o(wVarN, mVar2.k(mVar2.f39254a, qVar2.e().c("Content-Type")), EnumC2403j.NETWORK);
            d10.f27317q = obj;
            Object obj2 = eVar.f39280x.f27317q;
            if (obj2 == null) {
                r rVarF = p187n3.e.f(qVar);
                eVar.f39279w = qVar;
                eVar.f39277u = null;
                eVar.f39278v = 2;
                obj = p187n3.e.e(rVarF, this);
                if (obj != objE) {
                    qVar2 = qVar;
                    c1573h = (C1573h) obj;
                    if (c1573h.size() > 0) {
                        return null;
                    }
                    w wVarN2 = eVar.f39281y.n(c1573h);
                    m mVar3 = eVar.f39281y;
                    return new p103h3.o(wVarN2, mVar3.k(mVar3.f39254a, qVar2.e().c("Content-Type")), EnumC2403j.NETWORK);
                }
                return objE;
            }
            p026bb.D d11 = eVar.f39282z;
            m mVar4 = eVar.f39281y;
            n.d(obj2);
            d11.f27317q = mVar4.q((g3.a.c) obj2);
            m mVar5 = eVar.f39281y;
            Object obj3 = eVar.f39280x.f27317q;
            n.d(obj3);
            w wVarO = mVar5.o((g3.a.c) obj3);
            m mVar6 = eVar.f39281y;
            String str = mVar6.f39254a;
            q qVar5 = (q) eVar.f39282z.f27317q;
            if (qVar5 != null && (nVarE = qVar5.e()) != null) {
                strC = nVarE.c("Content-Type");
            }
            return new p103h3.o(wVarO, mVar6.k(str, strC), EnumC2403j.NETWORK);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(q qVar, Qa.e eVar) {
            return ((e) m(qVar, eVar)).t(D.f10906a);
        }
    }

    static final class f extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f39283t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f39284u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f39285v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f39287x;

        f(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f39285v = obj;
            this.f39287x |= Integer.MIN_VALUE;
            return m.this.p(null, this);
        }
    }

    static final class g extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f39288t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f39289u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f39290v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f39291w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f39293y;

        g(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f39291w = obj;
            this.f39293y |= Integer.MIN_VALUE;
            return m.this.r(null, null, null, null, this);
        }
    }

    public m(String str, o oVar, Lazy lazy, Lazy lazy2, Lazy lazy3, p173m3.d dVar) {
        this.f39254a = str;
        this.f39255b = oVar;
        this.f39256c = lazy;
        this.f39257d = lazy2;
        this.f39258e = lazy3;
        this.f39259f = dVar;
    }

    private final Object h(o oVar, Function2 function2, Qa.e eVar) {
        if (this.f39255b.h().f()) {
            p187n3.f.a();
        }
        return ((i) this.f39256c.getValue()).a(oVar, new b(function2, null), eVar);
    }

    private final String i() {
        String strD = this.f39255b.d();
        return strD == null ? this.f39254a : strD;
    }

    private final AbstractC1580o j() {
        AbstractC1580o fileSystem;
        p089g3.a aVar = (p089g3.a) this.f39257d.getValue();
        return (aVar == null || (fileSystem = aVar.getFileSystem()) == null) ? this.f39255b.g() : fileSystem;
    }

    private final o l() {
        n.a aVarD = h.b(this.f39255b).d();
        boolean zF = this.f39255b.e().f();
        boolean z10 = this.f39255b.h().f() && this.f39259f.c();
        if (!z10 && zF) {
            aVarD.c("Cache-Control", "only-if-cached, max-stale=2147483647");
        } else if (!z10 || zF) {
            if (!z10 && !zF) {
                aVarD.c("Cache-Control", "no-cache, only-if-cached");
            }
        } else if (this.f39255b.e().g()) {
            aVarD.c("Cache-Control", "no-cache");
        } else {
            aVarD.c("Cache-Control", "no-cache, no-store");
        }
        String str = this.f39254a;
        String strC = h.c(this.f39255b);
        n nVarB = aVarD.b();
        h.a(this.f39255b);
        return new o(str, strC, nVarB, null);
    }

    private final g3.a.c m() {
        p089g3.a aVar;
        if (!this.f39255b.e().f() || (aVar = (p089g3.a) this.f39257d.getValue()) == null) {
            return null;
        }
        return aVar.b(i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final w n(C1573h c1573h) {
        return x.c(c1573h, j(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final w o(g3.a.c cVar) {
        return x.d(cVar.c(), j(), i(), cVar, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(r rVar, Qa.e eVar) {
        f fVar;
        m mVar;
        C1573h c1573h;
        if (eVar instanceof f) {
            fVar = (f) eVar;
            int i10 = fVar.f39287x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f39287x = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(eVar);
            }
        } else {
            fVar = new f(eVar);
        }
        Object obj = fVar.f39285v;
        Object objE = Ra.b.e();
        int i11 = fVar.f39287x;
        if (i11 == 0) {
            r.b(obj);
            C1573h c1573h2 = new C1573h();
            fVar.f39283t = this;
            fVar.f39284u = c1573h2;
            fVar.f39287x = 1;
            if (rVar.y0(c1573h2, fVar) == objE) {
                return objE;
            }
            mVar = this;
            c1573h = c1573h2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1573h = (C1573h) fVar.f39284u;
            mVar = (m) fVar.f39283t;
            r.b(obj);
        }
        return mVar.n(c1573h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q q(g3.a.c cVar) throws Throwable {
        Throwable th;
        q qVarA;
        try {
            InterfaceC1575j interfaceC1575jD = K.d(j().q(cVar.getMetadata()));
            try {
                qVarA = p173m3.a.f39236a.a(interfaceC1575jD);
                if (interfaceC1575jD != null) {
                    try {
                        interfaceC1575jD.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                th = null;
            } catch (Throwable th3) {
                if (interfaceC1575jD != null) {
                    try {
                        interfaceC1575jD.close();
                    } catch (Throwable th4) {
                        AbstractC1151c.a(th3, th4);
                    }
                }
                th = th3;
                qVarA = null;
            }
            if (th == null) {
                return qVarA;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:69:0x011a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0123  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0106, code lost:
    
        if (r0.n0(r14, r3, r7) == r1) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(g3.a.c r12, p173m3.q r13, p173m3.o r14, p173m3.q r15, Qa.e r16) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p173m3.m.r(g3.a$c, m3.q, m3.o, m3.q, Qa.e):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x012b A[PHI: r14
      0x012b: PHI (r14v9 m3.o) = (r14v7 m3.o), (r14v11 m3.o) binds: [B:57:0x0128, B:62:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0151 A[Catch: Exception -> 0x004f, TRY_LEAVE, TryCatch #0 {Exception -> 0x004f, blocks: (B:21:0x004a, B:67:0x014d, B:69:0x0151), top: B:79:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0167  */
    /* JADX WARN: Code duplicated, block: B:77:0x0171  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[SYNTHETIC] */
    @Override // p103h3.j
    public Object a(Qa.e eVar) throws Exception {
        c cVar;
        p026bb.D d10;
        p026bb.D d11;
        m mVar;
        p026bb.D d12;
        p173m3.b.C0516b c0516b;
        p026bb.D d13;
        m mVar2;
        Exception exc;
        o oVarA;
        p026bb.D d14;
        m mVar3;
        p103h3.o oVar;
        g3.a.c cVar2;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f39272y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f39272y = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object objH = cVar.f39270w;
        Object objE = Ra.b.e();
        int i11 = cVar.f39272y;
        if (i11 == 0) {
            r.b(objH);
            p026bb.D d15 = new p026bb.D();
            d15.f27317q = m();
            try {
                d11 = new p026bb.D();
                if (d15.f27317q != null) {
                    Long lD = j().l(((g3.a.c) d15.f27317q).getMetadata()).d();
                    if (lD != null && lD.longValue() == 0) {
                        return new p103h3.o(o((g3.a.c) d15.f27317q), k(this.f39254a, null), EnumC2403j.DISK);
                    }
                    q qVarQ = q((g3.a.c) d15.f27317q);
                    d11.f27317q = qVarQ;
                    if (qVarQ != null) {
                        p173m3.b bVar = (p173m3.b) this.f39258e.getValue();
                        q qVar = (q) d11.f27317q;
                        o oVarL = l();
                        o oVar2 = this.f39255b;
                        cVar.f39267t = this;
                        cVar.f39268u = d15;
                        cVar.f39269v = d11;
                        cVar.f39272y = 1;
                        Object objA = bVar.a(qVar, oVarL, oVar2, cVar);
                        if (objA != objE) {
                            d13 = d15;
                            objH = objA;
                            mVar2 = this;
                        }
                    }
                    return objE;
                }
                mVar = this;
                d12 = d15;
                c0516b = null;
                p026bb.D d16 = d11;
                if (c0516b != null) {
                    try {
                        oVarA = c0516b.a();
                        if (oVarA == null) {
                            o oVar3 = oVarA;
                            e eVar2 = new e(d12, mVar, d16, oVar3, null);
                            cVar.f39267t = mVar;
                            cVar.f39268u = d12;
                            cVar.f39269v = null;
                            cVar.f39272y = 2;
                            objH = mVar.h(oVar3, eVar2, cVar);
                            if (objH != objE) {
                                d14 = d12;
                                mVar3 = mVar;
                                oVar = (p103h3.o) objH;
                                if (oVar != null) {
                                    return oVar;
                                }
                                o oVarL2 = mVar3.l();
                                d dVar = mVar3.new d(null);
                                cVar.f39267t = d14;
                                cVar.f39268u = null;
                                cVar.f39272y = 3;
                                objH = mVar3.h(oVarL2, dVar, cVar);
                                if (objH != objE) {
                                    d10 = d14;
                                    return (p103h3.o) objH;
                                }
                            }
                        }
                        return objE;
                    } catch (Exception e10) {
                        exc = e10;
                        d10 = d12;
                        cVar2 = (g3.a.c) d10.f27317q;
                        if (cVar2 == null) {
                            throw exc;
                        }
                        p187n3.e.c(cVar2);
                        throw exc;
                    }
                }
                oVarA = mVar.l();
                o oVar4 = oVarA;
                e eVar3 = new e(d12, mVar, d16, oVar4, null);
                cVar.f39267t = mVar;
                cVar.f39268u = d12;
                cVar.f39269v = null;
                cVar.f39272y = 2;
                objH = mVar.h(oVar4, eVar3, cVar);
                if (objH != objE) {
                    d14 = d12;
                    mVar3 = mVar;
                    oVar = (p103h3.o) objH;
                    if (oVar != null) {
                        return oVar;
                    }
                    o oVarL3 = mVar3.l();
                    d dVar2 = mVar3.new d(null);
                    cVar.f39267t = d14;
                    cVar.f39268u = null;
                    cVar.f39272y = 3;
                    objH = mVar3.h(oVarL3, dVar2, cVar);
                    if (objH != objE) {
                        d10 = d14;
                        return (p103h3.o) objH;
                    }
                }
                return objE;
            } catch (Exception e11) {
                e = e11;
                d10 = d15;
                exc = e;
                cVar2 = (g3.a.c) d10.f27317q;
                if (cVar2 == null) {
                    throw exc;
                }
                p187n3.e.c(cVar2);
                throw exc;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d10 = (p026bb.D) cVar.f39267t;
                try {
                    r.b(objH);
                    return (p103h3.o) objH;
                } catch (Exception e12) {
                    e = e12;
                    exc = e;
                    cVar2 = (g3.a.c) d10.f27317q;
                    if (cVar2 == null) {
                        throw exc;
                    }
                    p187n3.e.c(cVar2);
                    throw exc;
                }
            }
            d14 = (p026bb.D) cVar.f39268u;
            mVar3 = (m) cVar.f39267t;
            try {
                r.b(objH);
                oVar = (p103h3.o) objH;
                if (oVar != null) {
                    return oVar;
                }
                o oVarL4 = mVar3.l();
                d dVar3 = mVar3.new d(null);
                cVar.f39267t = d14;
                cVar.f39268u = null;
                cVar.f39272y = 3;
                objH = mVar3.h(oVarL4, dVar3, cVar);
                if (objH != objE) {
                    d10 = d14;
                    return (p103h3.o) objH;
                }
                return objE;
            } catch (Exception e13) {
                exc = e13;
                d10 = d14;
                cVar2 = (g3.a.c) d10.f27317q;
                if (cVar2 == null) {
                    throw exc;
                }
                p187n3.e.c(cVar2);
                throw exc;
            }
        }
        d11 = (p026bb.D) cVar.f39269v;
        d13 = (p026bb.D) cVar.f39268u;
        mVar2 = (m) cVar.f39267t;
        try {
            r.b(objH);
        } catch (Exception e14) {
            exc = e14;
            d10 = d13;
            cVar2 = (g3.a.c) d10.f27317q;
            if (cVar2 == null) {
                throw exc;
            }
            p187n3.e.c(cVar2);
            throw exc;
        }
        c0516b = (p173m3.b.C0516b) objH;
        if (c0516b.b() != null) {
            return new p103h3.o(mVar2.o((g3.a.c) d13.f27317q), mVar2.k(mVar2.f39254a, c0516b.b().e().c("Content-Type")), EnumC2403j.DISK);
        }
        d12 = d13;
        mVar = mVar2;
        p026bb.D d17 = d11;
        if (c0516b != null) {
            oVarA = c0516b.a();
            if (oVarA == null) {
                o oVar5 = oVarA;
                e eVar4 = new e(d12, mVar, d17, oVar5, null);
                cVar.f39267t = mVar;
                cVar.f39268u = d12;
                cVar.f39269v = null;
                cVar.f39272y = 2;
                objH = mVar.h(oVar5, eVar4, cVar);
                if (objH != objE) {
                    d14 = d12;
                    mVar3 = mVar;
                    oVar = (p103h3.o) objH;
                    if (oVar != null) {
                        return oVar;
                    }
                    o oVarL5 = mVar3.l();
                    d dVar4 = mVar3.new d(null);
                    cVar.f39267t = d14;
                    cVar.f39268u = null;
                    cVar.f39272y = 3;
                    objH = mVar3.h(oVarL5, dVar4, cVar);
                    if (objH != objE) {
                        d10 = d14;
                        return (p103h3.o) objH;
                    }
                }
            }
            return objE;
        }
        oVarA = mVar.l();
        o oVar6 = oVarA;
        e eVar5 = new e(d12, mVar, d17, oVar6, null);
        cVar.f39267t = mVar;
        cVar.f39268u = d12;
        cVar.f39269v = null;
        cVar.f39272y = 2;
        objH = mVar.h(oVar6, eVar5, cVar);
        if (objH != objE) {
            d14 = d12;
            mVar3 = mVar;
            oVar = (p103h3.o) objH;
            if (oVar != null) {
                return oVar;
            }
            o oVarL6 = mVar3.l();
            d dVar5 = mVar3.new d(null);
            cVar.f39267t = d14;
            cVar.f39268u = null;
            cVar.f39272y = 3;
            objH = mVar3.h(oVarL6, dVar5, cVar);
            if (objH != objE) {
                d10 = d14;
                return (p103h3.o) objH;
            }
        }
        return objE;
    }

    public final String k(String str, String str2) {
        String strB;
        if ((str2 == null || q.N(str2, "text/plain", false, 2, null)) && (strB = u.f44927a.b(str)) != null) {
            return strB;
        }
        if (str2 != null) {
            return q.Z0(str2, ';', null, 2, null);
        }
        return null;
    }

    public static final class a implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lazy f39260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Lazy f39261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p187n3.b f39262c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: m3.m$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0517a extends AbstractC1954l implements Function1 {

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public static final C0517a f39263z = new C0517a();

            C0517a() {
                super(1, p173m3.f.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public final p173m3.d c(Context context) {
                return p173m3.f.a(context);
            }
        }

        public a(p012ab.a aVar, p012ab.a aVar2, Function1 function1) {
            this.f39260a = Ma.j.b(aVar);
            this.f39261b = Ma.j.b(aVar2);
            this.f39262c = p187n3.c.a(function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p173m3.b d() {
            return p173m3.b.f39238b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p089g3.a f(p061e3.r rVar) {
            return rVar.a();
        }

        private final boolean g(C c10) {
            return n.c(c10.c(), "http") || n.c(c10.c(), "https");
        }

        @Override // h3.j.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public j a(C c10, o oVar, final p061e3.r rVar) {
            if (g(c10)) {
                return new m(c10.toString(), oVar, this.f39260a, Ma.j.b(new p012ab.a() { // from class: m3.k
                    @Override // p012ab.a
                    public final Object invoke() {
                        return m.a.f(rVar);
                    }
                }), this.f39261b, (p173m3.d) this.f39262c.a(oVar.c()));
            }
            return null;
        }

        public /* synthetic */ a(p012ab.a aVar, p012ab.a aVar2, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar, (i10 & 2) != 0 ? new p012ab.a() { // from class: m3.l
                @Override // p012ab.a
                public final Object invoke() {
                    return m.a.d();
                }
            } : aVar2, (i10 & 4) != 0 ? C0517a.f39263z : function1);
        }
    }
}
