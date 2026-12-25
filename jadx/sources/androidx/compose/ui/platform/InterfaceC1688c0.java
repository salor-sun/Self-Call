package androidx.compose.ui.platform;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;

/* JADX INFO: renamed from: androidx.compose.ui.platform.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
interface InterfaceC1688c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f22381a = a.f22382a;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.c0$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f22382a = new a();

        private a() {
        }

        public final InterfaceC1688c0 a() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return C1696g0.f22414b;
            }
            if (i10 >= 29) {
                return C1694f0.f22410b;
            }
            return i10 >= 28 ? C1692e0.f22399b : C1690d0.f22390b;
        }
    }

    Rect a(Activity activity);
}
