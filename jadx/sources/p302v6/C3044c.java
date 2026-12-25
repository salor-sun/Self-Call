package p302v6;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: renamed from: v6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3044c extends AbstractC2092c {
    public C3044c(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1001078227:
                if (str.equals(ReactProgressBarViewManager.PROP_PROGRESS)) {
                    b10 = 0;
                }
                break;
            case -877170387:
                if (str.equals("testID")) {
                    b10 = 1;
                }
                break;
            case -676876213:
                if (str.equals(ReactProgressBarViewManager.PROP_ATTR)) {
                    b10 = 2;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b10 = 3;
                }
                break;
            case 633138363:
                if (str.equals(ReactProgressBarViewManager.PROP_INDETERMINATE)) {
                    b10 = 4;
                }
                break;
            case 1118509918:
                if (str.equals(ReactProgressBarViewManager.PROP_ANIMATING)) {
                    b10 = 5;
                }
                break;
            case 1804741442:
                if (str.equals(ReactProgressBarViewManager.PROP_STYLE)) {
                    b10 = 6;
                }
                break;
        }
        switch (b10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                ((InterfaceC3045d) this.f30170a).setProgress(view, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case 1:
                ((InterfaceC3045d) this.f30170a).setTestID(view, obj == null ? "" : (String) obj);
                break;
            case 2:
                ((InterfaceC3045d) this.f30170a).setTypeAttr(view, obj != null ? (String) obj : null);
                break;
            case 3:
                ((InterfaceC3045d) this.f30170a).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                ((InterfaceC3045d) this.f30170a).setIndeterminate(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 5:
                ((InterfaceC3045d) this.f30170a).setAnimating(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 6:
                ((InterfaceC3045d) this.f30170a).setStyleAttr(view, obj != null ? (String) obj : null);
                break;
            default:
                super.a(view, str, obj);
                break;
        }
    }
}
