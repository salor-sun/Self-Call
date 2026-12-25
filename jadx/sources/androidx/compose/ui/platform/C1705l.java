package androidx.compose.ui.platform;

import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;

/* JADX INFO: renamed from: androidx.compose.ui.platform.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1705l implements InterfaceC1710n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClipboardManager f22433a;

    public C1705l(ClipboardManager clipboardManager) {
        this.f22433a = clipboardManager;
    }

    public boolean a() {
        ClipDescription primaryClipDescription = this.f22433a.getPrimaryClipDescription();
        if (primaryClipDescription != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1705l(Context context) {
        Object systemService = context.getSystemService("clipboard");
        p026bb.n.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this((ClipboardManager) systemService);
    }
}
