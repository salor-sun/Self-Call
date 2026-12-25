package com.facebook.react.views.textinput;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.InterfaceC2111l0;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: loaded from: classes2.dex */
public final class H implements TextWatcher {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2141j f30834q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final EventDispatcher f30835r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f30836s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f30837t;

    public H(ReactContext reactContext, C2141j c2141j) {
        p026bb.n.g(reactContext, "reactContext");
        p026bb.n.g(c2141j, "editText");
        this.f30834q = c2141j;
        this.f30835r = C2121q0.c(reactContext, c2141j.getId());
        this.f30836s = C2121q0.e(reactContext);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        p026bb.n.g(editable, "s");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        p026bb.n.g(charSequence, "s");
        this.f30837t = charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        p026bb.n.g(charSequence, "s");
        if (this.f30834q.getDisableTextDiffing$ReactAndroid_release()) {
            return;
        }
        if (i12 == 0 && i11 == 0) {
            return;
        }
        String strSubstring = charSequence.toString().substring(i10, i10 + i12);
        p026bb.n.f(strSubstring, "substring(...)");
        String str = this.f30837t;
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String strSubstring2 = str.substring(i10, i10 + i11);
        p026bb.n.f(strSubstring2, "substring(...)");
        if (i12 == i11 && p026bb.n.c(strSubstring, strSubstring2)) {
            return;
        }
        InterfaceC2111l0 stateWrapper = this.f30834q.getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putInt("mostRecentEventCount", this.f30834q.B());
            writableNativeMap.putInt("opaqueCacheId", this.f30834q.getId());
            stateWrapper.updateState(writableNativeMap);
        }
        EventDispatcher eventDispatcher = this.f30835r;
        if (eventDispatcher != null) {
            eventDispatcher.d(new C2143l(this.f30836s, this.f30834q.getId(), charSequence.toString(), this.f30834q.B()));
        }
    }
}
