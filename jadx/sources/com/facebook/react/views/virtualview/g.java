package com.facebook.react.views.virtualview;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends p218p6.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f30988i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f30989j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ReadableMap f30990k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ReadableMap f30991l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i10, int i11, f fVar, Rect rect, Rect rect2, boolean z10) {
        super(i10, i11);
        n.g(fVar, "mode");
        n.g(rect, "targetRect");
        n.g(rect2, "thresholdRect");
        this.f30988i = fVar;
        this.f30989j = z10;
        this.f30990k = h.b(rect);
        this.f30991l = h.b(rect2);
    }

    @Override // p218p6.d
    public String b() {
        return "modeChange";
    }

    @Override // p218p6.d
    protected boolean h() {
        return this.f30989j;
    }

    @Override // p218p6.d
    public WritableMap l() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        n.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putInt("mode", this.f30988i.f());
        writableMapCreateMap.putMap("targetRect", this.f30990k);
        writableMapCreateMap.putMap("thresholdRect", this.f30991l);
        return writableMapCreateMap;
    }
}
