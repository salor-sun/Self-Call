package p001a0;

import android.graphics.Canvas;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Canvas f19704a = new Canvas();

    public static final S a(Canvas canvas) {
        D d10 = new D();
        d10.p(canvas);
        return d10;
    }

    public static final Canvas c(S s10) {
        n.e(s10, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((D) s10).o();
    }
}
