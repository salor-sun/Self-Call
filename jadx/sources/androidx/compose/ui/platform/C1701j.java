package androidx.compose.ui.platform;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.compose.ui.platform.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1701j implements InterfaceC1699i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f22424b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22425c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityManager f22426a;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.j$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1701j(Context context) {
        Object systemService = context.getSystemService("accessibility");
        p026bb.n.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f22426a = (AccessibilityManager) systemService;
    }
}
