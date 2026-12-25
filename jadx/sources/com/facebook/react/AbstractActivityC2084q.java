package com.facebook.react;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;

/* JADX INFO: renamed from: com.facebook.react.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC2084q extends androidx.appcompat.app.c implements Z5.a, Z5.f {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final p028c.v f29836U = new a(true);

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final C2087u f29835T = A0();

    /* JADX INFO: renamed from: com.facebook.react.q$a */
    class a extends p028c.v {
        a(boolean z10) {
            super(z10);
        }

        @Override // p028c.v
        public void d() {
            j(false);
            AbstractActivityC2084q.this.onBackPressed();
            j(true);
        }
    }

    protected AbstractActivityC2084q() {
    }

    protected abstract C2087u A0();

    public C2146y B0() {
        return this.f29835T.getReactDelegate();
    }

    @Override // Z5.a
    public void b() {
        this.f29836U.j(false);
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.j, p028c.j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f29835T.onActivityResult(i10, i11, intent);
    }

    @Override // p028c.j, android.app.Activity
    public void onBackPressed() {
        if (this.f29835T.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.c, p028c.j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f29835T.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.j, p028c.j, U0.j, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f29835T.onCreate(bundle);
        if (p288u6.a.a(this)) {
            n().h(this, this.f29836U);
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.j, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f29835T.onDestroy();
    }

    @Override // androidx.appcompat.app.c, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        return this.f29835T.onKeyDown(i10, keyEvent) || super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i10, KeyEvent keyEvent) {
        return this.f29835T.onKeyLongPress(i10, keyEvent) || super.onKeyLongPress(i10, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        return this.f29835T.onKeyUp(i10, keyEvent) || super.onKeyUp(i10, keyEvent);
    }

    @Override // p028c.j, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (this.f29835T.onNewIntent(intent)) {
            return;
        }
        super.onNewIntent(intent);
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f29835T.onPause();
    }

    @Override // androidx.fragment.app.j, p028c.j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        this.f29835T.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // androidx.fragment.app.j, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f29835T.onResume();
    }

    @Override // p028c.j, android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        this.f29835T.onUserLeaveHint();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        this.f29835T.onWindowFocusChanged(z10);
    }

    @Override // Z5.f
    public void w(String[] strArr, int i10, Z5.g gVar) {
        this.f29835T.requestPermissions(strArr, i10, gVar);
    }
}
