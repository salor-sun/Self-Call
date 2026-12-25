package E;

import G.InterfaceC0838m;
import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public abstract class U {
    public static final String a(int i10, InterfaceC0838m interfaceC0838m, int i11) {
        String string;
        interfaceC0838m.B(-845575816);
        interfaceC0838m.R(androidx.compose.ui.platform.N.f());
        Resources resources = ((Context) interfaceC0838m.R(androidx.compose.ui.platform.N.g())).getResources();
        T.a aVar = T.f4028a;
        if (T.f(i10, aVar.d())) {
            string = resources.getString(T.k.f16525f);
            p026bb.n.f(string, "resources.getString(R.string.navigation_menu)");
        } else if (T.f(i10, aVar.a())) {
            string = resources.getString(T.k.f16520a);
            p026bb.n.f(string, "resources.getString(R.string.close_drawer)");
        } else if (T.f(i10, aVar.b())) {
            string = resources.getString(T.k.f16521b);
            p026bb.n.f(string, "resources.getString(R.string.close_sheet)");
        } else if (T.f(i10, aVar.c())) {
            string = resources.getString(T.k.f16522c);
            p026bb.n.f(string, "resources.getString(R.string.default_error_message)");
        } else {
            string = "";
        }
        interfaceC0838m.V();
        return string;
    }
}
