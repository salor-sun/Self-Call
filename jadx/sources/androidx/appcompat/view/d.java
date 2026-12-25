package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Configuration f20401f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f20403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f20404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f20405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f20406e;

    public d(Context context, int i10) {
        super(context);
        this.f20402a = i10;
    }

    private Resources b() {
        if (this.f20406e == null) {
            Configuration configuration = this.f20405d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && e(configuration))) {
                this.f20406e = super.getResources();
            } else {
                this.f20406e = createConfigurationContext(this.f20405d).getResources();
            }
        }
        return this.f20406e;
    }

    private void d() {
        boolean z10 = this.f20403b == null;
        if (z10) {
            this.f20403b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f20403b.setTo(theme);
            }
        }
        f(this.f20403b, this.f20402a, z10);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f20401f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f20401f = configuration2;
        }
        return configuration.equals(f20401f);
    }

    public void a(Configuration configuration) {
        if (this.f20406e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f20405d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f20405d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f20402a;
    }

    protected void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f20404c == null) {
            this.f20404c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f20404c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f20403b;
        if (theme != null) {
            return theme;
        }
        if (this.f20402a == 0) {
            this.f20402a = p099h.i.f36279d;
        }
        d();
        return this.f20403b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f20402a != i10) {
            this.f20402a = i10;
            d();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f20403b = theme;
    }
}
