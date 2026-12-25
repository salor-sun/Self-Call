package p203o5;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class n implements m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f40412q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f40413r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f40414s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p f40415t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map f40416u;

    public n(int i10, int i11, int i12, p pVar, Map map) {
        this.f40412q = i10;
        this.f40413r = i11;
        this.f40414s = i12;
        this.f40415t = pVar;
        this.f40416u = map;
    }

    @Override // p203o5.l, U4.a
    public Map getExtras() {
        return this.f40416u;
    }

    @Override // p203o5.m
    public int getHeight() {
        return this.f40413r;
    }

    @Override // p203o5.m
    public int getWidth() {
        return this.f40412q;
    }
}
