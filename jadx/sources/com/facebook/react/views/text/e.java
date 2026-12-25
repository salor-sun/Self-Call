package com.facebook.react.views.text;

import com.facebook.react.uimanager.Y;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends Y {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f30690y;

    @Override // com.facebook.react.uimanager.Y, com.facebook.react.uimanager.X
    public boolean Q() {
        return true;
    }

    @p162l6.a(name = "text")
    public final void setText(String str) {
        this.f30690y = str;
        y0();
    }

    @Override // com.facebook.react.uimanager.Y
    public String toString() {
        return w() + " [text: " + this.f30690y + "]";
    }

    public final String v1() {
        return this.f30690y;
    }
}
