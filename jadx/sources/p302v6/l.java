package p302v6;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.M0;

/* JADX INFO: loaded from: classes2.dex */
public interface l extends M0 {
    void setAllowSwipeDismissal(View view, boolean z10);

    void setAnimated(View view, boolean z10);

    void setAnimationType(View view, String str);

    void setHardwareAccelerated(View view, boolean z10);

    void setIdentifier(View view, int i10);

    void setNavigationBarTranslucent(View view, boolean z10);

    void setPresentationStyle(View view, String str);

    void setStatusBarTranslucent(View view, boolean z10);

    void setSupportedOrientations(View view, ReadableArray readableArray);

    void setTransparent(View view, boolean z10);

    void setVisible(View view, boolean z10);
}
