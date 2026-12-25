.class public abstract LB/o;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method private static final A(Landroidx/compose/ui/e;Ly0/d;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Ly0/R0;IZIILB0/h$b;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;IIILG/m;I)LMa/D;
    .locals 20

    .line 1
    or-int/lit8 v0, p15, 0x1

    .line 2
    .line 3
    invoke-static {v0}, LG/b1;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result v17

    .line 7
    invoke-static/range {p16 .. p16}, LG/b1;->a(I)I

    .line 8
    .line 9
    .line 10
    move-result v18

    .line 11
    move-object/from16 v1, p0

    .line 12
    .line 13
    move-object/from16 v2, p1

    .line 14
    .line 15
    move-object/from16 v3, p2

    .line 16
    .line 17
    move/from16 v4, p3

    .line 18
    .line 19
    move-object/from16 v5, p4

    .line 20
    .line 21
    move-object/from16 v6, p5

    .line 22
    .line 23
    move/from16 v7, p6

    .line 24
    .line 25
    move/from16 v8, p7

    .line 26
    .line 27
    move/from16 v9, p8

    .line 28
    .line 29
    move/from16 v10, p9

    .line 30
    .line 31
    move-object/from16 v11, p10

    .line 32
    .line 33
    move-object/from16 v12, p11

    .line 34
    .line 35
    move-object/from16 v13, p12

    .line 36
    .line 37
    move-object/from16 v14, p13

    .line 38
    .line 39
    move-object/from16 v15, p14

    .line 40
    .line 41
    move/from16 v19, p17

    .line 42
    .line 43
    move-object/from16 v16, p18

    .line 44
    .line 45
    invoke-static/range {v1 .. v19}, LB/o;->s(Landroidx/compose/ui/e;Ly0/d;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Ly0/R0;IZIILB0/h$b;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;LG/m;III)V

    .line 46
    .line 47
    .line 48
    sget-object v0, LMa/D;->a:LMa/D;

    .line 49
    .line 50
    return-object v0
.end method

