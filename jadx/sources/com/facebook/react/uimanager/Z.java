package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadableMap f30167a;

    public Z(ReadableMap readableMap) {
        p026bb.n.g(readableMap, "props");
        this.f30167a = readableMap;
    }

    public final boolean a(String str, boolean z10) {
        p026bb.n.g(str, "name");
        return this.f30167a.isNull(str) ? z10 : this.f30167a.getBoolean(str);
    }

    public final String b(String str) {
        p026bb.n.g(str, "name");
        return this.f30167a.getString(str);
    }

    public final boolean c(String str) {
        p026bb.n.g(str, "name");
        return this.f30167a.hasKey(str);
    }

    public final ReadableMap d() {
        return this.f30167a;
    }

    public String toString() {
        return "{ " + Z.class.getSimpleName() + ": " + this.f30167a + " }";
    }
}
