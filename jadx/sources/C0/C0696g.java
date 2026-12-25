package C0;

import android.view.inputmethod.CursorAnchorInfo;
import p001a0.s0;

/* JADX INFO: renamed from: C0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0696g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0696g f2329a = new C0696g();

    private C0696g() {
    }

    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, Z.g gVar) {
        return builder.setEditorBoundsInfo(AbstractC0691b.a().setEditorBounds(s0.c(gVar)).setHandwritingBounds(s0.c(gVar)).build());
    }
}
