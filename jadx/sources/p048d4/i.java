package p048d4;

import android.net.Uri;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f34259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f34260b;

    public i(String str) {
        this(str, false);
    }

    @Override // p048d4.d
    public String a() {
        return this.f34259a;
    }

    @Override // p048d4.d
    public boolean b(Uri uri) {
        return this.f34259a.contains(uri.toString());
    }

    @Override // p048d4.d
    public boolean c() {
        return this.f34260b;
    }

    @Override // p048d4.d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return this.f34259a.equals(((i) obj).f34259a);
        }
        return false;
    }

    @Override // p048d4.d
    public int hashCode() {
        return this.f34259a.hashCode();
    }

    public String toString() {
        return this.f34259a;
    }

    public i(String str, boolean z10) {
        this.f34259a = (String) k.g(str);
        this.f34260b = z10;
    }
}
