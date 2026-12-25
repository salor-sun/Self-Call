package O7;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeInterpolator f12264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final View f12265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f12266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f12267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f12268e;

    public a(View view) {
        this.f12265b = view;
        Context context = view.getContext();
        this.f12264a = d.g(context, B7.a.f1308U, p101h1.a.a(0.0f, 0.0f, 0.0f, 1.0f));
        this.f12266c = d.f(context, B7.a.f1299L, 300);
        this.f12267d = d.f(context, B7.a.f1302O, 150);
        this.f12268e = d.f(context, B7.a.f1301N, 100);
    }
}
