package com.facebook.react.devsupport;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import com.facebook.react.bridge.DefaultJSExceptionHandler;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: loaded from: classes.dex */
public class t0 implements M5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSExceptionHandler f29549a = new DefaultJSExceptionHandler();

    @Override // M5.e
    public boolean A() {
        return false;
    }

    @Override // M5.e
    public void B() {
    }

    @Override // M5.e
    public void C(ReactContext reactContext) {
        p026bb.n.g(reactContext, "reactContext");
    }

    @Override // M5.e
    public void D() {
    }

    @Override // M5.e
    public void E(String str, M5.d dVar) {
        p026bb.n.g(str, "optionName");
        p026bb.n.g(dVar, "optionHandler");
    }

    @Override // M5.e
    public Activity a() {
        return null;
    }

    @Override // M5.e
    public View b(String str) {
        p026bb.n.g(str, "appKey");
        return null;
    }

    @Override // M5.e
    public void c(boolean z10) {
    }

    @Override // M5.e
    public E5.h d(String str) {
        p026bb.n.g(str, "moduleName");
        return null;
    }

    @Override // M5.e
    public void e(View view) {
    }

    @Override // M5.e
    public void f() {
    }

    @Override // M5.e
    public void g() {
    }

    @Override // M5.e
    public void h(String str, M5.e.a aVar) {
        p026bb.n.g(str, "message");
        p026bb.n.g(aVar, "listener");
    }

    @Override // com.facebook.react.bridge.JSExceptionHandler
    public void handleException(Exception exc) {
        p026bb.n.g(exc, "e");
        this.f29549a.handleException(exc);
    }

    @Override // M5.e
    public ReactContext i() {
        return null;
    }

    @Override // M5.e
    public void j(boolean z10) {
    }

    @Override // M5.e
    public String k() {
        return null;
    }

    @Override // M5.e
    public String l() {
        return null;
    }

    @Override // M5.e
    public void m() {
    }

    @Override // M5.e
    public boolean n() {
        return false;
    }

    @Override // M5.e
    public void o() {
    }

    @Override // M5.e
    public Pair p(Pair pair) {
        p026bb.n.g(pair, "errorInfo");
        return pair;
    }

    @Override // M5.e
    public void q(boolean z10) {
    }

    @Override // M5.e
    public M5.f r() {
        return null;
    }

    @Override // M5.e
    public String s() {
        return null;
    }

    @Override // M5.e
    public M5.i t() {
        return null;
    }

    @Override // M5.e
    public void u() {
    }

    @Override // M5.e
    public M5.j[] v() {
        return null;
    }

    @Override // M5.e
    public void w(ReactContext reactContext) {
        p026bb.n.g(reactContext, "reactContext");
    }

    @Override // M5.e
    public void x() {
    }

    @Override // M5.e
    public void y(M5.g gVar) {
        p026bb.n.g(gVar, "callback");
        gVar.a(false);
    }

    @Override // M5.e
    public p007a6.a z() {
        return null;
    }
}
