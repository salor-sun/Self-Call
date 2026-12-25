package p281u;

import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import p198o0.AbstractC2704l;
import p198o0.InterfaceC2702j;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f43304a = ViewConfiguration.getTapTimeout();

    public static final long a() {
        return f43304a;
    }

    public static final boolean b(InterfaceC2702j interfaceC2702j) {
        return c(AbstractC2704l.a(interfaceC2702j));
    }

    private static final boolean c(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }
}
