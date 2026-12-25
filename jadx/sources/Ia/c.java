package Ia;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.util.Locale;
import p026bb.n;
import p067e9.i;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements i {
    private final String g(Context context) {
        String string = context.getString(a.f7611a);
        n.f(string, "getString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        n.f(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @Override // p067e9.i
    public void a(Activity activity, Bundle bundle) {
        n.g(activity, "activity");
        Ja.c.c(g(activity));
    }
}
