package androidx.compose.ui.layout;

import Na.O;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public interface j extends p170m0.h {

    public static final class a {
    }

    static /* synthetic */ p170m0.t G(j jVar, int i10, int i11, Map map, Function1 function1, Function1 function2, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i12 & 4) != 0) {
            map = O.i();
        }
        Map map2 = map;
        if ((i12 & 8) != 0) {
            function1 = null;
        }
        return jVar.V0(i10, i11, map2, function1, function2);
    }

    static /* synthetic */ p170m0.t k0(j jVar, int i10, int i11, Map map, Function1 function1, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i12 & 4) != 0) {
            map = O.i();
        }
        return jVar.z0(i10, i11, map, function1);
    }

    p170m0.t V0(int i10, int i11, Map map, Function1 function1, Function1 function2);

    default p170m0.t z0(int i10, int i11, Map map, Function1 function1) {
        return V0(i10, i11, map, null, function1);
    }
}
