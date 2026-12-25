package Q9;

import Na.AbstractC1199u;
import android.content.Context;
import java.io.File;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public class a implements H9.a, p067e9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13783a;

    public a(Context context) {
        n.g(context, "context");
        this.f13783a = context;
    }

    @Override // H9.a
    public File a() {
        File cacheDir = this.f13783a.getCacheDir();
        n.f(cacheDir, "getCacheDir(...)");
        return cacheDir;
    }

    @Override // H9.a
    public File b() {
        File filesDir = this.f13783a.getFilesDir();
        n.f(filesDir, "getFilesDir(...)");
        return filesDir;
    }

    @Override // p067e9.d
    public List e() {
        return AbstractC1199u.e(H9.a.class);
    }
}
