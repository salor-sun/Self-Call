package Ub;

import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public interface j {

    public enum a {
        CONFLICTS_ONLY,
        SUCCESS_ONLY,
        BOTH
    }

    public enum b {
        OVERRIDABLE,
        INCOMPATIBLE,
        UNKNOWN
    }

    b a(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, InterfaceC2931e interfaceC2931e);

    a b();
}
