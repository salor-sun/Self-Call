package com.th3rdwave.safeareacontext;

import Ma.v;
import Na.O;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {
    public static final Map a(a aVar) {
        p026bb.n.g(aVar, "insets");
        return O.l(v.a("top", Float.valueOf(J.g(aVar.d()))), v.a("right", Float.valueOf(J.g(aVar.c()))), v.a("bottom", Float.valueOf(J.g(aVar.a()))), v.a("left", Float.valueOf(J.g(aVar.b()))));
    }

    public static final WritableMap b(a aVar) {
        p026bb.n.g(aVar, "insets");
        WritableMap writableMapCreateMap = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putDouble("top", J.g(aVar.d()));
        writableMapCreateMap.putDouble("right", J.g(aVar.c()));
        writableMapCreateMap.putDouble("bottom", J.g(aVar.a()));
        writableMapCreateMap.putDouble("left", J.g(aVar.b()));
        return writableMapCreateMap;
    }

    public static final Map c(c cVar) {
        p026bb.n.g(cVar, "rect");
        return O.l(v.a("x", Float.valueOf(J.g(cVar.c()))), v.a("y", Float.valueOf(J.g(cVar.d()))), v.a(Snapshot.WIDTH, Float.valueOf(J.g(cVar.b()))), v.a(Snapshot.HEIGHT, Float.valueOf(J.g(cVar.a()))));
    }

    public static final WritableMap d(c cVar) {
        p026bb.n.g(cVar, "rect");
        WritableMap writableMapCreateMap = Arguments.createMap();
        p026bb.n.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putDouble("x", J.g(cVar.c()));
        writableMapCreateMap.putDouble("y", J.g(cVar.d()));
        writableMapCreateMap.putDouble(Snapshot.WIDTH, J.g(cVar.b()));
        writableMapCreateMap.putDouble(Snapshot.HEIGHT, J.g(cVar.a()));
        return writableMapCreateMap;
    }
}
