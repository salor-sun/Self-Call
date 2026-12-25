package com.facebook.react.views.virtualview;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ReadableMap b(Rect rect) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        J j10 = J.f29976a;
        writableMapCreateMap.putDouble("x", j10.e(rect.left));
        writableMapCreateMap.putDouble("y", j10.e(rect.top));
        writableMapCreateMap.putDouble(Snapshot.WIDTH, j10.e(rect.width()));
        writableMapCreateMap.putDouble(Snapshot.HEIGHT, j10.e(rect.height()));
        n.f(writableMapCreateMap, "apply(...)");
        return writableMapCreateMap;
    }
}
