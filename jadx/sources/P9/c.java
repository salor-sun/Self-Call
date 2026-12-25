package P9;

import Ma.D;
import Ma.v;
import Na.AbstractC1199u;
import U9.r;
import X9.g;
import X9.i;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1954l;
import p026bb.E;
import p026bb.n;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.X;
import p039ca.Y;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final L9.c f12882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f12883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p125ib.d f12884m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C1967b f12885n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r f12886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f12887p;

    /* synthetic */ class a extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f12888z = new a();

        a() {
            super(2, SharedObject.class, "onStartListeningToEvent", "onStartListeningToEvent(Ljava/lang/String;)V", 0);
        }

        public final void J(SharedObject sharedObject, String str) {
            n.g(sharedObject, "p0");
            n.g(str, "p1");
            sharedObject.E(str);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            J((SharedObject) obj, (String) obj2);
            return D.f10906a;
        }
    }

    /* synthetic */ class b extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f12889z = new b();

        b() {
            super(2, SharedObject.class, "onStopListeningToEvent", "onStopListeningToEvent(Ljava/lang/String;)V", 0);
        }

        public final void J(SharedObject sharedObject, String str) {
            n.g(sharedObject, "p0");
            n.g(str, "p1");
            sharedObject.J(str);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            J((SharedObject) obj, (String) obj2);
            return D.f10906a;
        }
    }

    /* JADX INFO: renamed from: P9.c$c, reason: collision with other inner class name */
    public static final class C0188c implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0188c f12890q = new C0188c();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.m(String.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(L9.c cVar, String str, p125ib.d dVar, C1967b c1967b, a0 a0Var) {
        super(a0Var);
        n.g(cVar, "appContext");
        n.g(str, "name");
        n.g(dVar, "ownerClass");
        n.g(c1967b, "ownerType");
        this.f12882k = cVar;
        this.f12883l = str;
        this.f12884m = dVar;
        this.f12885n = c1967b;
        this.f12887p = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D x(p125ib.g gVar, Object[] objArr) {
        n.g(objArr, "<destruct>");
        ((Function2) gVar).w(objArr[0], objArr[1]);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D y(Object[] objArr) {
        n.g(objArr, "it");
        return D.f10906a;
    }

    public final void A(r rVar) {
        this.f12886o = rVar;
    }

    public final d w() {
        boolean zC = n.c(this.f12884m, E.b(D.class));
        boolean z10 = !zC && p011aa.d.a(this.f12884m);
        boolean z11 = !zC && p011aa.g.a(this.f12884m);
        Object next = null;
        if (q() != null && z10) {
            for (Pair pair : AbstractC1199u.o(v.a("__expo_onStartListeningToEvent", a.f12888z), v.a("__expo_onStopListeningToEvent", b.f12889z))) {
                String str = (String) pair.getFirst();
                final p125ib.g gVar = (p125ib.g) pair.getSecond();
                C1967b c1967b = this.f12885n;
                C1967b c1967b2 = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(String.class), Boolean.FALSE));
                if (c1967b2 == null) {
                    c1967b2 = new C1967b(new P(E.b(String.class), false, C0188c.f12890q), null);
                }
                C1967b[] c1967bArr = {c1967b, c1967b2};
                Y y10 = Y.f27864a;
                X x10 = (X) y10.a().get(E.b(D.class));
                if (x10 == null) {
                    x10 = new X(E.b(D.class));
                    y10.a().put(E.b(D.class), x10);
                }
                r rVar = new r(str, c1967bArr, x10, new Function1() { // from class: P9.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj) {
                        return c.x(gVar, (Object[]) obj);
                    }
                });
                rVar.d(false);
                s().put(str, rVar);
            }
        }
        i iVarM = m();
        List list = this.f12887p;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            while (it2.hasNext()) {
                next = ((i) next).i((i) it2.next());
            }
        }
        i iVarI = iVarM.i((i) next);
        L9.d dVarE = iVarI.e();
        while (dVarE.hasNext()) {
            U9.a aVar = (U9.a) dVarE.next();
            aVar.l(this.f12885n.g());
            aVar.k(true);
        }
        if (!zC && this.f12886o == null && !z11) {
            throw new IllegalArgumentException("constructor cannot be null");
        }
        r rVar2 = this.f12886o;
        if (rVar2 == null) {
            C1967b[] c1967bArr2 = new C1967b[0];
            Y y11 = Y.f27864a;
            X x11 = (X) y11.a().get(E.b(D.class));
            if (x11 == null) {
                x11 = new X(E.b(D.class));
                y11.a().put(E.b(D.class), x11);
            }
            rVar2 = new r("constructor", c1967bArr2, x11, new Function1() { // from class: P9.b
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return c.y((Object[]) obj);
                }
            });
        }
        rVar2.k(true);
        rVar2.l(this.f12885n.g());
        return new d(this.f12883l, rVar2, iVarI, z11);
    }

    public final C1967b z() {
        return this.f12885n;
    }
}
