package p302v6;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class s extends AbstractC2092c {
    public s(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1770963447:
                if (str.equals("specialEffects")) {
                    b10 = 0;
                }
                break;
            case -1559978286:
                if (str.equals("iconResourceName")) {
                    b10 = 1;
                }
                break;
            case -1439500848:
                if (str.equals("orientation")) {
                    b10 = 2;
                }
                break;
            case -1270820115:
                if (str.equals("isFocused")) {
                    b10 = 3;
                }
                break;
            case -1186468415:
                if (str.equals("overrideScrollViewContentInsetAdjustmentBehavior")) {
                    b10 = 4;
                }
                break;
            case -881409398:
                if (str.equals("tabKey")) {
                    b10 = 5;
                }
                break;
            case -776576227:
                if (str.equals("iconImageSource")) {
                    b10 = 6;
                }
                break;
            case -737911981:
                if (str.equals("iconType")) {
                    b10 = 7;
                }
                break;
            case -569869622:
                if (str.equals("selectedIconSfSymbolName")) {
                    b10 = 8;
                }
                break;
            case -270334418:
                if (str.equals("scrollEdgeAppearance")) {
                    b10 = 9;
                }
                break;
            case 28389121:
                if (str.equals("standardAppearance")) {
                    b10 = 10;
                }
                break;
            case 110371416:
                if (str.equals("title")) {
                    b10 = 11;
                }
                break;
            case 143186447:
                if (str.equals("iconSfSymbolName")) {
                    b10 = 12;
                }
                break;
            case 642560482:
                if (str.equals("systemItem")) {
                    b10 = 13;
                }
                break;
            case 1001537282:
                if (str.equals("selectedIconImageSource")) {
                    b10 = 14;
                }
                break;
            case 1072026510:
                if (str.equals("badgeValue")) {
                    b10 = 15;
                }
                break;
            case 1293147047:
                if (str.equals("iconResource")) {
                    b10 = 16;
                }
                break;
            case 1519110851:
                if (str.equals("tabBarItemBadgeBackgroundColor")) {
                    b10 = 17;
                }
                break;
            case 1595935908:
                if (str.equals("tabBarItemBadgeTextColor")) {
                    b10 = 18;
                }
                break;
        }
        switch (b10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                ((t) this.f30170a).setSpecialEffects(view, (ReadableMap) obj);
                break;
            case 1:
                ((t) this.f30170a).setIconResourceName(view, obj != null ? (String) obj : null);
                break;
            case 2:
                ((t) this.f30170a).setOrientation(view, (String) obj);
                break;
            case 3:
                ((t) this.f30170a).setIsFocused(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                ((t) this.f30170a).setOverrideScrollViewContentInsetAdjustmentBehavior(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 5:
                ((t) this.f30170a).setTabKey(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((t) this.f30170a).setIconImageSource(view, (ReadableMap) obj);
                break;
            case 7:
                ((t) this.f30170a).setIconType(view, (String) obj);
                break;
            case 8:
                ((t) this.f30170a).setSelectedIconSfSymbolName(view, obj != null ? (String) obj : null);
                break;
            case 9:
                ((t) this.f30170a).setScrollEdgeAppearance(view, new DynamicFromObject(obj));
                break;
            case 10:
                ((t) this.f30170a).setStandardAppearance(view, new DynamicFromObject(obj));
                break;
            case 11:
                ((t) this.f30170a).setTitle(view, obj != null ? (String) obj : null);
                break;
            case 12:
                ((t) this.f30170a).setIconSfSymbolName(view, obj != null ? (String) obj : null);
                break;
            case 13:
                ((t) this.f30170a).setSystemItem(view, (String) obj);
                break;
            case 14:
                ((t) this.f30170a).setSelectedIconImageSource(view, (ReadableMap) obj);
                break;
            case 15:
                ((t) this.f30170a).setBadgeValue(view, obj != null ? (String) obj : null);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((t) this.f30170a).setIconResource(view, (ReadableMap) obj);
                break;
            case 17:
                ((t) this.f30170a).setTabBarItemBadgeBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 18:
                ((t) this.f30170a).setTabBarItemBadgeTextColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            default:
                super.a(view, str, obj);
                break;
        }
    }
}
