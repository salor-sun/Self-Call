package S1;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements W1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f15798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15799c;

    protected j(String str, List list, boolean z10) {
        this.f15797a = str;
        this.f15798b = Collections.unmodifiableList(list);
        this.f15799c = z10;
    }
}
