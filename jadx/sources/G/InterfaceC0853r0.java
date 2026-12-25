package G;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: G.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0853r0 extends Qa.i.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f5978b = b.f5979q;

    /* JADX INFO: renamed from: G.r0$a */
    public static final class a {
        public static Object a(InterfaceC0853r0 interfaceC0853r0, Object obj, Function2 function2) {
            return Qa.i.b.a.a(interfaceC0853r0, obj, function2);
        }

        public static Qa.i.b b(InterfaceC0853r0 interfaceC0853r0, Qa.i.c cVar) {
            return Qa.i.b.a.b(interfaceC0853r0, cVar);
        }

        public static Qa.i c(InterfaceC0853r0 interfaceC0853r0, Qa.i.c cVar) {
            return Qa.i.b.a.c(interfaceC0853r0, cVar);
        }

        public static Qa.i d(InterfaceC0853r0 interfaceC0853r0, Qa.i iVar) {
            return Qa.i.b.a.d(interfaceC0853r0, iVar);
        }
    }

    /* JADX INFO: renamed from: G.r0$b */
    public static final class b implements Qa.i.c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final /* synthetic */ b f5979q = new b();

        private b() {
        }
    }

    @Override // Qa.i.b
    default Qa.i.c getKey() {
        return f5978b;
    }

    Object z(Function1 function1, Qa.e eVar);
}
