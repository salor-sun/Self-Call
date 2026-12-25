.class public LR0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR0/b$a;,
        LR0/b$b;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/ArrayList;

.field private b:LR0/b$a;

.field private c:LQ0/f;


# direct methods
.method public constructor <init>(LQ0/f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LR0/b;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, LR0/b$a;

    .line 12
    .line 13
    invoke-direct {v0}, LR0/b$a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LR0/b;->b:LR0/b$a;

    .line 17
    .line 18
    iput-object p1, p0, LR0/b;->c:LQ0/f;

    .line 19
    .line 20
    return-void
.end method

.method private a(LR0/b$b;LQ0/e;Z)Z
    .locals 5

    .line 1
    iget-object v0, p0, LR0/b;->b:LR0/b$a;

    .line 2
    .line 3
    invoke-virtual {p2}, LQ0/e;->y()LQ0/e$b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iput-object v1, v0, LR0/b$a;->a:LQ0/e$b;

    .line 8
    .line 9
    iget-object v0, p0, LR0/b;->b:LR0/b$a;

    .line 10
    .line 11
    invoke-virtual {p2}, LQ0/e;->M()LQ0/e$b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iput-object v1, v0, LR0/b$a;->b:LQ0/e$b;

    .line 16
    .line 17
    iget-object v0, p0, LR0/b;->b:LR0/b$a;

    .line 18
    .line 19
    invoke-virtual {p2}, LQ0/e;->P()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iput v1, v0, LR0/b$a;->c:I

    .line 24
    .line 25
    iget-object v0, p0, LR0/b;->b:LR0/b$a;

    .line 26
    .line 27
    invoke-virtual {p2}, LQ0/e;->v()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iput v1, v0, LR0/b$a;->d:I

    .line 32
    .line 33
    iget-object v0, p0, LR0/b;->b:LR0/b$a;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    iput-boolean v1, v0, LR0/b$a;->i:Z

    .line 37
    .line 38
    iput-boolean p3, v0, LR0/b$a;->j:Z

    .line 39
    .line 40
    iget-object p3, v0, LR0/b$a;->a:LQ0/e$b;

    .line 41
    .line 42
    sget-object v2, LQ0/e$b;->s:LQ0/e$b;

    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    if-ne p3, v2, :cond_0

    .line 46
    .line 47
    move p3, v3

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move p3, v1

    .line 50
    :goto_0
    iget-object v4, v0, LR0/b$a;->b:LQ0/e$b;

    .line 51
    .line 52
    if-ne v4, v2, :cond_1

    .line 53
    .line 54
    move v2, v3

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move v2, v1

    .line 57
    :goto_1
    const/4 v4, 0x0

    .line 58
    if-eqz p3, :cond_2

    .line 59
    .line 60
    iget p3, p2, LQ0/e;->Q:F

    .line 61
    .line 62
    cmpl-float p3, p3, v4

    .line 63
    .line 64
    if-lez p3, :cond_2

    .line 65
    .line 66
    move p3, v3

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    move p3, v1

    .line 69
    :goto_2
    if-eqz v2, :cond_3

    .line 70
    .line 71
    iget v2, p2, LQ0/e;->Q:F

    .line 72
    .line 73
    cmpl-float v2, v2, v4

    .line 74
    .line 75
    if-lez v2, :cond_3

    .line 76
    .line 77
    move v2, v3

    .line 78
    goto :goto_3

    .line 79
    :cond_3
    move v2, v1

    .line 80
    :goto_3
    const/4 v4, 0x4

    .line 81
    if-eqz p3, :cond_4

    .line 82
    .line 83
    iget-object p3, p2, LQ0/e;->n:[I

    .line 84
    .line 85
    aget p3, p3, v1

    .line 86
    .line 87
    if-ne p3, v4, :cond_4

    .line 88
    .line 89
    sget-object p3, LQ0/e$b;->q:LQ0/e$b;

    .line 90
    .line 91
    iput-object p3, v0, LR0/b$a;->a:LQ0/e$b;

    .line 92
    .line 93
    :cond_4
    if-eqz v2, :cond_5

    .line 94
    .line 95
    iget-object p3, p2, LQ0/e;->n:[I

    .line 96
    .line 97
    aget p3, p3, v3

    .line 98
    .line 99
    if-ne p3, v4, :cond_5

    .line 100
    .line 101
    sget-object p3, LQ0/e$b;->q:LQ0/e$b;

    .line 102
    .line 103
    iput-object p3, v0, LR0/b$a;->b:LQ0/e$b;

    .line 104
    .line 105
    :cond_5
    invoke-interface {p1, p2, v0}, LR0/b$b;->b(LQ0/e;LR0/b$a;)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, LR0/b;->b:LR0/b$a;

    .line 109
    .line 110
    iget p1, p1, LR0/b$a;->e:I

    .line 111
    .line 112
    invoke-virtual {p2, p1}, LQ0/e;->E0(I)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, LR0/b;->b:LR0/b$a;

    .line 116
    .line 117
    iget p1, p1, LR0/b$a;->f:I

    .line 118
    .line 119
    invoke-virtual {p2, p1}, LQ0/e;->h0(I)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, LR0/b;->b:LR0/b$a;

    .line 123
    .line 124
    iget-boolean p1, p1, LR0/b$a;->h:Z

    .line 125
    .line 126
    invoke-virtual {p2, p1}, LQ0/e;->g0(Z)V

    .line 127
    .line 128
    .line 129
    iget-object p1, p0, LR0/b;->b:LR0/b$a;

    .line 130
    .line 131
    iget p1, p1, LR0/b$a;->g:I

    .line 132
    .line 133
    invoke-virtual {p2, p1}, LQ0/e;->b0(I)V

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, LR0/b;->b:LR0/b$a;

    .line 137
    .line 138
    iput-boolean v1, p1, LR0/b$a;->j:Z

    .line 139
    .line 140
    iget-boolean p1, p1, LR0/b$a;->i:Z

    .line 141
    .line 142
    return p1
.end method

.method private b(LQ0/f;)V
    .locals 9

    .line 1
    iget-object v0, p1, LQ0/m;->w0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p1}, LQ0/f;->U0()LR0/b$b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    move v3, v2

    .line 13
    :goto_0
    if-ge v3, v0, :cond_3

    .line 14
    .line 15
    iget-object v4, p1, LQ0/m;->w0:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    check-cast v4, LQ0/e;

    .line 22
    .line 23
    instance-of v5, v4, LQ0/h;

    .line 24
    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    iget-object v5, v4, LQ0/e;->e:LR0/j;

    .line 29
    .line 30
    iget-object v5, v5, LR0/m;->e:LR0/g;

    .line 31
    .line 32
    iget-boolean v5, v5, LR0/f;->j:Z

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    iget-object v5, v4, LQ0/e;->f:LR0/l;

    .line 37
    .line 38
    iget-object v5, v5, LR0/m;->e:LR0/g;

    .line 39
    .line 40
    iget-boolean v5, v5, LR0/f;->j:Z

    .line 41
    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-virtual {v4, v2}, LQ0/e;->s(I)LQ0/e$b;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const/4 v6, 0x1

    .line 50
    invoke-virtual {v4, v6}, LQ0/e;->s(I)LQ0/e$b;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    sget-object v8, LQ0/e$b;->s:LQ0/e$b;

    .line 55
    .line 56
    if-ne v5, v8, :cond_2

    .line 57
    .line 58
    iget v5, v4, LQ0/e;->l:I

    .line 59
    .line 60
    if-eq v5, v6, :cond_2

    .line 61
    .line 62
    if-ne v7, v8, :cond_2

    .line 63
    .line 64
    iget v5, v4, LQ0/e;->m:I

    .line 65
    .line 66
    if-eq v5, v6, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-direct {p0, v1, v4, v2}, LR0/b;->a(LR0/b$b;LQ0/e;Z)Z

    .line 70
    .line 71
    .line 72
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    invoke-interface {v1}, LR0/b$b;->a()V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method private c(LQ0/f;Ljava/lang/String;II)V
    .locals 2

    .line 1
    invoke-virtual {p1}, LQ0/e;->E()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p1}, LQ0/e;->D()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1, v1}, LQ0/e;->u0(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1}, LQ0/e;->t0(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p3}, LQ0/e;->E0(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p4}, LQ0/e;->h0(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, LQ0/e;->u0(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, LQ0/e;->t0(I)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LR0/b;->c:LQ0/f;

    .line 29
    .line 30
    invoke-virtual {p1}, LQ0/f;->K0()V

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public d(LQ0/f;IIIIIIIII)J
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p5

    .line 8
    .line 9
    move/from16 v4, p7

    .line 10
    .line 11
    invoke-virtual {v1}, LQ0/f;->U0()LR0/b$b;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    iget-object v6, v1, LQ0/m;->w0:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    invoke-virtual {v1}, LQ0/e;->P()I

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    invoke-virtual {v1}, LQ0/e;->v()I

    .line 26
    .line 27
    .line 28
    move-result v8

    .line 29
    const/16 v9, 0x80

    .line 30
    .line 31
    invoke-static {v2, v9}, LQ0/k;->b(II)Z

    .line 32
    .line 33
    .line 34
    move-result v9

    .line 35
    const/4 v10, 0x0

    .line 36
    if-nez v9, :cond_1

    .line 37
    .line 38
    const/16 v12, 0x40

    .line 39
    .line 40
    invoke-static {v2, v12}, LQ0/k;->b(II)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move v2, v10

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 50
    :goto_1
    if-eqz v2, :cond_a

    .line 51
    .line 52
    move v12, v10

    .line 53
    :goto_2
    if-ge v12, v6, :cond_a

    .line 54
    .line 55
    iget-object v13, v1, LQ0/m;->w0:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v13

    .line 61
    check-cast v13, LQ0/e;

    .line 62
    .line 63
    invoke-virtual {v13}, LQ0/e;->y()LQ0/e$b;

    .line 64
    .line 65
    .line 66
    move-result-object v14

    .line 67
    sget-object v15, LQ0/e$b;->s:LQ0/e$b;

    .line 68
    .line 69
    if-ne v14, v15, :cond_2

    .line 70
    .line 71
    const/4 v14, 0x1

    .line 72
    goto :goto_3

    .line 73
    :cond_2
    move v14, v10

    .line 74
    :goto_3
    invoke-virtual {v13}, LQ0/e;->M()LQ0/e$b;

    .line 75
    .line 76
    .line 77
    move-result-object v11

    .line 78
    if-ne v11, v15, :cond_3

    .line 79
    .line 80
    const/4 v11, 0x1

    .line 81
    goto :goto_4

    .line 82
    :cond_3
    move v11, v10

    .line 83
    :goto_4
    if-eqz v14, :cond_4

    .line 84
    .line 85
    if-eqz v11, :cond_4

    .line 86
    .line 87
    invoke-virtual {v13}, LQ0/e;->t()F

    .line 88
    .line 89
    .line 90
    move-result v11

    .line 91
    const/4 v14, 0x0

    .line 92
    cmpl-float v11, v11, v14

    .line 93
    .line 94
    if-lez v11, :cond_4

    .line 95
    .line 96
    const/4 v11, 0x1

    .line 97
    goto :goto_5

    .line 98
    :cond_4
    move v11, v10

    .line 99
    :goto_5
    invoke-virtual {v13}, LQ0/e;->V()Z

    .line 100
    .line 101
    .line 102
    move-result v14

    .line 103
    if-eqz v14, :cond_6

    .line 104
    .line 105
    if-eqz v11, :cond_6

    .line 106
    .line 107
    :cond_5
    :goto_6
    move v2, v10

    .line 108
    goto :goto_7

    .line 109
    :cond_6
    invoke-virtual {v13}, LQ0/e;->X()Z

    .line 110
    .line 111
    .line 112
    move-result v14

    .line 113
    if-eqz v14, :cond_7

    .line 114
    .line 115
    if-eqz v11, :cond_7

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_7
    instance-of v11, v13, LQ0/l;

    .line 119
    .line 120
    if-eqz v11, :cond_8

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_8
    invoke-virtual {v13}, LQ0/e;->V()Z

    .line 124
    .line 125
    .line 126
    move-result v11

    .line 127
    if-nez v11, :cond_5

    .line 128
    .line 129
    invoke-virtual {v13}, LQ0/e;->X()Z

    .line 130
    .line 131
    .line 132
    move-result v11

    .line 133
    if-eqz v11, :cond_9

    .line 134
    .line 135
    goto :goto_6

    .line 136
    :cond_9
    add-int/lit8 v12, v12, 0x1

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_a
    :goto_7
    if-eqz v2, :cond_b

    .line 140
    .line 141
    sget-boolean v11, LP0/d;->r:Z

    .line 142
    .line 143
    :cond_b
    const/high16 v11, 0x40000000    # 2.0f

    .line 144
    .line 145
    if-ne v3, v11, :cond_c

    .line 146
    .line 147
    if-eq v4, v11, :cond_d

    .line 148
    .line 149
    :cond_c
    if-eqz v9, :cond_e

    .line 150
    .line 151
    :cond_d
    const/4 v12, 0x1

    .line 152
    goto :goto_8

    .line 153
    :cond_e
    move v12, v10

    .line 154
    :goto_8
    and-int/2addr v2, v12

    .line 155
    const/4 v12, 0x2

    .line 156
    if-eqz v2, :cond_16

    .line 157
    .line 158
    invoke-virtual {v1}, LQ0/e;->C()I

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    move/from16 v13, p6

    .line 163
    .line 164
    invoke-static {v2, v13}, Ljava/lang/Math;->min(II)I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    invoke-virtual {v1}, LQ0/e;->B()I

    .line 169
    .line 170
    .line 171
    move-result v13

    .line 172
    move/from16 v14, p8

    .line 173
    .line 174
    invoke-static {v13, v14}, Ljava/lang/Math;->min(II)I

    .line 175
    .line 176
    .line 177
    move-result v13

    .line 178
    if-ne v3, v11, :cond_f

    .line 179
    .line 180
    invoke-virtual {v1}, LQ0/e;->P()I

    .line 181
    .line 182
    .line 183
    move-result v14

    .line 184
    if-eq v14, v2, :cond_f

    .line 185
    .line 186
    invoke-virtual {v1, v2}, LQ0/e;->E0(I)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, LQ0/f;->X0()V

    .line 190
    .line 191
    .line 192
    :cond_f
    if-ne v4, v11, :cond_10

    .line 193
    .line 194
    invoke-virtual {v1}, LQ0/e;->v()I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    if-eq v2, v13, :cond_10

    .line 199
    .line 200
    invoke-virtual {v1, v13}, LQ0/e;->h0(I)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v1}, LQ0/f;->X0()V

    .line 204
    .line 205
    .line 206
    :cond_10
    if-ne v3, v11, :cond_11

    .line 207
    .line 208
    if-ne v4, v11, :cond_11

    .line 209
    .line 210
    invoke-virtual {v1, v9}, LQ0/f;->R0(Z)Z

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    move v9, v12

    .line 215
    goto :goto_a

    .line 216
    :cond_11
    invoke-virtual {v1, v9}, LQ0/f;->S0(Z)Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-ne v3, v11, :cond_12

    .line 221
    .line 222
    invoke-virtual {v1, v9, v10}, LQ0/f;->T0(ZI)Z

    .line 223
    .line 224
    .line 225
    move-result v13

    .line 226
    and-int/2addr v2, v13

    .line 227
    move v13, v2

    .line 228
    const/4 v2, 0x1

    .line 229
    goto :goto_9

    .line 230
    :cond_12
    move v13, v2

    .line 231
    move v2, v10

    .line 232
    :goto_9
    if-ne v4, v11, :cond_13

    .line 233
    .line 234
    const/4 v14, 0x1

    .line 235
    invoke-virtual {v1, v9, v14}, LQ0/f;->T0(ZI)Z

    .line 236
    .line 237
    .line 238
    move-result v9

    .line 239
    and-int/2addr v9, v13

    .line 240
    add-int/lit8 v2, v2, 0x1

    .line 241
    .line 242
    move/from16 v19, v9

    .line 243
    .line 244
    move v9, v2

    .line 245
    move/from16 v2, v19

    .line 246
    .line 247
    goto :goto_a

    .line 248
    :cond_13
    move v9, v2

    .line 249
    move v2, v13

    .line 250
    :goto_a
    if-eqz v2, :cond_17

    .line 251
    .line 252
    if-ne v3, v11, :cond_14

    .line 253
    .line 254
    const/4 v3, 0x1

    .line 255
    goto :goto_b

    .line 256
    :cond_14
    move v3, v10

    .line 257
    :goto_b
    if-ne v4, v11, :cond_15

    .line 258
    .line 259
    const/4 v4, 0x1

    .line 260
    goto :goto_c

    .line 261
    :cond_15
    move v4, v10

    .line 262
    :goto_c
    invoke-virtual {v1, v3, v4}, LQ0/f;->I0(ZZ)V

    .line 263
    .line 264
    .line 265
    goto :goto_d

    .line 266
    :cond_16
    move v2, v10

    .line 267
    move v9, v2

    .line 268
    :cond_17
    :goto_d
    const-wide/16 v3, 0x0

    .line 269
    .line 270
    if-eqz v2, :cond_19

    .line 271
    .line 272
    if-eq v9, v12, :cond_18

    .line 273
    .line 274
    goto :goto_e

    .line 275
    :cond_18
    return-wide v3

    .line 276
    :cond_19
    :goto_e
    if-lez v6, :cond_1a

    .line 277
    .line 278
    invoke-direct/range {p0 .. p1}, LR0/b;->b(LQ0/f;)V

    .line 279
    .line 280
    .line 281
    :cond_1a
    invoke-virtual {v1}, LQ0/f;->V0()I

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    iget-object v9, v0, LR0/b;->a:Ljava/util/ArrayList;

    .line 286
    .line 287
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 288
    .line 289
    .line 290
    move-result v9

    .line 291
    if-lez v6, :cond_1b

    .line 292
    .line 293
    const-string v6, "First pass"

    .line 294
    .line 295
    invoke-direct {v0, v1, v6, v7, v8}, LR0/b;->c(LQ0/f;Ljava/lang/String;II)V

    .line 296
    .line 297
    .line 298
    :cond_1b
    if-lez v9, :cond_34

    .line 299
    .line 300
    invoke-virtual {v1}, LQ0/e;->y()LQ0/e$b;

    .line 301
    .line 302
    .line 303
    move-result-object v6

    .line 304
    sget-object v11, LQ0/e$b;->r:LQ0/e$b;

    .line 305
    .line 306
    if-ne v6, v11, :cond_1c

    .line 307
    .line 308
    const/4 v14, 0x1

    .line 309
    goto :goto_f

    .line 310
    :cond_1c
    move v14, v10

    .line 311
    :goto_f
    invoke-virtual {v1}, LQ0/e;->M()LQ0/e$b;

    .line 312
    .line 313
    .line 314
    move-result-object v6

    .line 315
    if-ne v6, v11, :cond_1d

    .line 316
    .line 317
    const/4 v6, 0x1

    .line 318
    goto :goto_10

    .line 319
    :cond_1d
    move v6, v10

    .line 320
    :goto_10
    invoke-virtual {v1}, LQ0/e;->P()I

    .line 321
    .line 322
    .line 323
    move-result v11

    .line 324
    iget-object v13, v0, LR0/b;->c:LQ0/f;

    .line 325
    .line 326
    invoke-virtual {v13}, LQ0/e;->E()I

    .line 327
    .line 328
    .line 329
    move-result v13

    .line 330
    invoke-static {v11, v13}, Ljava/lang/Math;->max(II)I

    .line 331
    .line 332
    .line 333
    move-result v11

    .line 334
    invoke-virtual {v1}, LQ0/e;->v()I

    .line 335
    .line 336
    .line 337
    move-result v13

    .line 338
    iget-object v15, v0, LR0/b;->c:LQ0/f;

    .line 339
    .line 340
    invoke-virtual {v15}, LQ0/e;->D()I

    .line 341
    .line 342
    .line 343
    move-result v15

    .line 344
    invoke-static {v13, v15}, Ljava/lang/Math;->max(II)I

    .line 345
    .line 346
    .line 347
    move-result v13

    .line 348
    move v15, v10

    .line 349
    move/from16 v16, v15

    .line 350
    .line 351
    :goto_11
    if-ge v15, v9, :cond_23

    .line 352
    .line 353
    move-wide/from16 p4, v3

    .line 354
    .line 355
    iget-object v3, v0, LR0/b;->a:Ljava/util/ArrayList;

    .line 356
    .line 357
    invoke-virtual {v3, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    check-cast v3, LQ0/e;

    .line 362
    .line 363
    instance-of v4, v3, LQ0/l;

    .line 364
    .line 365
    if-nez v4, :cond_1e

    .line 366
    .line 367
    move/from16 p6, v6

    .line 368
    .line 369
    goto :goto_13

    .line 370
    :cond_1e
    invoke-virtual {v3}, LQ0/e;->P()I

    .line 371
    .line 372
    .line 373
    move-result v4

    .line 374
    invoke-virtual {v3}, LQ0/e;->v()I

    .line 375
    .line 376
    .line 377
    move-result v10

    .line 378
    const/4 v12, 0x1

    .line 379
    invoke-direct {v0, v5, v3, v12}, LR0/b;->a(LR0/b$b;LQ0/e;Z)Z

    .line 380
    .line 381
    .line 382
    move-result v17

    .line 383
    or-int v12, v16, v17

    .line 384
    .line 385
    move/from16 p6, v6

    .line 386
    .line 387
    invoke-virtual {v3}, LQ0/e;->P()I

    .line 388
    .line 389
    .line 390
    move-result v6

    .line 391
    move/from16 p7, v12

    .line 392
    .line 393
    invoke-virtual {v3}, LQ0/e;->v()I

    .line 394
    .line 395
    .line 396
    move-result v12

    .line 397
    if-eq v6, v4, :cond_20

    .line 398
    .line 399
    invoke-virtual {v3, v6}, LQ0/e;->E0(I)V

    .line 400
    .line 401
    .line 402
    if-eqz v14, :cond_1f

    .line 403
    .line 404
    invoke-virtual {v3}, LQ0/e;->I()I

    .line 405
    .line 406
    .line 407
    move-result v4

    .line 408
    if-le v4, v11, :cond_1f

    .line 409
    .line 410
    invoke-virtual {v3}, LQ0/e;->I()I

    .line 411
    .line 412
    .line 413
    move-result v4

    .line 414
    sget-object v6, LQ0/d$b;->t:LQ0/d$b;

    .line 415
    .line 416
    invoke-virtual {v3, v6}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 417
    .line 418
    .line 419
    move-result-object v6

    .line 420
    invoke-virtual {v6}, LQ0/d;->c()I

    .line 421
    .line 422
    .line 423
    move-result v6

    .line 424
    add-int/2addr v4, v6

    .line 425
    invoke-static {v11, v4}, Ljava/lang/Math;->max(II)I

    .line 426
    .line 427
    .line 428
    move-result v11

    .line 429
    :cond_1f
    const/4 v4, 0x1

    .line 430
    goto :goto_12

    .line 431
    :cond_20
    move/from16 v4, p7

    .line 432
    .line 433
    :goto_12
    if-eq v12, v10, :cond_22

    .line 434
    .line 435
    invoke-virtual {v3, v12}, LQ0/e;->h0(I)V

    .line 436
    .line 437
    .line 438
    if-eqz p6, :cond_21

    .line 439
    .line 440
    invoke-virtual {v3}, LQ0/e;->p()I

    .line 441
    .line 442
    .line 443
    move-result v4

    .line 444
    if-le v4, v13, :cond_21

    .line 445
    .line 446
    invoke-virtual {v3}, LQ0/e;->p()I

    .line 447
    .line 448
    .line 449
    move-result v4

    .line 450
    sget-object v6, LQ0/d$b;->u:LQ0/d$b;

    .line 451
    .line 452
    invoke-virtual {v3, v6}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    invoke-virtual {v6}, LQ0/d;->c()I

    .line 457
    .line 458
    .line 459
    move-result v6

    .line 460
    add-int/2addr v4, v6

    .line 461
    invoke-static {v13, v4}, Ljava/lang/Math;->max(II)I

    .line 462
    .line 463
    .line 464
    move-result v13

    .line 465
    :cond_21
    const/4 v4, 0x1

    .line 466
    :cond_22
    check-cast v3, LQ0/l;

    .line 467
    .line 468
    invoke-virtual {v3}, LQ0/l;->V0()Z

    .line 469
    .line 470
    .line 471
    move-result v3

    .line 472
    or-int v16, v4, v3

    .line 473
    .line 474
    :goto_13
    add-int/lit8 v15, v15, 0x1

    .line 475
    .line 476
    move-wide/from16 v3, p4

    .line 477
    .line 478
    move/from16 v6, p6

    .line 479
    .line 480
    const/4 v10, 0x0

    .line 481
    const/4 v12, 0x2

    .line 482
    goto/16 :goto_11

    .line 483
    .line 484
    :cond_23
    move-wide/from16 p4, v3

    .line 485
    .line 486
    move/from16 p6, v6

    .line 487
    .line 488
    move v4, v12

    .line 489
    const/4 v3, 0x0

    .line 490
    :goto_14
    if-ge v3, v4, :cond_31

    .line 491
    .line 492
    const/4 v6, 0x0

    .line 493
    :goto_15
    if-ge v6, v9, :cond_2f

    .line 494
    .line 495
    iget-object v10, v0, LR0/b;->a:Ljava/util/ArrayList;

    .line 496
    .line 497
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v10

    .line 501
    check-cast v10, LQ0/e;

    .line 502
    .line 503
    instance-of v12, v10, LQ0/i;

    .line 504
    .line 505
    if-eqz v12, :cond_24

    .line 506
    .line 507
    instance-of v12, v10, LQ0/l;

    .line 508
    .line 509
    if-eqz v12, :cond_28

    .line 510
    .line 511
    :cond_24
    instance-of v12, v10, LQ0/h;

    .line 512
    .line 513
    if-eqz v12, :cond_25

    .line 514
    .line 515
    goto :goto_16

    .line 516
    :cond_25
    invoke-virtual {v10}, LQ0/e;->O()I

    .line 517
    .line 518
    .line 519
    move-result v12

    .line 520
    const/16 v15, 0x8

    .line 521
    .line 522
    if-ne v12, v15, :cond_26

    .line 523
    .line 524
    goto :goto_16

    .line 525
    :cond_26
    iget-object v12, v10, LQ0/e;->e:LR0/j;

    .line 526
    .line 527
    iget-object v12, v12, LR0/m;->e:LR0/g;

    .line 528
    .line 529
    iget-boolean v12, v12, LR0/f;->j:Z

    .line 530
    .line 531
    if-eqz v12, :cond_27

    .line 532
    .line 533
    iget-object v12, v10, LQ0/e;->f:LR0/l;

    .line 534
    .line 535
    iget-object v12, v12, LR0/m;->e:LR0/g;

    .line 536
    .line 537
    iget-boolean v12, v12, LR0/f;->j:Z

    .line 538
    .line 539
    if-eqz v12, :cond_27

    .line 540
    .line 541
    goto :goto_16

    .line 542
    :cond_27
    instance-of v12, v10, LQ0/l;

    .line 543
    .line 544
    if-eqz v12, :cond_29

    .line 545
    .line 546
    :cond_28
    :goto_16
    move/from16 v17, v3

    .line 547
    .line 548
    move-object/from16 p10, v5

    .line 549
    .line 550
    goto :goto_17

    .line 551
    :cond_29
    invoke-virtual {v10}, LQ0/e;->P()I

    .line 552
    .line 553
    .line 554
    move-result v12

    .line 555
    invoke-virtual {v10}, LQ0/e;->v()I

    .line 556
    .line 557
    .line 558
    move-result v15

    .line 559
    invoke-virtual {v10}, LQ0/e;->n()I

    .line 560
    .line 561
    .line 562
    move-result v4

    .line 563
    move/from16 v17, v3

    .line 564
    .line 565
    const/4 v3, 0x1

    .line 566
    invoke-direct {v0, v5, v10, v3}, LR0/b;->a(LR0/b$b;LQ0/e;Z)Z

    .line 567
    .line 568
    .line 569
    move-result v18

    .line 570
    or-int v16, v16, v18

    .line 571
    .line 572
    invoke-virtual {v10}, LQ0/e;->P()I

    .line 573
    .line 574
    .line 575
    move-result v3

    .line 576
    move-object/from16 p10, v5

    .line 577
    .line 578
    invoke-virtual {v10}, LQ0/e;->v()I

    .line 579
    .line 580
    .line 581
    move-result v5

    .line 582
    if-eq v3, v12, :cond_2b

    .line 583
    .line 584
    invoke-virtual {v10, v3}, LQ0/e;->E0(I)V

    .line 585
    .line 586
    .line 587
    if-eqz v14, :cond_2a

    .line 588
    .line 589
    invoke-virtual {v10}, LQ0/e;->I()I

    .line 590
    .line 591
    .line 592
    move-result v3

    .line 593
    if-le v3, v11, :cond_2a

    .line 594
    .line 595
    invoke-virtual {v10}, LQ0/e;->I()I

    .line 596
    .line 597
    .line 598
    move-result v3

    .line 599
    sget-object v12, LQ0/d$b;->t:LQ0/d$b;

    .line 600
    .line 601
    invoke-virtual {v10, v12}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 602
    .line 603
    .line 604
    move-result-object v12

    .line 605
    invoke-virtual {v12}, LQ0/d;->c()I

    .line 606
    .line 607
    .line 608
    move-result v12

    .line 609
    add-int/2addr v3, v12

    .line 610
    invoke-static {v11, v3}, Ljava/lang/Math;->max(II)I

    .line 611
    .line 612
    .line 613
    move-result v11

    .line 614
    :cond_2a
    const/16 v16, 0x1

    .line 615
    .line 616
    :cond_2b
    if-eq v5, v15, :cond_2d

    .line 617
    .line 618
    invoke-virtual {v10, v5}, LQ0/e;->h0(I)V

    .line 619
    .line 620
    .line 621
    if-eqz p6, :cond_2c

    .line 622
    .line 623
    invoke-virtual {v10}, LQ0/e;->p()I

    .line 624
    .line 625
    .line 626
    move-result v3

    .line 627
    if-le v3, v13, :cond_2c

    .line 628
    .line 629
    invoke-virtual {v10}, LQ0/e;->p()I

    .line 630
    .line 631
    .line 632
    move-result v3

    .line 633
    sget-object v5, LQ0/d$b;->u:LQ0/d$b;

    .line 634
    .line 635
    invoke-virtual {v10, v5}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 636
    .line 637
    .line 638
    move-result-object v5

    .line 639
    invoke-virtual {v5}, LQ0/d;->c()I

    .line 640
    .line 641
    .line 642
    move-result v5

    .line 643
    add-int/2addr v3, v5

    .line 644
    invoke-static {v13, v3}, Ljava/lang/Math;->max(II)I

    .line 645
    .line 646
    .line 647
    move-result v13

    .line 648
    :cond_2c
    const/16 v16, 0x1

    .line 649
    .line 650
    :cond_2d
    invoke-virtual {v10}, LQ0/e;->S()Z

    .line 651
    .line 652
    .line 653
    move-result v3

    .line 654
    if-eqz v3, :cond_2e

    .line 655
    .line 656
    invoke-virtual {v10}, LQ0/e;->n()I

    .line 657
    .line 658
    .line 659
    move-result v3

    .line 660
    if-eq v4, v3, :cond_2e

    .line 661
    .line 662
    const/16 v16, 0x1

    .line 663
    .line 664
    :cond_2e
    :goto_17
    add-int/lit8 v6, v6, 0x1

    .line 665
    .line 666
    move-object/from16 v5, p10

    .line 667
    .line 668
    move/from16 v3, v17

    .line 669
    .line 670
    const/4 v4, 0x2

    .line 671
    goto/16 :goto_15

    .line 672
    .line 673
    :cond_2f
    move/from16 v17, v3

    .line 674
    .line 675
    move-object/from16 p10, v5

    .line 676
    .line 677
    if-eqz v16, :cond_30

    .line 678
    .line 679
    const-string v3, "intermediate pass"

    .line 680
    .line 681
    invoke-direct {v0, v1, v3, v7, v8}, LR0/b;->c(LQ0/f;Ljava/lang/String;II)V

    .line 682
    .line 683
    .line 684
    const/16 v16, 0x0

    .line 685
    .line 686
    :cond_30
    add-int/lit8 v3, v17, 0x1

    .line 687
    .line 688
    move-object/from16 v5, p10

    .line 689
    .line 690
    const/4 v4, 0x2

    .line 691
    goto/16 :goto_14

    .line 692
    .line 693
    :cond_31
    if-eqz v16, :cond_35

    .line 694
    .line 695
    const-string v3, "2nd pass"

    .line 696
    .line 697
    invoke-direct {v0, v1, v3, v7, v8}, LR0/b;->c(LQ0/f;Ljava/lang/String;II)V

    .line 698
    .line 699
    .line 700
    invoke-virtual {v1}, LQ0/e;->P()I

    .line 701
    .line 702
    .line 703
    move-result v3

    .line 704
    if-ge v3, v11, :cond_32

    .line 705
    .line 706
    invoke-virtual {v1, v11}, LQ0/e;->E0(I)V

    .line 707
    .line 708
    .line 709
    const/4 v10, 0x1

    .line 710
    goto :goto_18

    .line 711
    :cond_32
    const/4 v10, 0x0

    .line 712
    :goto_18
    invoke-virtual {v1}, LQ0/e;->v()I

    .line 713
    .line 714
    .line 715
    move-result v3

    .line 716
    if-ge v3, v13, :cond_33

    .line 717
    .line 718
    invoke-virtual {v1, v13}, LQ0/e;->h0(I)V

    .line 719
    .line 720
    .line 721
    const/4 v11, 0x1

    .line 722
    goto :goto_19

    .line 723
    :cond_33
    move v11, v10

    .line 724
    :goto_19
    if-eqz v11, :cond_35

    .line 725
    .line 726
    const-string v3, "3rd pass"

    .line 727
    .line 728
    invoke-direct {v0, v1, v3, v7, v8}, LR0/b;->c(LQ0/f;Ljava/lang/String;II)V

    .line 729
    .line 730
    .line 731
    goto :goto_1a

    .line 732
    :cond_34
    move-wide/from16 p4, v3

    .line 733
    .line 734
    :cond_35
    :goto_1a
    invoke-virtual {v1, v2}, LQ0/f;->g1(I)V

    .line 735
    .line 736
    .line 737
    return-wide p4
.end method

.method public e(LQ0/f;)V
    .locals 6

    .line 1
    iget-object v0, p0, LR0/b;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LQ0/m;->w0:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_2

    .line 14
    .line 15
    iget-object v2, p1, LQ0/m;->w0:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, LQ0/e;

    .line 22
    .line 23
    invoke-virtual {v2}, LQ0/e;->y()LQ0/e$b;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    sget-object v4, LQ0/e$b;->s:LQ0/e$b;

    .line 28
    .line 29
    if-eq v3, v4, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2}, LQ0/e;->y()LQ0/e$b;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    sget-object v5, LQ0/e$b;->t:LQ0/e$b;

    .line 36
    .line 37
    if-eq v3, v5, :cond_0

    .line 38
    .line 39
    invoke-virtual {v2}, LQ0/e;->M()LQ0/e$b;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eq v3, v4, :cond_0

    .line 44
    .line 45
    invoke-virtual {v2}, LQ0/e;->M()LQ0/e$b;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    if-ne v3, v5, :cond_1

    .line 50
    .line 51
    :cond_0
    iget-object v3, p0, LR0/b;->a:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-virtual {p1}, LQ0/f;->X0()V

    .line 60
    .line 61
    .line 62
    return-void
.end method
