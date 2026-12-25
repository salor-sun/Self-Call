package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class o extends BaseAdapter {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f32337t;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Calendar f32338q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f32339r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f32340s;

    static {
        f32337t = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public o() {
        Calendar calendarM = C.m();
        this.f32338q = calendarM;
        this.f32339r = calendarM.getMaximum(7);
        this.f32340s = calendarM.getFirstDayOfWeek();
    }

    private int b(int i10) {
        int i11 = i10 + this.f32340s;
        int i12 = this.f32339r;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.f32339r) {
            return null;
        }
        return Integer.valueOf(b(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f32339r;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(B7.g.f1511n, viewGroup, false);
        }
        this.f32338q.set(7, b(i10));
        textView.setText(this.f32338q.getDisplayName(7, f32337t, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(B7.i.f1524E), this.f32338q.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public o(int i10) {
        Calendar calendarM = C.m();
        this.f32338q = calendarM;
        this.f32339r = calendarM.getMaximum(7);
        this.f32340s = i10;
    }
}
