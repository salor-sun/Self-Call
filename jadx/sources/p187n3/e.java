package p187n3;

import Sa.d;
import Wc.C1573h;
import Wc.InterfaceC1574i;
import java.util.List;
import java.util.Map;
import p173m3.n;
import p173m3.r;
import p199o1.b;
import p308vc.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f39681t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f39682u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f39683v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f39684w;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f39683v = obj;
            this.f39684w |= Integer.MIN_VALUE;
            return e.e(null, this);
        }
    }

    public static final void a(g3.a.b bVar) {
        try {
            bVar.a();
        } catch (Exception unused) {
        }
    }

    public static final n.a b(n.a aVar, String str) {
        int iF0 = q.f0(str, ':', 0, false, 6, null);
        if (iF0 == -1) {
            throw new IllegalArgumentException(("Unexpected header: " + str).toString());
        }
        String strSubstring = str.substring(0, iF0);
        p026bb.n.f(strSubstring, "substring(...)");
        String string = q.f1(strSubstring).toString();
        String strSubstring2 = str.substring(iF0 + 1);
        p026bb.n.f(strSubstring2, "substring(...)");
        aVar.a(string, strSubstring2);
        return aVar;
    }

    public static final void c(AutoCloseable autoCloseable) {
        try {
            b.a(autoCloseable);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final n d(n nVar, n nVar2) {
        n.a aVarD = nVar.d();
        for (Map.Entry entry : nVar2.b().entrySet()) {
            aVarD.d((String) entry.getKey(), (List) entry.getValue());
        }
        return aVarD.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(r rVar, Qa.e eVar) throws Exception {
        a aVar;
        AutoCloseable autoCloseable;
        Throwable th;
        AutoCloseable autoCloseable2;
        InterfaceC1574i interfaceC1574i;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f39684w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f39684w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f39683v;
        Object objE = Ra.b.e();
        int i11 = aVar.f39684w;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1574i = (C1573h) aVar.f39682u;
            autoCloseable = (AutoCloseable) aVar.f39681t;
            try {
                Ma.r.b(obj);
                autoCloseable2 = autoCloseable;
                Ya.a.a(autoCloseable2, null);
                return interfaceC1574i;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    Ya.a.a(autoCloseable, th);
                    throw th3;
                }
            }
        }
        Ma.r.b(obj);
        try {
            InterfaceC1574i c1573h = new C1573h();
            aVar.f39681t = rVar;
            aVar.f39682u = c1573h;
            aVar.f39684w = 1;
            if (rVar.y0(c1573h, aVar) == objE) {
                return objE;
            }
            autoCloseable2 = rVar;
            interfaceC1574i = c1573h;
            Ya.a.a(autoCloseable2, null);
            return interfaceC1574i;
        } catch (Throwable th4) {
            autoCloseable = rVar;
            th = th4;
            throw th;
        }
    }

    public static final r f(p173m3.q qVar) {
        r rVarC = qVar.c();
        if (rVarC != null) {
            return rVarC;
        }
        throw new IllegalStateException("body == null");
    }
}
