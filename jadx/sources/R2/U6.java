package R2;

import G1.AbstractC0879a;
import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class U6 implements T6.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f14771k = G1.Y.G0(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f14772l = G1.Y.G0(1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f14773m = G1.Y.G0(2);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f14774n = G1.Y.G0(3);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f14775o = G1.Y.G0(4);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f14776p = G1.Y.G0(5);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f14777q = G1.Y.G0(6);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f14778r = G1.Y.G0(7);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f14779s = G1.Y.G0(8);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f14780t = G1.Y.G0(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f14784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f14785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f14786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ComponentName f14787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final IBinder f14788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Bundle f14789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final MediaSession.Token f14790j;

    public U6(int i10, int i11, int i12, int i13, String str, r rVar, Bundle bundle, MediaSession.Token token) {
        this(i10, i11, i12, i13, (String) AbstractC0879a.e(str), "", null, rVar.asBinder(), (Bundle) AbstractC0879a.e(bundle), token);
    }

    @Override // R2.T6.a
    public String a() {
        return this.f14785e;
    }

    @Override // R2.T6.a
    public int b() {
        return this.f14781a;
    }

    @Override // R2.T6.a
    public Object c() {
        return this.f14788h;
    }

    @Override // R2.T6.a
    public String d() {
        return this.f14786f;
    }

    @Override // R2.T6.a
    public int e() {
        return this.f14784d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof U6)) {
            return false;
        }
        U6 u10 = (U6) obj;
        return this.f14781a == u10.f14781a && this.f14782b == u10.f14782b && this.f14783c == u10.f14783c && this.f14784d == u10.f14784d && TextUtils.equals(this.f14785e, u10.f14785e) && TextUtils.equals(this.f14786f, u10.f14786f) && Objects.equals(this.f14787g, u10.f14787g) && Objects.equals(this.f14788h, u10.f14788h) && Objects.equals(this.f14790j, u10.f14790j);
    }

    @Override // R2.T6.a
    public Bundle f() {
        Bundle bundle = new Bundle();
        bundle.putInt(f14771k, this.f14781a);
        bundle.putInt(f14772l, this.f14782b);
        bundle.putInt(f14773m, this.f14783c);
        bundle.putString(f14774n, this.f14785e);
        bundle.putString(f14775o, this.f14786f);
        U0.i.b(bundle, f14777q, this.f14788h);
        bundle.putParcelable(f14776p, this.f14787g);
        bundle.putBundle(f14778r, this.f14789i);
        bundle.putInt(f14779s, this.f14784d);
        MediaSession.Token token = this.f14790j;
        if (token != null) {
            bundle.putParcelable(f14780t, token);
        }
        return bundle;
    }

    @Override // R2.T6.a
    public ComponentName g() {
        return this.f14787g;
    }

    @Override // R2.T6.a
    public Bundle getExtras() {
        return new Bundle(this.f14789i);
    }

    @Override // R2.T6.a
    public int getType() {
        return this.f14782b;
    }

    @Override // R2.T6.a
    public boolean h() {
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f14781a), Integer.valueOf(this.f14782b), Integer.valueOf(this.f14783c), Integer.valueOf(this.f14784d), this.f14785e, this.f14786f, this.f14787g, this.f14788h, this.f14790j);
    }

    @Override // R2.T6.a
    public MediaSession.Token i() {
        return this.f14790j;
    }

    public String toString() {
        return "SessionToken {pkg=" + this.f14785e + " type=" + this.f14782b + " libraryVersion=" + this.f14783c + " interfaceVersion=" + this.f14784d + " service=" + this.f14786f + " IMediaSession=" + this.f14788h + " extras=" + this.f14789i + "}";
    }

    private U6(int i10, int i11, int i12, int i13, String str, String str2, ComponentName componentName, IBinder iBinder, Bundle bundle, MediaSession.Token token) {
        this.f14781a = i10;
        this.f14782b = i11;
        this.f14783c = i12;
        this.f14784d = i13;
        this.f14785e = str;
        this.f14786f = str2;
        this.f14787g = componentName;
        this.f14788h = iBinder;
        this.f14789i = bundle;
        this.f14790j = token;
    }
}
