.class public final Landroidx/compose/ui/layout/f;
.super Landroidx/core/view/p0$b;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements Landroidx/core/view/H;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field private final q:Landroidx/compose/ui/platform/AndroidComposeView;

.field private r:Z

.field private s:I

.field private t:Landroidx/core/view/D0;

.field private final u:Lq/Z;

.field private final v:LG/x0;

.field private final w:Lq/L;

.field private final x:LQ/F;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/core/view/p0$b;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Landroidx/compose/ui/layout/f;->q:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 6
    .line 7
    new-instance p1, Lq/O;

    .line 8
    .line 9
    const/16 v0, 0x9

    .line 10
    .line 11
    invoke-direct {p1, v0}, Lq/O;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Landroidx/compose/ui/layout/z;->a:Landroidx/compose/ui/layout/z$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z$a;->a()Landroidx/compose/ui/layout/z;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Lm0/C;

    .line 21
    .line 22
    const-string v3, "caption bar"

    .line 23
    .line 24
    invoke-direct {v2, v3}, Lm0/C;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v1, v2}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z$a;->b()Landroidx/compose/ui/layout/z;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    new-instance v2, Lm0/C;

    .line 35
    .line 36
    const-string v3, "display cutout"

    .line 37
    .line 38
    invoke-direct {v2, v3}, Lm0/C;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v1, v2}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z$a;->c()Landroidx/compose/ui/layout/z;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    new-instance v2, Lm0/C;

    .line 49
    .line 50
    const-string v3, "ime"

    .line 51
    .line 52
    invoke-direct {v2, v3}, Lm0/C;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v1, v2}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z$a;->d()Landroidx/compose/ui/layout/z;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    new-instance v2, Lm0/C;

    .line 63
    .line 64
    const-string v3, "mandatory system gestures"

    .line 65
    .line 66
    invoke-direct {v2, v3}, Lm0/C;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v1, v2}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z$a;->e()Landroidx/compose/ui/layout/z;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    new-instance v2, Lm0/C;

    .line 77
    .line 78
    const-string v3, "navigation bars"

    .line 79
    .line 80
    invoke-direct {v2, v3}, Lm0/C;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v1, v2}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z$a;->f()Landroidx/compose/ui/layout/z;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    new-instance v2, Lm0/C;

    .line 91
    .line 92
    const-string v3, "status bars"

    .line 93
    .line 94
    invoke-direct {v2, v3}, Lm0/C;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v1, v2}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z$a;->g()Landroidx/compose/ui/layout/z;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    new-instance v2, Lm0/C;

    .line 105
    .line 106
    const-string v3, "system gestures"

    .line 107
    .line 108
    invoke-direct {v2, v3}, Lm0/C;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v1, v2}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z$a;->h()Landroidx/compose/ui/layout/z;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    new-instance v2, Lm0/C;

    .line 119
    .line 120
    const-string v3, "tappable element"

    .line 121
    .line 122
    invoke-direct {v2, v3}, Lm0/C;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v1, v2}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z$a;->i()Landroidx/compose/ui/layout/z;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    new-instance v1, Lm0/C;

    .line 133
    .line 134
    const-string v2, "waterfall"

    .line 135
    .line 136
    invoke-direct {v1, v2}, Lm0/C;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, v0, v1}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iput-object p1, p0, Landroidx/compose/ui/layout/f;->u:Lq/Z;

    .line 143
    .line 144
    const/4 p1, 0x0

    .line 145
    invoke-static {p1}, LG/F1;->a(I)LG/x0;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iput-object p1, p0, Landroidx/compose/ui/layout/f;->v:LG/x0;

    .line 150
    .line 151
    new-instance p1, Lq/L;

    .line 152
    .line 153
    const/4 v0, 0x4

    .line 154
    invoke-direct {p1, v0}, Lq/L;-><init>(I)V

    .line 155
    .line 156
    .line 157
    iput-object p1, p0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    .line 158
    .line 159
    invoke-static {}, LG/Q1;->c()LQ/F;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    iput-object p1, p0, Landroidx/compose/ui/layout/f;->x:LQ/F;

    .line 164
    .line 165
    return-void
.end method

