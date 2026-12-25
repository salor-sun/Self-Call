package androidx.compose.ui.platform;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;
import p114i0.C2505a;

/* JADX INFO: loaded from: classes.dex */
final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I f22266a = new I();

    private I() {
    }

    public final void a(View view, p114i0.x xVar) {
        PointerIcon pointerIconB = b(view.getContext(), xVar);
        if (p026bb.n.c(view.getPointerIcon(), pointerIconB)) {
            return;
        }
        view.setPointerIcon(pointerIconB);
    }

    public final PointerIcon b(Context context, p114i0.x xVar) {
        return xVar instanceof C2505a ? PointerIcon.getSystemIcon(context, ((C2505a) xVar).a()) : PointerIcon.getSystemIcon(context, 1000);
    }
}
