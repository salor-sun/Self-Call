package com.facebook.react;

import android.view.KeyEvent;
import android.view.View;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2131v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f30352c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f30353d = Na.O.l(Ma.v.a(23, "select"), Ma.v.a(66, "select"), Ma.v.a(62, "select"), Ma.v.a(85, "playPause"), Ma.v.a(89, "rewind"), Ma.v.a(90, "fastForward"), Ma.v.a(86, "stop"), Ma.v.a(87, "next"), Ma.v.a(88, "previous"), Ma.v.a(19, "up"), Ma.v.a(22, "right"), Ma.v.a(20, "down"), Ma.v.a(21, "left"), Ma.v.a(165, "info"), Ma.v.a(82, "menu"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z f30354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30355b;

    /* JADX INFO: renamed from: com.facebook.react.v$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2131v(Z z10) {
        p026bb.n.g(z10, "reactRootView");
        this.f30354a = z10;
        this.f30355b = -1;
    }

    private final void b(String str, int i10, int i11) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("eventType", str);
        writableNativeMap.putInt("eventKeyAction", i11);
        if (i10 != -1) {
            writableNativeMap.putInt("tag", i10);
        }
        this.f30354a.r("onHWKeyEvent", writableNativeMap);
    }

    static /* synthetic */ void c(C2131v c2131v, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = -1;
        }
        c2131v.b(str, i10, i11);
    }

    public final void a() {
        C2131v c2131v;
        int i10 = this.f30355b;
        if (i10 != -1) {
            c2131v = this;
            c(c2131v, "blur", i10, 0, 4, null);
        } else {
            c2131v = this;
        }
        c2131v.f30355b = -1;
    }

    public final void d(KeyEvent keyEvent) {
        p026bb.n.g(keyEvent, "ev");
        int keyCode = keyEvent.getKeyCode();
        int action = keyEvent.getAction();
        if (action == 1 || action == 0) {
            Map map = f30353d;
            if (map.containsKey(Integer.valueOf(keyCode))) {
                b((String) map.get(Integer.valueOf(keyCode)), this.f30355b, action);
            }
        }
    }

    public final void e(View view) {
        C2131v c2131v;
        p026bb.n.g(view, "newFocusedView");
        if (this.f30355b == view.getId()) {
            return;
        }
        int i10 = this.f30355b;
        if (i10 != -1) {
            c2131v = this;
            c(c2131v, "blur", i10, 0, 4, null);
        } else {
            c2131v = this;
        }
        c2131v.f30355b = view.getId();
        c(c2131v, "focus", view.getId(), 0, 4, null);
    }
}
