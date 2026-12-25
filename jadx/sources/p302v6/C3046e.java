package p302v6;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.AbstractC2092c;
import com.facebook.react.uimanager.BaseViewManager;

/* JADX INFO: renamed from: v6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3046e extends AbstractC2092c {
    public C3046e(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void a(View view, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "enabled":
                ((InterfaceC3047f) this.f30170a).setEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "colors":
                ((InterfaceC3047f) this.f30170a).setColors(view, (ReadableArray) obj);
                break;
            case "progressBackgroundColor":
                ((InterfaceC3047f) this.f30170a).setProgressBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "progressViewOffset":
                ((InterfaceC3047f) this.f30170a).setProgressViewOffset(view, obj == null ? 0.0f : ((Double) obj).floatValue());
                break;
            case "refreshing":
                ((InterfaceC3047f) this.f30170a).setRefreshing(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "size":
                ((InterfaceC3047f) this.f30170a).setSize(view, (String) obj);
                break;
            default:
                super.a(view, str, obj);
                break;
        }
    }

    @Override // com.facebook.react.uimanager.AbstractC2092c, com.facebook.react.uimanager.C0
    public void b(View view, String str, ReadableArray readableArray) {
        str.getClass();
        if (str.equals("setNativeRefreshing")) {
            ((InterfaceC3047f) this.f30170a).setNativeRefreshing(view, readableArray.getBoolean(0));
        }
    }
}
