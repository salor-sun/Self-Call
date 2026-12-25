.class public abstract Ly0/B;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LK0/v;->b:LK0/v$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK0/v$a;->a()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sput-wide v0, Ly0/B;->a:J

    .line 8
    .line 9
    return-void
.end method

.method public static final a(Ly0/A;IIJLI0/q;Ly0/D;LI0/g;IILI0/r;)Ly0/A;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    move-object/from16 v5, p7

    .line 12
    .line 13
    move/from16 v6, p8

    .line 14
    .line 15
    move/from16 v7, p9

    .line 16
    .line 17
    move-object/from16 v8, p10

    .line 18
    .line 19
    sget-object v9, LI0/i;->b:LI0/i$a;

    .line 20
    .line 21
    invoke-virtual {v9}, LI0/i$a;->g()I

    .line 22
    .line 23
    .line 24
    move-result v10

    .line 25
    invoke-static {v1, v10}, LI0/i;->k(II)Z

    .line 26
    .line 27
    .line 28
    move-result v10

    .line 29
    const-wide/16 v11, 0x0

    .line 30
    .line 31
    if-nez v10, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, Ly0/A;->h()I

    .line 34
    .line 35
    .line 36
    move-result v10

    .line 37
    invoke-static {v1, v10}, LI0/i;->k(II)Z

    .line 38
    .line 39
    .line 40
    move-result v10

    .line 41
    if-eqz v10, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-wide v15, v11

    .line 45
    move-wide/from16 v11, p3

    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    :goto_0
    invoke-static/range {p3 .. p4}, LK0/v;->f(J)J

    .line 50
    .line 51
    .line 52
    move-result-wide v13

    .line 53
    cmp-long v10, v13, v11

    .line 54
    .line 55
    if-nez v10, :cond_2

    .line 56
    .line 57
    const/4 v10, 0x1

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    const/4 v10, 0x0

    .line 60
    :goto_1
    if-nez v10, :cond_3

    .line 61
    .line 62
    invoke-virtual {v0}, Ly0/A;->e()J

    .line 63
    .line 64
    .line 65
    move-result-wide v13

    .line 66
    move-wide v15, v11

    .line 67
    move-wide/from16 v11, p3

    .line 68
    .line 69
    invoke-static {v11, v12, v13, v14}, LK0/v;->e(JJ)Z

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    if-eqz v10, :cond_a

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    move-wide v15, v11

    .line 77
    move-wide/from16 v11, p3

    .line 78
    .line 79
    :goto_2
    if-eqz v3, :cond_4

    .line 80
    .line 81
    invoke-virtual {v0}, Ly0/A;->j()LI0/q;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    invoke-static {v3, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    if-eqz v10, :cond_a

    .line 90
    .line 91
    :cond_4
    sget-object v10, LI0/k;->b:LI0/k$a;

    .line 92
    .line 93
    invoke-virtual {v10}, LI0/k$a;->f()I

    .line 94
    .line 95
    .line 96
    move-result v10

    .line 97
    invoke-static {v2, v10}, LI0/k;->j(II)Z

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    if-nez v10, :cond_5

    .line 102
    .line 103
    invoke-virtual {v0}, Ly0/A;->i()I

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    invoke-static {v2, v10}, LI0/k;->j(II)Z

    .line 108
    .line 109
    .line 110
    move-result v10

    .line 111
    if-eqz v10, :cond_a

    .line 112
    .line 113
    :cond_5
    if-eqz v4, :cond_6

    .line 114
    .line 115
    invoke-virtual {v0}, Ly0/A;->g()Ly0/D;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    invoke-static {v4, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v10

    .line 123
    if-eqz v10, :cond_a

    .line 124
    .line 125
    :cond_6
    if-eqz v5, :cond_7

    .line 126
    .line 127
    invoke-virtual {v0}, Ly0/A;->f()LI0/g;

    .line 128
    .line 129
    .line 130
    move-result-object v10

    .line 131
    invoke-static {v5, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v10

    .line 135
    if-eqz v10, :cond_a

    .line 136
    .line 137
    :cond_7
    sget-object v10, LI0/e;->b:LI0/e$a;

    .line 138
    .line 139
    invoke-virtual {v10}, LI0/e$a;->b()I

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    invoke-static {v6, v10}, LI0/e;->f(II)Z

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    if-nez v10, :cond_8

    .line 148
    .line 149
    invoke-virtual {v0}, Ly0/A;->d()I

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    invoke-static {v6, v10}, LI0/e;->f(II)Z

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    if-eqz v10, :cond_a

    .line 158
    .line 159
    :cond_8
    sget-object v10, LI0/d;->b:LI0/d$a;

    .line 160
    .line 161
    invoke-virtual {v10}, LI0/d$a;->c()I

    .line 162
    .line 163
    .line 164
    move-result v10

    .line 165
    invoke-static {v7, v10}, LI0/d;->g(II)Z

    .line 166
    .line 167
    .line 168
    move-result v10

    .line 169
    if-nez v10, :cond_9

    .line 170
    .line 171
    invoke-virtual {v0}, Ly0/A;->c()I

    .line 172
    .line 173
    .line 174
    move-result v10

    .line 175
    invoke-static {v7, v10}, LI0/d;->g(II)Z

    .line 176
    .line 177
    .line 178
    move-result v10

    .line 179
    if-eqz v10, :cond_a

    .line 180
    .line 181
    :cond_9
    if-eqz v8, :cond_13

    .line 182
    .line 183
    invoke-virtual {v0}, Ly0/A;->k()LI0/r;

    .line 184
    .line 185
    .line 186
    move-result-object v10

    .line 187
    invoke-static {v8, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v10

    .line 191
    if-nez v10, :cond_13

    .line 192
    .line 193
    :cond_a
    :goto_3
    invoke-static {v11, v12}, LK0/v;->f(J)J

    .line 194
    .line 195
    .line 196
    move-result-wide v13

    .line 197
    cmp-long v10, v13, v15

    .line 198
    .line 199
    if-nez v10, :cond_b

    .line 200
    .line 201
    invoke-virtual {v0}, Ly0/A;->e()J

    .line 202
    .line 203
    .line 204
    move-result-wide v10

    .line 205
    move-wide v15, v10

    .line 206
    goto :goto_4

    .line 207
    :cond_b
    move-wide v15, v11

    .line 208
    :goto_4
    if-nez v3, :cond_c

    .line 209
    .line 210
    invoke-virtual {v0}, Ly0/A;->j()LI0/q;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    :cond_c
    move-object/from16 v17, v3

    .line 215
    .line 216
    invoke-virtual {v9}, LI0/i$a;->g()I

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    invoke-static {v1, v3}, LI0/i;->k(II)Z

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    if-nez v3, :cond_d

    .line 225
    .line 226
    :goto_5
    move v13, v1

    .line 227
    goto :goto_6

    .line 228
    :cond_d
    invoke-virtual {v0}, Ly0/A;->h()I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    goto :goto_5

    .line 233
    :goto_6
    sget-object v1, LI0/k;->b:LI0/k$a;

    .line 234
    .line 235
    invoke-virtual {v1}, LI0/k$a;->f()I

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    invoke-static {v2, v1}, LI0/k;->j(II)Z

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    if-nez v1, :cond_e

    .line 244
    .line 245
    move v14, v2

    .line 246
    goto :goto_7

    .line 247
    :cond_e
    invoke-virtual {v0}, Ly0/A;->i()I

    .line 248
    .line 249
    .line 250
    move-result v1

    .line 251
    move v14, v1

    .line 252
    :goto_7
    invoke-static {v0, v4}, Ly0/B;->b(Ly0/A;Ly0/D;)Ly0/D;

    .line 253
    .line 254
    .line 255
    move-result-object v18

    .line 256
    if-nez v5, :cond_f

    .line 257
    .line 258
    invoke-virtual {v0}, Ly0/A;->f()LI0/g;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    move-object/from16 v19, v1

    .line 263
    .line 264
    goto :goto_8

    .line 265
    :cond_f
    move-object/from16 v19, v5

    .line 266
    .line 267
    :goto_8
    sget-object v1, LI0/e;->b:LI0/e$a;

    .line 268
    .line 269
    invoke-virtual {v1}, LI0/e$a;->b()I

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    invoke-static {v6, v1}, LI0/e;->f(II)Z

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    if-nez v1, :cond_10

    .line 278
    .line 279
    move/from16 v20, v6

    .line 280
    .line 281
    goto :goto_9

    .line 282
    :cond_10
    invoke-virtual {v0}, Ly0/A;->d()I

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    move/from16 v20, v1

    .line 287
    .line 288
    :goto_9
    sget-object v1, LI0/d;->b:LI0/d$a;

    .line 289
    .line 290
    invoke-virtual {v1}, LI0/d$a;->c()I

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    invoke-static {v7, v1}, LI0/d;->g(II)Z

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    if-nez v1, :cond_11

    .line 299
    .line 300
    move/from16 v21, v7

    .line 301
    .line 302
    goto :goto_a

    .line 303
    :cond_11
    invoke-virtual {v0}, Ly0/A;->c()I

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    move/from16 v21, v1

    .line 308
    .line 309
    :goto_a
    if-nez v8, :cond_12

    .line 310
    .line 311
    invoke-virtual {v0}, Ly0/A;->k()LI0/r;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    move-object/from16 v22, v0

    .line 316
    .line 317
    goto :goto_b

    .line 318
    :cond_12
    move-object/from16 v22, v8

    .line 319
    .line 320
    :goto_b
    new-instance v12, Ly0/A;

    .line 321
    .line 322
    const/16 v23, 0x0

    .line 323
    .line 324
    invoke-direct/range {v12 .. v23}, Ly0/A;-><init>(IIJLI0/q;Ly0/D;LI0/g;IILI0/r;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 325
    .line 326
    .line 327
    return-object v12

    .line 328
    :cond_13
    return-object v0
.end method

.method private static final b(Ly0/A;Ly0/D;)Ly0/D;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly0/A;->g()Ly0/D;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Ly0/A;->g()Ly0/D;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_1
    invoke-virtual {p0}, Ly0/A;->g()Ly0/D;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0, p1}, Ly0/D;->c(Ly0/D;)Ly0/D;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final c(Ly0/A;LK0/t;)Ly0/A;
    .locals 12

    .line 1
    new-instance v0, Ly0/A;

    .line 2
    .line 3
    invoke-virtual {p0}, Ly0/A;->h()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sget-object v2, LI0/i;->b:LI0/i$a;

    .line 8
    .line 9
    invoke-virtual {v2}, LI0/i$a;->g()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    invoke-static {v1, v3}, LI0/i;->k(II)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2}, LI0/i$a;->f()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Ly0/A;->h()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    :goto_0
    invoke-virtual {p0}, Ly0/A;->i()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-static {p1, v2}, Ly0/S0;->d(LK0/t;I)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-virtual {p0}, Ly0/A;->e()J

    .line 37
    .line 38
    .line 39
    move-result-wide v3

    .line 40
    invoke-static {v3, v4}, LK0/v;->f(J)J

    .line 41
    .line 42
    .line 43
    move-result-wide v3

    .line 44
    const-wide/16 v5, 0x0

    .line 45
    .line 46
    cmp-long p1, v3, v5

    .line 47
    .line 48
    if-nez p1, :cond_1

    .line 49
    .line 50
    sget-wide v3, Ly0/B;->a:J

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-virtual {p0}, Ly0/A;->e()J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    :goto_1
    invoke-virtual {p0}, Ly0/A;->j()LI0/q;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-nez p1, :cond_2

    .line 62
    .line 63
    sget-object p1, LI0/q;->c:LI0/q$a;

    .line 64
    .line 65
    invoke-virtual {p1}, LI0/q$a;->a()LI0/q;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :cond_2
    move-object v5, p1

    .line 70
    invoke-virtual {p0}, Ly0/A;->g()Ly0/D;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    invoke-virtual {p0}, Ly0/A;->f()LI0/g;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    invoke-virtual {p0}, Ly0/A;->d()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    sget-object v8, LI0/e;->b:LI0/e$a;

    .line 83
    .line 84
    invoke-virtual {v8}, LI0/e$a;->b()I

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    invoke-static {p1, v9}, LI0/e;->f(II)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_3

    .line 93
    .line 94
    invoke-virtual {v8}, LI0/e$a;->a()I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    :goto_2
    move v8, p1

    .line 99
    goto :goto_3

    .line 100
    :cond_3
    invoke-virtual {p0}, Ly0/A;->d()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    goto :goto_2

    .line 105
    :goto_3
    invoke-virtual {p0}, Ly0/A;->c()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    sget-object v9, LI0/d;->b:LI0/d$a;

    .line 110
    .line 111
    invoke-virtual {v9}, LI0/d$a;->c()I

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    invoke-static {p1, v10}, LI0/d;->g(II)Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_4

    .line 120
    .line 121
    invoke-virtual {v9}, LI0/d$a;->b()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    :goto_4
    move v9, p1

    .line 126
    goto :goto_5

    .line 127
    :cond_4
    invoke-virtual {p0}, Ly0/A;->c()I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    goto :goto_4

    .line 132
    :goto_5
    invoke-virtual {p0}, Ly0/A;->k()LI0/r;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    if-nez p0, :cond_5

    .line 137
    .line 138
    sget-object p0, LI0/r;->c:LI0/r$a;

    .line 139
    .line 140
    invoke-virtual {p0}, LI0/r$a;->a()LI0/r;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    :cond_5
    move-object v10, p0

    .line 145
    const/4 v11, 0x0

    .line 146
    invoke-direct/range {v0 .. v11}, Ly0/A;-><init>(IIJLI0/q;Ly0/D;LI0/g;IILI0/r;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 147
    .line 148
    .line 149
    return-object v0
.end method
