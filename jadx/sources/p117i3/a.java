package p117i3;

import Qa.i;
import Sa.m;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.D;
import p061e3.j;
import p061e3.n;
import p061e3.r;
import p075f3.EnumC2403j;
import p103h3.o;
import p229q3.q;
import p229q3.s;
import p313w3.A;
import p313w3.E;
import p336xc.AbstractC3145i;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
public final class a implements p117i3.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0487a f37547e = new C0487a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f37548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f37549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f37550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p159l3.e f37551d;

    /* JADX INFO: renamed from: i3.a$a, reason: collision with other inner class name */
    public static final class C0487a {
        public /* synthetic */ C0487a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0487a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f37552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f37553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final EnumC2403j f37554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f37555d;

        public b(n nVar, boolean z10, EnumC2403j enumC2403j, String str) {
            this.f37552a = nVar;
            this.f37553b = z10;
            this.f37554c = enumC2403j;
            this.f37555d = str;
        }

        public static /* synthetic */ b b(b bVar, n nVar, boolean z10, EnumC2403j enumC2403j, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                nVar = bVar.f37552a;
            }
            if ((i10 & 2) != 0) {
                z10 = bVar.f37553b;
            }
            if ((i10 & 4) != 0) {
                enumC2403j = bVar.f37554c;
            }
            if ((i10 & 8) != 0) {
                str = bVar.f37555d;
            }
            return bVar.a(nVar, z10, enumC2403j, str);
        }

        public final b a(n nVar, boolean z10, EnumC2403j enumC2403j, String str) {
            return new b(nVar, z10, enumC2403j, str);
        }

        public final EnumC2403j c() {
            return this.f37554c;
        }

        public final String d() {
            return this.f37555d;
        }

        public final n e() {
            return this.f37552a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return p026bb.n.c(this.f37552a, bVar.f37552a) && this.f37553b == bVar.f37553b && this.f37554c == bVar.f37554c && p026bb.n.c(this.f37555d, bVar.f37555d);
        }

        public final boolean f() {
            return this.f37553b;
        }

        public int hashCode() {
            int iHashCode = ((((this.f37552a.hashCode() * 31) + Boolean.hashCode(this.f37553b)) * 31) + this.f37554c.hashCode()) * 31;
            String str = this.f37555d;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ExecuteResult(image=" + this.f37552a + ", isSampled=" + this.f37553b + ", dataSource=" + this.f37554c + ", diskCacheKey=" + this.f37555d + ')';
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        Object f37556A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        int f37557B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        /* synthetic */ Object f37558C;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        int f37560E;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f37561t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f37562u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f37563v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f37564w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f37565x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f37566y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        Object f37567z;

        c(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f37558C = obj;
            this.f37560E |= Integer.MIN_VALUE;
            return a.this.g(null, null, null, null, null, null, this);
        }
    }

    static final class d extends Sa.d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        Object f37568A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        /* synthetic */ Object f37569B;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        int f37571D;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f37572t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f37573u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f37574v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f37575w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f37576x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f37577y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        Object f37578z;

        d(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f37569B = obj;
            this.f37571D |= Integer.MIN_VALUE;
            return a.this.h(null, null, null, null, this);
        }
    }

    static final class e extends m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ D f37579A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ j f37580B;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f37581u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ D f37583w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ D f37584x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ p229q3.f f37585y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ Object f37586z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(D d10, D d11, p229q3.f fVar, Object obj, D d12, j jVar, Qa.e eVar) {
            super(2, eVar);
            this.f37583w = d10;
            this.f37584x = d11;
            this.f37585y = fVar;
            this.f37586z = obj;
            this.f37579A = d12;
            this.f37580B = jVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return a.this.new e(this.f37583w, this.f37584x, this.f37585y, this.f37586z, this.f37579A, this.f37580B, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f37581u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            a aVar = a.this;
            o oVar = (o) this.f37583w.f27317q;
            p061e3.h hVar = (p061e3.h) this.f37584x.f27317q;
            p229q3.f fVar = this.f37585y;
            Object obj2 = this.f37586z;
            p229q3.o oVar2 = (p229q3.o) this.f37579A.f27317q;
            j jVar = this.f37580B;
            this.f37581u = 1;
            Object objG = aVar.g(oVar, hVar, fVar, obj2, oVar2, jVar, this);
            return objG == objE ? objE : objG;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((e) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    static final class f extends Sa.d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        int f37587A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        /* synthetic */ Object f37588B;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        int f37590D;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f37591t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f37592u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f37593v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f37594w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f37595x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f37596y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        Object f37597z;

        f(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f37588B = obj;
            this.f37590D |= Integer.MIN_VALUE;
            return a.this.i(null, null, null, null, null, this);
        }
    }

    static final class g extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f37598t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f37599u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f37601w;

        g(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f37599u = obj;
            this.f37601w |= Integer.MIN_VALUE;
            return a.this.a(null, this);
        }
    }

    static final class h extends m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ l3.d.b f37602A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ i3.c.a f37603B;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f37604u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p229q3.f f37606w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Object f37607x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ p229q3.o f37608y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ j f37609z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(p229q3.f fVar, Object obj, p229q3.o oVar, j jVar, l3.d.b bVar, i3.c.a aVar, Qa.e eVar) {
            super(2, eVar);
            this.f37606w = fVar;
            this.f37607x = obj;
            this.f37608y = oVar;
            this.f37609z = jVar;
            this.f37602A = bVar;
            this.f37603B = aVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return a.this.new h(this.f37606w, this.f37607x, this.f37608y, this.f37609z, this.f37602A, this.f37603B, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws Throwable {
            Object objH;
            Object objE = Ra.b.e();
            int i10 = this.f37604u;
            if (i10 == 0) {
                Ma.r.b(obj);
                a aVar = a.this;
                p229q3.f fVar = this.f37606w;
                Object obj2 = this.f37607x;
                p229q3.o oVar = this.f37608y;
                j jVar = this.f37609z;
                this.f37604u = 1;
                objH = aVar.h(fVar, obj2, oVar, jVar, this);
                if (objH == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                objH = obj;
            }
            b bVar = (b) objH;
            a.this.f37549b.a();
            boolean zH = a.this.f37551d.h(this.f37602A, this.f37606w, bVar);
            n nVarE = bVar.e();
            p229q3.f fVar2 = this.f37606w;
            EnumC2403j enumC2403jC = bVar.c();
            l3.d.b bVar2 = this.f37602A;
            if (!zH) {
                bVar2 = null;
            }
            return new s(nVarE, fVar2, enumC2403jC, bVar2, bVar.d(), bVar.f(), E.n(this.f37603B));
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((h) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    public a(r rVar, A a10, q qVar, p313w3.s sVar) {
        this.f37548a = rVar;
        this.f37549b = a10;
        this.f37550c = qVar;
        this.f37551d = new p159l3.e(rVar, qVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:19:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0097 -> B:21:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object g(p103h3.o r8, p061e3.h r9, p229q3.f r10, java.lang.Object r11, p229q3.o r12, p061e3.j r13, Qa.e r14) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p117i3.a.g(h3.o, e3.h, q3.f, java.lang.Object, q3.o, e3.j, Qa.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:60:0x0199  */
    /* JADX WARN: Code duplicated, block: B:61:0x019c  */
    /* JADX WARN: Code duplicated, block: B:63:0x019f  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01c8, code lost:
    
        if (r0 == r9) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(p229q3.f r24, java.lang.Object r25, p229q3.o r26, p061e3.j r27, Qa.e r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p117i3.a.h(q3.f, java.lang.Object, q3.o, e3.j, Qa.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    /* JADX WARN: Code duplicated, block: B:19:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0091 -> B:21:0x0095). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object i(p061e3.h r8, p229q3.f r9, java.lang.Object r10, p229q3.o r11, p061e3.j r12, Qa.e r13) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p117i3.a.i(e3.h, q3.f, java.lang.Object, q3.o, e3.j, Qa.e):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p117i3.c
    public Object a(i3.c.a aVar, Qa.e eVar) throws Throwable {
        g gVar;
        Throwable th;
        if (eVar instanceof g) {
            gVar = (g) eVar;
            int i10 = gVar.f37601w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f37601w = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(eVar);
            }
        } else {
            gVar = new g(eVar);
        }
        Object obj = gVar.f37599u;
        Object objE = Ra.b.e();
        int i11 = gVar.f37601w;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return obj;
            }
            Ma.r.b(obj);
            try {
                p229q3.f fVarB = aVar.b();
                Object objD = fVarB.d();
                p243r3.f fVarA = aVar.a();
                j jVarK = E.k(aVar);
                p229q3.o oVarE = this.f37550c.e(fVarB, fVarA);
                p243r3.e eVarJ = oVarE.j();
                jVarK.l(fVarB, objD);
                Object objK = this.f37548a.c().k(objD, oVarE);
                jVarK.k(fVarB, objK);
                l3.d.b bVarF = this.f37551d.f(fVarB, objK, oVarE, jVarK);
                l3.d.c cVarA = bVarF != null ? this.f37551d.a(fVarB, bVarF, fVarA, eVarJ) : null;
                if (cVarA != null) {
                    return this.f37551d.g(aVar, fVarB, bVarF, cVarA);
                }
                i iVarL = fVarB.l();
                try {
                    h hVar = new h(fVarB, objK, oVarE, jVarK, bVarF, aVar, null);
                    gVar.f37598t = aVar;
                    gVar.f37601w = 1;
                    Object objF = AbstractC3145i.f(iVarL, hVar, gVar);
                    return objF == objE ? objE : objF;
                } catch (Throwable th2) {
                    th = th2;
                    aVar = aVar;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
            if (th instanceof CancellationException) {
                throw th;
            }
            return E.c(aVar.b(), th);
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
