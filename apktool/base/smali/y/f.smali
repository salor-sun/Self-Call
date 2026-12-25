.class public abstract Ly/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lq/O;

.field private static final b:Lq/O;

.field private static final c:Lm0/s;

.field private static final d:Lm0/s;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Ly/f;->f(Z)Lq/O;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sput-object v0, Ly/f;->a:Lq/O;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0}, Ly/f;->f(Z)Lq/O;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sput-object v1, Ly/f;->b:Lq/O;

    .line 14
    .line 15
    new-instance v1, Ly/j;

    .line 16
    .line 17
    sget-object v2, LT/d;->a:LT/d$a;

    .line 18
    .line 19
    invoke-virtual {v2}, LT/d$a;->n()LT/d;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v1, v2, v0}, Ly/j;-><init>(LT/d;Z)V

    .line 24
    .line 25
    .line 26
    sput-object v1, Ly/f;->c:Lm0/s;

    .line 27
    .line 28
    sget-object v0, Ly/f$a;->a:Ly/f$a;

    .line 29
    .line 30
    sput-object v0, Ly/f;->d:Lm0/s;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/e;ILG/m;I)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Ly/f;->c(Landroidx/compose/ui/e;ILG/m;I)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/e;LG/m;I)V
    .locals 7

    .line 1
    const v0, -0xc96ce69

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, LG/m;->j(I)LG/m;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v1, p2, 0x6

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    invoke-interface {p1, p0}, LG/m;->W(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v1, v2

    .line 22
    :goto_0
    or-int/2addr v1, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, p2

    .line 25
    :goto_1
    and-int/lit8 v3, v1, 0x3

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    if-eq v3, v2, :cond_2

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move v2, v4

    .line 33
    :goto_2
    and-int/lit8 v3, v1, 0x1

    .line 34
    .line 35
    invoke-interface {p1, v2, v3}, LG/m;->p(ZI)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_8

    .line 40
    .line 41
    invoke-static {}, LG/w;->L()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 46
    .line 47
    const/4 v2, -0x1

    .line 48
    const-string v3, "androidx.compose.foundation.layout.Box (Box.kt:232)"

    .line 49
    .line 50
    invoke-static {v0, v1, v2, v3}, LG/w;->U(IIILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    sget-object v0, Ly/f;->d:Lm0/s;

    .line 54
    .line 55
    invoke-static {p1, v4}, LG/h;->b(LG/m;I)J

    .line 56
    .line 57
    .line 58
    move-result-wide v1

    .line 59
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    invoke-static {p1, p0}, Landroidx/compose/ui/c;->e(LG/m;Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {p1}, LG/m;->s()LG/I;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    sget-object v4, Lo0/g;->k:Lo0/g$a;

    .line 72
    .line 73
    invoke-virtual {v4}, Lo0/g$a;->a()Lab/a;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-interface {p1}, LG/m;->l()LG/d;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    if-nez v6, :cond_4

    .line 82
    .line 83
    invoke-static {}, LG/h;->d()V

    .line 84
    .line 85
    .line 86
    :cond_4
    invoke-interface {p1}, LG/m;->J()V

    .line 87
    .line 88
    .line 89
    invoke-interface {p1}, LG/m;->g()Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-eqz v6, :cond_5

    .line 94
    .line 95
    invoke-interface {p1, v5}, LG/m;->b(Lab/a;)V

    .line 96
    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_5
    invoke-interface {p1}, LG/m;->t()V

    .line 100
    .line 101
    .line 102
    :goto_3
    invoke-static {p1}, LG/g2;->a(LG/m;)LG/m;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {v4}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-static {v5, v0, v6}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v4}, Lo0/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v5, v3, v0}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v4}, Lo0/g$a;->f()Lkotlin/jvm/functions/Function2;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v5, v2, v0}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v4}, Lo0/g$a;->b()Lkotlin/jvm/functions/Function2;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-interface {v5}, LG/m;->g()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-nez v2, :cond_6

    .line 136
    .line 137
    invoke-interface {v5}, LG/m;->C()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-static {v2, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    if-nez v2, :cond_7

    .line 150
    .line 151
    :cond_6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-interface {v5, v2}, LG/m;->u(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-interface {v5, v1, v0}, LG/m;->n(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 163
    .line 164
    .line 165
    :cond_7
    invoke-interface {p1}, LG/m;->w()V

    .line 166
    .line 167
    .line 168
    invoke-static {}, LG/w;->L()Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_9

    .line 173
    .line 174
    invoke-static {}, LG/w;->T()V

    .line 175
    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_8
    invoke-interface {p1}, LG/m;->M()V

    .line 179
    .line 180
    .line 181
    :cond_9
    :goto_4
    invoke-interface {p1}, LG/m;->m()LG/w1;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    if-eqz p1, :cond_a

    .line 186
    .line 187
    new-instance v0, Ly/d;

    .line 188
    .line 189
    invoke-direct {v0, p0, p2}, Ly/d;-><init>(Landroidx/compose/ui/e;I)V

    .line 190
    .line 191
    .line 192
    invoke-interface {p1, v0}, LG/w1;->a(Lkotlin/jvm/functions/Function2;)V

    .line 193
    .line 194
    .line 195
    :cond_a
    return-void
.end method

.method private static final c(Landroidx/compose/ui/e;ILG/m;I)LMa/D;
    .locals 0

    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-static {p1}, LG/b1;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p2, p1}, Ly/f;->b(Landroidx/compose/ui/e;LG/m;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final synthetic d(Lm0/r;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Ly/f;->h(Lm0/r;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;Lm0/r;LK0/t;IILT/d;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Ly/f;->j(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;Lm0/r;LK0/t;IILT/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final f(Z)Lq/O;
    .locals 5

    .line 1
    new-instance v0, Lq/O;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lq/O;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sget-object v1, LT/d;->a:LT/d$a;

    .line 9
    .line 10
    invoke-virtual {v1}, LT/d$a;->n()LT/d;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    new-instance v3, Ly/j;

    .line 15
    .line 16
    invoke-virtual {v1}, LT/d$a;->n()LT/d;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-direct {v3, v4, p0}, Ly/j;-><init>(LT/d;Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v2, v3}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, LT/d$a;->l()LT/d;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v3, Ly/j;

    .line 31
    .line 32
    invoke-virtual {v1}, LT/d$a;->l()LT/d;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-direct {v3, v4, p0}, Ly/j;-><init>(LT/d;Z)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v2, v3}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, LT/d$a;->m()LT/d;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    new-instance v3, Ly/j;

    .line 47
    .line 48
    invoke-virtual {v1}, LT/d$a;->m()LT/d;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-direct {v3, v4, p0}, Ly/j;-><init>(LT/d;Z)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2, v3}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, LT/d$a;->g()LT/d;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    new-instance v3, Ly/j;

    .line 63
    .line 64
    invoke-virtual {v1}, LT/d$a;->g()LT/d;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-direct {v3, v4, p0}, Ly/j;-><init>(LT/d;Z)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v2, v3}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, LT/d$a;->d()LT/d;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    new-instance v3, Ly/j;

    .line 79
    .line 80
    invoke-virtual {v1}, LT/d$a;->d()LT/d;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-direct {v3, v4, p0}, Ly/j;-><init>(LT/d;Z)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v2, v3}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1}, LT/d$a;->e()LT/d;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    new-instance v3, Ly/j;

    .line 95
    .line 96
    invoke-virtual {v1}, LT/d$a;->e()LT/d;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-direct {v3, v4, p0}, Ly/j;-><init>(LT/d;Z)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v2, v3}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, LT/d$a;->c()LT/d;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    new-instance v3, Ly/j;

    .line 111
    .line 112
    invoke-virtual {v1}, LT/d$a;->c()LT/d;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-direct {v3, v4, p0}, Ly/j;-><init>(LT/d;Z)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v2, v3}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, LT/d$a;->a()LT/d;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    new-instance v3, Ly/j;

    .line 127
    .line 128
    invoke-virtual {v1}, LT/d$a;->a()LT/d;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-direct {v3, v4, p0}, Ly/j;-><init>(LT/d;Z)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v2, v3}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1}, LT/d$a;->b()LT/d;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    new-instance v3, Ly/j;

    .line 143
    .line 144
    invoke-virtual {v1}, LT/d$a;->b()LT/d;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-direct {v3, v1, p0}, Ly/j;-><init>(LT/d;Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, v2, v3}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    return-object v0
