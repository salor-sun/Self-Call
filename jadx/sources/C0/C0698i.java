package C0;

import android.view.inputmethod.CursorAnchorInfo;
import p338y0.N0;

/* JADX INFO: renamed from: C0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0698i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0698i f2330a = new C0698i();

    private C0698i() {
    }

    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, N0 n10, Z.g gVar) {
        int iQ;
        int iQ2;
        if (!gVar.k() && (iQ = n10.q(gVar.h())) <= (iQ2 = n10.q(gVar.c()))) {
            while (true) {
                builder.addVisibleLineBounds(n10.r(iQ), n10.u(iQ), n10.s(iQ), n10.l(iQ));
                if (iQ == iQ2) {
                    break;
                }
                iQ++;
            }
        }
        return builder;
    }
}
