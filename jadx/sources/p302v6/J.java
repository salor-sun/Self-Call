package p302v6;

import android.view.View;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: loaded from: classes2.dex */
public class J extends AbstractC2092c {
    public J(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        str.getClass();
        if (str.equals("renderState")) {
            ((K) this.f30170a).setRenderState(view, obj != null ? ((Double) obj).intValue() : 0);
        } else if (str.equals("initialHidden")) {
            ((K) this.f30170a).setInitialHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
        } else {
            super.a(view, str, obj);
        }
    }
}
