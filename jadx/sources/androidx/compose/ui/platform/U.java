package androidx.compose.ui.platform;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class U implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22349a;

    public U(Context context) {
        this.f22349a = context;
    }

    @Override // androidx.compose.ui.platform.a1
    public void a(String str) {
        try {
            this.f22349a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e10) {
            throw new IllegalArgumentException("Can't open " + str + '.', e10);
        }
    }
}
