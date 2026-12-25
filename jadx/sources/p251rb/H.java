package p251rb;

import Qb.c;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p209ob.i;

/* JADX INFO: loaded from: classes2.dex */
public interface H extends InterfaceC2939m {

    public static final class a {
        public static Object a(H h10, InterfaceC2941o interfaceC2941o, Object obj) {
            n.g(interfaceC2941o, "visitor");
            return interfaceC2941o.a(h10, obj);
        }

        public static InterfaceC2939m b(H h10) {
            return null;
        }
    }

    Object D(G g10);

    List D0();

    V G(c cVar);

    boolean O0(H h10);

    i p();

    Collection t(c cVar, Function1 function1);
}
