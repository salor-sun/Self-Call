package p336xc;

import Qa.e;
import kotlin.jvm.functions.Function1;
import p012ab.o;

/* JADX INFO: renamed from: xc.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3153m extends e {

    /* JADX INFO: renamed from: xc.m$a */
    public static final class a {
        public static /* synthetic */ boolean a(InterfaceC3153m interfaceC3153m, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return interfaceC3153m.Q(th);
        }
    }

    void I(Object obj, o oVar);

    void K(J j10, Object obj);

    void L(Function1 function1);

    Object N(Throwable th);

    boolean Q(Throwable th);

    Object U(Object obj, Object obj2, o oVar);

    void V(Object obj);

    boolean b();

    boolean isCancelled();

    boolean o();

    Object y(Object obj, Object obj2);
}
