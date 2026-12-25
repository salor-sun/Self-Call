package p302v6;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class z extends AbstractC2092c {
    public z(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1822687399:
                if (str.equals("translucent")) {
                    b10 = 0;
                }
                break;
            case -1799367701:
                if (str.equals("titleColor")) {
                    b10 = 1;
                }
                break;
            case -1795707688:
                if (str.equals("blurEffect")) {
                    b10 = 2;
                }
                break;
            case -1774658170:
                if (str.equals("largeTitleColor")) {
                    b10 = 3;
                }
                break;
            case -1715368693:
                if (str.equals("titleFontFamily")) {
                    b10 = 4;
                }
                break;
            case -1503810304:
                if (str.equals("disableBackButtonMenu")) {
                    b10 = 5;
                }
                break;
            case -1225100257:
                if (str.equals("titleFontWeight")) {
                    b10 = 6;
                }
                break;
            case -1217487446:
                if (str.equals("hidden")) {
                    b10 = 7;
                }
                break;
            case -1094575123:
                if (str.equals("largeTitleFontSize")) {
                    b10 = 8;
                }
                break;
            case -1093089076:
                if (str.equals("backButtonDisplayMode")) {
                    b10 = 9;
                }
                break;
            case -1063138943:
                if (str.equals("backTitleVisible")) {
                    b10 = 10;
                }
                break;
            case -962590849:
                if (str.equals("direction")) {
                    b10 = 11;
                }
                break;
            case -389245640:
                if (str.equals("largeTitleBackgroundColor")) {
                    b10 = 12;
                }
                break;
            case -140063148:
                if (str.equals("backButtonInCustomView")) {
                    b10 = 13;
                }
                break;
            case 347216:
                if (str.equals("largeTitleFontFamily")) {
                    b10 = 14;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b10 = 15;
                }
                break;
            case 110371416:
                if (str.equals("title")) {
                    b10 = 16;
                }
                break;
            case 183888321:
                if (str.equals("backTitleFontSize")) {
                    b10 = 17;
                }
                break;
            case 243070244:
                if (str.equals("backTitleFontFamily")) {
                    b10 = 18;
                }
                break;
            case 339462402:
                if (str.equals("hideShadow")) {
                    b10 = 19;
                }
                break;
            case 490615652:
                if (str.equals("largeTitleFontWeight")) {
                    b10 = 20;
                }
                break;
            case 1038753243:
                if (str.equals("hideBackButton")) {
                    b10 = 21;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    b10 = 22;
                }
                break;
            case 1324688817:
                if (str.equals("backTitle")) {
                    b10 = 23;
                }
                break;
            case 1518161768:
                if (str.equals("titleFontSize")) {
                    b10 = 24;
                }
                break;
            case 1564506303:
                if (str.equals("largeTitleHideShadow")) {
                    b10 = 25;
                }
                break;
            case 2029798365:
                if (str.equals("largeTitle")) {
                    b10 = 26;
                }
                break;
            case 2099541337:
                if (str.equals("topInsetEnabled")) {
                    b10 = 27;
                }
                break;
        }
        switch (b10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                ((A) this.f30170a).setTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 1:
                ((A) this.f30170a).setTitleColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 2:
                ((A) this.f30170a).setBlurEffect(view, (String) obj);
                break;
            case 3:
                ((A) this.f30170a).setLargeTitleColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                ((A) this.f30170a).setTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((A) this.f30170a).setDisableBackButtonMenu(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 6:
                ((A) this.f30170a).setTitleFontWeight(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((A) this.f30170a).setHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 8:
                ((A) this.f30170a).setLargeTitleFontSize(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 9:
                ((A) this.f30170a).setBackButtonDisplayMode(view, (String) obj);
                break;
            case 10:
                ((A) this.f30170a).setBackTitleVisible(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 11:
                ((A) this.f30170a).setDirection(view, (String) obj);
                break;
            case 12:
                ((A) this.f30170a).setLargeTitleBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 13:
                ((A) this.f30170a).setBackButtonInCustomView(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 14:
                ((A) this.f30170a).setLargeTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((A) this.f30170a).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((A) this.f30170a).setTitle(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((A) this.f30170a).setBackTitleFontSize(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 18:
                ((A) this.f30170a).setBackTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 19:
                ((A) this.f30170a).setHideShadow(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 20:
                ((A) this.f30170a).setLargeTitleFontWeight(view, obj != null ? (String) obj : null);
                break;
            case 21:
                ((A) this.f30170a).setHideBackButton(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 22:
                ((A) this.f30170a).setBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 23:
                ((A) this.f30170a).setBackTitle(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((A) this.f30170a).setTitleFontSize(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 25:
                ((A) this.f30170a).setLargeTitleHideShadow(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 26:
                ((A) this.f30170a).setLargeTitle(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 27:
                ((A) this.f30170a).setTopInsetEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.a(view, str, obj);
                break;
        }
    }
}
