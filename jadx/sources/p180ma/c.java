package p180ma;

import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39482c;

    public c(String str, String str2, int i10) {
        n.g(str, "id");
        n.g(str2, "title");
        this.f39480a = str;
        this.f39481b = str2;
        this.f39482c = i10;
    }

    public final int a() {
        return this.f39482c;
    }

    public final void b(int i10) {
        this.f39482c = i10;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putString("id", this.f39480a);
        bundle.putString("title", this.f39481b);
        bundle.putParcelable("type", null);
        bundle.putInt("assetCount", this.f39482c);
        return bundle;
    }

    public /* synthetic */ c(String str, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? 0 : i10);
    }
}
