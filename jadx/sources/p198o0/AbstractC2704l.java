package p198o0;

import android.view.View;
import p026bb.n;
import p156l0.a;

/* JADX INFO: renamed from: o0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2704l {
    public static final View a(InterfaceC2702j interfaceC2702j) {
        if (!interfaceC2702j.e0().t1()) {
            a.b("Cannot get View because the Modifier node is not currently attached.");
        }
        Object objB = M.b(AbstractC2703k.l(interfaceC2702j));
        n.e(objB, "null cannot be cast to non-null type android.view.View");
        return (View) objB;
    }
}
