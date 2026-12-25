package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public interface j extends Parcelable {
    static void E(final EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.google.android.material.datepicker.h
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                j.o(editTextArr, view, z10);
            }
        };
        for (EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        final EditText editText2 = editTextArr[0];
        editText2.postDelayed(new Runnable() { // from class: com.google.android.material.datepicker.i
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.material.internal.p.k(editText2, false);
            }
        }, 100L);
    }

    static /* synthetic */ void o(EditText[] editTextArr, View view, boolean z10) {
        for (EditText editText : editTextArr) {
            if (editText.hasFocus()) {
                return;
            }
        }
        com.google.android.material.internal.p.g(view, false);
    }

    Collection B();

    void C(Object obj);

    View F(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, C2292a c2292a, x xVar);

    boolean H();

    Collection I();

    Object L();

    void M(long j10);

    int n();

    String p(Context context);

    int q(Context context);

    String y(Context context);
}
