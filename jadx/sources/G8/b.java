package G8;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.i;
import androidx.fragment.app.j;
import androidx.fragment.app.q;
import com.facebook.react.Z;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6400a = new b();

    private b() {
    }

    private final q b(Z z10) {
        boolean z11;
        Context context = z10.getContext();
        while (true) {
            z11 = context instanceof j;
            if (z11 || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!z11) {
            throw new IllegalStateException("[RNScreens] In order to use react-native-screens components your app's activity need to extend ReactActivity");
        }
        j jVar = (j) context;
        if (jVar.h0().t0().isEmpty()) {
            return jVar.h0();
        }
        try {
            return q.f0(z10).G();
        } catch (IllegalStateException unused) {
            return jVar.h0();
        }
    }

    public final q a(ViewGroup viewGroup) {
        boolean z10;
        n.g(viewGroup, "view");
        ViewParent viewParent = viewGroup;
        while (true) {
            z10 = viewParent instanceof Z;
            if (z10 || (viewParent instanceof F8.b) || viewParent.getParent() == null) {
                break;
            }
            ViewParent parent = viewParent.getParent();
            n.f(parent, "getParent(...)");
            viewParent = parent;
        }
        if (!(viewParent instanceof F8.b)) {
            if (z10) {
                return b((Z) viewParent);
            }
            throw new IllegalStateException(("[RNScreens] Expected parent to be a ReactRootView, instead found: " + viewParent.getClass().getName()).toString());
        }
        i associatedFragment = ((F8.b) viewParent).getAssociatedFragment();
        if (associatedFragment != null) {
            return associatedFragment.G();
        }
        throw new IllegalStateException(("[RNScreens] Parent fragment providing view " + viewParent + " returned nullish fragment").toString());
    }
}
