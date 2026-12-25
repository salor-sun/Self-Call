package com.facebook.react.views.swiperefresh;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import p026bb.n;
import p218p6.d;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends d {
    public b(int i10, int i11) {
        super(i10, i11);
    }

    @Override // p218p6.d
    public String b() {
        return "topRefresh";
    }

    @Override // p218p6.d
    protected WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        n.f(writableMapCreateMap, "createMap(...)");
        return writableMapCreateMap;
    }
}
