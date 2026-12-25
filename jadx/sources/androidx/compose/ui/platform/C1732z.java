package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewStructure;

/* JADX INFO: renamed from: androidx.compose.ui.platform.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1732z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1732z f22649a = new C1732z();

    private C1732z() {
    }

    public final void a(ViewStructure viewStructure, View view) {
        viewStructure.setClassName(view.getAccessibilityClassName().toString());
    }
}
