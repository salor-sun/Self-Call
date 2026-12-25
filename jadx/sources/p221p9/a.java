package p221p9;

import Na.AbstractC1199u;
import android.content.Context;
import java.io.File;
import java.util.List;
import p026bb.n;
import p067e9.d;

/* JADX INFO: loaded from: classes2.dex */
public class a implements H9.a, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f41362a;

    public a(Context context) {
        n.g(context, "context");
        this.f41362a = context;
    }

    @Override // H9.a
    public File a() {
        File cacheDir = this.f41362a.getCacheDir();
        n.f(cacheDir, "getCacheDir(...)");
        return cacheDir;
    }

    @Override // H9.a
    public File b() {
        File filesDir = this.f41362a.getFilesDir();
        n.f(filesDir, "getFilesDir(...)");
        return filesDir;
    }

    @Override // p067e9.d
    public List e() {
        return AbstractC1199u.e(H9.a.class);
    }
}
