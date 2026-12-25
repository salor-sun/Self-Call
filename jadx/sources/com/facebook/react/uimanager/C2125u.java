package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.JSApplicationCausedNativeException;

/* JADX INFO: renamed from: com.facebook.react.uimanager.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2125u extends JSApplicationCausedNativeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f30225q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2125u(String str) {
        super(str);
        p026bb.n.g(str, "msg");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2125u(String str, View view, Throwable th) {
        super(str, th);
        p026bb.n.g(str, "msg");
        p026bb.n.g(th, "cause");
        this.f30225q = view;
    }
}
