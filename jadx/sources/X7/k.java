package X7;

import Y7.t;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
abstract class k extends Y7.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Y7.i f18612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final A7.g f18613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ m f18614d;

    k(m mVar, Y7.i iVar, A7.g gVar) {
        this.f18614d = mVar;
        this.f18612b = iVar;
        this.f18613c = gVar;
    }

    @Override // Y7.h
    public void V1(Bundle bundle) {
        t tVar = this.f18614d.f18617a;
        if (tVar != null) {
            tVar.r(this.f18613c);
        }
        this.f18612b.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
