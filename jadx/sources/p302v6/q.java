package p302v6;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class q extends AbstractC2092c {
    public q(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1873119606:
                if (str.equals("tabBarTintColor")) {
                    b10 = 0;
                }
                break;
            case -1716883528:
                if (str.equals("tabBarItemLabelVisibilityMode")) {
                    b10 = 1;
                }
                break;
            case -1167805191:
                if (str.equals("tabBarItemIconColor")) {
                    b10 = 2;
                }
                break;
            case -1140765365:
                if (str.equals("tabBarItemActiveIndicatorColor")) {
                    b10 = 3;
                }
                break;
            case -727132909:
                if (str.equals("tabBarItemTitleFontColorActive")) {
                    b10 = 4;
                }
                break;
            case -149697865:
                if (str.equals("tabBarBackgroundColor")) {
                    b10 = 5;
                }
                break;
            case -141083017:
                if (str.equals("tabBarItemTitleFontSize")) {
                    b10 = 6;
                }
                break;
            case -93216851:
                if (str.equals("tabBarItemTitleFontColor")) {
                    b10 = 7;
                }
                break;
            case -78279173:
                if (str.equals("tabBarItemTitleFontStyle")) {
                    b10 = 8;
                }
                break;
            case 144476014:
                if (str.equals("tabBarMinimizeBehavior")) {
                    b10 = 9;
                }
                break;
            case 676974377:
                if (str.equals("tabBarItemActiveIndicatorEnabled")) {
                    b10 = 10;
                }
                break;
            case 697418079:
                if (str.equals("tabBarItemIconColorActive")) {
                    b10 = 11;
                }
                break;
            case 1458977038:
                if (str.equals("controlNavigationStateInJS")) {
                    b10 = 12;
                }
                break;
            case 1478227034:
                if (str.equals("tabBarItemTitleFontFamily")) {
                    b10 = 13;
                }
                break;
            case 1935822306:
                if (str.equals("tabBarItemRippleColor")) {
                    b10 = 14;
                }
                break;
            case 1968495470:
                if (str.equals("tabBarItemTitleFontWeight")) {
                    b10 = 15;
                }
                break;
            case 2018161757:
                if (str.equals("tabBarItemTitleFontSizeActive")) {
                    b10 = 16;
                }
                break;
        }
        switch (b10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                ((r) this.f30170a).setTabBarTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 1:
                ((r) this.f30170a).setTabBarItemLabelVisibilityMode(view, (String) obj);
                break;
            case 2:
                ((r) this.f30170a).setTabBarItemIconColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 3:
                ((r) this.f30170a).setTabBarItemActiveIndicatorColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                ((r) this.f30170a).setTabBarItemTitleFontColorActive(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 5:
                ((r) this.f30170a).setTabBarBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 6:
                ((r) this.f30170a).setTabBarItemTitleFontSize(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 7:
                ((r) this.f30170a).setTabBarItemTitleFontColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 8:
                ((r) this.f30170a).setTabBarItemTitleFontStyle(view, obj != null ? (String) obj : null);
                break;
            case 9:
                ((r) this.f30170a).setTabBarMinimizeBehavior(view, (String) obj);
                break;
            case 10:
                ((r) this.f30170a).setTabBarItemActiveIndicatorEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 11:
                ((r) this.f30170a).setTabBarItemIconColorActive(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 12:
                ((r) this.f30170a).setControlNavigationStateInJS(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 13:
                ((r) this.f30170a).setTabBarItemTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 14:
                ((r) this.f30170a).setTabBarItemRippleColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 15:
                ((r) this.f30170a).setTabBarItemTitleFontWeight(view, obj != null ? (String) obj : null);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((r) this.f30170a).setTabBarItemTitleFontSizeActive(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            default:
                super.a(view, str, obj);
                break;
        }
    }
}
