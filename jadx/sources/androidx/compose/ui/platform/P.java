package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class P implements Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f22311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActionMode f22312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p226q0.a f22313c = new p226q0.a(new a(), null, null, null, null, null, null, 126, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Z0 f22314d = Z0.Hidden;

    static final class a extends p026bb.p implements p012ab.a {
        a() {
            super(0);
        }

        public final void a() {
            P.this.f22312b = null;
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public P(View view) {
        this.f22311a = view;
    }
}
