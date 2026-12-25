package p126ic;

import p251rb.InterfaceC2939m;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public interface q0 {

    public static final class a {
        public static /* synthetic */ r0 a(q0 q0Var, h hVar, v0 v0Var, InterfaceC2939m interfaceC2939m, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i10 & 2) != 0) {
                v0Var = null;
            }
            if ((i10 & 4) != 0) {
                interfaceC2939m = null;
            }
            return q0Var.a(hVar, v0Var, interfaceC2939m);
        }
    }

    r0 a(h hVar, v0 v0Var, InterfaceC2939m interfaceC2939m);
}
