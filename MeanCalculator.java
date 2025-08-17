package com.airbnb.lottie.utils;

/* loaded from: classes2.dex */
public class MeanCalculator {

    /* renamed from: n */
    private int f222n;
    private float sum;

    public void add(float f) {
        float f2 = this.sum + f;
        this.sum = f2;
        int i = this.f222n + 1;
        this.f222n = i;
        if (i == Integer.MAX_VALUE) {
            this.sum = f2 / 2.0f;
            this.f222n = i / 2;
        }
    }

    public float getMean() {
        int i = this.f222n;
        if (i == 0) {
            return 0.0f;
        }
        return this.sum / i;
    }
}
