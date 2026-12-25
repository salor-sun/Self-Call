package p302v6;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class E extends AbstractC2092c {
    public E(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1619312835:
                if (str.equals("hideNavigationBar")) {
                    b10 = 0;
                }
                break;
            case -1465798051:
                if (str.equals("headerIconColor")) {
                    b10 = 1;
                }
                break;
            case -1339545093:
                if (str.equals("autoCapitalize")) {
                    b10 = 2;
                }
                break;
            case -1063571914:
                if (str.equals("textColor")) {
                    b10 = 3;
                }
                break;
            case -336520619:
                if (str.equals("barTintColor")) {
                    b10 = 4;
                }
                break;
            case -256845969:
                if (str.equals("hintTextColor")) {
                    b10 = 5;
                }
                break;
            case -186579527:
                if (str.equals("hideWhenScrolling")) {
                    b10 = 6;
                }
                break;
            case -146361959:
                if (str.equals("cancelButtonText")) {
                    b10 = 7;
                }
                break;
            case -109380883:
                if (str.equals("disableBackButtonOverride")) {
                    b10 = 8;
                }
                break;
            case -39414888:
                if (str.equals("shouldShowHintSearchIcon")) {
                    b10 = 9;
                }
                break;
            case 598246771:
                if (str.equals("placeholder")) {
                    b10 = 10;
                }
                break;
            case 1327599912:
                if (str.equals("tintColor")) {
                    b10 = 11;
                }
                break;
            case 1399891586:
                if (str.equals("allowToolbarIntegration")) {
                    b10 = 12;
                }
                break;
            case 1584806451:
                if (str.equals("obscureBackground")) {
                    b10 = 13;
                }
                break;
            case 1706976804:
                if (str.equals("inputType")) {
                    b10 = 14;
                }
                break;
            case 1792938725:
                if (str.equals("placement")) {
                    b10 = 15;
                }
                break;
        }
        switch (b10) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                ((F) this.f30170a).setHideNavigationBar(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 1:
                ((F) this.f30170a).setHeaderIconColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 2:
                ((F) this.f30170a).setAutoCapitalize(view, (String) obj);
                break;
            case 3:
                ((F) this.f30170a).setTextColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                ((F) this.f30170a).setBarTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 5:
                ((F) this.f30170a).setHintTextColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 6:
                ((F) this.f30170a).setHideWhenScrolling(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 7:
                ((F) this.f30170a).setCancelButtonText(view, obj != null ? (String) obj : null);
                break;
            case 8:
                ((F) this.f30170a).setDisableBackButtonOverride(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 9:
                ((F) this.f30170a).setShouldShowHintSearchIcon(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 10:
                ((F) this.f30170a).setPlaceholder(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((F) this.f30170a).setTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 12:
                ((F) this.f30170a).setAllowToolbarIntegration(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 13:
                ((F) this.f30170a).setObscureBackground(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 14:
                ((F) this.f30170a).setInputType(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((F) this.f30170a).setPlacement(view, (String) obj);
                break;
            default:
                super.a(view, str, obj);
                break;
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void b(View view, String str, ReadableArray readableArray) {
        str.getClass();
        switch (str) {
            case "cancelSearch":
                ((F) this.f30170a).cancelSearch(view);
                break;
            case "clearText":
                ((F) this.f30170a).clearText(view);
                break;
            case "toggleCancelButton":
                ((F) this.f30170a).toggleCancelButton(view, readableArray.getBoolean(0));
                break;
            case "blur":
                ((F) this.f30170a).blur(view);
                break;
            case "focus":
                ((F) this.f30170a).focus(view);
                break;
            case "setText":
                ((F) this.f30170a).setText(view, readableArray.getString(0));
                break;
        }
    }
}
