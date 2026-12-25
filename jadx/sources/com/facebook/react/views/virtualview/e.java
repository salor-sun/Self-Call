package com.facebook.react.views.virtualview;

import android.graphics.Rect;
import com.facebook.react.uimanager.events.EventDispatcher;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventDispatcher f30981c;

    public e(int i10, int i11, EventDispatcher eventDispatcher) {
        n.g(eventDispatcher, "dispatcher");
        this.f30979a = i10;
        this.f30980b = i11;
        this.f30981c = eventDispatcher;
    }

    @Override // com.facebook.react.views.virtualview.a
    public void a(f fVar, Rect rect, Rect rect2, boolean z10) {
        n.g(fVar, "mode");
        n.g(rect, "targetRect");
        n.g(rect2, "thresholdRect");
        this.f30981c.d(new g(this.f30980b, this.f30979a, fVar, rect, rect2, z10));
    }
}
