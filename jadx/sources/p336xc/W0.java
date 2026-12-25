package p336xc;

import Dc.b;
import Ma.r;
import Qa.e;
import Sa.d;
import Sa.h;
import kotlin.jvm.functions.Function2;
import p026bb.D;

/* JADX INFO: loaded from: classes2.dex */
public abstract class W0 {

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        long f45328t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f45329u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f45330v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f45331w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f45332x;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45331w = obj;
            this.f45332x |= Integer.MIN_VALUE;
            return W0.c(0L, null, this);
        }
    }

    public static final U0 a(long j10, X x10, InterfaceC3173w0 interfaceC3173w0) {
        return new U0("Timed out waiting for " + j10 + " ms", interfaceC3173w0);
    }

    private static final Object b(V0 v10, Function2 function2) {
        AbstractC3179z0.h(v10, Y.b(v10.f2659t.a()).B0(v10.f45327u, v10, v10.a()));
        return b.c(v10, v10, function2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(long j10, Function2 function2, e eVar) {
        a aVar;
        D d10;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f45332x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f45332x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f45331w;
        Object objE = Ra.b.e();
        int i11 = aVar.f45332x;
        if (i11 == 0) {
            r.b(obj);
            if (j10 <= 0) {
                return null;
            }
            D d11 = new D();
            try {
                aVar.f45329u = function2;
                aVar.f45330v = d11;
                aVar.f45328t = j10;
                aVar.f45332x = 1;
                V0 v10 = new V0(j10, aVar);
                d11.f27317q = v10;
                Object objB = b(v10, function2);
                if (objB == Ra.b.e()) {
                    h.c(aVar);
                }
                return objB == objE ? objE : objB;
            } catch (U0 e10) {
                e = e10;
                d10 = d11;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d10 = (D) aVar.f45330v;
            try {
                r.b(obj);
                return obj;
            } catch (U0 e11) {
                e = e11;
            }
        }
        if (e.f45326q == d10.f27317q) {
            return null;
        }
        throw e;
    }
}