.method public static final synthetic B(Ljava/util/List;Lab/a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LB/o;->C(Ljava/util/List;Lab/a;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final C(Ljava/util/List;Lab/a;)Ljava/util/List;
    .locals 10

    .line 1
    invoke-interface {p1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    new-instance p1, LB/V;

    .line 14
    .line 15
    invoke-direct {p1}, LB/V;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x0

    .line 32
    :goto_0
    if-ge v2, v1, :cond_0

    .line 33
    .line 34
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Lm0/r;

    .line 39
    .line 40
    invoke-interface {v3}, Lm0/g;->b()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    const-string v5, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier"

    .line 45
    .line 46
    invoke-static {v4, v5}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast v4, LB/W;

    .line 50
    .line 51
    invoke-virtual {v4}, LB/W;->e()LB/X;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-interface {v4, p1}, LB/X;->a(LB/V;)LB/U;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    sget-object v5, LK0/b;->b:LK0/b$a;

    .line 60
    .line 61
    invoke-virtual {v4}, LB/U;->c()I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    invoke-virtual {v4}, LB/U;->c()I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    invoke-virtual {v4}, LB/U;->a()I

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    invoke-virtual {v4}, LB/U;->a()I

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    invoke-virtual {v5, v6, v7, v8, v9}, LK0/b$a;->b(IIII)J

    .line 78
    .line 79
    .line 80
    move-result-wide v5

    .line 81
    invoke-interface {v3, v5, v6}, Lm0/r;->U(J)Landroidx/compose/ui/layout/m;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    new-instance v5, Lkotlin/Pair;

    .line 86
    .line 87
    invoke-virtual {v4}, LB/U;->b()Lab/a;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-direct {v5, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v0, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    add-int/lit8 v2, v2, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    return-object v0

    .line 101
    :cond_1
    const/4 p0, 0x0

    .line 102
    return-object p0
.end method

.method private static final D(Landroidx/compose/ui/e;Ly0/d;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILB0/h$b;Ljava/util/List;Lkotlin/jvm/functions/Function1;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;)Landroidx/compose/ui/e;
    .locals 16

    .line 1
    new-instance v0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;

    const/4 v11, 0x0

    const/4 v15, 0x0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v3, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v12, p12

    move-object/from16 v14, p13

    move-object/from16 v13, p14

    invoke-direct/range {v0 .. v15}, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;-><init>(Ly0/d;Ly0/R0;LB0/h$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;LC/g;La0/c0;LB/A;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 2
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    move-object/from16 v2, p0

    invoke-interface {v2, v1}, Landroidx/compose/ui/e;->c(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    move-result-object v1

    invoke-interface {v1, v0}, Landroidx/compose/ui/e;->c(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic a(LG/z0;Landroidx/compose/foundation/text/modifiers/b$a;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LB/o;->o(LG/z0;Landroidx/compose/foundation/text/modifiers/b$a;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;La0/c0;LB/A;IIILG/m;I)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p15}, LB/o;->p(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;La0/c0;LB/A;IIILG/m;I)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Ly0/d;)Ly0/d;
    .locals 0

    .line 1
    invoke-static {p0}, LB/o;->u(Ly0/d;)Ly0/d;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(LB/P;Lkotlin/jvm/functions/Function1;Ly0/N0;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LB/o;->w(LB/P;Lkotlin/jvm/functions/Function1;Ly0/N0;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic e(LB/P;Ly0/d;)Ly0/d;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LB/o;->t(LB/P;Ly0/d;)Ly0/d;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic f(LB/P;)Z
    .locals 0

    .line 1
    invoke-static {p0}, LB/o;->x(LB/P;)Z

    move-result p0

    return p0
.end method

.method public static synthetic g(LB/P;)Z
    .locals 0

    .line 1
    invoke-static {p0}, LB/o;->y(LB/P;)Z

    move-result p0

    return p0
.end method

.method public static synthetic h(LG/z0;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, LB/o;->z(LG/z0;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic i(LG/z0;Ljava/util/List;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LB/o;->v(LG/z0;Ljava/util/List;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/ui/e;Ly0/d;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Ly0/R0;IZIILB0/h$b;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;IIILG/m;I)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p19}, LB/o;->A(Landroidx/compose/ui/e;Ly0/d;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Ly0/R0;IZIILB0/h$b;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;IIILG/m;I)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic k(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;IILG/m;I)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p11}, LB/o;->n(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;IILG/m;I)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic l(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;LG/m;II)V
    .locals 27

    .line 1
    move/from16 v9, p9

    .line 2
    .line 3
    move/from16 v10, p10

    .line 4
    .line 5
    const v0, -0x26a8f0e8

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p8

    .line 9
    .line 10
    invoke-interface {v1, v0}, LG/m;->j(I)LG/m;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v2, v9, 0x6

    .line 19
    .line 20
    move-object/from16 v11, p0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v9, 0x6

    .line 24
    .line 25
    move-object/from16 v11, p0

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    invoke-interface {v1, v11}, LG/m;->W(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v9

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v9

    .line 41
    :goto_1
    and-int/lit8 v3, v10, 0x2

    .line 42
    .line 43
    if-eqz v3, :cond_4

    .line 44
    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 46
    .line 47
    :cond_3
    move-object/from16 v4, p1

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    and-int/lit8 v4, v9, 0x30

    .line 51
    .line 52
    if-nez v4, :cond_3

    .line 53
    .line 54
    move-object/from16 v4, p1

    .line 55
    .line 56
    invoke-interface {v1, v4}, LG/m;->W(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_5

    .line 61
    .line 62
    const/16 v5, 0x20

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_5
    const/16 v5, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v2, v5

    .line 68
    :goto_3
    and-int/lit8 v5, v10, 0x4

    .line 69
    .line 70
    if-eqz v5, :cond_7

    .line 71
    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v6, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v6, v9, 0x180

    .line 78
    .line 79
    if-nez v6, :cond_6

    .line 80
    .line 81
    move-object/from16 v6, p2

    .line 82
    .line 83
    invoke-interface {v1, v6}, LG/m;->W(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_8

    .line 88
    .line 89
    const/16 v7, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v7, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v2, v7

    .line 95
    :goto_5
    and-int/lit8 v7, v10, 0x8

    .line 96
    .line 97
    if-eqz v7, :cond_a

    .line 98
    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 100
    .line 101
    :cond_9
    move-object/from16 v8, p3

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v8, v9, 0xc00

    .line 105
    .line 106
    if-nez v8, :cond_9

    .line 107
    .line 108
    move-object/from16 v8, p3

    .line 109
    .line 110
    invoke-interface {v1, v8}, LG/m;->E(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v12

    .line 114
    if-eqz v12, :cond_b

    .line 115
    .line 116
    const/16 v12, 0x800

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v12, 0x400

    .line 120
    .line 121
    :goto_6
    or-int/2addr v2, v12

    .line 122
    :goto_7
    and-int/lit8 v12, v10, 0x10

    .line 123
    .line 124
    if-eqz v12, :cond_d

    .line 125
    .line 126
    or-int/lit16 v2, v2, 0x6000

    .line 127
    .line 128
    :cond_c
    move/from16 v13, p4

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :cond_d
    and-int/lit16 v13, v9, 0x6000

    .line 132
    .line 133
    if-nez v13, :cond_c

    .line 134
    .line 135
    move/from16 v13, p4

    .line 136
    .line 137
    invoke-interface {v1, v13}, LG/m;->e(I)Z

    .line 138
    .line 139
    .line 140
    move-result v14

    .line 141
    if-eqz v14, :cond_e

    .line 142
    .line 143
    const/16 v14, 0x4000

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/16 v14, 0x2000

    .line 147
    .line 148
    :goto_8
    or-int/2addr v2, v14

    .line 149
    :goto_9
    and-int/lit8 v14, v10, 0x20

    .line 150
    .line 151
    const/high16 v15, 0x30000

    .line 152
    .line 153
    if-eqz v14, :cond_10

    .line 154
    .line 155
    or-int/2addr v2, v15

    .line 156
    :cond_f
    move/from16 v15, p5

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v15, v9

    .line 160
    if-nez v15, :cond_f

    .line 161
    .line 162
    move/from16 v15, p5

    .line 163
    .line 164
    invoke-interface {v1, v15}, LG/m;->a(Z)Z

    .line 165
    .line 166
    .line 167
    move-result v16

    .line 168
    if-eqz v16, :cond_11

    .line 169
    .line 170
    const/high16 v16, 0x20000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v16, 0x10000

    .line 174
    .line 175
    :goto_a
    or-int v2, v2, v16

    .line 176
    .line 177
    :goto_b
    and-int/lit8 v16, v10, 0x40

    .line 178
    .line 179
    const/high16 v17, 0x180000

    .line 180
    .line 181
    if-eqz v16, :cond_12

    .line 182
    .line 183
    or-int v2, v2, v17

    .line 184
    .line 185
    move/from16 v0, p6

    .line 186
    .line 187
    goto :goto_d

    .line 188
    :cond_12
    and-int v17, v9, v17

    .line 189
    .line 190
    move/from16 v0, p6

    .line 191
    .line 192
    if-nez v17, :cond_14

    .line 193
    .line 194
    invoke-interface {v1, v0}, LG/m;->e(I)Z

    .line 195
    .line 196
    .line 197
    move-result v18

    .line 198
    if-eqz v18, :cond_13

    .line 199
    .line 200
    const/high16 v18, 0x100000

    .line 201
    .line 202
    goto :goto_c

    .line 203
    :cond_13
    const/high16 v18, 0x80000

    .line 204
    .line 205
    :goto_c
    or-int v2, v2, v18

    .line 206
    .line 207
    :cond_14
    :goto_d
    and-int/lit16 v0, v10, 0x80

    .line 208
    .line 209
    const/high16 v18, 0xc00000

    .line 210
    .line 211
    if-eqz v0, :cond_16

    .line 212
    .line 213
    or-int v2, v2, v18

    .line 214
    .line 215
    :cond_15
    move/from16 v19, v0

    .line 216
    .line 217
    move-object/from16 v0, p7

    .line 218
    .line 219
    goto :goto_f

    .line 220
    :cond_16
    and-int v19, v9, v18

    .line 221
    .line 222
    if-nez v19, :cond_15

    .line 223
    .line 224
    move/from16 v19, v0

    .line 225
    .line 226
    move-object/from16 v0, p7

    .line 227
    .line 228
    invoke-interface {v1, v0}, LG/m;->E(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v20

    .line 232
    if-eqz v20, :cond_17

    .line 233
    .line 234
    const/high16 v20, 0x800000

    .line 235
    .line 236
    goto :goto_e

    .line 237
    :cond_17
    const/high16 v20, 0x400000

    .line 238
    .line 239
    :goto_e
    or-int v2, v2, v20

    .line 240
    .line 241
    :goto_f
    const v20, 0x492493

    .line 242
    .line 243
    .line 244
    and-int v0, v2, v20

    .line 245
    .line 246
    move/from16 p8, v3

    .line 247
    .line 248
    const v3, 0x492492

    .line 249
    .line 250
    .line 251
    const/16 v20, 0x1

    .line 252
    .line 253
    if-eq v0, v3, :cond_18

    .line 254
    .line 255
    move/from16 v0, v20

    .line 256
    .line 257
    goto :goto_10

    .line 258
    :cond_18
    const/4 v0, 0x0

    .line 259
    :goto_10
    and-int/lit8 v3, v2, 0x1

    .line 260
    .line 261
    invoke-interface {v1, v0, v3}, LG/m;->p(ZI)Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-eqz v0, :cond_22

    .line 266
    .line 267
    if-eqz p8, :cond_19

    .line 268
    .line 269
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 270
    .line 271
    move/from16 v26, v12

    .line 272
    .line 273
    move-object v12, v0

    .line 274
    move/from16 v0, v26

    .line 275
    .line 276
    goto :goto_11

    .line 277
    :cond_19
    move v0, v12

    .line 278
    move-object v12, v4

    .line 279
    :goto_11
    if-eqz v5, :cond_1a

    .line 280
    .line 281
    sget-object v3, Ly0/R0;->d:Ly0/R0$a;

    .line 282
    .line 283
    invoke-virtual {v3}, Ly0/R0$a;->a()Ly0/R0;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    move-object v13, v3

    .line 288
    goto :goto_12

    .line 289
    :cond_1a
    move-object v13, v6

    .line 290
    :goto_12
    if-eqz v7, :cond_1b

    .line 291
    .line 292
    const/4 v3, 0x0

    .line 293
    move/from16 v26, v14

    .line 294
    .line 295
    move-object v14, v3

    .line 296
    move/from16 v3, v26

    .line 297
    .line 298
    goto :goto_13

    .line 299
    :cond_1b
    move v3, v14

    .line 300
    move-object v14, v8

    .line 301
    :goto_13
    if-eqz v0, :cond_1c

    .line 302
    .line 303
    sget-object v0, LI0/s;->a:LI0/s$a;

    .line 304
    .line 305
    invoke-virtual {v0}, LI0/s$a;->a()I

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    move v15, v0

    .line 310
    goto :goto_14

    .line 311
    :cond_1c
    move/from16 v15, p4

    .line 312
    .line 313
    :goto_14
    move/from16 v0, v16

    .line 314
    .line 315
    if-eqz v3, :cond_1d

    .line 316
    .line 317
    move/from16 v16, v20

    .line 318
    .line 319
    goto :goto_15

    .line 320
    :cond_1d
    move/from16 v16, p5

    .line 321
    .line 322
    :goto_15
    if-eqz v0, :cond_1e

    .line 323
    .line 324
    const v0, 0x7fffffff

    .line 325
    .line 326
    .line 327
    move/from16 v17, v0

    .line 328
    .line 329
    :goto_16
    const v0, -0x26a8f0e8

    .line 330
    .line 331
    .line 332
    goto :goto_17

    .line 333
    :cond_1e
    move/from16 v17, p6

    .line 334
    .line 335
    goto :goto_16

    .line 336
    :goto_17
    if-eqz v19, :cond_1f

    .line 337
    .line 338
    invoke-static {}, LNa/O;->i()Ljava/util/Map;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    move-object/from16 v19, v3

    .line 343
    .line 344
    goto :goto_18

    .line 345
    :cond_1f
    move-object/from16 v19, p7

    .line 346
    .line 347
    :goto_18
    invoke-static {}, LG/w;->L()Z

    .line 348
    .line 349
    .line 350
    move-result v3

    .line 351
    if-eqz v3, :cond_20

    .line 352
    .line 353
    const/4 v3, -0x1

    .line 354
    const-string v4, "androidx.compose.foundation.text.BasicText (BasicText.kt:408)"

    .line 355
    .line 356
    invoke-static {v0, v2, v3, v4}, LG/w;->U(IIILjava/lang/String;)V

    .line 357
    .line 358
    .line 359
    :cond_20
    and-int/lit8 v0, v2, 0xe

    .line 360
    .line 361
    or-int v0, v0, v18

    .line 362
    .line 363
    and-int/lit8 v3, v2, 0x70

    .line 364
    .line 365
    or-int/2addr v0, v3

    .line 366
    and-int/lit16 v3, v2, 0x380

    .line 367
    .line 368
    or-int/2addr v0, v3

    .line 369
    and-int/lit16 v3, v2, 0x1c00

    .line 370
    .line 371
    or-int/2addr v0, v3

    .line 372
    const v3, 0xe000

    .line 373
    .line 374
    .line 375
    and-int/2addr v3, v2

    .line 376
    or-int/2addr v0, v3

    .line 377
    const/high16 v3, 0x70000

    .line 378
    .line 379
    and-int/2addr v3, v2

    .line 380
    or-int/2addr v0, v3

    .line 381
    const/high16 v3, 0x380000

    .line 382
    .line 383
    and-int/2addr v3, v2

    .line 384
    or-int/2addr v0, v3

    .line 385
    shl-int/lit8 v2, v2, 0x3

    .line 386
    .line 387
    const/high16 v3, 0xe000000

    .line 388
    .line 389
    and-int/2addr v2, v3

    .line 390
    or-int v23, v0, v2

    .line 391
    .line 392
    const/16 v24, 0x0

    .line 393
    .line 394
    const/16 v25, 0x600

    .line 395
    .line 396
    const/16 v18, 0x1

    .line 397
    .line 398
    const/16 v20, 0x0

    .line 399
    .line 400
    const/16 v21, 0x0

    .line 401
    .line 402
    move-object/from16 v22, v1

    .line 403
    .line 404
    invoke-static/range {v11 .. v25}, LB/o;->m(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;La0/c0;LB/A;LG/m;III)V

    .line 405
    .line 406
    .line 407
    invoke-static {}, LG/w;->L()Z

    .line 408
    .line 409
    .line 410
    move-result v0

    .line 411
    if-eqz v0, :cond_21

    .line 412
    .line 413
    invoke-static {}, LG/w;->T()V

    .line 414
    .line 415
    .line 416
    :cond_21
    move-object v2, v12

    .line 417
    move-object v3, v13

    .line 418
    move-object v4, v14

    .line 419
    move v5, v15

    .line 420
    move/from16 v6, v16

    .line 421
    .line 422
    move/from16 v7, v17

    .line 423
    .line 424
    move-object/from16 v8, v19

    .line 425
    .line 426
    goto :goto_19

    .line 427
    :cond_22
    move-object/from16 v22, v1

    .line 428
    .line 429
    invoke-interface/range {v22 .. v22}, LG/m;->M()V

    .line 430
    .line 431
    .line 432
    move/from16 v5, p4

    .line 433
    .line 434
    move/from16 v7, p6

    .line 435
    .line 436
    move-object v2, v4

    .line 437
    move-object v3, v6

    .line 438
    move-object v4, v8

    .line 439
    move/from16 v6, p5

    .line 440
    .line 441
    move-object/from16 v8, p7

    .line 442
    .line 443
    :goto_19
    invoke-interface/range {v22 .. v22}, LG/m;->m()LG/w1;

    .line 444
    .line 445
    .line 446
    move-result-object v11

    .line 447
    if-eqz v11, :cond_23

    .line 448
    .line 449
    new-instance v0, LB/d;

    .line 450
    .line 451
    move-object/from16 v1, p0

    .line 452
    .line 453
    invoke-direct/range {v0 .. v10}, LB/d;-><init>(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;II)V

    .line 454
    .line 455
    .line 456
    invoke-interface {v11, v0}, LG/w1;->a(Lkotlin/jvm/functions/Function2;)V

    .line 457
    .line 458
    .line 459
    :cond_23
    return-void
.end method

.method public static final m(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;La0/c0;LB/A;LG/m;III)V
    .locals 37

    move-object/from16 v1, p0

    move-object/from16 v0, p10

    move/from16 v15, p12

    move/from16 v2, p14

    const v3, -0x5013ac4b

    move-object/from16 v4, p11

    .line 1
    invoke-interface {v4, v3}, LG/m;->j(I)LG/m;

    move-result-object v4

    and-int/lit8 v5, v2, 0x1

    if-eqz v5, :cond_0

    or-int/lit8 v5, v15, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v5, v15, 0x6

    if-nez v5, :cond_2

    invoke-interface {v4, v1}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/4 v5, 0x4

    goto :goto_0

    :cond_1
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v15

    goto :goto_1

    :cond_2
    move v5, v15

    :goto_1
    and-int/lit8 v8, v2, 0x2

    if-eqz v8, :cond_4

    or-int/lit8 v5, v5, 0x30

    :cond_3
    move-object/from16 v9, p1

    goto :goto_3

    :cond_4
    and-int/lit8 v9, v15, 0x30

    if-nez v9, :cond_3

    move-object/from16 v9, p1

    invoke-interface {v4, v9}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_5

    const/16 v10, 0x20

    goto :goto_2

    :cond_5
    const/16 v10, 0x10

    :goto_2
    or-int/2addr v5, v10

    :goto_3
    and-int/lit8 v10, v2, 0x4

    if-eqz v10, :cond_7

    or-int/lit16 v5, v5, 0x180

    :cond_6
    move-object/from16 v11, p2

    goto :goto_5

    :cond_7
    and-int/lit16 v11, v15, 0x180

    if-nez v11, :cond_6

    move-object/from16 v11, p2

    invoke-interface {v4, v11}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_8

    const/16 v12, 0x100

    goto :goto_4

    :cond_8
    const/16 v12, 0x80

    :goto_4
    or-int/2addr v5, v12

    :goto_5
    and-int/lit8 v12, v2, 0x8

    if-eqz v12, :cond_a

    or-int/lit16 v5, v5, 0xc00

    :cond_9
    move-object/from16 v13, p3

    goto :goto_7

    :cond_a
    and-int/lit16 v13, v15, 0xc00

    if-nez v13, :cond_9

    move-object/from16 v13, p3

    invoke-interface {v4, v13}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_b

    const/16 v14, 0x800

    goto :goto_6

    :cond_b
    const/16 v14, 0x400

    :goto_6
    or-int/2addr v5, v14

    :goto_7
    and-int/lit8 v14, v2, 0x10

    if-eqz v14, :cond_d

    or-int/lit16 v5, v5, 0x6000

    :cond_c
    move/from16 v6, p4

    goto :goto_9

    :cond_d
    and-int/lit16 v6, v15, 0x6000

    if-nez v6, :cond_c

    move/from16 v6, p4

    invoke-interface {v4, v6}, LG/m;->e(I)Z

    move-result v16

    if-eqz v16, :cond_e

    const/16 v16, 0x4000

    goto :goto_8

    :cond_e
    const/16 v16, 0x2000

    :goto_8
    or-int v5, v5, v16

    :goto_9
    and-int/lit8 v16, v2, 0x20

    const/high16 v17, 0x30000

    if-eqz v16, :cond_f

    or-int v5, v5, v17

    move/from16 v3, p5

    goto :goto_b

    :cond_f
    and-int v17, v15, v17

    move/from16 v3, p5

    if-nez v17, :cond_11

    invoke-interface {v4, v3}, LG/m;->a(Z)Z

    move-result v18

    if-eqz v18, :cond_10

    const/high16 v18, 0x20000

    goto :goto_a

    :cond_10
    const/high16 v18, 0x10000

    :goto_a
    or-int v5, v5, v18

    :cond_11
    :goto_b
    and-int/lit8 v18, v2, 0x40

    const/high16 v19, 0x180000

    if-eqz v18, :cond_12

    or-int v5, v5, v19

    move/from16 v7, p6

    goto :goto_d

    :cond_12
    and-int v19, v15, v19

    move/from16 v7, p6

    if-nez v19, :cond_14

    invoke-interface {v4, v7}, LG/m;->e(I)Z

    move-result v20

    if-eqz v20, :cond_13

    const/high16 v20, 0x100000

    goto :goto_c

    :cond_13
    const/high16 v20, 0x80000

    :goto_c
    or-int v5, v5, v20

    :cond_14
    :goto_d
    and-int/lit16 v1, v2, 0x80

    const/high16 v20, 0xc00000

    if-eqz v1, :cond_16

    or-int v5, v5, v20

    :cond_15
    move/from16 v20, v1

    move/from16 v1, p7

    goto :goto_f

    :cond_16
    and-int v20, v15, v20

    if-nez v20, :cond_15

    move/from16 v20, v1

    move/from16 v1, p7

    invoke-interface {v4, v1}, LG/m;->e(I)Z

    move-result v21

    if-eqz v21, :cond_17

    const/high16 v21, 0x800000

    goto :goto_e

    :cond_17
    const/high16 v21, 0x400000

    :goto_e
    or-int v5, v5, v21

    :goto_f
    and-int/lit16 v1, v2, 0x100

    const/high16 v21, 0x6000000

    if-eqz v1, :cond_19

    or-int v5, v5, v21

    :cond_18
    move/from16 v21, v1

    move-object/from16 v1, p8

    goto :goto_11

    :cond_19
    and-int v21, v15, v21

    if-nez v21, :cond_18

    move/from16 v21, v1

    move-object/from16 v1, p8

    invoke-interface {v4, v1}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_1a

    const/high16 v22, 0x4000000

    goto :goto_10

    :cond_1a
    const/high16 v22, 0x2000000

    :goto_10
    or-int v5, v5, v22

    :goto_11
    and-int/lit16 v1, v2, 0x200

    const/high16 v22, 0x30000000

    if-eqz v1, :cond_1c

    or-int v5, v5, v22

    :cond_1b
    move/from16 v22, v1

    move-object/from16 v1, p9

    goto :goto_13

    :cond_1c
    and-int v22, v15, v22

    if-nez v22, :cond_1b

    move/from16 v22, v1

    move-object/from16 v1, p9

    invoke-interface {v4, v1}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_1d

    const/high16 v23, 0x20000000

    goto :goto_12

    :cond_1d
    const/high16 v23, 0x10000000

    :goto_12
    or-int v5, v5, v23

    :goto_13
    and-int/lit16 v1, v2, 0x400

    if-eqz v1, :cond_1e

    or-int/lit8 v23, p13, 0x6

    :goto_14
    move/from16 v0, v23

    goto :goto_17

    :cond_1e
    and-int/lit8 v23, p13, 0x6

    if-nez v23, :cond_21

    and-int/lit8 v23, p13, 0x8

    if-nez v23, :cond_1f

    invoke-interface {v4, v0}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v23

    goto :goto_15

    :cond_1f
    invoke-interface {v4, v0}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v23

    :goto_15
    if-eqz v23, :cond_20

    const/16 v23, 0x4

    goto :goto_16

    :cond_20
    const/16 v23, 0x2

    :goto_16
    or-int v23, p13, v23

    goto :goto_14

    :cond_21
    move/from16 v0, p13

    :goto_17
    const v23, 0x12492493

    move/from16 v24, v1

    and-int v1, v5, v23

    const v2, 0x12492492

    const/16 v23, 0x1

    if-ne v1, v2, :cond_23

    and-int/lit8 v1, v0, 0x3

    const/4 v2, 0x2

    if-eq v1, v2, :cond_22

    goto :goto_18

    :cond_22
    const/4 v1, 0x0

    goto :goto_19

    :cond_23
    :goto_18
    move/from16 v1, v23

    :goto_19
    and-int/lit8 v2, v5, 0x1

    invoke-interface {v4, v1, v2}, LG/m;->p(ZI)Z

    move-result v1

    if-eqz v1, :cond_3a

    if-eqz v8, :cond_24

    .line 2
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    goto :goto_1a

    :cond_24
    move-object/from16 v1, p1

    :goto_1a
    if-eqz v10, :cond_25

    .line 3
    sget-object v2, Ly0/R0;->d:Ly0/R0$a;

    invoke-virtual {v2}, Ly0/R0$a;->a()Ly0/R0;

    move-result-object v2

    goto :goto_1b

    :cond_25
    move-object v2, v11

    :goto_1b
    const/4 v8, 0x0

    if-eqz v12, :cond_26

    move-object v3, v8

    goto :goto_1c

    :cond_26
    move-object v3, v13

    :goto_1c
    if-eqz v14, :cond_27

    .line 4
    sget-object v6, LI0/s;->a:LI0/s$a;

    invoke-virtual {v6}, LI0/s$a;->a()I

    move-result v6

    :cond_27
    if-eqz v16, :cond_28

    move/from16 v10, v23

    goto :goto_1d

    :cond_28
    move/from16 v10, p5

    :goto_1d
    if-eqz v18, :cond_29

    const v7, 0x7fffffff

    :cond_29
    move/from16 v36, v7

    move v7, v6

    move/from16 v6, v36

    move v11, v7

    if-eqz v20, :cond_2a

    move/from16 v7, v23

    goto :goto_1e

    :cond_2a
    move/from16 v7, p7

    :goto_1e
    if-eqz v21, :cond_2b

    .line 5
    invoke-static {}, LNa/O;->i()Ljava/util/Map;

    move-result-object v12

    move-object/from16 v20, v12

    goto :goto_1f

    :cond_2b
    move-object/from16 v20, p8

    :goto_1f
    if-eqz v22, :cond_2c

    move-object v12, v8

    goto :goto_20

    :cond_2c
    move-object/from16 v12, p9

    :goto_20
    if-eqz v24, :cond_2d

    move-object v14, v8

    goto :goto_21

    :cond_2d
    move-object/from16 v14, p10

    .line 6
    :goto_21
    invoke-static {}, LG/w;->L()Z

    move-result v13

    if-eqz v13, :cond_2e

    const-string v13, "androidx.compose.foundation.text.BasicText (BasicText.kt:200)"

    const v9, -0x5013ac4b

    invoke-static {v9, v5, v0, v13}, LG/w;->U(IIILjava/lang/String;)V

    .line 7
    :cond_2e
    invoke-static {v7, v6}, LB/u;->a(II)V

    .line 8
    invoke-static {}, LD/c;->c()LG/W0;

    move-result-object v9

    .line 9
    invoke-interface {v4, v9}, LG/m;->R(LG/D;)Ljava/lang/Object;

    move-result-object v9

    .line 10
    invoke-static {v9}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    const v9, 0x5eb2b9f1

    .line 11
    invoke-interface {v4, v9}, LG/m;->X(I)V

    invoke-interface {v4}, LG/m;->P()V

    const/4 v9, 0x2

    .line 12
    invoke-static/range {p0 .. p0}, LB/c;->d(Ly0/d;)Z

    move-result v19

    .line 13
    invoke-static/range {p0 .. p0}, LC/m;->a(Ly0/d;)Z

    move-result v13

    .line 14
    invoke-static {}, Landroidx/compose/ui/platform/q0;->e()LG/W0;

    move-result-object v9

    .line 15
    invoke-interface {v4, v9}, LG/m;->R(LG/D;)Ljava/lang/Object;

    move-result-object v9

    .line 16
    move-object/from16 v26, v9

    check-cast v26, LB0/h$b;

    const/16 v27, 0x0

    if-nez v19, :cond_33

    if-nez v13, :cond_33

    const v0, 0x5eb67e36

    .line 17
    invoke-interface {v4, v0}, LG/m;->X(I)V

    and-int/lit8 v0, v5, 0xe

    or-int/lit16 v0, v0, 0xc00

    shr-int/lit8 v5, v5, 0x3

    and-int/lit8 v5, v5, 0x70

    or-int/2addr v0, v5

    const/4 v5, 0x0

    move-object/from16 p1, p0

    move/from16 p6, v0

    move-object/from16 p2, v2

    move-object/from16 p5, v4

    move-object/from16 p4, v5

    move-object/from16 p3, v26

    .line 18
    invoke-static/range {p1 .. p6}, LB/r;->c(Ly0/d;Ly0/R0;LB0/h$b;Ljava/util/List;LG/m;I)V

    move-object/from16 v8, p3

    move-object/from16 v31, p5

    move v5, v10

    const/4 v10, 0x0

    const/4 v13, 0x0

    const/4 v9, 0x0

    const/4 v15, 0x0

    move-object v0, v1

    move v4, v11

    move-object/from16 v11, v27

    move-object/from16 v35, v31

    move-object/from16 v1, p0

    .line 19
    invoke-static/range {v0 .. v14}, LB/o;->D(Landroidx/compose/ui/e;Ly0/d;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILB0/h$b;Ljava/util/List;Lkotlin/jvm/functions/Function1;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;)Landroidx/compose/ui/e;

    move-result-object v8

    move-object/from16 v16, v0

    move-object/from16 v18, v3

    move v3, v5

    .line 20
    sget-object v0, LB/t;->a:LB/t;

    move-object/from16 v9, v35

    .line 21
    invoke-static {v9, v15}, LG/h;->b(LG/m;I)J

    move-result-wide v10

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 22
    invoke-static {v9, v8}, Landroidx/compose/ui/c;->e(LG/m;Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    move-result-object v8

    .line 23
    invoke-interface {v9}, LG/m;->s()LG/I;

    move-result-object v10

    .line 24
    sget-object v11, Lo0/g;->k:Lo0/g$a;

    invoke-virtual {v11}, Lo0/g$a;->a()Lab/a;

    move-result-object v13

    .line 25
    invoke-interface {v9}, LG/m;->l()LG/d;

    move-result-object v15

    if-nez v15, :cond_2f

    invoke-static {}, LG/h;->d()V

    .line 26
    :cond_2f
    invoke-interface {v9}, LG/m;->J()V

    .line 27
    invoke-interface {v9}, LG/m;->g()Z

    move-result v15

    if-eqz v15, :cond_30

    .line 28
    invoke-interface {v9, v13}, LG/m;->b(Lab/a;)V

    goto :goto_22

    .line 29
    :cond_30
    invoke-interface {v9}, LG/m;->t()V

    .line 30
    :goto_22
    invoke-static {v9}, LG/g2;->a(LG/m;)LG/m;

    move-result-object v13

    .line 31
    invoke-virtual {v11}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    move-result-object v15

    invoke-static {v13, v0, v15}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 32
    invoke-virtual {v11}, Lo0/g$a;->g()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v13, v10, v0}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 33
    invoke-virtual {v11}, Lo0/g$a;->f()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v13, v8, v0}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 34
    invoke-virtual {v11}, Lo0/g$a;->b()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    .line 35
    invoke-interface {v13}, LG/m;->g()Z

    move-result v8

    if-nez v8, :cond_31

    invoke-interface {v13}, LG/m;->C()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v8, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_32

    .line 36
    :cond_31
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v13, v8}, LG/m;->u(Ljava/lang/Object;)V

    .line 37
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v13, v5, v0}, LG/m;->n(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 38
    :cond_32
    invoke-interface {v9}, LG/m;->w()V

    .line 39
    invoke-interface {v9}, LG/m;->P()V

    move v5, v3

    move-object/from16 v31, v9

    goto/16 :goto_24

    :cond_33
    move-object/from16 v16, v1

    move-object/from16 v18, v3

    move-object v9, v4

    move v3, v10

    move v4, v11

    move-object/from16 v11, v27

    const/4 v15, 0x0

    move-object/from16 v1, p0

    const v10, 0x5ec5fe36

    .line 40
    invoke-interface {v9, v10}, LG/m;->X(I)V

    and-int/lit8 v10, v5, 0xe

    const/4 v13, 0x4

    if-ne v10, v13, :cond_34

    goto :goto_23

    :cond_34
    move/from16 v23, v15

    .line 41
    :goto_23
    invoke-interface {v9}, LG/m;->C()Ljava/lang/Object;

    move-result-object v10

    if-nez v23, :cond_35

    .line 42
    sget-object v13, LG/m;->a:LG/m$a;

    invoke-virtual {v13}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v13

    if-ne v10, v13, :cond_36

    :cond_35
    const/4 v10, 0x2

    .line 43
    invoke-static {v1, v8, v10, v8}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    move-result-object v10

    .line 44
    invoke-interface {v9, v10}, LG/m;->u(Ljava/lang/Object;)V

    .line 45
    :cond_36
    check-cast v10, LG/z0;

    .line 46
    invoke-static {v10}, LB/o;->q(LG/z0;)Ly0/d;

    move-result-object v17

    .line 47
    invoke-interface {v9, v10}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v8

    .line 48
    invoke-interface {v9}, LG/m;->C()Ljava/lang/Object;

    move-result-object v13

    if-nez v8, :cond_37

    .line 49
    sget-object v8, LG/m;->a:LG/m$a;

    invoke-virtual {v8}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v8

    if-ne v13, v8, :cond_38

    .line 50
    :cond_37
    new-instance v13, LB/f;

    invoke-direct {v13, v10}, LB/f;-><init>(LG/z0;)V

    .line 51
    invoke-interface {v9, v13}, LG/m;->u(Ljava/lang/Object;)V

    .line 52
    :cond_38
    move-object/from16 v29, v13

    check-cast v29, Lkotlin/jvm/functions/Function1;

    shr-int/lit8 v8, v5, 0x3

    and-int/lit16 v8, v8, 0x38e

    shr-int/lit8 v10, v5, 0xc

    const v13, 0xe000

    and-int/2addr v10, v13

    or-int/2addr v8, v10

    shl-int/lit8 v10, v5, 0x9

    const/high16 v13, 0x70000

    and-int/2addr v10, v13

    or-int/2addr v8, v10

    shl-int/lit8 v10, v5, 0x6

    const/high16 v13, 0x380000

    and-int/2addr v13, v10

    or-int/2addr v8, v13

    const/high16 v13, 0x1c00000

    and-int/2addr v13, v10

    or-int/2addr v8, v13

    const/high16 v13, 0xe000000

    and-int/2addr v13, v10

    or-int/2addr v8, v13

    const/high16 v13, 0x70000000

    and-int/2addr v10, v13

    or-int v32, v8, v10

    shr-int/lit8 v5, v5, 0x15

    and-int/lit16 v5, v5, 0x380

    shl-int/lit8 v0, v0, 0xc

    const v8, 0xe000

    and-int/2addr v0, v8

    or-int v33, v5, v0

    const/16 v34, 0x0

    move-object/from16 v21, v2

    move/from16 v23, v3

    move/from16 v22, v4

    move/from16 v24, v6

    move/from16 v25, v7

    move-object/from16 v31, v9

    move-object/from16 v27, v11

    move-object/from16 v28, v12

    move-object/from16 v30, v14

    .line 53
    invoke-static/range {v16 .. v34}, LB/o;->s(Landroidx/compose/ui/e;Ly0/d;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Ly0/R0;IZIILB0/h$b;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;LG/m;III)V

    move/from16 v5, v23

    .line 54
    invoke-interface/range {v31 .. v31}, LG/m;->P()V

    :goto_24
    invoke-static {}, LG/w;->L()Z

    move-result v0

    if-eqz v0, :cond_39

    invoke-static {}, LG/w;->T()V

    :cond_39
    move-object v3, v2

    move v8, v7

    move-object v10, v12

    move-object v11, v14

    move-object/from16 v2, v16

    move-object/from16 v9, v20

    move v7, v6

    move v6, v5

    move v5, v4

    move-object/from16 v4, v18

    goto :goto_25

    :cond_3a
    move-object/from16 v1, p0

    move-object/from16 v31, v4

    .line 55
    invoke-interface/range {v31 .. v31}, LG/m;->M()V

    move-object/from16 v2, p1

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move v5, v6

    move-object v3, v11

    move-object v4, v13

    move/from16 v6, p5

    move-object/from16 v11, p10

    .line 56
    :goto_25
    invoke-interface/range {v31 .. v31}, LG/m;->m()LG/w1;

    move-result-object v15

    if-eqz v15, :cond_3b

    new-instance v0, LB/g;

    move/from16 v12, p12

    move/from16 v13, p13

    move/from16 v14, p14

    invoke-direct/range {v0 .. v14}, LB/g;-><init>(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;La0/c0;LB/A;III)V

    invoke-interface {v15, v0}, LG/w1;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_3b
    return-void
.end method

.method private static final n(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;IILG/m;I)LMa/D;
    .locals 12

    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 2
    .line 3
    invoke-static {v0}, LG/b1;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move/from16 v5, p4

    .line 12
    .line 13
    move/from16 v6, p5

    .line 14
    .line 15
    move/from16 v7, p6

    .line 16
    .line 17
    move-object/from16 v8, p7

    .line 18
    .line 19
    move/from16 v11, p9

    .line 20
    .line 21
    move-object/from16 v9, p10

    .line 22
    .line 23
    invoke-static/range {v1 .. v11}, LB/o;->l(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;LG/m;II)V

    .line 24
    .line 25
    .line 26
    sget-object p0, LMa/D;->a:LMa/D;

    .line 27
    .line 28
    return-object p0
.end method

.method private static final o(LG/z0;Landroidx/compose/foundation/text/modifiers/b$a;)LMa/D;
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/b$a;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/b$a;->c()Ly0/d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/b$a;->b()Ly0/d;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-static {p0, p1}, LB/o;->r(LG/z0;Ly0/d;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, LMa/D;->a:LMa/D;

    .line 20
    .line 21
    return-object p0
.end method

.method private static final p(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;La0/c0;LB/A;IIILG/m;I)LMa/D;
    .locals 16

    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 2
    .line 3
    invoke-static {v0}, LG/b1;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result v13

    .line 7
    invoke-static/range {p12 .. p12}, LG/b1;->a(I)I

    .line 8
    .line 9
    .line 10
    move-result v14

    .line 11
    move-object/from16 v1, p0

    .line 12
    .line 13
    move-object/from16 v2, p1

    .line 14
    .line 15
    move-object/from16 v3, p2

    .line 16
    .line 17
    move-object/from16 v4, p3

    .line 18
    .line 19
    move/from16 v5, p4

    .line 20
    .line 21
    move/from16 v6, p5

    .line 22
    .line 23
    move/from16 v7, p6

    .line 24
    .line 25
    move/from16 v8, p7

    .line 26
    .line 27
    move-object/from16 v9, p8

    .line 28
    .line 29
    move-object/from16 v10, p9

    .line 30
    .line 31
    move-object/from16 v11, p10

    .line 32
    .line 33
    move/from16 v15, p13

    .line 34
    .line 35
    move-object/from16 v12, p14

    .line 36
    .line 37
    invoke-static/range {v1 .. v15}, LB/o;->m(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;La0/c0;LB/A;LG/m;III)V

    .line 38
    .line 39
    .line 40
    sget-object v0, LMa/D;->a:LMa/D;

    .line 41
    .line 42
    return-object v0
.end method

.method private static final q(LG/z0;)Ly0/d;
    .locals 0

    .line 1
    invoke-interface {p0}, LG/c2;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ly0/d;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final r(LG/z0;Ly0/d;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final s(Landroidx/compose/ui/e;Ly0/d;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Ly0/R0;IZIILB0/h$b;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;LG/m;III)V
    .locals 31

    move-object/from16 v0, p1

    move-object/from16 v6, p2

    move/from16 v7, p3

    move-object/from16 v15, p14

    move/from16 v8, p16

    move/from16 v9, p17

    move/from16 v10, p18

    const v1, -0x7e46da9f

    move-object/from16 v2, p15

    .line 1
    invoke-interface {v2, v1}, LG/m;->j(I)LG/m;

    move-result-object v4

    and-int/lit8 v2, v10, 0x1

    if-eqz v2, :cond_0

    or-int/lit8 v2, v8, 0x6

    move-object/from16 v11, p0

    goto :goto_1

    :cond_0
    and-int/lit8 v2, v8, 0x6

    move-object/from16 v11, p0

    if-nez v2, :cond_2

    invoke-interface {v4, v11}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_0

    :cond_1
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v8

    goto :goto_1

    :cond_2
    move v2, v8

    :goto_1
    and-int/lit8 v12, v10, 0x2

    if-eqz v12, :cond_3

    or-int/lit8 v2, v2, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v12, v8, 0x30

    if-nez v12, :cond_5

    invoke-interface {v4, v0}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_4

    const/16 v12, 0x20

    goto :goto_2

    :cond_4
    const/16 v12, 0x10

    :goto_2
    or-int/2addr v2, v12

    :cond_5
    :goto_3
    and-int/lit8 v12, v10, 0x4

    const/16 v16, 0x80

    if-eqz v12, :cond_6

    or-int/lit16 v2, v2, 0x180

    goto :goto_5

    :cond_6
    and-int/lit16 v12, v8, 0x180

    if-nez v12, :cond_8

    invoke-interface {v4, v6}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_7

    const/16 v12, 0x100

    goto :goto_4

    :cond_7
    move/from16 v12, v16

    :goto_4
    or-int/2addr v2, v12

    :cond_8
    :goto_5
    and-int/lit8 v12, v10, 0x8

    const/16 v17, 0x400

    const/16 v18, 0x800

    if-eqz v12, :cond_9

    or-int/lit16 v2, v2, 0xc00

    goto :goto_7

    :cond_9
    and-int/lit16 v12, v8, 0xc00

    if-nez v12, :cond_b

    invoke-interface {v4, v7}, LG/m;->a(Z)Z

    move-result v12

    if-eqz v12, :cond_a

    move/from16 v12, v18

    goto :goto_6

    :cond_a
    move/from16 v12, v17

    :goto_6
    or-int/2addr v2, v12

    :cond_b
    :goto_7
    and-int/lit8 v12, v10, 0x10

    const/16 v19, 0x2000

    const/16 v20, 0x4000

    if-eqz v12, :cond_d

    or-int/lit16 v2, v2, 0x6000

    :cond_c
    move-object/from16 v3, p4

    goto :goto_9

    :cond_d
    and-int/lit16 v3, v8, 0x6000

    if-nez v3, :cond_c

    move-object/from16 v3, p4

    invoke-interface {v4, v3}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_e

    move/from16 v22, v20

    goto :goto_8

    :cond_e
    move/from16 v22, v19

    :goto_8
    or-int v2, v2, v22

    :goto_9
    and-int/lit8 v22, v10, 0x20

    const/high16 v23, 0x30000

    if-eqz v22, :cond_f

    or-int v2, v2, v23

    move-object/from16 v13, p5

    goto :goto_b

    :cond_f
    and-int v22, v8, v23

    move-object/from16 v13, p5

    if-nez v22, :cond_11

    invoke-interface {v4, v13}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_10

    const/high16 v23, 0x20000

    goto :goto_a

    :cond_10
    const/high16 v23, 0x10000

    :goto_a
    or-int v2, v2, v23

    :cond_11
    :goto_b
    and-int/lit8 v23, v10, 0x40

    const/high16 v24, 0x180000

    if-eqz v23, :cond_12

    or-int v2, v2, v24

    move/from16 v5, p6

    goto :goto_d

    :cond_12
    and-int v23, v8, v24

    move/from16 v5, p6

    if-nez v23, :cond_14

    invoke-interface {v4, v5}, LG/m;->e(I)Z

    move-result v24

    if-eqz v24, :cond_13

    const/high16 v24, 0x100000

    goto :goto_c

    :cond_13
    const/high16 v24, 0x80000

    :goto_c
    or-int v2, v2, v24

    :cond_14
    :goto_d
    and-int/lit16 v14, v10, 0x80

    const/high16 v25, 0xc00000

    if-eqz v14, :cond_16

    or-int v2, v2, v25

    :cond_15
    move/from16 v14, p7

    goto :goto_f

    :cond_16
    and-int v14, v8, v25

    if-nez v14, :cond_15

    move/from16 v14, p7

    invoke-interface {v4, v14}, LG/m;->a(Z)Z

    move-result v25

    if-eqz v25, :cond_17

    const/high16 v25, 0x800000

    goto :goto_e

    :cond_17
    const/high16 v25, 0x400000

    :goto_e
    or-int v2, v2, v25

    :goto_f
    and-int/lit16 v1, v10, 0x100

    const/high16 v26, 0x6000000

    if-eqz v1, :cond_19

    or-int v2, v2, v26

    :cond_18
    move/from16 v1, p8

    goto :goto_11

    :cond_19
    and-int v1, v8, v26

    if-nez v1, :cond_18

    move/from16 v1, p8

    invoke-interface {v4, v1}, LG/m;->e(I)Z

    move-result v26

    if-eqz v26, :cond_1a

    const/high16 v26, 0x4000000

    goto :goto_10

    :cond_1a
    const/high16 v26, 0x2000000

    :goto_10
    or-int v2, v2, v26

    :goto_11
    and-int/lit16 v1, v10, 0x200

    const/high16 v26, 0x30000000

    if-eqz v1, :cond_1c

    or-int v2, v2, v26

    :cond_1b
    move/from16 v1, p9

    goto :goto_13

    :cond_1c
    and-int v1, v8, v26

    if-nez v1, :cond_1b

    move/from16 v1, p9

    invoke-interface {v4, v1}, LG/m;->e(I)Z

    move-result v26

    if-eqz v26, :cond_1d

    const/high16 v26, 0x20000000

    goto :goto_12

    :cond_1d
    const/high16 v26, 0x10000000

    :goto_12
    or-int v2, v2, v26

    :goto_13
    and-int/lit16 v1, v10, 0x400

    if-eqz v1, :cond_1e

    or-int/lit8 v1, v9, 0x6

    move/from16 v21, v1

    move-object/from16 v1, p10

    goto :goto_15

    :cond_1e
    and-int/lit8 v1, v9, 0x6

    if-nez v1, :cond_20

    move-object/from16 v1, p10

    invoke-interface {v4, v1}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_1f

    const/16 v21, 0x4

    goto :goto_14

    :cond_1f
    const/16 v21, 0x2

    :goto_14
    or-int v21, v9, v21

    goto :goto_15

    :cond_20
    move-object/from16 v1, p10

    move/from16 v21, v9

    :goto_15
    and-int/lit16 v1, v10, 0x800

    if-eqz v1, :cond_21

    or-int/lit8 v21, v21, 0x30

    :goto_16
    move/from16 v1, v21

    goto :goto_18

    :cond_21
    and-int/lit8 v1, v9, 0x30

    if-nez v1, :cond_23

    move-object/from16 v1, p11

    invoke-interface {v4, v1}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v26

    if-eqz v26, :cond_22

    const/16 v26, 0x20

    goto :goto_17

    :cond_22
    const/16 v26, 0x10

    :goto_17
    or-int v21, v21, v26

    goto :goto_16

    :cond_23
    move-object/from16 v1, p11

    goto :goto_16

    :goto_18
    and-int/lit16 v3, v10, 0x1000

    if-eqz v3, :cond_25

    or-int/lit16 v1, v1, 0x180

    :cond_24
    move-object/from16 v3, p12

    goto :goto_19

    :cond_25
    and-int/lit16 v3, v9, 0x180

    if-nez v3, :cond_24

    move-object/from16 v3, p12

    invoke-interface {v4, v3}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_26

    const/16 v16, 0x100

    :cond_26
    or-int v1, v1, v16

    :goto_19
    and-int/lit16 v3, v10, 0x2000

    if-eqz v3, :cond_28

    or-int/lit16 v1, v1, 0xc00

    :cond_27
    move-object/from16 v3, p13

    goto :goto_1a

    :cond_28
    and-int/lit16 v3, v9, 0xc00

    if-nez v3, :cond_27

    move-object/from16 v3, p13

    invoke-interface {v4, v3}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_29

    move/from16 v17, v18

    :cond_29
    or-int v1, v1, v17

    :goto_1a
    and-int/lit16 v3, v10, 0x4000

    if-eqz v3, :cond_2a

    or-int/lit16 v1, v1, 0x6000

    goto :goto_1c

    :cond_2a
    and-int/lit16 v3, v9, 0x6000

    if-nez v3, :cond_2d

    const v3, 0x8000

    and-int/2addr v3, v9

    if-nez v3, :cond_2b

    invoke-interface {v4, v15}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v3

    goto :goto_1b

    :cond_2b
    invoke-interface {v4, v15}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v3

    :goto_1b
    if-eqz v3, :cond_2c

    move/from16 v19, v20

    :cond_2c
    or-int v1, v1, v19

    :cond_2d
    :goto_1c
    const v3, 0x12492493

    and-int/2addr v3, v2

    const v5, 0x12492492

    const/16 v16, 0x1

    if-ne v3, v5, :cond_2f

    and-int/lit16 v3, v1, 0x2493

    const/16 v5, 0x2492

    if-eq v3, v5, :cond_2e

    goto :goto_1d

    :cond_2e
    const/4 v3, 0x0

    goto :goto_1e

    :cond_2f
    :goto_1d
    move/from16 v3, v16

    :goto_1e
    and-int/lit8 v5, v2, 0x1

    invoke-interface {v4, v3, v5}, LG/m;->p(ZI)Z

    move-result v3

    if-eqz v3, :cond_54

    if-eqz v12, :cond_30

    .line 2
    invoke-static {}, LNa/O;->i()Ljava/util/Map;

    move-result-object v3

    move-object v12, v3

    goto :goto_1f

    :cond_30
    move-object/from16 v12, p4

    :goto_1f
    invoke-static {}, LG/w;->L()Z

    move-result v3

    if-eqz v3, :cond_31

    const-string v3, "androidx.compose.foundation.text.LayoutWithLinksAndInlineContent (BasicText.kt:646)"

    const v5, -0x7e46da9f

    invoke-static {v5, v2, v1, v3}, LG/w;->U(IIILjava/lang/String;)V

    .line 3
    :cond_31
    invoke-static {v0}, LC/m;->a(Ly0/d;)Z

    move-result v3

    if-eqz v3, :cond_35

    const v3, 0x8ae9de3

    invoke-interface {v4, v3}, LG/m;->X(I)V

    and-int/lit8 v3, v2, 0x70

    const/16 v7, 0x20

    if-ne v3, v7, :cond_32

    move/from16 v3, v16

    goto :goto_20

    :cond_32
    const/4 v3, 0x0

    .line 4
    :goto_20
    invoke-interface {v4}, LG/m;->C()Ljava/lang/Object;

    move-result-object v7

    if-nez v3, :cond_33

    .line 5
    sget-object v3, LG/m;->a:LG/m$a;

    invoke-virtual {v3}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v3

    if-ne v7, v3, :cond_34

    .line 6
    :cond_33
    new-instance v7, LB/P;

    invoke-direct {v7, v0}, LB/P;-><init>(Ly0/d;)V

    .line 7
    invoke-interface {v4, v7}, LG/m;->u(Ljava/lang/Object;)V

    .line 8
    :cond_34
    check-cast v7, LB/P;

    .line 9
    invoke-interface {v4}, LG/m;->P()V

    goto :goto_21

    :cond_35
    const v3, 0x8af9e5c

    .line 10
    invoke-interface {v4, v3}, LG/m;->X(I)V

    invoke-interface {v4}, LG/m;->P()V

    const/4 v7, 0x0

    .line 11
    :goto_21
    invoke-static {v0}, LC/m;->a(Ly0/d;)Z

    move-result v3

    if-eqz v3, :cond_39

    const v3, 0x8b2a4a3

    invoke-interface {v4, v3}, LG/m;->X(I)V

    and-int/lit8 v3, v2, 0x70

    const/16 v5, 0x20

    if-ne v3, v5, :cond_36

    move/from16 v3, v16

    goto :goto_22

    :cond_36
    const/4 v3, 0x0

    .line 12
    :goto_22
    invoke-interface {v4, v7}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    .line 13
    invoke-interface {v4}, LG/m;->C()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_37

    .line 14
    sget-object v3, LG/m;->a:LG/m$a;

    invoke-virtual {v3}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v3

    if-ne v5, v3, :cond_38

    .line 15
    :cond_37
    new-instance v5, LB/h;

    invoke-direct {v5, v7, v0}, LB/h;-><init>(LB/P;Ly0/d;)V

    .line 16
    invoke-interface {v4, v5}, LG/m;->u(Ljava/lang/Object;)V

    .line 17
    :cond_38
    check-cast v5, Lab/a;

    .line 18
    invoke-interface {v4}, LG/m;->P()V

    :goto_23
    move-object/from16 v17, v5

    goto :goto_25

    :cond_39
    const v3, 0x8b420a1

    .line 19
    invoke-interface {v4, v3}, LG/m;->X(I)V

    and-int/lit8 v3, v2, 0x70

    const/16 v5, 0x20

    if-ne v3, v5, :cond_3a

    move/from16 v3, v16

    goto :goto_24

    :cond_3a
    const/4 v3, 0x0

    .line 20
    :goto_24
    invoke-interface {v4}, LG/m;->C()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_3b

    .line 21
    sget-object v3, LG/m;->a:LG/m$a;

    invoke-virtual {v3}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v3

    if-ne v5, v3, :cond_3c

    .line 22
    :cond_3b
    new-instance v5, LB/i;

    invoke-direct {v5, v0}, LB/i;-><init>(Ly0/d;)V

    .line 23
    invoke-interface {v4, v5}, LG/m;->u(Ljava/lang/Object;)V

    .line 24
    :cond_3c
    check-cast v5, Lab/a;

    .line 25
    invoke-interface {v4}, LG/m;->P()V

    goto :goto_23

    :goto_25
    if-eqz p3, :cond_3d

    .line 26
    invoke-static {v0, v12}, LB/c;->e(Ly0/d;Ljava/util/Map;)Lkotlin/Pair;

    move-result-object v3

    goto :goto_26

    .line 27
    :cond_3d
    new-instance v3, Lkotlin/Pair;

    const/4 v5, 0x0

    invoke-direct {v3, v5, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    :goto_26
    invoke-virtual {v3}, Lkotlin/Pair;->a()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-virtual {v3}, Lkotlin/Pair;->b()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    if-eqz p3, :cond_3f

    const v0, 0x8b8f36c

    .line 29
    invoke-interface {v4, v0}, LG/m;->X(I)V

    .line 30
    invoke-interface {v4}, LG/m;->C()Ljava/lang/Object;

    move-result-object v0

    .line 31
    sget-object v18, LG/m;->a:LG/m$a;

    move/from16 v19, v1

    invoke-virtual/range {v18 .. v18}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_3e

    const/4 v0, 0x2

    const/4 v1, 0x0

    .line 32
    invoke-static {v1, v1, v0, v1}, LG/Q1;->f(Ljava/lang/Object;LG/P1;ILjava/lang/Object;)LG/z0;

    move-result-object v0

    .line 33
    invoke-interface {v4, v0}, LG/m;->u(Ljava/lang/Object;)V

    goto :goto_27

    :cond_3e
    move-object/from16 p4, v0

    const/4 v1, 0x0

    .line 34
    :goto_27
    check-cast v0, LG/z0;

    .line 35
    invoke-interface {v4}, LG/m;->P()V

    goto :goto_28

    :cond_3f
    move/from16 v19, v1

    const/4 v1, 0x0

    const v0, 0x8ba4a3c

    .line 36
    invoke-interface {v4, v0}, LG/m;->X(I)V

    invoke-interface {v4}, LG/m;->P()V

    move-object v0, v1

    :goto_28
    if-eqz p3, :cond_42

    const v1, 0x8bbb67d

    .line 37
    invoke-interface {v4, v1}, LG/m;->X(I)V

    .line 38
    invoke-interface {v4, v0}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v1

    move/from16 p4, v1

    .line 39
    invoke-interface {v4}, LG/m;->C()Ljava/lang/Object;

    move-result-object v1

    if-nez p4, :cond_40

    .line 40
    sget-object v18, LG/m;->a:LG/m$a;

    move/from16 v20, v2

    invoke-virtual/range {v18 .. v18}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v2

    if-ne v1, v2, :cond_41

    goto :goto_29

    :cond_40
    move/from16 v20, v2

    .line 41
    :goto_29
    new-instance v1, LB/j;

    invoke-direct {v1, v0}, LB/j;-><init>(LG/z0;)V

    .line 42
    invoke-interface {v4, v1}, LG/m;->u(Ljava/lang/Object;)V

    .line 43
    :cond_41
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 44
    invoke-interface {v4}, LG/m;->P()V

    :goto_2a
    move-object/from16 v18, v1

    goto :goto_2b

    :cond_42
    move/from16 v20, v2

    const v2, 0x8bccd7c

    .line 45
    invoke-interface {v4, v2}, LG/m;->X(I)V

    invoke-interface {v4}, LG/m;->P()V

    goto :goto_2a

    :goto_2b
    shr-int/lit8 v1, v20, 0x3

    and-int/lit8 v1, v1, 0xe

    shr-int/lit8 v2, v20, 0xc

    and-int/lit8 v2, v2, 0x70

    or-int/2addr v2, v1

    move-object/from16 v21, v0

    shl-int/lit8 v0, v19, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v0, v2

    move-object/from16 v2, p10

    move/from16 v29, v1

    move-object/from16 v27, v3

    move-object v3, v5

    move-object v1, v13

    move/from16 v13, v20

    move-object/from16 v28, v21

    move v5, v0

    move-object/from16 v0, p1

    .line 46
    invoke-static/range {v0 .. v5}, LB/r;->c(Ly0/d;Ly0/R0;LB0/h$b;Ljava/util/List;LG/m;I)V

    .line 47
    invoke-interface/range {v17 .. v17}, Lab/a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ly0/d;

    .line 48
    invoke-interface {v4, v7}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v2

    and-int/lit16 v5, v13, 0x380

    const/16 v13, 0x100

    if-ne v5, v13, :cond_43

    goto :goto_2c

    :cond_43
    const/16 v16, 0x0

    :goto_2c
    or-int v2, v2, v16

    .line 49
    invoke-interface {v4}, LG/m;->C()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_44

    .line 50
    sget-object v2, LG/m;->a:LG/m$a;

    invoke-virtual {v2}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v2

    if-ne v5, v2, :cond_45

    .line 51
    :cond_44
    new-instance v5, LB/k;

    invoke-direct {v5, v7, v6}, LB/k;-><init>(LB/P;Lkotlin/jvm/functions/Function1;)V

    .line 52
    invoke-interface {v4, v5}, LG/m;->u(Ljava/lang/Object;)V

    .line 53
    :cond_45
    check-cast v5, Lkotlin/jvm/functions/Function1;

    move-object/from16 v10, p5

    move-object/from16 v16, p10

    move-object/from16 v19, p11

    move-object/from16 v20, p12

    move-object/from16 v21, p13

    move-object v9, v1

    move-object/from16 v17, v3

    move-object v8, v11

    move-object v3, v12

    move v13, v14

    move-object/from16 v22, v15

    move/from16 v12, p6

    move/from16 v14, p8

    move/from16 v15, p9

    move-object v11, v5

    .line 54
    invoke-static/range {v8 .. v22}, LB/o;->D(Landroidx/compose/ui/e;Ly0/d;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILB0/h$b;Ljava/util/List;Lkotlin/jvm/functions/Function1;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;)Landroidx/compose/ui/e;

    move-result-object v1

    if-nez p3, :cond_48

    const v2, 0x8cecd97

    .line 55
    invoke-interface {v4, v2}, LG/m;->X(I)V

    .line 56
    invoke-interface {v4, v7}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v2

    .line 57
    invoke-interface {v4}, LG/m;->C()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_46

    .line 58
    sget-object v2, LG/m;->a:LG/m$a;

    invoke-virtual {v2}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v2

    if-ne v5, v2, :cond_47

    .line 59
    :cond_46
    new-instance v5, LB/l;

    invoke-direct {v5, v7}, LB/l;-><init>(LB/P;)V

    .line 60
    invoke-interface {v4, v5}, LG/m;->u(Ljava/lang/Object;)V

    .line 61
    :cond_47
    check-cast v5, Lab/a;

    .line 62
    new-instance v2, LB/x;

    invoke-direct {v2, v5}, LB/x;-><init>(Lab/a;)V

    .line 63
    invoke-interface {v4}, LG/m;->P()V

    :goto_2d
    const/4 v5, 0x0

    goto :goto_2e

    :cond_48
    const v2, 0x8d18011

    .line 64
    invoke-interface {v4, v2}, LG/m;->X(I)V

    .line 65
    invoke-interface {v4, v7}, LG/m;->E(Ljava/lang/Object;)Z

    move-result v2

    .line 66
    invoke-interface {v4}, LG/m;->C()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_49

    .line 67
    sget-object v2, LG/m;->a:LG/m$a;

    invoke-virtual {v2}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v2

    if-ne v5, v2, :cond_4a

    .line 68
    :cond_49
    new-instance v5, LB/m;

    invoke-direct {v5, v7}, LB/m;-><init>(LB/P;)V

    .line 69
    invoke-interface {v4, v5}, LG/m;->u(Ljava/lang/Object;)V

    .line 70
    :cond_4a
    check-cast v5, Lab/a;

    move-object/from16 v2, v28

    .line 71
    invoke-interface {v4, v2}, LG/m;->W(Ljava/lang/Object;)Z

    move-result v8

    .line 72
    invoke-interface {v4}, LG/m;->C()Ljava/lang/Object;

    move-result-object v9

    if-nez v8, :cond_4b

    .line 73
    sget-object v8, LG/m;->a:LG/m$a;

    invoke-virtual {v8}, LG/m$a;->a()Ljava/lang/Object;

    move-result-object v8

    if-ne v9, v8, :cond_4c

    .line 74
    :cond_4b
    new-instance v9, LB/n;

    invoke-direct {v9, v2}, LB/n;-><init>(LG/z0;)V

    .line 75
    invoke-interface {v4, v9}, LG/m;->u(Ljava/lang/Object;)V

    .line 76
    :cond_4c
    check-cast v9, Lab/a;

    .line 77
    new-instance v2, LB/T;

    invoke-direct {v2, v5, v9}, LB/T;-><init>(Lab/a;Lab/a;)V

    .line 78
    invoke-interface {v4}, LG/m;->P()V

    goto :goto_2d

    .line 79
    :goto_2e
    invoke-static {v4, v5}, LG/h;->b(LG/m;I)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 80
    invoke-interface {v4}, LG/m;->s()LG/I;

    move-result-object v8

    .line 81
    invoke-static {v4, v1}, Landroidx/compose/ui/c;->e(LG/m;Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    move-result-object v1

    .line 82
    sget-object v9, Lo0/g;->k:Lo0/g$a;

    invoke-virtual {v9}, Lo0/g$a;->a()Lab/a;

    move-result-object v10

    .line 83
    invoke-interface {v4}, LG/m;->l()LG/d;

    move-result-object v11

    if-nez v11, :cond_4d

    invoke-static {}, LG/h;->d()V

    .line 84
    :cond_4d
    invoke-interface {v4}, LG/m;->J()V

    .line 85
    invoke-interface {v4}, LG/m;->g()Z

    move-result v11

    if-eqz v11, :cond_4e

    .line 86
    invoke-interface {v4, v10}, LG/m;->b(Lab/a;)V

    goto :goto_2f

    .line 87
    :cond_4e
    invoke-interface {v4}, LG/m;->t()V

    .line 88
    :goto_2f
    invoke-static {v4}, LG/g2;->a(LG/m;)LG/m;

    move-result-object v10

    .line 89
    invoke-virtual {v9}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    move-result-object v11

    invoke-static {v10, v2, v11}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 90
    invoke-virtual {v9}, Lo0/g$a;->g()Lkotlin/jvm/functions/Function2;

    move-result-object v2

    invoke-static {v10, v8, v2}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 91
    invoke-virtual {v9}, Lo0/g$a;->b()Lkotlin/jvm/functions/Function2;

    move-result-object v2

    .line 92
    invoke-interface {v10}, LG/m;->g()Z

    move-result v8

    if-nez v8, :cond_4f

    invoke-interface {v10}, LG/m;->C()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v8, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_50

    .line 93
    :cond_4f
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v10, v8}, LG/m;->u(Ljava/lang/Object;)V

    .line 94
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v10, v5, v2}, LG/m;->n(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 95
    :cond_50
    invoke-virtual {v9}, Lo0/g$a;->f()Lkotlin/jvm/functions/Function2;

    move-result-object v2

    invoke-static {v10, v1, v2}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    if-nez v7, :cond_51

    const v1, -0x19d78e09

    .line 96
    invoke-interface {v4, v1}, LG/m;->X(I)V

    invoke-interface {v4}, LG/m;->P()V

    :goto_30
    move-object/from16 v1, v27

    goto :goto_31

    :cond_51
    const v1, -0x115988b6

    invoke-interface {v4, v1}, LG/m;->X(I)V

    const/4 v5, 0x0

    invoke-virtual {v7, v4, v5}, LB/P;->n(LG/m;I)V

    invoke-interface {v4}, LG/m;->P()V

    sget-object v1, LMa/D;->a:LMa/D;

    goto :goto_30

    :goto_31
    if-nez v1, :cond_52

    const v1, -0x19d6c7af

    .line 97
    invoke-interface {v4, v1}, LG/m;->X(I)V

    :goto_32
    invoke-interface {v4}, LG/m;->P()V

    goto :goto_33

    :cond_52
    const v2, -0x19d6c7ae

    invoke-interface {v4, v2}, LG/m;->X(I)V

    move/from16 v2, v29

    invoke-static {v0, v1, v4, v2}, LB/c;->b(Ly0/d;Ljava/util/List;LG/m;I)V

    sget-object v1, LMa/D;->a:LMa/D;

    goto :goto_32

    .line 98
    :goto_33
    invoke-interface {v4}, LG/m;->w()V

    .line 99
    invoke-static {}, LG/w;->L()Z

    move-result v1

    if-eqz v1, :cond_53

    invoke-static {}, LG/w;->T()V

    :cond_53
    move-object v5, v3

    goto :goto_34

    .line 100
    :cond_54
    invoke-interface {v4}, LG/m;->M()V

    move-object/from16 v5, p4

    .line 101
    :goto_34
    invoke-interface {v4}, LG/m;->m()LG/w1;

    move-result-object v1

    if-eqz v1, :cond_55

    new-instance v0, LB/e;

    move-object/from16 v2, p1

    move/from16 v4, p3

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    move/from16 v16, p16

    move/from16 v17, p17

    move/from16 v18, p18

    move-object/from16 v30, v1

    move-object v3, v6

    move-object/from16 v1, p0

    move-object/from16 v6, p5

    invoke-direct/range {v0 .. v18}, LB/e;-><init>(Landroidx/compose/ui/e;Ly0/d;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Ly0/R0;IZIILB0/h$b;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;III)V

    move-object v1, v0

    move-object/from16 v0, v30

    invoke-interface {v0, v1}, LG/w1;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_55
    return-void
.end method

.method private static final t(LB/P;Ly0/d;)Ly0/d;
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, LB/P;->y()Ly0/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-object p0

    .line 11
    :cond_1
    :goto_0
    return-object p1
.end method

.method private static final u(Ly0/d;)Ly0/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method private static final v(LG/z0;Ljava/util/List;)LMa/D;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final w(LB/P;Lkotlin/jvm/functions/Function1;Ly0/N0;)LMa/D;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p2}, LB/P;->H(Ly0/N0;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    :cond_1
    sget-object p0, LMa/D;->a:LMa/D;

    .line 12
    .line 13
    return-object p0
.end method

.method private static final x(LB/P;)Z
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LB/P;->C()Lab/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method private static final y(LB/P;)Z
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LB/P;->C()Lab/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method private static final z(LG/z0;)Ljava/util/List;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, LG/z0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method
