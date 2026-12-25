.class final LA2/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA2/g;


# instance fields
.field private final a:[J

.field private final b:[J

.field private final c:J

.field private final d:J

.field private final e:J

.field private final f:I


# direct methods
.method private constructor <init>([J[JJJJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA2/h;->a:[J

    .line 5
    .line 6
    iput-object p2, p0, LA2/h;->b:[J

    .line 7
    .line 8
    iput-wide p3, p0, LA2/h;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, LA2/h;->d:J

    .line 11
    .line 12
    iput-wide p7, p0, LA2/h;->e:J

    .line 13
    .line 14
    iput p9, p0, LA2/h;->f:I

    .line 15
    .line 16
    return-void
.end method

.method public static a(JJLh2/F$a;LG1/H;)LA2/h;
    .locals 22

    .line 1
    move-wide/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p4

    .line 4
    .line 5
    move-object/from16 v3, p5

    .line 6
    .line 7
    const/4 v4, 0x6

    .line 8
    invoke-virtual {v3, v4}, LG1/H;->c0(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v3}, LG1/H;->v()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    iget v5, v2, Lh2/F$a;->c:I

    .line 16
    .line 17
    int-to-long v5, v5

    .line 18
    add-long v12, p2, v5

    .line 19
    .line 20
    int-to-long v4, v4

    .line 21
    add-long/2addr v4, v12

    .line 22
    invoke-virtual {v3}, LG1/H;->v()I

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    const/4 v7, 0x0

    .line 27
    if-gtz v6, :cond_0

    .line 28
    .line 29
    return-object v7

    .line 30
    :cond_0
    iget v8, v2, Lh2/F$a;->d:I

    .line 31
    .line 32
    int-to-long v9, v6

    .line 33
    iget v6, v2, Lh2/F$a;->g:I

    .line 34
    .line 35
    int-to-long v14, v6

    .line 36
    mul-long/2addr v9, v14

    .line 37
    const-wide/16 v14, 0x1

    .line 38
    .line 39
    sub-long/2addr v9, v14

    .line 40
    invoke-static {v9, v10, v8}, LG1/Y;->k1(JI)J

    .line 41
    .line 42
    .line 43
    move-result-wide v10

    .line 44
    invoke-virtual {v3}, LG1/H;->U()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    invoke-virtual {v3}, LG1/H;->U()I

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    invoke-virtual {v3}, LG1/H;->U()I

    .line 53
    .line 54
    .line 55
    move-result v9

    .line 56
    const/4 v14, 0x2

    .line 57
    invoke-virtual {v3, v14}, LG1/H;->c0(I)V

    .line 58
    .line 59
    .line 60
    iget v15, v2, Lh2/F$a;->c:I

    .line 61
    .line 62
    move-object/from16 v16, v7

    .line 63
    .line 64
    move/from16 v17, v8

    .line 65
    .line 66
    int-to-long v7, v15

    .line 67
    add-long v7, p2, v7

    .line 68
    .line 69
    move-wide/from16 v18, v7

    .line 70
    .line 71
    new-array v8, v6, [J

    .line 72
    .line 73
    new-array v7, v6, [J

    .line 74
    .line 75
    const/4 v15, 0x0

    .line 76
    move v3, v15

    .line 77
    move-wide/from16 v14, v18

    .line 78
    .line 79
    :goto_0
    if-ge v3, v6, :cond_5

    .line 80
    .line 81
    move-object/from16 v19, v7

    .line 82
    .line 83
    move-object/from16 v18, v8

    .line 84
    .line 85
    int-to-long v7, v3

    .line 86
    mul-long/2addr v7, v10

    .line 87
    move-wide/from16 p2, v7

    .line 88
    .line 89
    int-to-long v7, v6

    .line 90
    div-long v7, p2, v7

    .line 91
    .line 92
    aput-wide v7, v18, v3

    .line 93
    .line 94
    aput-wide v14, v19, v3

    .line 95
    .line 96
    const/4 v7, 0x1

    .line 97
    if-eq v9, v7, :cond_4

    .line 98
    .line 99
    const/4 v7, 0x2

    .line 100
    if-eq v9, v7, :cond_3

    .line 101
    .line 102
    const/4 v8, 0x3

    .line 103
    if-eq v9, v8, :cond_2

    .line 104
    .line 105
    const/4 v8, 0x4

    .line 106
    if-eq v9, v8, :cond_1

    .line 107
    .line 108
    return-object v16

    .line 109
    :cond_1
    invoke-virtual/range {p5 .. p5}, LG1/H;->Q()I

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    goto :goto_1

    .line 114
    :cond_2
    invoke-virtual/range {p5 .. p5}, LG1/H;->P()I

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    goto :goto_1

    .line 119
    :cond_3
    invoke-virtual/range {p5 .. p5}, LG1/H;->U()I

    .line 120
    .line 121
    .line 122
    move-result v8

    .line 123
    goto :goto_1

    .line 124
    :cond_4
    const/4 v7, 0x2

    .line 125
    invoke-virtual/range {p5 .. p5}, LG1/H;->M()I

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    :goto_1
    int-to-long v7, v8

    .line 130
    move/from16 p2, v3

    .line 131
    .line 132
    move-wide/from16 v20, v7

    .line 133
    .line 134
    move/from16 v3, v17

    .line 135
    .line 136
    move/from16 v17, v6

    .line 137
    .line 138
    int-to-long v6, v3

    .line 139
    mul-long v7, v20, v6

    .line 140
    .line 141
    add-long/2addr v14, v7

    .line 142
    add-int/lit8 v6, p2, 0x1

    .line 143
    .line 144
    move/from16 v7, v17

    .line 145
    .line 146
    move/from16 v17, v3

    .line 147
    .line 148
    move v3, v6

    .line 149
    move v6, v7

    .line 150
    move-object/from16 v8, v18

    .line 151
    .line 152
    move-object/from16 v7, v19

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_5
    move-object/from16 v19, v7

    .line 156
    .line 157
    move-object/from16 v18, v8

    .line 158
    .line 159
    const-wide/16 v6, -0x1

    .line 160
    .line 161
    cmp-long v3, v0, v6

    .line 162
    .line 163
    const-string v6, ", "

    .line 164
    .line 165
    const-string v7, "VbriSeeker"

    .line 166
    .line 167
    if-eqz v3, :cond_6

    .line 168
    .line 169
    cmp-long v3, v0, v4

    .line 170
    .line 171
    if-eqz v3, :cond_6

    .line 172
    .line 173
    new-instance v3, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 176
    .line 177
    .line 178
    const-string v8, "VBRI data size mismatch: "

    .line 179
    .line 180
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {v7, v0}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    :cond_6
    cmp-long v0, v4, v14

    .line 200
    .line 201
    if-eqz v0, :cond_7

    .line 202
    .line 203
    new-instance v0, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 206
    .line 207
    .line 208
    const-string v1, "VBRI bytes and ToC mismatch (using max): "

    .line 209
    .line 210
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string v1, "\nSeeking will be inaccurate."

    .line 223
    .line 224
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-static {v7, v0}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-static {v4, v5, v14, v15}, Ljava/lang/Math;->max(JJ)J

    .line 235
    .line 236
    .line 237
    move-result-wide v4

    .line 238
    :cond_7
    move-wide v14, v4

    .line 239
    new-instance v7, LA2/h;

    .line 240
    .line 241
    iget v0, v2, Lh2/F$a;->f:I

    .line 242
    .line 243
    move/from16 v16, v0

    .line 244
    .line 245
    move-object/from16 v8, v18

    .line 246
    .line 247
    move-object/from16 v9, v19

    .line 248
    .line 249
    invoke-direct/range {v7 .. v16}, LA2/h;-><init>([J[JJJJI)V

    .line 250
    .line 251
    .line 252
    return-object v7
.end method


# virtual methods
.method public c(J)J
    .locals 3

    .line 1
    iget-object v0, p0, LA2/h;->a:[J

    .line 2
    .line 3
    iget-object v1, p0, LA2/h;->b:[J

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v1, p1, p2, v2, v2}, LG1/Y;->k([JJZZ)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    aget-wide p1, v0, p1

    .line 11
    .line 12
    return-wide p1
.end method

.method public e()J
    .locals 2

    .line 1
    iget-wide v0, p0, LA2/h;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public f(J)Lh2/J$a;
    .locals 8

    .line 1
    iget-object v0, p0, LA2/h;->a:[J

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, p1, p2, v1, v1}, LG1/Y;->k([JJZZ)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    new-instance v2, Lh2/K;

    .line 9
    .line 10
    iget-object v3, p0, LA2/h;->a:[J

    .line 11
    .line 12
    aget-wide v4, v3, v0

    .line 13
    .line 14
    iget-object v3, p0, LA2/h;->b:[J

    .line 15
    .line 16
    aget-wide v6, v3, v0

    .line 17
    .line 18
    invoke-direct {v2, v4, v5, v6, v7}, Lh2/K;-><init>(JJ)V

    .line 19
    .line 20
    .line 21
    iget-wide v3, v2, Lh2/K;->a:J

    .line 22
    .line 23
    cmp-long p1, v3, p1

    .line 24
    .line 25
    if-gez p1, :cond_1

    .line 26
    .line 27
    iget-object p1, p0, LA2/h;->a:[J

    .line 28
    .line 29
    array-length p1, p1

    .line 30
    sub-int/2addr p1, v1

    .line 31
    if-ne v0, p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p1, Lh2/K;

    .line 35
    .line 36
    iget-object p2, p0, LA2/h;->a:[J

    .line 37
    .line 38
    add-int/2addr v0, v1

    .line 39
    aget-wide v3, p2, v0

    .line 40
    .line 41
    iget-object p2, p0, LA2/h;->b:[J

    .line 42
    .line 43
    aget-wide v0, p2, v0

    .line 44
    .line 45
    invoke-direct {p1, v3, v4, v0, v1}, Lh2/K;-><init>(JJ)V

    .line 46
    .line 47
    .line 48
    new-instance p2, Lh2/J$a;

    .line 49
    .line 50
    invoke-direct {p2, v2, p1}, Lh2/J$a;-><init>(Lh2/K;Lh2/K;)V

    .line 51
    .line 52
    .line 53
    return-object p2

    .line 54
    :cond_1
    :goto_0
    new-instance p1, Lh2/J$a;

    .line 55
    .line 56
    invoke-direct {p1, v2}, Lh2/J$a;-><init>(Lh2/K;)V

    .line 57
    .line 58
    .line 59
    return-object p1
.end method

.method public i()J
    .locals 2

    .line 1
    iget-wide v0, p0, LA2/h;->e:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public j()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public l()I
    .locals 1

    .line 1
    iget v0, p0, LA2/h;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public m()J
    .locals 2

    .line 1
    iget-wide v0, p0, LA2/h;->c:J

    .line 2
    .line 3
    return-wide v0
.end method
