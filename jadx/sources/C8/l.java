package C8;

import Na.AbstractC1199u;
import android.view.View;
import com.swmansion.rnscreens.C2321s;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static final boolean a(View view) {
        n.g(view, "<this>");
        return view.isLaidOut() || view.getHeight() > 0 || view.getWidth() > 0;
    }

    public static final boolean b(C2321s c2321s) {
        n.g(c2321s, "<this>");
        return c2321s.getStackPresentation() == C2321s.e.FORM_SHEET && c2321s.getSheetDetents().size() == 1 && ((Number) AbstractC1199u.j0(c2321s.getSheetDetents())).doubleValue() == -1.0d;
    }

    public static final boolean c(C2321s c2321s) {
        n.g(c2321s, "<this>");
        return false;
    }

    public static final boolean d(C2321s c2321s) {
        n.g(c2321s, "<this>");
        return c2321s.getStackPresentation() == C2321s.e.FORM_SHEET;
    }
}
