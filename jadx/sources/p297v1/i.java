package p297v1;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class i extends g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final androidx.fragment.app.i f44554r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f44555s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.fragment.app.i iVar, androidx.fragment.app.i iVar2, int i10) {
        super(iVar, "Attempting to nest fragment " + iVar + " within the view of parent fragment " + iVar2 + " via container with ID " + i10 + " without using parent's childFragmentManager");
        n.g(iVar, "fragment");
        n.g(iVar2, "expectedParentFragment");
        this.f44554r = iVar2;
        this.f44555s = i10;
    }
}
