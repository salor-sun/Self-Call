package p302v6;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class x extends AbstractC2092c {
    public x(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        byte b10;
        str.getClass();
        switch (str) {
            case "homeIndicatorHidden":
                b10 = 0;
                break;
            case "gestureEnabled":
                b10 = 1;
                break;
            case "hideKeyboardOnSwipe":
                b10 = 2;
                break;
            case "sheetCornerRadius":
                b10 = 3;
                break;
            case "navigationBarHidden":
                b10 = 4;
                break;
            case "statusBarTranslucent":
                b10 = 5;
                break;
            case "stackPresentation":
                b10 = 6;
                break;
            case "activityState":
                b10 = 7;
                break;
            case "statusBarColor":
                b10 = 8;
                break;
            case "statusBarStyle":
                b10 = 9;
                break;
            case "fullScreenSwipeShadowEnabled":
                b10 = 10;
                break;
            case "stackAnimation":
                b10 = 11;
                break;
            case "navigationBarColor":
                b10 = 12;
                break;
            case "screenId":
                b10 = 13;
                break;
            case "sheetInitialDetent":
                b10 = 14;
                break;
            case "sheetAllowedDetents":
                b10 = 15;
                break;
            case "replaceAnimation":
                b10 = 16;
                break;
            case "preventNativeDismiss":
                b10 = 17;
                break;
            case "statusBarHidden":
                b10 = 18;
                break;
            case "fullScreenSwipeEnabled":
                b10 = 19;
                break;
            case "gestureResponseDistance":
                b10 = 20;
                break;
            case "screenOrientation":
                b10 = 21;
                break;
            case "sheetLargestUndimmedDetent":
                b10 = 22;
                break;
            case "transitionDuration":
                b10 = 23;
                break;
            case "swipeDirection":
                b10 = 24;
                break;
            case "customAnimationOnSwipe":
                b10 = 25;
                break;
            case "navigationBarTranslucent":
                b10 = 26;
                break;
            case "sheetElevation":
                b10 = 27;
                break;
            case "sheetGrabberVisible":
                b10 = 28;
                break;
            case "statusBarAnimation":
                b10 = 29;
                break;
            case "nativeBackButtonDismissalEnabled":
                b10 = 30;
                break;
            case "sheetExpandsWhenScrolledToEdge":
                b10 = 31;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                ((y) this.f30170a).setHomeIndicatorHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 1:
                ((y) this.f30170a).setGestureEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 2:
                ((y) this.f30170a).setHideKeyboardOnSwipe(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 3:
                ((y) this.f30170a).setSheetCornerRadius(view, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                ((y) this.f30170a).setNavigationBarHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 5:
                ((y) this.f30170a).setStatusBarTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 6:
                ((y) this.f30170a).setStackPresentation(view, (String) obj);
                break;
            case 7:
                ((y) this.f30170a).setActivityState(view, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case 8:
                ((y) this.f30170a).setStatusBarColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 9:
                ((y) this.f30170a).setStatusBarStyle(view, obj != null ? (String) obj : null);
                break;
            case 10:
                ((y) this.f30170a).setFullScreenSwipeShadowEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 11:
                ((y) this.f30170a).setStackAnimation(view, (String) obj);
                break;
            case 12:
                ((y) this.f30170a).setNavigationBarColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 13:
                ((y) this.f30170a).setScreenId(view, obj == null ? "" : (String) obj);
                break;
            case 14:
                ((y) this.f30170a).setSheetInitialDetent(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 15:
                ((y) this.f30170a).setSheetAllowedDetents(view, (ReadableArray) obj);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((y) this.f30170a).setReplaceAnimation(view, (String) obj);
                break;
            case 17:
                ((y) this.f30170a).setPreventNativeDismiss(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 18:
                ((y) this.f30170a).setStatusBarHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 19:
                ((y) this.f30170a).setFullScreenSwipeEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 20:
                ((y) this.f30170a).setGestureResponseDistance(view, (ReadableMap) obj);
                break;
            case 21:
                ((y) this.f30170a).setScreenOrientation(view, obj != null ? (String) obj : null);
                break;
            case 22:
                ((y) this.f30170a).setSheetLargestUndimmedDetent(view, obj != null ? ((Double) obj).intValue() : -1);
                break;
            case 23:
                ((y) this.f30170a).setTransitionDuration(view, obj == null ? 500 : ((Double) obj).intValue());
                break;
            case 24:
                ((y) this.f30170a).setSwipeDirection(view, (String) obj);
                break;
            case 25:
                ((y) this.f30170a).setCustomAnimationOnSwipe(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 26:
                ((y) this.f30170a).setNavigationBarTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 27:
                ((y) this.f30170a).setSheetElevation(view, obj != null ? ((Double) obj).intValue() : 24);
                break;
            case 28:
                ((y) this.f30170a).setSheetGrabberVisible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 29:
                ((y) this.f30170a).setStatusBarAnimation(view, obj != null ? (String) obj : null);
                break;
            case 30:
                ((y) this.f30170a).setNativeBackButtonDismissalEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 31:
                ((y) this.f30170a).setSheetExpandsWhenScrolledToEdge(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.a(view, str, obj);
                break;
        }
    }
}
