.class public LQ0/h;
.super LQ0/e;
.source "SourceFile"


# instance fields
.field private A0:I

.field private B0:I

.field protected w0:F

.field protected x0:I

.field protected y0:I

.field private z0:LQ0/d;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, LQ0/e;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v0, p0, LQ0/h;->w0:F

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, LQ0/h;->x0:I

    .line 10
    .line 11
    iput v0, p0, LQ0/h;->y0:I

    .line 12
    .line 13
    iget-object v0, p0, LQ0/e;->C:LQ0/d;

    .line 14
    .line 15
    iput-object v0, p0, LQ0/h;->z0:LQ0/d;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput v0, p0, LQ0/h;->A0:I

    .line 19
    .line 20
    iput v0, p0, LQ0/h;->B0:I

    .line 21
    .line 22
    iget-object v1, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 28
    .line 29
    iget-object v2, p0, LQ0/h;->z0:LQ0/d;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, LQ0/e;->J:[LQ0/d;

    .line 35
    .line 36
    array-length v1, v1

    .line 37
    :goto_0
    if-ge v0, v1, :cond_0

    .line 38
    .line 39
    iget-object v2, p0, LQ0/e;->J:[LQ0/d;

    .line 40
    .line 41
    iget-object v3, p0, LQ0/h;->z0:LQ0/d;

    .line 42
    .line 43
    aput-object v3, v2, v0

    .line 44
    .line 45
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-void
.end method


# virtual methods
.method public J0(LP0/d;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LQ0/e;->G()LQ0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, LQ0/h;->z0:LQ0/d;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, LP0/d;->x(Ljava/lang/Object;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget v0, p0, LQ0/h;->A0:I

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LQ0/e;->F0(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v2}, LQ0/e;->G0(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, LQ0/e;->G()LQ0/e;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, LQ0/e;->v()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-virtual {p0, p1}, LQ0/e;->h0(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v2}, LQ0/e;->E0(I)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {p0, v2}, LQ0/e;->F0(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, LQ0/e;->G0(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, LQ0/e;->G()LQ0/e;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, LQ0/e;->P()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0, p1}, LQ0/e;->E0(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v2}, LQ0/e;->h0(I)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public K0()I
    .locals 1

    .line 1
    iget v0, p0, LQ0/h;->A0:I

    .line 2
    .line 3
    return v0
.end method

.method public L0()I
    .locals 1

    .line 1
    iget v0, p0, LQ0/h;->x0:I

    .line 2
    .line 3
    return v0
.end method

.method public M0()I
    .locals 1

    .line 1
    iget v0, p0, LQ0/h;->y0:I

    .line 2
    .line 3
    return v0
.end method

.method public N0()F
    .locals 1

    .line 1
    iget v0, p0, LQ0/h;->w0:F

    .line 2
    .line 3
    return v0
.end method

.method public O0(I)V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-le p1, v0, :cond_0

    .line 3
    .line 4
    const/high16 v1, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v1, p0, LQ0/h;->w0:F

    .line 7
    .line 8
    iput p1, p0, LQ0/h;->x0:I

    .line 9
    .line 10
    iput v0, p0, LQ0/h;->y0:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public P0(I)V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-le p1, v0, :cond_0

    .line 3
    .line 4
    const/high16 v1, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v1, p0, LQ0/h;->w0:F

    .line 7
    .line 8
    iput v0, p0, LQ0/h;->x0:I

    .line 9
    .line 10
    iput p1, p0, LQ0/h;->y0:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public Q0(F)V
    .locals 1

    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, LQ0/h;->w0:F

    .line 8
    .line 9
    const/4 p1, -0x1

    .line 10
    iput p1, p0, LQ0/h;->x0:I

    .line 11
    .line 12
    iput p1, p0, LQ0/h;->y0:I

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public R0(I)V
    .locals 3

    .line 1
    iget v0, p0, LQ0/h;->A0:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    iput p1, p0, LQ0/h;->A0:I

    .line 7
    .line 8
    iget-object p1, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 11
    .line 12
    .line 13
    iget p1, p0, LQ0/h;->A0:I

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-ne p1, v0, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, LQ0/e;->B:LQ0/d;

    .line 19
    .line 20
    iput-object p1, p0, LQ0/h;->z0:LQ0/d;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object p1, p0, LQ0/e;->C:LQ0/d;

    .line 24
    .line 25
    iput-object p1, p0, LQ0/h;->z0:LQ0/d;

    .line 26
    .line 27
    :goto_0
    iget-object p1, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 28
    .line 29
    iget-object v0, p0, LQ0/h;->z0:LQ0/d;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LQ0/e;->J:[LQ0/d;

    .line 35
    .line 36
    array-length p1, p1

    .line 37
    const/4 v0, 0x0

    .line 38
    :goto_1
    if-ge v0, p1, :cond_2

    .line 39
    .line 40
    iget-object v1, p0, LQ0/e;->J:[LQ0/d;

    .line 41
    .line 42
    iget-object v2, p0, LQ0/h;->z0:LQ0/d;

    .line 43
    .line 44
    aput-object v2, v1, v0

    .line 45
    .line 46
    add-int/lit8 v0, v0, 0x1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    :goto_2
    return-void
.end method

.method public f(LP0/d;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LQ0/e;->G()LQ0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LQ0/f;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_2

    .line 10
    .line 11
    :cond_0
    sget-object v1, LQ0/d$b;->r:LQ0/d$b;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, LQ0/d$b;->t:LQ0/d$b;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v3, p0, LQ0/e;->N:LQ0/e;

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    const/4 v5, 0x0

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    iget-object v3, v3, LQ0/e;->M:[LQ0/e$b;

    .line 30
    .line 31
    aget-object v3, v3, v5

    .line 32
    .line 33
    sget-object v6, LQ0/e$b;->r:LQ0/e$b;

    .line 34
    .line 35
    if-ne v3, v6, :cond_1

    .line 36
    .line 37
    move v3, v4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move v3, v5

    .line 40
    :goto_0
    iget v6, p0, LQ0/h;->A0:I

    .line 41
    .line 42
    if-nez v6, :cond_3

    .line 43
    .line 44
    sget-object v1, LQ0/d$b;->s:LQ0/d$b;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    sget-object v2, LQ0/d$b;->u:LQ0/d$b;

    .line 51
    .line 52
    invoke-virtual {v0, v2}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iget-object v0, p0, LQ0/e;->N:LQ0/e;

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    iget-object v0, v0, LQ0/e;->M:[LQ0/e$b;

    .line 61
    .line 62
    aget-object v0, v0, v4

    .line 63
    .line 64
    sget-object v3, LQ0/e$b;->r:LQ0/e$b;

    .line 65
    .line 66
    if-ne v0, v3, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move v4, v5

    .line 70
    :goto_1
    move v3, v4

    .line 71
    :cond_3
    iget v0, p0, LQ0/h;->x0:I

    .line 72
    .line 73
    const/16 v4, 0x8

    .line 74
    .line 75
    const/4 v6, -0x1

    .line 76
    const/4 v7, 0x5

    .line 77
    if-eq v0, v6, :cond_4

    .line 78
    .line 79
    iget-object v0, p0, LQ0/h;->z0:LQ0/d;

    .line 80
    .line 81
    invoke-virtual {p1, v0}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p1, v1}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget v6, p0, LQ0/h;->x0:I

    .line 90
    .line 91
    invoke-virtual {p1, v0, v1, v6, v4}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 92
    .line 93
    .line 94
    if-eqz v3, :cond_6

    .line 95
    .line 96
    invoke-virtual {p1, v2}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {p1, v1, v0, v5, v7}, LP0/d;->h(LP0/i;LP0/i;II)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_4
    iget v0, p0, LQ0/h;->y0:I

    .line 105
    .line 106
    if-eq v0, v6, :cond_5

    .line 107
    .line 108
    iget-object v0, p0, LQ0/h;->z0:LQ0/d;

    .line 109
    .line 110
    invoke-virtual {p1, v0}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {p1, v2}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    iget v6, p0, LQ0/h;->y0:I

    .line 119
    .line 120
    neg-int v6, v6

    .line 121
    invoke-virtual {p1, v0, v2, v6, v4}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 122
    .line 123
    .line 124
    if-eqz v3, :cond_6

    .line 125
    .line 126
    invoke-virtual {p1, v1}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {p1, v0, v1, v5, v7}, LP0/d;->h(LP0/i;LP0/i;II)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v2, v0, v5, v7}, LP0/d;->h(LP0/i;LP0/i;II)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_5
    iget v0, p0, LQ0/h;->w0:F

    .line 138
    .line 139
    const/high16 v1, -0x40800000    # -1.0f

    .line 140
    .line 141
    cmpl-float v0, v0, v1

    .line 142
    .line 143
    if-eqz v0, :cond_6

    .line 144
    .line 145
    iget-object v0, p0, LQ0/h;->z0:LQ0/d;

    .line 146
    .line 147
    invoke-virtual {p1, v0}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {p1, v2}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    iget v2, p0, LQ0/h;->w0:F

    .line 156
    .line 157
    invoke-static {p1, v0, v1, v2}, LP0/d;->s(LP0/d;LP0/i;LP0/i;F)LP0/b;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {p1, v0}, LP0/d;->d(LP0/b;)V

    .line 162
    .line 163
    .line 164
    :cond_6
    :goto_2
    return-void
.end method

.method public g()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public m(LQ0/d$b;)LQ0/d;
    .locals 2

    .line 1
    sget-object v0, LQ0/h$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :pswitch_0
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :pswitch_1
    iget v0, p0, LQ0/h;->A0:I

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, LQ0/h;->z0:LQ0/d;

    .line 20
    .line 21
    return-object p1

    .line 22
    :pswitch_2
    iget v0, p0, LQ0/h;->A0:I

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, LQ0/h;->z0:LQ0/d;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_0
    :goto_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    throw v0

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
