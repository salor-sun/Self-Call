package Bc;

import Ac.AbstractC0653e;
import Ac.InterfaceC0651c;
import Ac.InterfaceC0652d;
import Ma.D;
import Na.AbstractC1199u;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import p336xc.N;
import p336xc.O;
import p336xc.P;
import p336xc.S;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e implements m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Qa.i f2182q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2183r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p364zc.a f2184s;

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f2185u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f2186v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ InterfaceC0652d f2187w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ e f2188x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC0652d interfaceC0652d, e eVar, Qa.e eVar2) {
            super(2, eVar2);
            this.f2187w = interfaceC0652d;
            this.f2188x = eVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = new a(this.f2187w, this.f2188x, eVar);
            aVar.f2186v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f2185u;
            if (i10 == 0) {
                Ma.r.b(obj);
                N n10 = (N) this.f2186v;
                InterfaceC0652d interfaceC0652d = this.f2187w;
                p364zc.v vVarO = this.f2188x.o(n10);
                this.f2185u = 1;
                if (AbstractC0653e.h(interfaceC0652d, vVarO, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f2189u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f2190v;

        b(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            b bVar = e.this.new b(eVar);
            bVar.f2190v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f2189u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p364zc.u uVar = (p364zc.u) this.f2190v;
                e eVar = e.this;
                this.f2189u = 1;
                if (eVar.g(uVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p364zc.u uVar, Qa.e eVar) {
            return ((b) m(uVar, eVar)).t(D.f10906a);
        }
    }

    public e(Qa.i iVar, int i10, p364zc.a aVar) {
        this.f2182q = iVar;
        this.f2183r = i10;
        this.f2184s = aVar;
    }

    static /* synthetic */ Object f(e eVar, InterfaceC0652d interfaceC0652d, Qa.e eVar2) {
        Object objE = O.e(new a(interfaceC0652d, eVar, null), eVar2);
        return objE == Ra.b.e() ? objE : D.f10906a;
    }

    @Override // Ac.InterfaceC0651c
    public Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
        return f(this, interfaceC0652d, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // Bc.m
    public InterfaceC0651c b(Qa.i iVar, int i10, p364zc.a aVar) {
        Qa.i iVarR0 = iVar.R0(this.f2182q);
        if (aVar == p364zc.a.SUSPEND) {
            int i11 = this.f2183r;
            if (i11 != -3) {
                if (i10 == -3) {
                    i10 = i11;
                } else if (i11 != -2) {
                    if (i10 == -2) {
                        i10 = i11;
                    } else {
                        i10 += i11;
                        if (i10 < 0) {
                            i10 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            aVar = this.f2184s;
        }
        return (p026bb.n.c(iVarR0, this.f2182q) && i10 == this.f2183r && aVar == this.f2184s) ? this : h(iVarR0, i10, aVar);
    }

    protected String c() {
        return null;
    }

    protected abstract Object g(p364zc.u uVar, Qa.e eVar);

    protected abstract e h(Qa.i iVar, int i10, p364zc.a aVar);

    public InterfaceC0651c j() {
        return null;
    }

    public final Function2 m() {
        return new b(null);
    }

    public final int n() {
        int i10 = this.f2183r;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    public p364zc.v o(N n10) {
        return p364zc.s.b(n10, this.f2182q, n(), this.f2184s, P.ATOMIC, null, m(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strC = c();
        if (strC != null) {
            arrayList.add(strC);
        }
        if (this.f2182q != Qa.j.f13810q) {
            arrayList.add("context=" + this.f2182q);
        }
        if (this.f2183r != -3) {
            arrayList.add("capacity=" + this.f2183r);
        }
        if (this.f2184s != p364zc.a.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f2184s);
        }
        return S.a(this) + '[' + AbstractC1199u.t0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
