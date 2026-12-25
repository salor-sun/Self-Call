package p302v6;

import android.view.View;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: loaded from: classes2.dex */
public class H extends AbstractC2092c {
    public H(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        str.getClass();
        if (str.equals("name")) {
            ((I) this.f30170a).setName(view, obj == null ? "" : (String) obj);
        } else {
            super.a(view, str, obj);
        }
    }
}
