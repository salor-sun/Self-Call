package p231q5;

import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {
    @Override // com.facebook.imagepipeline.producers.h0
    public void b(String str, String str2) {
        n.g(str, "requestId");
        n.g(str2, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public boolean c(String str) {
        n.g(str, "requestId");
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void d(String str, String str2, Map map) {
        n.g(str, "requestId");
        n.g(str2, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void f(String str, String str2, Throwable th, Map map) {
        n.g(str, "requestId");
        n.g(str2, "producerName");
        n.g(th, "t");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void h(String str, String str2, Map map) {
        n.g(str, "requestId");
        n.g(str2, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void i(String str, String str2, boolean z10) {
        n.g(str, "requestId");
        n.g(str2, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void j(String str, String str2, String str3) {
        n.g(str, "requestId");
        n.g(str2, "producerName");
        n.g(str3, "eventName");
    }
}
