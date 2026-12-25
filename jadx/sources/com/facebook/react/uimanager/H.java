package com.facebook.react.uimanager;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends C2125u {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final a f29966r = new a(null);

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        G5.b.a("NoSuchNativeViewException", G5.a.ERROR);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(String str) {
        super(str);
        p026bb.n.g(str, "detailMessage");
    }
}
