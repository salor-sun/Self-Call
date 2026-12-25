package p302v6;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: v6.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3050i extends AbstractC2092c {
    public C3050i(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        super.a(view, str, obj);
    }

    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void b(View view, String str, ReadableArray readableArray) {
        str.getClass();
        switch (str) {
            case "clearElementsHighlights":
                ((InterfaceC3051j) this.f30170a).clearElementsHighlights(view);
                break;
            case "highlightTraceUpdates":
                ((InterfaceC3051j) this.f30170a).highlightTraceUpdates(view, readableArray.getArray(0));
                break;
            case "highlightElements":
                ((InterfaceC3051j) this.f30170a).highlightElements(view, readableArray.getArray(0));
                break;
        }
    }
}
