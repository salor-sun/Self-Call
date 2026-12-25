.class final Lu9/j$q;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu9/j;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Ljava/util/Map;

.field final synthetic x:LL9/s;

.field final synthetic y:Lu9/j;


# direct methods
.method constructor <init>(Ljava/util/Map;LL9/s;Lu9/j;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$q;->w:Ljava/util/Map;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$q;->x:LL9/s;

    .line 4
    .line 5
    iput-object p3, p0, Lu9/j$q;->y:Lu9/j;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 4

    .line 1
    new-instance v0, Lu9/j$q;

    .line 2
    .line 3
    iget-object v1, p0, Lu9/j$q;->w:Ljava/util/Map;

    .line 4
    .line 5
    iget-object v2, p0, Lu9/j$q;->x:LL9/s;

    .line 6
    .line 7
    iget-object v3, p0, Lu9/j$q;->y:Lu9/j;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Lu9/j$q;-><init>(Ljava/util/Map;LL9/s;Lu9/j;LQa/e;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lu9/j$q;->v:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget v0, p0, Lu9/j$q;->u:I

    .line 6
    .line 7
    const-string v2, "launchExternalLinkAndroid"

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    if-ne v0, v3, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto/16 :goto_7

    .line 18
    .line 19
    :catch_0
    move-exception v0

    .line 20
    move-object p1, v0

    .line 21
    goto/16 :goto_a

    .line 22
    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lu9/j$q;->v:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, Lxc/N;

    .line 37
    .line 38
    :try_start_1
    iget-object p1, p0, Lu9/j$q;->y:Lu9/j;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 39
    .line 40
    :try_start_2
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 41
    .line 42
    invoke-static {p1}, Lu9/j;->r(Lu9/j;)Landroid/app/Activity;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    move-object p1, v0

    .line 53
    :try_start_3
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 54
    .line 55
    invoke-static {p1}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :goto_0
    invoke-static {p1}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    sget-object v4, Lu9/g;->a:Lu9/g;

    .line 70
    .line 71
    const-string v5, "launchExternalLinkAndroid activity"

    .line 72
    .line 73
    invoke-virtual {v4, v5, v0}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    invoke-static {p1}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    const/4 v4, 0x0

    .line 81
    if-eqz v0, :cond_3

    .line 82
    .line 83
    move-object p1, v4

    .line 84
    :cond_3
    check-cast p1, Landroid/app/Activity;

    .line 85
    .line 86
    if-nez p1, :cond_4

    .line 87
    .line 88
    iget-object p1, p0, Lu9/j$q;->x:LL9/s;

    .line 89
    .line 90
    sget-object v0, LM8/T$z;->z:LM8/T$z$a;

    .line 91
    .line 92
    invoke-virtual {v0}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const-string v1, "Activity not available"

    .line 97
    .line 98
    invoke-interface {p1, v0, v1, v4}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    sget-object p1, LMa/D;->a:LMa/D;

    .line 102
    .line 103
    return-object p1

    .line 104
    :cond_4
    iget-object v0, p0, Lu9/j$q;->w:Ljava/util/Map;

    .line 105
    .line 106
    const-string v5, "billingProgram"

    .line 107
    .line 108
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    instance-of v5, v0, Ljava/lang/String;

    .line 113
    .line 114
    if-eqz v5, :cond_5

    .line 115
    .line 116
    check-cast v0, Ljava/lang/String;

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_5
    move-object v0, v4

    .line 120
    :goto_1
    iget-object v5, p0, Lu9/j$q;->w:Ljava/util/Map;

    .line 121
    .line 122
    const-string v6, "externalTransactionToken"

    .line 123
    .line 124
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    instance-of v6, v5, Ljava/lang/String;

    .line 129
    .line 130
    if-eqz v6, :cond_6

    .line 131
    .line 132
    check-cast v5, Ljava/lang/String;

    .line 133
    .line 134
    move-object v6, v5

    .line 135
    goto :goto_2

    .line 136
    :cond_6
    move-object v6, v4

    .line 137
    :goto_2
    iget-object v5, p0, Lu9/j$q;->w:Ljava/util/Map;

    .line 138
    .line 139
    const-string v7, "launchMode"

    .line 140
    .line 141
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    instance-of v7, v5, Ljava/lang/String;

    .line 146
    .line 147
    if-eqz v7, :cond_7

    .line 148
    .line 149
    check-cast v5, Ljava/lang/String;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_7
    move-object v5, v4

    .line 153
    :goto_3
    const-string v7, "unspecified"

    .line 154
    .line 155
    if-nez v5, :cond_8

    .line 156
    .line 157
    move-object v5, v7

    .line 158
    :cond_8
    :try_start_4
    iget-object v8, p0, Lu9/j$q;->w:Ljava/util/Map;

    .line 159
    .line 160
    const-string v9, "linkType"

    .line 161
    .line 162
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    instance-of v9, v8, Ljava/lang/String;

    .line 167
    .line 168
    if-eqz v9, :cond_9

    .line 169
    .line 170
    check-cast v8, Ljava/lang/String;

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_9
    move-object v8, v4

    .line 174
    :goto_4
    if-nez v8, :cond_a

    .line 175
    .line 176
    goto :goto_5

    .line 177
    :cond_a
    move-object v7, v8

    .line 178
    :goto_5
    iget-object v8, p0, Lu9/j$q;->w:Ljava/util/Map;

    .line 179
    .line 180
    const-string v9, "linkUri"

    .line 181
    .line 182
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v8

    .line 186
    instance-of v9, v8, Ljava/lang/String;

    .line 187
    .line 188
    if-eqz v9, :cond_b

    .line 189
    .line 190
    check-cast v8, Ljava/lang/String;

    .line 191
    .line 192
    move-object v9, v8

    .line 193
    goto :goto_6

    .line 194
    :cond_b
    move-object v9, v4

    .line 195
    :goto_6
    if-eqz v0, :cond_10

    .line 196
    .line 197
    invoke-static {v0}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 198
    .line 199
    .line 200
    move-result v8

    .line 201
    if-eqz v8, :cond_c

    .line 202
    .line 203
    goto :goto_9

    .line 204
    :cond_c
    if-eqz v9, :cond_f

    .line 205
    .line 206
    invoke-static {v9}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 207
    .line 208
    .line 209
    move-result v8

    .line 210
    if-eqz v8, :cond_d

    .line 211
    .line 212
    goto :goto_8

    .line 213
    :cond_d
    new-instance v4, LM8/O;

    .line 214
    .line 215
    iget-object v8, p0, Lu9/j$q;->y:Lu9/j;

    .line 216
    .line 217
    invoke-static {v8, v0}, Lu9/j;->z(Lu9/j;Ljava/lang/String;)LM8/i;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    iget-object v8, p0, Lu9/j$q;->y:Lu9/j;

    .line 222
    .line 223
    invoke-static {v8, v5}, Lu9/j;->B(Lu9/j;Ljava/lang/String;)LM8/y;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    iget-object v8, p0, Lu9/j$q;->y:Lu9/j;

    .line 228
    .line 229
    invoke-static {v8, v7}, Lu9/j;->C(Lu9/j;Ljava/lang/String;)LM8/z;

    .line 230
    .line 231
    .line 232
    move-result-object v8

    .line 233
    move-object v7, v5

    .line 234
    move-object v5, v0

    .line 235
    invoke-direct/range {v4 .. v9}, LM8/O;-><init>(LM8/i;Ljava/lang/String;LM8/y;LM8/z;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    iget-object v0, p0, Lu9/j$q;->y:Lu9/j;

    .line 239
    .line 240
    invoke-static {v0}, Lu9/j;->v(Lu9/j;)LO8/g;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    iput v3, p0, Lu9/j$q;->u:I

    .line 245
    .line 246
    invoke-virtual {v0, p1, v4, p0}, LO8/g;->v(Landroid/app/Activity;LM8/O;LQa/e;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    if-ne p1, v1, :cond_e

    .line 251
    .line 252
    return-object v1

    .line 253
    :cond_e
    :goto_7
    check-cast p1, Ljava/lang/Boolean;

    .line 254
    .line 255
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 256
    .line 257
    .line 258
    move-result p1

    .line 259
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 260
    .line 261
    invoke-static {p1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-virtual {v0, v2, v1}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    iget-object v0, p0, Lu9/j$q;->x:LL9/s;

    .line 269
    .line 270
    invoke-interface {v0, p1}, LL9/s;->a(Z)V

    .line 271
    .line 272
    .line 273
    goto :goto_b

    .line 274
    :cond_f
    :goto_8
    iget-object p1, p0, Lu9/j$q;->x:LL9/s;

    .line 275
    .line 276
    sget-object v0, LM8/T$d;->z:LM8/T$d$a;

    .line 277
    .line 278
    invoke-virtual {v0}, LM8/T$d$a;->a()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    const-string v1, "`linkUri` is a required and non-empty parameter."

    .line 283
    .line 284
    invoke-interface {p1, v0, v1, v4}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 285
    .line 286
    .line 287
    sget-object p1, LMa/D;->a:LMa/D;

    .line 288
    .line 289
    return-object p1

    .line 290
    :cond_10
    :goto_9
    iget-object p1, p0, Lu9/j$q;->x:LL9/s;

    .line 291
    .line 292
    sget-object v0, LM8/T$d;->z:LM8/T$d$a;

    .line 293
    .line 294
    invoke-virtual {v0}, LM8/T$d$a;->a()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    const-string v1, "`billingProgram` is a required parameter."

    .line 299
    .line 300
    invoke-interface {p1, v0, v1, v4}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 301
    .line 302
    .line 303
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 304
    .line 305
    return-object p1

    .line 306
    :goto_a
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 307
    .line 308
    invoke-virtual {v0, v2, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 309
    .line 310
    .line 311
    iget-object v0, p0, Lu9/j$q;->x:LL9/s;

    .line 312
    .line 313
    sget-object v1, LM8/T$z;->z:LM8/T$z$a;

    .line 314
    .line 315
    invoke-virtual {v1}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-interface {v0, v1, v2, p1}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 324
    .line 325
    .line 326
    :goto_b
    sget-object p1, LMa/D;->a:LMa/D;

    .line 327
    .line 328
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lu9/j$q;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lu9/j$q;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$q;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$q;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
