package p218p6;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.uimanager.C2105i0;
import com.facebook.react.uimanager.InterfaceC2103h0;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f41122a = new p();

    private p() {
    }

    public static final void a(View view, MotionEvent motionEvent) {
        n.g(view, "view");
        n.g(motionEvent, "event");
        InterfaceC2103h0 interfaceC2103h0A = C2105i0.a(view);
        if (interfaceC2103h0A != null) {
            interfaceC2103h0A.g(view, motionEvent);
        }
    }

    public static final void b(View view, MotionEvent motionEvent) {
        n.g(view, "view");
        n.g(motionEvent, "event");
        InterfaceC2103h0 interfaceC2103h0A = C2105i0.a(view);
        if (interfaceC2103h0A != null) {
            interfaceC2103h0A.b(view, motionEvent);
        }
    }
}
