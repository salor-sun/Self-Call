.class public abstract LF0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Ly0/m;La0/S;La0/P;FLa0/w0;LI0/j;Lc0/g;I)V
    .locals 14

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    invoke-interface {p1}, La0/S;->l()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ly0/m;->x()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x1

    .line 15
    if-gt v1, v2, :cond_0

    .line 16
    .line 17
    invoke-static/range {p0 .. p7}, LF0/b;->b(Ly0/m;La0/S;La0/P;FLa0/w0;LI0/j;Lc0/g;I)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_2

    .line 21
    .line 22
    :cond_0
    instance-of v1, v0, La0/v0;

    .line 23
    .line 24
    if-eqz v1, :cond_3

    .line 25
    .line 26
    invoke-virtual {p0}, Ly0/m;->x()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    move v5, v3

    .line 37
    move v6, v4

    .line 38
    move v7, v6

    .line 39
    :goto_0
    if-ge v5, v2, :cond_1

    .line 40
    .line 41
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    check-cast v8, Ly0/v;

    .line 46
    .line 47
    invoke-virtual {v8}, Ly0/v;->e()Ly0/u;

    .line 48
    .line 49
    .line 50
    move-result-object v9

    .line 51
    invoke-interface {v9}, Ly0/u;->getHeight()F

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    add-float/2addr v7, v9

    .line 56
    invoke-virtual {v8}, Ly0/v;->e()Ly0/u;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    invoke-interface {v8}, Ly0/u;->getWidth()F

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    invoke-static {v6, v8}, Ljava/lang/Math;->max(FF)F

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    add-int/lit8 v5, v5, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    check-cast v0, La0/v0;

    .line 72
    .line 73
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    int-to-long v1, v1

    .line 78
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    int-to-long v5, v5

    .line 83
    const/16 v7, 0x20

    .line 84
    .line 85
    shl-long/2addr v1, v7

    .line 86
    const-wide v7, 0xffffffffL

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    and-long/2addr v5, v7

    .line 92
    or-long/2addr v1, v5

    .line 93
    invoke-static {v1, v2}, LZ/k;->d(J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v1

    .line 97
    invoke-virtual {v0, v1, v2}, La0/v0;->b(J)Landroid/graphics/Shader;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    new-instance v1, Landroid/graphics/Matrix;

    .line 102
    .line 103
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v1}, Landroid/graphics/Shader;->getLocalMatrix(Landroid/graphics/Matrix;)Z

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Ly0/m;->x()Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    :goto_1
    if-ge v3, v2, :cond_2

    .line 118
    .line 119
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    check-cast v5, Ly0/v;

    .line 124
    .line 125
    invoke-virtual {v5}, Ly0/v;->e()Ly0/u;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-static {v0}, La0/Q;->a(Landroid/graphics/Shader;)La0/v0;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    move-object v7, p1

    .line 134
    move/from16 v9, p3

    .line 135
    .line 136
    move-object/from16 v10, p4

    .line 137
    .line 138
    move-object/from16 v11, p5

    .line 139
    .line 140
    move-object/from16 v12, p6

    .line 141
    .line 142
    move/from16 v13, p7

    .line 143
    .line 144
    invoke-interface/range {v6 .. v13}, Ly0/u;->r(La0/S;La0/P;FLa0/w0;LI0/j;Lc0/g;I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v5}, Ly0/v;->e()Ly0/u;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    invoke-interface {v6}, Ly0/u;->getHeight()F

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    invoke-interface {p1, v4, v6}, La0/S;->f(FF)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v5}, Ly0/v;->e()Ly0/u;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    invoke-interface {v5}, Ly0/u;->getHeight()F

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    neg-float v5, v5

    .line 167
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 171
    .line 172
    .line 173
    add-int/lit8 v3, v3, 0x1

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_2
    :goto_2
    invoke-interface {p1}, La0/S;->g()V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_3
    new-instance p0, LMa/n;

    .line 181
    .line 182
    invoke-direct {p0}, LMa/n;-><init>()V

    .line 183
    .line 184
    .line 185
    throw p0
.end method

.method private static final b(Ly0/m;La0/S;La0/P;FLa0/w0;LI0/j;Lc0/g;I)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Ly0/m;->x()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Ly0/v;

    .line 17
    .line 18
    invoke-virtual {v2}, Ly0/v;->e()Ly0/u;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    move-object v4, p1

    .line 23
    move-object v5, p2

    .line 24
    move v6, p3

    .line 25
    move-object v7, p4

    .line 26
    move-object/from16 v8, p5

    .line 27
    .line 28
    move-object/from16 v9, p6

    .line 29
    .line 30
    move/from16 v10, p7

    .line 31
    .line 32
    invoke-interface/range {v3 .. v10}, Ly0/u;->r(La0/S;La0/P;FLa0/w0;LI0/j;Lc0/g;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ly0/v;->e()Ly0/u;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, Ly0/u;->getHeight()F

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-interface {p1, v3, v2}, La0/S;->f(FF)V

    .line 45
    .line 46
    .line 47
    add-int/lit8 v1, v1, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-void
.end method
