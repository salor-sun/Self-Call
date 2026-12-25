.class public abstract Ly/n;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static synthetic a(Lm0/s;Lab/o;Lm0/z;LK0/b;)Lm0/t;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Ly/n;->d(Lm0/s;Lab/o;Lm0/z;LK0/b;)Lm0/t;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/e;LT/d;ZLab/o;IILG/m;I)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Ly/n;->e(Landroidx/compose/ui/e;LT/d;ZLab/o;IILG/m;I)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/e;LT/d;ZLab/o;LG/m;II)V
    .locals 16

    .line 1
    move-object/from16 v4, p3

    .line 2
    .line 3
    move/from16 v5, p5

    .line 4
    .line 5
    const v0, 0x16a877ea

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p4

    .line 9
    .line 10
    invoke-interface {v1, v0}, LG/m;->j(I)LG/m;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, p6, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v3, v5, 0x6

    .line 19
    .line 20
    move v6, v3

    .line 21
    move-object/from16 v3, p0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v3, v5, 0x6

    .line 25
    .line 26
    if-nez v3, :cond_2

    .line 27
    .line 28
    move-object/from16 v3, p0

    .line 29
    .line 30
    invoke-interface {v1, v3}, LG/m;->W(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_1

    .line 35
    .line 36
    const/4 v6, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v6, 0x2

    .line 39
    :goto_0
    or-int/2addr v6, v5

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v3, p0

    .line 42
    .line 43
    move v6, v5

    .line 44
    :goto_1
    and-int/lit8 v7, p6, 0x2

    .line 45
    .line 46
    if-eqz v7, :cond_4

    .line 47
    .line 48
    or-int/lit8 v6, v6, 0x30

    .line 49
    .line 50
    :cond_3
    move-object/from16 v8, p1

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    and-int/lit8 v8, v5, 0x30

    .line 54
    .line 55
    if-nez v8, :cond_3

    .line 56
    .line 57
    move-object/from16 v8, p1

    .line 58
    .line 59
    invoke-interface {v1, v8}, LG/m;->W(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    if-eqz v9, :cond_5

    .line 64
    .line 65
    const/16 v9, 0x20

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_5
    const/16 v9, 0x10

    .line 69
    .line 70
    :goto_2
    or-int/2addr v6, v9

    .line 71
    :goto_3
    and-int/lit8 v9, p6, 0x4

    .line 72
    .line 73
    if-eqz v9, :cond_7

    .line 74
    .line 75
    or-int/lit16 v6, v6, 0x180

    .line 76
    .line 77
    :cond_6
    move/from16 v10, p2

    .line 78
    .line 79
    goto :goto_5

    .line 80
    :cond_7
    and-int/lit16 v10, v5, 0x180

    .line 81
    .line 82
    if-nez v10, :cond_6

    .line 83
    .line 84
    move/from16 v10, p2

    .line 85
    .line 86
    invoke-interface {v1, v10}, LG/m;->a(Z)Z

    .line 87
    .line 88
    .line 89
    move-result v11

    .line 90
    if-eqz v11, :cond_8

    .line 91
    .line 92
    const/16 v11, 0x100

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_8
    const/16 v11, 0x80

    .line 96
    .line 97
    :goto_4
    or-int/2addr v6, v11

    .line 98
    :goto_5
    and-int/lit8 v11, p6, 0x8

    .line 99
    .line 100
    const/16 v12, 0x800

    .line 101
    .line 102
    if-eqz v11, :cond_9

    .line 103
    .line 104
    or-int/lit16 v6, v6, 0xc00

    .line 105
    .line 106
    goto :goto_7

    .line 107
    :cond_9
    and-int/lit16 v11, v5, 0xc00

    .line 108
    .line 109
    if-nez v11, :cond_b

    .line 110
    .line 111
    invoke-interface {v1, v4}, LG/m;->E(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v11

    .line 115
    if-eqz v11, :cond_a

    .line 116
    .line 117
    move v11, v12

    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/16 v11, 0x400

    .line 120
    .line 121
    :goto_6
    or-int/2addr v6, v11

    .line 122
    :cond_b
    :goto_7
    and-int/lit16 v11, v6, 0x493

    .line 123
    .line 124
    const/16 v13, 0x492

    .line 125
    .line 126
    const/4 v14, 0x0

    .line 127
    const/4 v15, 0x1

    .line 128
    if-eq v11, v13, :cond_c

    .line 129
    .line 130
    move v11, v15

    .line 131
    goto :goto_8

    .line 132
    :cond_c
    move v11, v14

    .line 133
    :goto_8
    and-int/lit8 v13, v6, 0x1

    .line 134
    .line 135
    invoke-interface {v1, v11, v13}, LG/m;->p(ZI)Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-eqz v11, :cond_14

    .line 140
    .line 141
    if-eqz v2, :cond_d

    .line 142
    .line 143
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 144
    .line 145
    goto :goto_9

    .line 146
    :cond_d
    move-object v2, v3

    .line 147
    :goto_9
    if-eqz v7, :cond_e

    .line 148
    .line 149
    sget-object v3, LT/d;->a:LT/d$a;

    .line 150
    .line 151
    invoke-virtual {v3}, LT/d$a;->n()LT/d;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    goto :goto_a

    .line 156
    :cond_e
    move-object v3, v8

    .line 157
    :goto_a
    if-eqz v9, :cond_f

    .line 158
    .line 159
    move v10, v14

    .line 160
    :cond_f
    invoke-static {}, LG/w;->L()Z

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    if-eqz v7, :cond_10

    .line 165
    .line 166
    const/4 v7, -0x1

    .line 167
    const-string v8, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:61)"

    .line 168
    .line 169
    invoke-static {v0, v6, v7, v8}, LG/w;->U(IIILjava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :cond_10
    invoke-static {v3, v10}, Ly/f;->i(LT/d;Z)Lm0/s;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    and-int/lit16 v7, v6, 0x1c00

    .line 177
    .line 178
    if-ne v7, v12, :cond_11

    .line 179
    .line 180
    goto :goto_b

    .line 181
    :cond_11
    move v15, v14

    .line 182
    :goto_b
    invoke-interface {v1, v0}, LG/m;->W(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v7

    .line 186
    or-int/2addr v7, v15

    .line 187
    invoke-interface {v1}, LG/m;->C()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v8

    .line 191
    if-nez v7, :cond_12

    .line 192
    .line 193
    sget-object v7, LG/m;->a:LG/m$a;

    .line 194
    .line 195
    invoke-virtual {v7}, LG/m$a;->a()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    if-ne v8, v7, :cond_13

    .line 200
    .line 201
    :cond_12
    new-instance v8, Ly/l;

    .line 202
    .line 203
    invoke-direct {v8, v0, v4}, Ly/l;-><init>(Lm0/s;Lab/o;)V

    .line 204
    .line 205
    .line 206
    invoke-interface {v1, v8}, LG/m;->u(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_13
    check-cast v8, Lkotlin/jvm/functions/Function2;

    .line 210
    .line 211
    and-int/lit8 v0, v6, 0xe

    .line 212
    .line 213
    invoke-static {v2, v8, v1, v0, v14}, Landroidx/compose/ui/layout/v;->a(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;LG/m;II)V

    .line 214
    .line 215
    .line 216
    invoke-static {}, LG/w;->L()Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_15

    .line 221
    .line 222
    invoke-static {}, LG/w;->T()V

    .line 223
    .line 224
    .line 225
    goto :goto_c

    .line 226
    :cond_14
    invoke-interface {v1}, LG/m;->M()V

    .line 227
    .line 228
    .line 229
    move-object v2, v3

    .line 230
    move-object v3, v8

    .line 231
    :cond_15
    :goto_c
    invoke-interface {v1}, LG/m;->m()LG/w1;

    .line 232
    .line 233
    .line 234
    move-result-object v7

    .line 235
    if-eqz v7, :cond_16

    .line 236
    .line 237
    new-instance v0, Ly/m;

    .line 238
    .line 239
    move/from16 v6, p6

    .line 240
    .line 241
    move-object v1, v2

    .line 242
    move-object v2, v3

    .line 243
    move v3, v10

    .line 244
    invoke-direct/range {v0 .. v6}, Ly/m;-><init>(Landroidx/compose/ui/e;LT/d;ZLab/o;II)V

    .line 245
    .line 246
    .line 247
    invoke-interface {v7, v0}, LG/w1;->a(Lkotlin/jvm/functions/Function2;)V

    .line 248
    .line 249
    .line 250
    :cond_16
    return-void
.end method

.method private static final d(Lm0/s;Lab/o;Lm0/z;LK0/b;)Lm0/t;
    .locals 4

    .line 1
    new-instance v0, Ly/p;

    .line 2
    .line 3
    invoke-virtual {p3}, LK0/b;->q()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, p2, v1, v2, v3}, Ly/p;-><init>(LK0/d;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LMa/D;->a:LMa/D;

    .line 12
    .line 13
    new-instance v2, Ly/n$a;

    .line 14
    .line 15
    invoke-direct {v2, p1, v0}, Ly/n$a;-><init>(Lab/o;Ly/p;)V

    .line 16
    .line 17
    .line 18
    const p1, -0x19bf96da

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    invoke-static {p1, v0, v2}, LO/g;->c(IZLjava/lang/Object;)LO/b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p2, v1, p1}, Lm0/z;->J(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p3}, LK0/b;->q()J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    invoke-interface {p0, p2, p1, v0, v1}, Lm0/s;->d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method private static final e(Landroidx/compose/ui/e;LT/d;ZLab/o;IILG/m;I)LMa/D;
    .locals 7

    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-static {p4}, LG/b1;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Ly/n;->c(Landroidx/compose/ui/e;LT/d;ZLab/o;LG/m;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, LMa/D;->a:LMa/D;

    .line 17
    .line 18
    return-object p0
.end method
