package G;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class M0 implements InterfaceC0853r0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0853r0 f5683q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C0842n0 f5684r = new C0842n0();

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f5685t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f5686u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f5688w;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f5686u = obj;
            this.f5688w |= Integer.MIN_VALUE;
            return M0.this.z(null, this);
        }
    }

    public M0(InterfaceC0853r0 interfaceC0853r0) {
        this.f5683q = interfaceC0853r0;
    }

    @Override // Qa.i
    public Object M0(Object obj, Function2 function2) {
        return InterfaceC0853r0.a.a(this, obj, function2);
    }

    @Override // Qa.i
    public Qa.i R0(Qa.i iVar) {
        return InterfaceC0853r0.a.d(this, iVar);
    }

    public final void a() {
        this.f5684r.d();
    }

    public final void c() {
        this.f5684r.f();
    }

    @Override // Qa.i.b, Qa.i
    public Qa.i.b m(Qa.i.c cVar) {
        return InterfaceC0853r0.a.b(this, cVar);
    }

    @Override // Qa.i
    public Qa.i p0(Qa.i.c cVar) {
        return InterfaceC0853r0.a.c(this, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // G.InterfaceC0853r0
    public Object z(Function1 function1, Qa.e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f5688w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f5688w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f5686u;
        Object objE = Ra.b.e();
        int i11 = aVar.f5688w;
        if (i11 == 0) {
            Ma.r.b(obj);
            C0842n0 c0842n0 = this.f5684r;
            aVar.f5685t = function1;
            aVar.f5688w = 1;
            if (c0842n0.c(aVar) != objE) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            return obj;
        }
        function1 = (Function1) aVar.f5685t;
        Ma.r.b(obj);
        InterfaceC0853r0 interfaceC0853r0 = this.f5683q;
        aVar.f5685t = null;
        aVar.f5688w = 2;
        Object objZ = interfaceC0853r0.z(function1, aVar);
        return objZ == objE ? objE : objZ;
    }
}
