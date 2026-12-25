package com.facebook.react.devsupport;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f29407b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f29408a;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(U u10) {
        u10.f29408a = false;
    }

    public final boolean b(int i10, View view) {
        if (i10 == 46 && !(view instanceof EditText)) {
            if (this.f29408a) {
                this.f29408a = false;
                return true;
            }
            this.f29408a = true;
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facebook.react.devsupport.T
                @Override // java.lang.Runnable
                public final void run() {
                    U.c(this.f29406q);
                }
            }, 200L);
        }
        return false;
    }
}
