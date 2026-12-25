package p173m3;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: classes.dex */
final class e implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConnectivityManager f39248c;

    public e(ConnectivityManager connectivityManager) {
        this.f39248c = connectivityManager;
    }

    @Override // p173m3.d
    public boolean c() {
        NetworkCapabilities networkCapabilities = this.f39248c.getNetworkCapabilities(this.f39248c.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasCapability(12);
    }
}
