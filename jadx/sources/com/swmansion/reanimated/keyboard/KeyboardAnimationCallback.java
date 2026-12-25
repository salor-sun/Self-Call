package com.swmansion.reanimated.keyboard;

import androidx.core.view.C1765p0;
import androidx.core.view.D0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class KeyboardAnimationCallback extends C1765p0.b {
    private static final int CONTENT_TYPE_MASK = D0.n.c();
    private final boolean mIsNavigationBarTranslucent;
    private final Keyboard mKeyboard;
    private final NotifyAboutKeyboardChangeFunction mNotifyAboutKeyboardChange;

    public KeyboardAnimationCallback(Keyboard keyboard, NotifyAboutKeyboardChangeFunction notifyAboutKeyboardChangeFunction, boolean z10) {
        super(1);
        this.mNotifyAboutKeyboardChange = notifyAboutKeyboardChangeFunction;
        this.mIsNavigationBarTranslucent = z10;
        this.mKeyboard = keyboard;
    }

    private static boolean isKeyboardAnimation(C1765p0 c1765p0) {
        return (c1765p0.d() & CONTENT_TYPE_MASK) != 0;
    }

    @Override // androidx.core.view.C1765p0.b
    public void onEnd(C1765p0 c1765p0) {
        if (isKeyboardAnimation(c1765p0)) {
            this.mKeyboard.onAnimationEnd();
            this.mNotifyAboutKeyboardChange.call();
        }
    }

    @Override // androidx.core.view.C1765p0.b
    public D0 onProgress(D0 d10, List<C1765p0> list) {
        Iterator<C1765p0> it = list.iterator();
        while (it.hasNext()) {
            if (isKeyboardAnimation(it.next())) {
                this.mKeyboard.updateHeight(d10, this.mIsNavigationBarTranslucent);
                this.mNotifyAboutKeyboardChange.call();
                break;
            }
        }
        return d10;
    }

    @Override // androidx.core.view.C1765p0.b
    public C1765p0.a onStart(C1765p0 c1765p0, C1765p0.a aVar) {
        if (!isKeyboardAnimation(c1765p0)) {
            return aVar;
        }
        this.mKeyboard.onAnimationStart();
        this.mNotifyAboutKeyboardChange.call();
        return super.onStart(c1765p0, aVar);
    }
}
