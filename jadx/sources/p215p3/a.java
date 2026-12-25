package p215p3;

import Hc.B;
import Hc.D;
import Hc.InterfaceC0921e;
import Ma.r;
import Qa.e;
import Ra.b;
import Sa.d;
import Xa.c;
import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p173m3.i;
import p173m3.o;
import p173m3.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0921e.a f41052a;

    /* JADX INFO: renamed from: p3.a$a, reason: collision with other inner class name */
    static final class C0546a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f41053t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f41054u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f41055v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f41056w;

        C0546a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f41055v = obj;
            this.f41056w |= Integer.MIN_VALUE;
            return a.e(null, null, null, this);
        }
    }

    private /* synthetic */ a(InterfaceC0921e.a aVar) {
        this.f41052a = aVar;
    }

    public static final /* synthetic */ a b(InterfaceC0921e.a aVar) {
        return new a(aVar);
    }

    public static boolean d(InterfaceC0921e.a aVar, Object obj) {
        return (obj instanceof a) && n.c(aVar, ((a) obj).h());
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object e(InterfaceC0921e.a aVar, o oVar, Function2 function2, e eVar) throws IOException {
        C0546a c0546a;
        Function2 function3;
        Closeable closeable;
        Throwable th;
        Closeable closeable2;
        if (eVar instanceof C0546a) {
            c0546a = (C0546a) eVar;
            int i10 = c0546a.f41056w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0546a.f41056w = i10 - Integer.MIN_VALUE;
            } else {
                c0546a = new C0546a(eVar);
            }
        } else {
            c0546a = new C0546a(eVar);
        }
        Object objF = c0546a.f41055v;
        Object objE = b.e();
        int i11 = c0546a.f41056w;
        if (i11 == 0) {
            r.b(objF);
            c0546a.f41053t = function2;
            c0546a.f41054u = aVar;
            c0546a.f41056w = 1;
            objF = e.f(oVar, c0546a);
            if (objF != objE) {
            }
            return objE;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable2 = (Closeable) c0546a.f41053t;
                try {
                    r.b(objF);
                    c.a(closeable2, null);
                    return objF;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        c.a(closeable2, th);
                        throw th3;
                    }
                }
            }
            function3 = (Function2) c0546a.f41053t;
            r.b(objF);
            closeable = (Closeable) objF;
            try {
                q qVarE = e.e((D) closeable);
                c0546a.f41053t = closeable;
                c0546a.f41056w = 3;
                objF = function3.w(qVarE, c0546a);
                if (objF != objE) {
                    closeable2 = closeable;
                    c.a(closeable2, null);
                    return objF;
                }
                return objE;
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
                throw th;
            }
        }
        aVar = (InterfaceC0921e.a) c0546a.f41054u;
        function2 = (Function2) c0546a.f41053t;
        r.b(objF);
        InterfaceC0921e interfaceC0921eC = aVar.c((B) objF);
        c0546a.f41053t = function2;
        c0546a.f41054u = null;
        c0546a.f41056w = 2;
        objF = b.a(interfaceC0921eC, c0546a);
        if (objF != objE) {
            function3 = function2;
            closeable = (Closeable) objF;
            q qVarE2 = e.e((D) closeable);
            c0546a.f41053t = closeable;
            c0546a.f41056w = 3;
            objF = function3.w(qVarE2, c0546a);
            if (objF != objE) {
                closeable2 = closeable;
                c.a(closeable2, null);
                return objF;
            }
        }
        return objE;
    }

    public static int f(InterfaceC0921e.a aVar) {
        return aVar.hashCode();
    }

    public static String g(InterfaceC0921e.a aVar) {
        return "CallFactoryNetworkClient(callFactory=" + aVar + ')';
    }

    @Override // p173m3.i
    public Object a(o oVar, Function2 function2, e eVar) {
        return e(this.f41052a, oVar, function2, eVar);
    }

    public boolean equals(Object obj) {
        return d(this.f41052a, obj);
    }

    public final /* synthetic */ InterfaceC0921e.a h() {
        return this.f41052a;
    }

    public int hashCode() {
        return f(this.f41052a);
    }

    public String toString() {
        return g(this.f41052a);
    }

    public static InterfaceC0921e.a c(InterfaceC0921e.a aVar) {
        return aVar;
    }
}
