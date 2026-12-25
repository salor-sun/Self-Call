package C0;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.O;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final class t implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f2372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f2373b = Ma.j.a(Ma.m.NONE, new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O f2374c;

    static final class a extends p026bb.p implements p012ab.a {
        a() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InputMethodManager invoke() {
            Object systemService = t.this.f2372a.getContext().getSystemService("input_method");
            p026bb.n.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public t(View view) {
        this.f2372a = view;
        this.f2374c = new O(view);
    }

    private final InputMethodManager d() {
        return (InputMethodManager) this.f2373b.getValue();
    }

    @Override // C0.s
    public boolean b() {
        return d().isActive(this.f2372a);
    }

    @Override // C0.s
    public void c(CursorAnchorInfo cursorAnchorInfo) {
        d().updateCursorAnchorInfo(this.f2372a, cursorAnchorInfo);
    }
}
