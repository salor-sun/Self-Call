package androidx.compose.ui.platform;

import G.C0831j1;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f22430a = a.f22431a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f22431a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final k1 f22432b = new k1() { // from class: androidx.compose.ui.platform.j1
            @Override // androidx.compose.ui.platform.k1
            public final C0831j1 a(View view) {
                return k1.a.b(view);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C0831j1 b(View view) {
            return m1.c(view, null, null, 3, null);
        }

        public final k1 c() {
            return f22432b;
        }
    }

    C0831j1 a(View view);
}
