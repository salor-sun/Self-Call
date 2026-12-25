package p336xc;

import Qa.e;
import Qa.i;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: xc.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3173w0 extends i.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f45394o = b.f45395q;

    /* JADX INFO: renamed from: xc.w0$a */
    public static final class a {
        public static /* synthetic */ void a(InterfaceC3173w0 interfaceC3173w0, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC3173w0.j(cancellationException);
        }

        public static Object b(InterfaceC3173w0 interfaceC3173w0, Object obj, Function2 function2) {
            return i.b.a.a(interfaceC3173w0, obj, function2);
        }

        public static i.b c(InterfaceC3173w0 interfaceC3173w0, i.c cVar) {
            return i.b.a.b(interfaceC3173w0, cVar);
        }

        public static i d(InterfaceC3173w0 interfaceC3173w0, i.c cVar) {
            return i.b.a.c(interfaceC3173w0, cVar);
        }

        public static i e(InterfaceC3173w0 interfaceC3173w0, i iVar) {
            return i.b.a.d(interfaceC3173w0, iVar);
        }
    }

    /* JADX INFO: renamed from: xc.w0$b */
    public static final class b implements i.c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final /* synthetic */ b f45395q = new b();

        private b() {
        }
    }

    InterfaceC3136d0 E(boolean z10, boolean z11, Function1 function1);

    CancellationException J();

    Object N0(e eVar);

    InterfaceC3166t P(InterfaceC3170v interfaceC3170v);

    InterfaceC3136d0 S(Function1 function1);

    boolean b();

    p294uc.i e();

    void j(CancellationException cancellationException);

    boolean o();

    boolean start();
}
