package p027bc;

import Qb.f;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import p251rb.InterfaceC2934h;
import p363zb.b;

/* JADX INFO: loaded from: classes2.dex */
public interface n {

    public static final class a {
        public static /* synthetic */ Collection a(n nVar, d dVar, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            }
            if ((i10 & 1) != 0) {
                dVar = d.f27378o;
            }
            if ((i10 & 2) != 0) {
                function1 = k.f27404a.c();
            }
            return nVar.e(dVar, function1);
        }
    }

    Collection e(d dVar, Function1 function1);

    InterfaceC2934h f(f fVar, b bVar);
}