.end method

.method private static final g(Lm0/r;)Ly/c;
    .locals 0

    .line 1
    invoke-interface {p0}, Lm0/g;->b()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
.end method

.method private static final h(Lm0/r;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Ly/f;->g(Lm0/r;)Ly/c;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method public static final i(LT/d;Z)Lm0/s;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object v0, Ly/f;->a:Lq/O;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Ly/f;->b:Lq/O;

    .line 7
    .line 8
    :goto_0
    invoke-virtual {v0, p0}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lm0/s;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    new-instance v0, Ly/j;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1}, Ly/j;-><init>(LT/d;Z)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-object v0
.end method

.method private static final j(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;Lm0/r;LK0/t;IILT/d;)V
    .locals 14

    .line 1
    invoke-static/range {p2 .. p2}, Ly/f;->g(Lm0/r;)Ly/c;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroidx/compose/ui/layout/m;->C0()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/layout/m;->t0()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    int-to-long v2, v0

    .line 13
    const/16 v0, 0x20

    .line 14
    .line 15
    shl-long/2addr v2, v0

    .line 16
    int-to-long v4, v1

    .line 17
    const-wide v6, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr v4, v6

    .line 23
    or-long v1, v2, v4

    .line 24
    .line 25
    invoke-static {v1, v2}, LK0/r;->c(J)J

    .line 26
    .line 27
    .line 28
    move-result-wide v9

    .line 29
    move/from16 v1, p4

    .line 30
    .line 31
    int-to-long v1, v1

    .line 32
    shl-long v0, v1, v0

    .line 33
    .line 34
    move/from16 v2, p5

    .line 35
    .line 36
    int-to-long v2, v2

    .line 37
    and-long/2addr v2, v6

    .line 38
    or-long/2addr v0, v2

    .line 39
    invoke-static {v0, v1}, LK0/r;->c(J)J

    .line 40
    .line 41
    .line 42
    move-result-wide v11

    .line 43
    move-object/from16 v13, p3

    .line 44
    .line 45
    move-object/from16 v8, p6

    .line 46
    .line 47
    invoke-interface/range {v8 .. v13}, LT/d;->a(JJLK0/t;)J

    .line 48
    .line 49
    .line 50
    move-result-wide v2

    .line 51
    const/4 v5, 0x2

    .line 52
    const/4 v6, 0x0

    .line 53
    const/4 v4, 0x0

    .line 54
    move-object v0, p0

    .line 55
    move-object v1, p1

    .line 56
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/m$a;->P(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;JFILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public static final k(LT/d;ZLG/m;I)Lm0/s;
    .locals 5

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
    const-string v1, "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:109)"

    .line 9
    .line 10
    const v2, 0x35e7844

    .line 11
    .line 12
    .line 13
    invoke-static {v2, p3, v0, v1}, LG/w;->U(IIILjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    sget-object v0, LT/d;->a:LT/d$a;

    .line 17
    .line 18
    invoke-virtual {v0}, LT/d$a;->n()LT/d;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {p0, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    const p0, 0xe90bed7

    .line 31
    .line 32
    .line 33
    invoke-interface {p2, p0}, LG/m;->X(I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2}, LG/m;->P()V

    .line 37
    .line 38
    .line 39
    sget-object p0, Ly/f;->c:Lm0/s;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const v0, 0xe917915

    .line 43
    .line 44
    .line 45
    invoke-interface {p2, v0}, LG/m;->X(I)V

    .line 46
    .line 47
    .line 48
    and-int/lit8 v0, p3, 0xe

    .line 49
    .line 50
    xor-int/lit8 v0, v0, 0x6

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    const/4 v2, 0x1

    .line 54
    const/4 v3, 0x4

    .line 55
    if-le v0, v3, :cond_2

    .line 56
    .line 57
    invoke-interface {p2, p0}, LG/m;->W(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_3

    .line 62
    .line 63
    :cond_2
    and-int/lit8 v0, p3, 0x6

    .line 64
    .line 65
    if-ne v0, v3, :cond_4

    .line 66
    .line 67
    :cond_3
    move v0, v2

    .line 68
    goto :goto_0

    .line 69
    :cond_4
    move v0, v1

    .line 70
    :goto_0
    and-int/lit8 v3, p3, 0x70

    .line 71
    .line 72
    xor-int/lit8 v3, v3, 0x30

    .line 73
    .line 74
    const/16 v4, 0x20

    .line 75
    .line 76
    if-le v3, v4, :cond_5

    .line 77
    .line 78
    invoke-interface {p2, p1}, LG/m;->a(Z)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-nez v3, :cond_6

    .line 83
    .line 84
    :cond_5
    and-int/lit8 p3, p3, 0x30

    .line 85
    .line 86
    if-ne p3, v4, :cond_7

    .line 87
    .line 88
    :cond_6
    move v1, v2

    .line 89
    :cond_7
    or-int p3, v0, v1

    .line 90
    .line 91
    invoke-interface {p2}, LG/m;->C()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-nez p3, :cond_8

    .line 96
    .line 97
    sget-object p3, LG/m;->a:LG/m$a;

    .line 98
    .line 99
    invoke-virtual {p3}, LG/m$a;->a()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    if-ne v0, p3, :cond_9

    .line 104
    .line 105
    :cond_8
    new-instance v0, Ly/j;

    .line 106
    .line 107
    invoke-direct {v0, p0, p1}, Ly/j;-><init>(LT/d;Z)V

    .line 108
    .line 109
    .line 110
    invoke-interface {p2, v0}, LG/m;->u(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :cond_9
    move-object p0, v0

    .line 114
    check-cast p0, Ly/j;

    .line 115
    .line 116
    invoke-interface {p2}, LG/m;->P()V

    .line 117
    .line 118
    .line 119
    :goto_1
    invoke-static {}, LG/w;->L()Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-eqz p1, :cond_a

    .line 124
    .line 125
    invoke-static {}, LG/w;->T()V

    .line 126
    .line 127
    .line 128
    :cond_a
    return-object p0
.end method
