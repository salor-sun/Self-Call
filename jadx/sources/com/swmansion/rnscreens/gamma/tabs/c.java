package com.swmansion.rnscreens.gamma.tabs;

import com.facebook.react.bridge.ReactContext;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends F8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f33581e = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ReactContext reactContext, int i10) {
        super(reactContext, i10);
        p026bb.n.g(reactContext, "reactContext");
    }

    public final void d() {
        d.b(c(), "onDidAppear");
        a().d(new H8.a(b(), c()));
    }

    public final void e() {
        d.b(c(), "onDidDisappear");
        a().d(new H8.b(b(), c()));
    }

    public final void f() {
        d.b(c(), "onWillAppear");
        a().d(new H8.c(b(), c()));
    }

    public final void g() {
        d.b(c(), "onWillDisappear");
        a().d(new H8.d(b(), c()));
    }
}
