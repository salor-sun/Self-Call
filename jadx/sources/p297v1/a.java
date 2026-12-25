package p297v1;

import androidx.fragment.app.i;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f44532r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i iVar, String str) {
        super(iVar, "Attempting to reuse fragment " + iVar + " with previous ID " + str);
        n.g(iVar, "fragment");
        n.g(str, "previousFragmentId");
        this.f44532r = str;
    }
}
