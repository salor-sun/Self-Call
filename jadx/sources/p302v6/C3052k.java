package p302v6;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: v6.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3052k extends AbstractC2092c {
    public C3052k(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "presentationStyle":
                ((l) this.f30170a).setPresentationStyle(view, (String) obj);
                break;
            case "supportedOrientations":
                ((l) this.f30170a).setSupportedOrientations(view, (ReadableArray) obj);
                break;
            case "transparent":
                ((l) this.f30170a).setTransparent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "identifier":
                ((l) this.f30170a).setIdentifier(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "statusBarTranslucent":
                ((l) this.f30170a).setStatusBarTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowSwipeDismissal":
                ((l) this.f30170a).setAllowSwipeDismissal(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "animated":
                ((l) this.f30170a).setAnimated(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "visible":
                ((l) this.f30170a).setVisible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "navigationBarTranslucent":
                ((l) this.f30170a).setNavigationBarTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "hardwareAccelerated":
                ((l) this.f30170a).setHardwareAccelerated(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "animationType":
                ((l) this.f30170a).setAnimationType(view, (String) obj);
                break;
            default:
                super.a(view, str, obj);
                break;
        }
    }
}
