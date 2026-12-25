.class public abstract LB/r;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LG/W0;

.field private static b:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LB/q;

    .line 2
    .line 3
    invoke-direct {v0}, LB/q;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LG/H;->j(Lab/a;)LG/W0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LB/r;->a:LG/W0;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    invoke-static {}, LB/r;->e()Ljava/util/concurrent/Executor;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic b(Ly0/R0;LK0/t;Ljava/util/List;Ly0/d;LK0/d;LB0/h$b;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LB/r;->d(Ly0/R0;LK0/t;Ljava/util/List;Ly0/d;LK0/d;LB0/h$b;)V

    return-void
.end method

.method public static final c(Ly0/d;Ly0/R0;LB0/h$b;Ljava/util/List;LG/m;I)V
    .locals 9

    .line 1
    invoke-static {}, LG/w;->L()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:102)"

    .line 9
    .line 10
    const v2, -0x26c3d475

    .line 11
    .line 12
    .line 13
    invoke-static {v2, p5, v0, v1}, LG/w;->U(IIILjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    sget-object v0, LB/r;->a:LG/W0;

    .line 17
    .line 18
    invoke-interface {p4, v0}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 23
    .line 24
    if-eqz v0, :cond_9

    .line 25
    .line 26
    invoke-virtual {p0}, Ly0/d;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-static {v1}, LB/r;->g(I)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_9

    .line 35
    .line 36
    const v1, -0x1eeadbd2

    .line 37
    .line 38
    .line 39
    invoke-interface {p4, v1}, LG/m;->X(I)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {p4, v1}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    move-object v4, v1

    .line 51
    check-cast v4, LK0/t;

    .line 52
    .line 53
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-interface {p4, v1}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    move-object v7, v1

    .line 62
    check-cast v7, LK0/d;

    .line 63
    .line 64
    and-int/lit8 v1, p5, 0x70

    .line 65
    .line 66
    xor-int/lit8 v1, v1, 0x30

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    const/4 v3, 0x1

    .line 70
    const/16 v5, 0x20

    .line 71
    .line 72
    if-le v1, v5, :cond_1

    .line 73
    .line 74
    :try_start_0
    invoke-interface {p4, p1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_2

    .line 79
    .line 80
    :cond_1
    and-int/lit8 v1, p5, 0x30

    .line 81
    .line 82
    if-ne v1, v5, :cond_3

    .line 83
    .line 84
    :cond_2
    move v1, v3

    .line 85
    goto :goto_0

    .line 86
    :cond_3
    move v1, v2

    .line 87
    :goto_0
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    invoke-interface {p4, v5}, LG/m;->e(I)Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    or-int/2addr v1, v5

    .line 96
    invoke-interface {p4, p3}, LG/m;->E(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    or-int/2addr v1, v5

    .line 101
    and-int/lit8 v5, p5, 0xe

    .line 102
    .line 103
    xor-int/lit8 v5, v5, 0x6

    .line 104
    .line 105
    const/4 v6, 0x4

    .line 106
    if-le v5, v6, :cond_4

    .line 107
    .line 108
    invoke-interface {p4, p0}, LG/m;->W(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    if-nez v5, :cond_5

    .line 113
    .line 114
    :cond_4
    and-int/lit8 p5, p5, 0x6

    .line 115
    .line 116
    if-ne p5, v6, :cond_6

    .line 117
    .line 118
    :cond_5
    move v2, v3

    .line 119
    :cond_6
    or-int p5, v1, v2

    .line 120
    .line 121
    invoke-interface {p4, v7}, LG/m;->W(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    or-int/2addr p5, v1

    .line 126
    invoke-interface {p4, p2}, LG/m;->E(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    or-int/2addr p5, v1

    .line 131
    invoke-interface {p4}, LG/m;->C()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    if-nez p5, :cond_7

    .line 136
    .line 137
    sget-object p5, LG/m;->a:LG/m$a;

    .line 138
    .line 139
    invoke-virtual {p5}, LG/m$a;->a()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p5

    .line 143
    if-ne v1, p5, :cond_8

    .line 144
    .line 145
    :cond_7
    new-instance v2, LB/p;

    .line 146
    .line 147
    move-object v6, p0

    .line 148
    move-object v3, p1

    .line 149
    move-object v8, p2

    .line 150
    move-object v5, p3

    .line 151
    invoke-direct/range {v2 .. v8}, LB/p;-><init>(Ly0/R0;LK0/t;Ljava/util/List;Ly0/d;LK0/d;LB0/h$b;)V

    .line 152
    .line 153
    .line 154
    invoke-interface {p4, v2}, LG/m;->u(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    move-object v1, v2

    .line 158
    :cond_8
    check-cast v1, Ljava/lang/Runnable;

    .line 159
    .line 160
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 161
    .line 162
    .line 163
    :catch_0
    invoke-interface {p4}, LG/m;->P()V

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_9
    const p0, -0x1edd1e69

    .line 168
    .line 169
    .line 170
    invoke-interface {p4, p0}, LG/m;->X(I)V

    .line 171
    .line 172
    .line 173
    invoke-interface {p4}, LG/m;->P()V

    .line 174
    .line 175
    .line 176
    :goto_1
    invoke-static {}, LG/w;->L()Z

    .line 177
    .line 178
    .line 179
    move-result p0

    .line 180
    if-eqz p0, :cond_a

    .line 181
    .line 182
    invoke-static {}, LG/w;->T()V

    .line 183
    .line 184
    .line 185
    :cond_a
    return-void
.end method

.method private static final d(Ly0/R0;LK0/t;Ljava/util/List;Ly0/d;LK0/d;LB0/h$b;)V
    .locals 4

    .line 1
    const-string v0, "BackgroundTextMeasurement"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    sget-object v0, LQ/l;->e:LQ/l$a;

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v0, v2, v2, v1, v2}, LQ/l$a;->o(LQ/l$a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LQ/d;

    .line 11
    .line 12
    .line 13
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 14
    :try_start_1
    invoke-virtual {v1}, LQ/l;->l()LQ/l;

    .line 15
    .line 16
    .line 17
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 18
    :try_start_2
    invoke-static {p0, p1}, Ly0/S0;->c(Ly0/R0;LK0/t;)Ly0/R0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    :cond_0
    move-object p1, p0

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    move-object p0, v0

    .line 32
    goto :goto_1

    .line 33
    :goto_0
    new-instance p0, Ly0/p;

    .line 34
    .line 35
    move-object v3, p2

    .line 36
    move-object p2, p1

    .line 37
    move-object p1, p3

    .line 38
    move-object p3, v3

    .line 39
    invoke-direct/range {p0 .. p5}, Ly0/p;-><init>(Ly0/d;Ly0/R0;Ljava/util/List;LK0/d;LB0/h$b;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Ly0/p;->b()F

    .line 43
    .line 44
    .line 45
    sget-object p0, LMa/D;->a:LMa/D;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 46
    .line 47
    :try_start_3
    invoke-virtual {v1, v2}, LQ/l;->s(LQ/l;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 48
    .line 49
    .line 50
    :try_start_4
    invoke-virtual {v1}, LQ/d;->C()LQ/n;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, LQ/n;->a()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, LQ/d;->d()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 58
    .line 59
    .line 60
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :catchall_1
    move-exception v0

    .line 65
    move-object p0, v0

    .line 66
    goto :goto_2

    .line 67
    :goto_1
    :try_start_5
    invoke-virtual {v1, v2}, LQ/l;->s(LQ/l;)V

    .line 68
    .line 69
    .line 70
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 71
    :goto_2
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 72
    :catchall_2
    move-exception v0

    .line 73
    move-object p0, v0

    .line 74
    :try_start_7
    invoke-virtual {v1}, LQ/d;->d()V

    .line 75
    .line 76
    .line 77
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 78
    :catchall_3
    move-exception v0

    .line 79
    move-object p0, v0

    .line 80
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 81
    .line 82
    .line 83
    throw p0
.end method

.method private static final e()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public static final f()Z
    .locals 2

    .line 1
    sget-object v0, LB/r;->b:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x4

    .line 14
    if-lt v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, LB/r;->b:Ljava/lang/Boolean;

    .line 24
    .line 25
    :cond_1
    sget-object v0, LB/r;->b:Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    return v0
.end method

.method public static final g(I)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    if-lt p0, v0, :cond_0

    .line 10
    .line 11
    const/16 v0, 0x3e8

    .line 12
    .line 13
    if-ge p0, v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, LB/r;->f()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method