.method private final f(Lm0/C;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Lm0/C;->i(Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {}, Lm0/B;->a()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p1, v0, v1}, Lm0/C;->n(J)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lm0/B;->a()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-virtual {p1, v0, v1}, Lm0/C;->o(J)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private final g(Lm0/C;Landroidx/core/view/p0;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroidx/core/view/p0;->c()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Lm0/C;->l(F)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2}, Landroidx/core/view/p0;->a()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1, v0}, Lm0/C;->h(F)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2}, Landroidx/core/view/p0;->b()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-virtual {p1, v0, v1}, Lm0/C;->k(J)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private final h(Landroidx/core/view/D0;)V
    .locals 34

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    invoke-static {}, Landroidx/compose/ui/layout/B;->c()Lq/n;

    move-result-object v2

    .line 2
    iget-object v3, v2, Lq/n;->b:[I

    .line 3
    iget-object v4, v2, Lq/n;->c:[Ljava/lang/Object;

    .line 4
    iget-object v2, v2, Lq/n;->a:[J

    .line 5
    array-length v5, v2

    const/4 v6, 0x2

    sub-int/2addr v5, v6

    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    const-wide/16 v17, 0x80

    const/16 v7, 0x8

    const/16 v19, 0x0

    if-ltz v5, :cond_4

    move/from16 v8, v19

    move/from16 v21, v8

    move/from16 v22, v21

    const/16 v20, 0x1

    const-wide/16 v23, 0xff

    .line 6
    :goto_0
    aget-wide v9, v2, v8

    const/16 v25, 0x7

    const/16 v26, 0x10

    not-long v11, v9

    shl-long v11, v11, v25

    and-long/2addr v11, v9

    and-long/2addr v11, v15

    cmp-long v11, v11, v15

    if-eqz v11, :cond_3

    sub-int v11, v8, v5

    not-int v11, v11

    ushr-int/lit8 v11, v11, 0x1f

    rsub-int/lit8 v11, v11, 0x8

    move/from16 v12, v19

    :goto_1
    if-ge v12, v11, :cond_2

    and-long v27, v9, v23

    cmp-long v27, v27, v17

    if-gez v27, :cond_0

    shl-int/lit8 v27, v8, 0x3

    add-int v27, v27, v12

    const/16 v28, 0x20

    .line 7
    aget v13, v3, v27

    aget-object v27, v4, v27

    const/16 v29, 0x30

    move-object/from16 v14, v27

    check-cast v14, Landroidx/compose/ui/layout/z;

    .line 8
    invoke-virtual {v1, v13}, Landroidx/core/view/D0;->f(I)LX0/b;

    move-result-object v13

    move-wide/from16 v30, v15

    .line 9
    iget v15, v13, LX0/b;->a:I

    move/from16 v16, v6

    move/from16 v27, v7

    int-to-long v6, v15

    shl-long v6, v6, v29

    .line 10
    iget v15, v13, LX0/b;->b:I

    move-object/from16 v33, v2

    move-object/from16 v32, v3

    int-to-long v2, v15

    shl-long v2, v2, v28

    or-long/2addr v2, v6

    .line 11
    iget v6, v13, LX0/b;->c:I

    int-to-long v6, v6

    shl-long v6, v6, v26

    or-long/2addr v2, v6

    .line 12
    iget v6, v13, LX0/b;->d:I

    int-to-long v6, v6

    or-long/2addr v2, v6

    .line 13
    invoke-static {v2, v3}, Lm0/A;->a(J)J

    move-result-wide v2

    .line 14
    iget-object v6, v0, Landroidx/compose/ui/layout/f;->u:Lq/Z;

    invoke-virtual {v6, v14}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbb/n;->d(Ljava/lang/Object;)V

    check-cast v6, Lm0/C;

    .line 15
    invoke-virtual {v6}, Lm0/C;->a()J

    move-result-wide v13

    invoke-static {v2, v3, v13, v14}, Lm0/A;->b(JJ)Z

    move-result v7

    if-nez v7, :cond_1

    .line 16
    invoke-virtual {v6, v2, v3}, Lm0/C;->j(J)V

    .line 17
    invoke-static {}, Lm0/B;->b()J

    move-result-wide v6

    invoke-static {v2, v3, v6, v7}, Lm0/A;->b(JJ)Z

    move-result v2

    move/from16 v21, v20

    if-nez v2, :cond_1

    move/from16 v22, v21

    goto :goto_2

    :cond_0
    move-object/from16 v33, v2

    move-object/from16 v32, v3

    move/from16 v27, v7

    move-wide/from16 v30, v15

    const/16 v28, 0x20

    const/16 v29, 0x30

    move/from16 v16, v6

    :cond_1
    :goto_2
    shr-long v9, v9, v27

    add-int/lit8 v12, v12, 0x1

    move/from16 v6, v16

    move/from16 v7, v27

    move-wide/from16 v15, v30

    move-object/from16 v3, v32

    move-object/from16 v2, v33

    goto/16 :goto_1

    :cond_2
    move-object/from16 v33, v2

    move-object/from16 v32, v3

    move v2, v7

    move-wide/from16 v30, v15

    const/16 v28, 0x20

    const/16 v29, 0x30

    move/from16 v16, v6

    if-ne v11, v2, :cond_5

    goto :goto_3

    :cond_3
    move-object/from16 v33, v2

    move-object/from16 v32, v3

    move-wide/from16 v30, v15

    const/16 v28, 0x20

    const/16 v29, 0x30

    move/from16 v16, v6

    :goto_3
    if-eq v8, v5, :cond_5

    add-int/lit8 v8, v8, 0x1

    move/from16 v6, v16

    move-wide/from16 v15, v30

    move-object/from16 v3, v32

    move-object/from16 v2, v33

    const/16 v7, 0x8

    goto/16 :goto_0

    :cond_4
    move-wide/from16 v30, v15

    const/16 v20, 0x1

    const-wide/16 v23, 0xff

    const/16 v25, 0x7

    const/16 v26, 0x10

    const/16 v28, 0x20

    const/16 v29, 0x30

    move/from16 v16, v6

    move/from16 v21, v19

    move/from16 v22, v21

    .line 18
    :cond_5
    invoke-static {}, Landroidx/compose/ui/layout/B;->b()Lq/F;

    move-result-object v2

    .line 19
    iget-object v3, v2, Lq/n;->b:[I

    .line 20
    iget-object v4, v2, Lq/n;->c:[Ljava/lang/Object;

    .line 21
    iget-object v2, v2, Lq/n;->a:[J

    .line 22
    array-length v5, v2

    add-int/lit8 v5, v5, -0x2

    if-ltz v5, :cond_b

    move/from16 v6, v19

    .line 23
    :goto_4
    aget-wide v7, v2, v6

    not-long v9, v7

    shl-long v9, v9, v25

    and-long/2addr v9, v7

    and-long v9, v9, v30

    cmp-long v9, v9, v30

    if-eqz v9, :cond_a

    sub-int v9, v6, v5

    not-int v9, v9

    ushr-int/lit8 v9, v9, 0x1f

    const/16 v27, 0x8

    rsub-int/lit8 v9, v9, 0x8

    move/from16 v10, v19

    :goto_5
    if-ge v10, v9, :cond_9

    and-long v11, v7, v23

    cmp-long v11, v11, v17

    if-gez v11, :cond_8

    shl-int/lit8 v11, v6, 0x3

    add-int/2addr v11, v10

    .line 24
    aget v12, v3, v11

    aget-object v11, v4, v11

    check-cast v11, Landroidx/compose/ui/layout/z;

    .line 25
    iget-object v13, v0, Landroidx/compose/ui/layout/f;->u:Lq/Z;

    invoke-virtual {v13, v11}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-static {v11}, Lbb/n;->d(Ljava/lang/Object;)V

    check-cast v11, Lm0/C;

    .line 26
    invoke-static {}, Landroidx/core/view/D0$n;->c()I

    move-result v13

    if-eq v12, v13, :cond_6

    .line 27
    invoke-virtual {v1, v12}, Landroidx/core/view/D0;->g(I)LX0/b;

    move-result-object v13

    .line 28
    iget v14, v13, LX0/b;->a:I

    int-to-long v14, v14

    shl-long v14, v14, v29

    move-object/from16 v32, v2

    .line 29
    iget v2, v13, LX0/b;->b:I

    move-object/from16 v33, v3

    int-to-long v2, v2

    shl-long v2, v2, v28

    or-long/2addr v2, v14

    .line 30
    iget v14, v13, LX0/b;->c:I

    int-to-long v14, v14

    shl-long v14, v14, v26

    or-long/2addr v2, v14

    .line 31
    iget v13, v13, LX0/b;->d:I

    int-to-long v13, v13

    or-long/2addr v2, v13

    .line 32
    invoke-static {v2, v3}, Lm0/A;->a(J)J

    move-result-wide v2

    .line 33
    invoke-virtual {v11}, Lm0/C;->b()J

    move-result-wide v13

    invoke-static {v13, v14, v2, v3}, Lm0/A;->b(JJ)Z

    move-result v13

    if-nez v13, :cond_7

    .line 34
    invoke-virtual {v11, v2, v3}, Lm0/C;->m(J)V

    .line 35
    invoke-static {}, Lm0/B;->b()J

    move-result-wide v13

    invoke-static {v2, v3, v13, v14}, Lm0/A;->b(JJ)Z

    move-result v2

    move/from16 v21, v20

    if-nez v2, :cond_7

    move/from16 v22, v21

    goto :goto_6

    :cond_6
    move-object/from16 v32, v2

    move-object/from16 v33, v3

    .line 36
    :cond_7
    :goto_6
    invoke-virtual {v1, v12}, Landroidx/core/view/D0;->q(I)Z

    move-result v2

    invoke-virtual {v11, v2}, Lm0/C;->p(Z)V

    :goto_7
    const/16 v2, 0x8

    goto :goto_8

    :cond_8
    move-object/from16 v32, v2

    move-object/from16 v33, v3

    goto :goto_7

    :goto_8
    shr-long/2addr v7, v2

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v2, v32

    move-object/from16 v3, v33

    goto :goto_5

    :cond_9
    move-object/from16 v32, v2

    move-object/from16 v33, v3

    const/16 v2, 0x8

    if-ne v9, v2, :cond_b

    goto :goto_9

    :cond_a
    move-object/from16 v32, v2

    move-object/from16 v33, v3

    const/16 v2, 0x8

    :goto_9
    if-eq v6, v5, :cond_b

    add-int/lit8 v6, v6, 0x1

    move-object/from16 v2, v32

    move-object/from16 v3, v33

    goto/16 :goto_4

    .line 37
    :cond_b
    invoke-virtual {v1}, Landroidx/core/view/D0;->e()Landroidx/core/view/r;

    move-result-object v1

    if-nez v1, :cond_c

    .line 38
    invoke-static {}, Lm0/B;->b()J

    move-result-wide v2

    goto :goto_a

    .line 39
    :cond_c
    invoke-virtual {v1}, Landroidx/core/view/r;->f()LX0/b;

    move-result-object v2

    .line 40
    iget v3, v2, LX0/b;->a:I

    int-to-long v3, v3

    shl-long v3, v3, v29

    .line 41
    iget v5, v2, LX0/b;->b:I

    int-to-long v5, v5

    shl-long v5, v5, v28

    or-long/2addr v3, v5

    .line 42
    iget v5, v2, LX0/b;->c:I

    int-to-long v5, v5

    shl-long v5, v5, v26

    or-long/2addr v3, v5

    .line 43
    iget v2, v2, LX0/b;->d:I

    int-to-long v5, v2

    or-long v2, v3, v5

    .line 44
    invoke-static {v2, v3}, Lm0/A;->a(J)J

    move-result-wide v2

    .line 45
    :goto_a
    iget-object v4, v0, Landroidx/compose/ui/layout/f;->u:Lq/Z;

    sget-object v5, Landroidx/compose/ui/layout/z;->a:Landroidx/compose/ui/layout/z$a;

    invoke-virtual {v5}, Landroidx/compose/ui/layout/z$a;->i()Landroidx/compose/ui/layout/z;

    move-result-object v6

    invoke-virtual {v4, v6}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lbb/n;->d(Ljava/lang/Object;)V

    check-cast v4, Lm0/C;

    .line 46
    invoke-virtual {v4}, Lm0/C;->a()J

    move-result-wide v6

    invoke-static {v6, v7, v2, v3}, Lm0/A;->b(JJ)Z

    move-result v6

    if-nez v6, :cond_d

    .line 47
    invoke-virtual {v4, v2, v3}, Lm0/C;->j(J)V

    .line 48
    invoke-virtual {v4, v2, v3}, Lm0/C;->m(J)V

    .line 49
    invoke-static {}, Lm0/B;->b()J

    move-result-wide v6

    invoke-static {v2, v3, v6, v7}, Lm0/A;->b(JJ)Z

    move-result v2

    move/from16 v21, v20

    if-nez v2, :cond_d

    move/from16 v22, v21

    :cond_d
    if-nez v1, :cond_e

    .line 50
    invoke-static {}, Lm0/B;->b()J

    move-result-wide v2

    goto :goto_b

    .line 51
    :cond_e
    invoke-virtual {v1}, Landroidx/core/view/r;->c()I

    move-result v2

    invoke-virtual {v1}, Landroidx/core/view/r;->e()I

    move-result v3

    invoke-virtual {v1}, Landroidx/core/view/r;->d()I

    move-result v4

    invoke-virtual {v1}, Landroidx/core/view/r;->b()I

    move-result v6

    int-to-long v7, v2

    shl-long v7, v7, v29

    int-to-long v2, v3

    shl-long v2, v2, v28

    or-long/2addr v2, v7

    int-to-long v7, v4

    shl-long v7, v7, v26

    or-long/2addr v2, v7

    int-to-long v6, v6

    or-long/2addr v2, v6

    .line 52
    invoke-static {v2, v3}, Lm0/A;->a(J)J

    move-result-wide v2

    .line 53
    :goto_b
    iget-object v4, v0, Landroidx/compose/ui/layout/f;->u:Lq/Z;

    invoke-virtual {v5}, Landroidx/compose/ui/layout/z$a;->b()Landroidx/compose/ui/layout/z;

    move-result-object v5

    invoke-virtual {v4, v5}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lbb/n;->d(Ljava/lang/Object;)V

    check-cast v4, Lm0/C;

    .line 54
    invoke-virtual {v4}, Lm0/C;->a()J

    move-result-wide v5

    invoke-static {v2, v3, v5, v6}, Lm0/A;->b(JJ)Z

    move-result v5

    if-nez v5, :cond_f

    .line 55
    invoke-virtual {v4, v2, v3}, Lm0/C;->j(J)V

    .line 56
    invoke-virtual {v4, v2, v3}, Lm0/C;->m(J)V

    .line 57
    invoke-static {}, Lm0/B;->b()J

    move-result-wide v4

    invoke-static {v2, v3, v4, v5}, Lm0/A;->b(JJ)Z

    move-result v2

    move/from16 v21, v20

    if-nez v2, :cond_f

    move/from16 v22, v21

    :cond_f
    if-nez v1, :cond_10

    .line 58
    iget-object v1, v0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    invoke-virtual {v1}, Lq/U;->d()I

    move-result v1

    if-lez v1, :cond_15

    .line 59
    iget-object v1, v0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    invoke-virtual {v1}, Lq/L;->n()V

    .line 60
    iget-object v1, v0, Landroidx/compose/ui/layout/f;->x:LQ/F;

    invoke-virtual {v1}, LQ/F;->clear()V

    move/from16 v21, v20

    goto/16 :goto_f

    .line 61
    :cond_10
    invoke-virtual {v1}, Landroidx/core/view/r;->a()Ljava/util/List;

    move-result-object v1

    .line 62
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    iget-object v3, v0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    invoke-virtual {v3}, Lq/U;->d()I

    move-result v3

    if-ge v2, v3, :cond_11

    .line 63
    iget-object v2, v0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    iget-object v4, v0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    invoke-virtual {v4}, Lq/U;->d()I

    move-result v4

    invoke-virtual {v2, v3, v4}, Lq/L;->s(II)V

    .line 64
    iget-object v2, v0, Landroidx/compose/ui/layout/f;->x:LQ/F;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    iget-object v4, v0, Landroidx/compose/ui/layout/f;->x:LQ/F;

    invoke-virtual {v4}, LQ/F;->size()I

    move-result v4

    invoke-virtual {v2, v3, v4}, LQ/F;->P(II)V

    move/from16 v21, v20

    goto :goto_d

    .line 65
    :cond_11
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    iget-object v3, v0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    invoke-virtual {v3}, Lq/U;->d()I

    move-result v3

    sub-int/2addr v2, v3

    move/from16 v3, v19

    :goto_c
    if-ge v3, v2, :cond_12

    .line 66
    iget-object v4, v0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    invoke-virtual {v4}, Lq/U;->d()I

    move-result v5

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    const/4 v6, 0x0

    move/from16 v7, v16

    invoke-static {v5, v6, v7, v6}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    move-result-object v5

    .line 67
    invoke-virtual {v4, v5}, Lq/L;->k(Ljava/lang/Object;)Z

    .line 68
    iget-object v4, v0, Landroidx/compose/ui/layout/f;->x:LQ/F;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "display cutout rect "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    invoke-virtual {v6}, Lq/U;->d()I

    move-result v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Landroidx/compose/ui/layout/q;->a(Ljava/lang/String;)Landroidx/compose/ui/layout/o;

    move-result-object v5

    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    move/from16 v21, v20

    goto :goto_c

    .line 69
    :cond_12
    :goto_d
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v2

    move/from16 v3, v19

    :goto_e
    if-ge v3, v2, :cond_14

    .line 70
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 71
    check-cast v4, Landroid/graphics/Rect;

    .line 72
    iget-object v5, v0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    invoke-virtual {v5, v3}, Lq/U;->c(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LG/z0;

    .line 73
    invoke-interface {v5}, LG/z0;->getValue()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_13

    .line 74
    invoke-interface {v5, v4}, LG/z0;->setValue(Ljava/lang/Object;)V

    move/from16 v21, v20

    :cond_13
    add-int/lit8 v3, v3, 0x1

    goto :goto_e

    .line 75
    :cond_14
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_15

    move/from16 v22, v20

    :cond_15
    :goto_f
    if-nez v22, :cond_16

    .line 76
    iget-object v1, v0, Landroidx/compose/ui/layout/f;->v:LG/x0;

    invoke-interface {v1}, LG/x0;->d()I

    move-result v1

    if-eqz v1, :cond_17

    :cond_16
    if-eqz v21, :cond_17

    .line 77
    iget-object v1, v0, Landroidx/compose/ui/layout/f;->v:LG/x0;

    invoke-interface {v1}, LG/x0;->d()I

    move-result v2

    add-int/lit8 v2, v2, 0x1

    invoke-interface {v1, v2}, LG/x0;->f(I)V

    .line 78
    sget-object v1, LQ/l;->e:LQ/l$a;

    invoke-virtual {v1}, LQ/l$a;->m()V

    :cond_17
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Landroidx/core/view/D0;)Landroidx/core/view/D0;
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/layout/f;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/compose/ui/layout/f;->t:Landroidx/core/view/D0;

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x1e

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-object p2

    .line 17
    :cond_0
    iget p1, p0, Landroidx/compose/ui/layout/f;->s:I

    .line 18
    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    invoke-direct {p0, p2}, Landroidx/compose/ui/layout/f;->h(Landroidx/core/view/D0;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-object p2
.end method

.method public final b()LQ/F;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/f;->x:LQ/F;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Lq/L;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/f;->w:Lq/L;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LG/x0;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/f;->v:LG/x0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Lq/Z;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/f;->u:Lq/Z;

    .line 2
    .line 3
    return-object v0
.end method

.method public onEnd(Landroidx/core/view/p0;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/layout/f;->r:Z

    .line 3
    .line 4
    invoke-virtual {p1}, Landroidx/core/view/p0;->d()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget v1, p0, Landroidx/compose/ui/layout/f;->s:I

    .line 9
    .line 10
    not-int v2, v0

    .line 11
    and-int/2addr v1, v2

    .line 12
    iput v1, p0, Landroidx/compose/ui/layout/f;->s:I

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, Landroidx/compose/ui/layout/f;->t:Landroidx/core/view/D0;

    .line 16
    .line 17
    invoke-static {}, Landroidx/compose/ui/layout/B;->b()Lq/F;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, Lq/n;->b(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/compose/ui/layout/z;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v1, p0, Landroidx/compose/ui/layout/f;->u:Lq/Z;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    check-cast v0, Lm0/C;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1}, Lm0/C;->l(F)V

    .line 42
    .line 43
    .line 44
    const/high16 v2, 0x3f800000    # 1.0f

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Lm0/C;->h(F)V

    .line 47
    .line 48
    .line 49
    const-wide/16 v2, 0x0

    .line 50
    .line 51
    invoke-virtual {v0, v2, v3}, Lm0/C;->k(J)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Lm0/C;->l(F)V

    .line 55
    .line 56
    .line 57
    invoke-direct {p0, v0}, Landroidx/compose/ui/layout/f;->f(Lm0/C;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Landroidx/compose/ui/layout/f;->v:LG/x0;

    .line 61
    .line 62
    invoke-interface {v0}, LG/x0;->d()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    add-int/lit8 v1, v1, 0x1

    .line 67
    .line 68
    invoke-interface {v0, v1}, LG/x0;->f(I)V

    .line 69
    .line 70
    .line 71
    sget-object v0, LQ/l;->e:LQ/l$a;

    .line 72
    .line 73
    invoke-virtual {v0}, LQ/l$a;->m()V

    .line 74
    .line 75
    .line 76
    :cond_0
    invoke-super {p0, p1}, Landroidx/core/view/p0$b;->onEnd(Landroidx/core/view/p0;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public onPrepare(Landroidx/core/view/p0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/layout/f;->r:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Landroidx/core/view/p0$b;->onPrepare(Landroidx/core/view/p0;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onProgress(Landroidx/core/view/D0;Ljava/util/List;)Landroidx/core/view/D0;
    .locals 5

    .line 1
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Landroidx/core/view/p0;

    .line 13
    .line 14
    invoke-virtual {v2}, Landroidx/core/view/p0;->d()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-static {}, Landroidx/compose/ui/layout/B;->b()Lq/F;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {v4, v3}, Lq/n;->b(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Landroidx/compose/ui/layout/z;

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    iget-object v4, p0, Landroidx/compose/ui/layout/f;->u:Lq/Z;

    .line 31
    .line 32
    invoke-virtual {v4, v3}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {v3}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    check-cast v3, Lm0/C;

    .line 40
    .line 41
    invoke-virtual {v3}, Lm0/C;->g()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_0

    .line 46
    .line 47
    invoke-direct {p0, v3, v2}, Landroidx/compose/ui/layout/f;->g(Lm0/C;Landroidx/core/view/p0;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/f;->h(Landroidx/core/view/D0;)V

    .line 54
    .line 55
    .line 56
    return-object p1
.end method

.method public onStart(Landroidx/core/view/p0;Landroidx/core/view/p0$a;)Landroidx/core/view/p0$a;
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/f;->t:Landroidx/core/view/D0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Landroidx/compose/ui/layout/f;->r:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Landroidx/compose/ui/layout/f;->t:Landroidx/core/view/D0;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/core/view/p0;->b()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    const-wide/16 v3, 0x0

    .line 14
    .line 15
    cmp-long v1, v1, v3

    .line 16
    .line 17
    if-lez v1, :cond_0

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Landroidx/core/view/p0;->d()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget v2, p0, Landroidx/compose/ui/layout/f;->s:I

    .line 26
    .line 27
    or-int/2addr v2, v1

    .line 28
    iput v2, p0, Landroidx/compose/ui/layout/f;->s:I

    .line 29
    .line 30
    invoke-static {}, Landroidx/compose/ui/layout/B;->b()Lq/F;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2, v1}, Lq/n;->b(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Landroidx/compose/ui/layout/z;

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    iget-object v3, p0, Landroidx/compose/ui/layout/f;->u:Lq/Z;

    .line 43
    .line 44
    invoke-virtual {v3, v2}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    check-cast v2, Lm0/C;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroidx/core/view/D0;->f(I)LX0/b;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget v1, v0, LX0/b;->a:I

    .line 58
    .line 59
    int-to-long v3, v1

    .line 60
    const/16 v1, 0x30

    .line 61
    .line 62
    shl-long/2addr v3, v1

    .line 63
    iget v1, v0, LX0/b;->b:I

    .line 64
    .line 65
    int-to-long v5, v1

    .line 66
    const/16 v1, 0x20

    .line 67
    .line 68
    shl-long/2addr v5, v1

    .line 69
    or-long/2addr v3, v5

    .line 70
    iget v1, v0, LX0/b;->c:I

    .line 71
    .line 72
    int-to-long v5, v1

    .line 73
    const/16 v1, 0x10

    .line 74
    .line 75
    shl-long/2addr v5, v1

    .line 76
    or-long/2addr v3, v5

    .line 77
    iget v0, v0, LX0/b;->d:I

    .line 78
    .line 79
    int-to-long v0, v0

    .line 80
    or-long/2addr v0, v3

    .line 81
    invoke-static {v0, v1}, Lm0/A;->a(J)J

    .line 82
    .line 83
    .line 84
    move-result-wide v0

    .line 85
    invoke-virtual {v2}, Lm0/C;->a()J

    .line 86
    .line 87
    .line 88
    move-result-wide v3

    .line 89
    invoke-static {v0, v1, v3, v4}, Lm0/A;->b(JJ)Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-nez v5, :cond_0

    .line 94
    .line 95
    invoke-virtual {v2, v3, v4}, Lm0/C;->n(J)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v0, v1}, Lm0/C;->o(J)V

    .line 99
    .line 100
    .line 101
    const/4 v0, 0x1

    .line 102
    invoke-virtual {v2, v0}, Lm0/C;->i(Z)V

    .line 103
    .line 104
    .line 105
    invoke-direct {p0, v2, p1}, Landroidx/compose/ui/layout/f;->g(Lm0/C;Landroidx/core/view/p0;)V

    .line 106
    .line 107
    .line 108
    iget-object v1, p0, Landroidx/compose/ui/layout/f;->v:LG/x0;

    .line 109
    .line 110
    invoke-interface {v1}, LG/x0;->d()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    add-int/2addr v2, v0

    .line 115
    invoke-interface {v1, v2}, LG/x0;->f(I)V

    .line 116
    .line 117
    .line 118
    sget-object v0, LQ/l;->e:LQ/l$a;

    .line 119
    .line 120
    invoke-virtual {v0}, LQ/l$a;->m()V

    .line 121
    .line 122
    .line 123
    :cond_0
    invoke-super {p0, p1, p2}, Landroidx/core/view/p0$b;->onStart(Landroidx/core/view/p0;Landroidx/core/view/p0$a;)Landroidx/core/view/p0$a;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    return-object p1
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/view/View;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/view/View;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move-object p1, v0

    .line 17
    :goto_1
    invoke-static {p1, p0}, Landroidx/core/view/a0;->A0(Landroid/view/View;Landroidx/core/view/H;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p1, p0}, Landroidx/core/view/a0;->H0(Landroid/view/View;Landroidx/core/view/p0$b;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/view/View;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Landroid/view/View;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move-object p1, v0

    .line 18
    :goto_1
    invoke-static {p1, v2}, Landroidx/core/view/a0;->A0(Landroid/view/View;Landroidx/core/view/H;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, v2}, Landroidx/core/view/a0;->H0(Landroid/view/View;Landroidx/core/view/p0$b;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public run()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/layout/f;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Landroidx/compose/ui/layout/f;->s:I

    .line 7
    .line 8
    iput-boolean v0, p0, Landroidx/compose/ui/layout/f;->r:Z

    .line 9
    .line 10
    iget-object v0, p0, Landroidx/compose/ui/layout/f;->t:Landroidx/core/view/D0;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-direct {p0, v0}, Landroidx/compose/ui/layout/f;->h(Landroidx/core/view/D0;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Landroidx/compose/ui/layout/f;->t:Landroidx/core/view/D0;

    .line 19
    .line 20
    :cond_0
    return-void
.end method
