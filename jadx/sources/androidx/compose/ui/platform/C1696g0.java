package androidx.compose.ui.platform;

import android.app.Activity;
import android.graphics.Rect;
import android.view.WindowManager;

/* JADX INFO: renamed from: androidx.compose.ui.platform.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1696g0 implements InterfaceC1688c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1696g0 f22414b = new C1696g0();

    private C1696g0() {
    }

    @Override // androidx.compose.ui.platform.InterfaceC1688c0
    public Rect a(Activity activity) {
        return ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
    }
}
