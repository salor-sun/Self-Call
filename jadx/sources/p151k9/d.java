package p151k9;

import android.app.Application;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p012ab.a;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SharedPreferences f38556b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f38555a = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f38557c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SharedPreferences.OnSharedPreferenceChangeListener f38558d = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: k9.c
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            d.c(sharedPreferences, str);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f38559e = 8;

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(SharedPreferences sharedPreferences, String str) {
        Iterator it = f38557c.iterator();
        while (it.hasNext()) {
            ((a) it.next()).invoke();
        }
    }

    public final void b(Application application) {
        n.g(application, "application");
        SharedPreferences sharedPreferences = application.getSharedPreferences("expo.modules.devmenu.sharedpreferences", 0);
        f38556b = sharedPreferences;
        if (sharedPreferences == null) {
            n.t("sharedPreferences");
            sharedPreferences = null;
        }
        sharedPreferences.registerOnSharedPreferenceChangeListener(f38558d);
    }
}
