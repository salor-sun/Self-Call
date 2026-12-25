package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.layoutReanimation.ReanimatedNativeHierarchyManager;

/* JADX INFO: renamed from: com.facebook.react.uimanager.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2099f0 extends C2119p0 {
    public C2099f0(ReactApplicationContext reactApplicationContext, K0 k10, EventDispatcher eventDispatcher, int i10) {
        super(reactApplicationContext, k10, new v0(reactApplicationContext, new ReanimatedNativeHierarchyManager(k10, reactApplicationContext), i10), eventDispatcher);
    }

    @Override // com.facebook.react.uimanager.C2119p0
    public void u(int i10, ReadableArray readableArray, ReadableArray readableArray2, ReadableArray readableArray3, ReadableArray readableArray4, ReadableArray readableArray5) {
        super.u(i10, readableArray, readableArray2, readableArray3, readableArray4, readableArray5);
    }
}
