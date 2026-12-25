package Ac;

/* JADX INFO: renamed from: Ac.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0649a implements InterfaceC0651c {

    /* JADX INFO: renamed from: Ac.a$a, reason: collision with other inner class name */
    static final class C0008a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f698t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f699u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f701w;

        C0008a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f699u = obj;
            this.f701w |= Integer.MIN_VALUE;
            return AbstractC0649a.this.a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Ac.InterfaceC0651c
    public final Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) throws Throwable {
        C0008a c0008a;
        Throwable th;
        Bc.r rVar;
        if (eVar instanceof C0008a) {
            c0008a = (C0008a) eVar;
            int i10 = c0008a.f701w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0008a.f701w = i10 - Integer.MIN_VALUE;
            } else {
                c0008a = new C0008a(eVar);
            }
        } else {
            c0008a = new C0008a(eVar);
        }
        Object obj = c0008a.f699u;
        Object objE = Ra.b.e();
        int i11 = c0008a.f701w;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = (Bc.r) c0008a.f698t;
            try {
                Ma.r.b(obj);
                rVar.u();
                return Ma.D.f10906a;
            } catch (Throwable th2) {
                th = th2;
                rVar.u();
                throw th;
            }
        }
        Ma.r.b(obj);
        Bc.r rVar2 = new Bc.r(interfaceC0652d, c0008a.a());
        try {
            c0008a.f698t = rVar2;
            c0008a.f701w = 1;
            if (c(rVar2, c0008a) == objE) {
                return objE;
            }
            rVar = rVar2;
            rVar.u();
            return Ma.D.f10906a;
        } catch (Throwable th3) {
            th = th3;
            rVar = rVar2;
            rVar.u();
            throw th;
        }
    }

    public abstract Object c(InterfaceC0652d interfaceC0652d, Qa.e eVar);
}
