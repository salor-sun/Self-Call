.class public final LK9/e;
.super LW9/c;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "LK9/e;",
        "LW9/c;",
        "<init>",
        "()V",
        "LW9/e;",
        "d",
        "()LW9/e;",
        "Lf9/b;",
        "o",
        "()Lf9/b;",
        "keepAwakeManager",
        "expo-keep-awake_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LW9/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic n(LK9/e;)Lf9/b;
    .locals 0

    .line 1
    invoke-direct {p0}, LK9/e;->o()Lf9/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final o()Lf9/b;
    .locals 2

    .line 1
    invoke-virtual {p0}, LW9/c;->a()LL9/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {v0}, LL9/c;->s()Lb9/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lf9/b;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lb9/b;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    check-cast v0, Lf9/b;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    new-instance v0, LK9/f;

    .line 23
    .line 24
    const-string v1, "KeepAwakeManager"

    .line 25
    .line 26
    invoke-direct {v0, v1}, LK9/f;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method


# virtual methods
.method public d()LW9/e;
    .locals 12

    .line 1
    const-class v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, ".ModuleDefinition"

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v3, "["

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v3, "ExpoModulesCore"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v3, "] "

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Lb3/a;->c(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :try_start_0
    new-instance v1, LW9/d;

    .line 55
    .line 56
    invoke-direct {v1, p0}, LW9/d;-><init>(LW9/c;)V

    .line 57
    .line 58
    .line 59
    const-string v2, "ExpoKeepAwake"

    .line 60
    .line 61
    invoke-virtual {v1, v2}, LW9/a;->u(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v2, "activate"

    .line 65
    .line 66
    new-instance v3, LU9/f;

    .line 67
    .line 68
    invoke-virtual {v1}, LX9/g;->p()Lca/a0;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    sget-object v5, Lca/d;->a:Lca/d;

    .line 73
    .line 74
    new-instance v6, Lkotlin/Pair;

    .line 75
    .line 76
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 81
    .line 82
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5}, Lca/d;->a()Ljava/util/Map;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    invoke-interface {v7, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    check-cast v6, Lca/b;

    .line 94
    .line 95
    const/4 v7, 0x0

    .line 96
    if-nez v6, :cond_0

    .line 97
    .line 98
    sget-object v6, LK9/e$d;->q:LK9/e$d;

    .line 99
    .line 100
    new-instance v9, Lca/b;

    .line 101
    .line 102
    new-instance v10, Lca/P;

    .line 103
    .line 104
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 105
    .line 106
    .line 107
    move-result-object v11

    .line 108
    invoke-direct {v10, v11, v7, v6}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 109
    .line 110
    .line 111
    invoke-direct {v9, v10, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 112
    .line 113
    .line 114
    move-object v6, v9

    .line 115
    goto :goto_0

    .line 116
    :catchall_0
    move-exception v0

    .line 117
    goto/16 :goto_2

    .line 118
    .line 119
    :cond_0
    :goto_0
    filled-new-array {v6}, [Lca/b;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    new-instance v6, LK9/e$e;

    .line 124
    .line 125
    invoke-direct {v6, p0}, LK9/e$e;-><init>(LK9/e;)V

    .line 126
    .line 127
    .line 128
    invoke-direct {v3, v2, v4, v6}, LU9/f;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function2;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1}, LX9/g;->n()Ljava/util/Map;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    const-string v2, "deactivate"

    .line 139
    .line 140
    new-instance v3, LU9/f;

    .line 141
    .line 142
    invoke-virtual {v1}, LX9/g;->p()Lca/a0;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    new-instance v6, Lkotlin/Pair;

    .line 147
    .line 148
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    invoke-direct {v6, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v5}, Lca/d;->a()Ljava/util/Map;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    check-cast v5, Lca/b;

    .line 164
    .line 165
    if-nez v5, :cond_1

    .line 166
    .line 167
    sget-object v5, LK9/e$f;->q:LK9/e$f;

    .line 168
    .line 169
    new-instance v6, Lca/b;

    .line 170
    .line 171
    new-instance v8, Lca/P;

    .line 172
    .line 173
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    invoke-direct {v8, v9, v7, v5}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 178
    .line 179
    .line 180
    invoke-direct {v6, v8, v4}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 181
    .line 182
    .line 183
    move-object v5, v6

    .line 184
    :cond_1
    filled-new-array {v5}, [Lca/b;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    new-instance v5, LK9/e$g;

    .line 189
    .line 190
    invoke-direct {v5, p0}, LK9/e$g;-><init>(LK9/e;)V

    .line 191
    .line 192
    .line 193
    invoke-direct {v3, v2, v4, v5}, LU9/f;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function2;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1}, LX9/g;->n()Ljava/util/Map;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    const-string v2, "isActivated"

    .line 204
    .line 205
    new-array v3, v7, [Lca/b;

    .line 206
    .line 207
    new-instance v4, LK9/e$c;

    .line 208
    .line 209
    invoke-direct {v4, p0}, LK9/e$c;-><init>(LK9/e;)V

    .line 210
    .line 211
    .line 212
    const-class v5, Ljava/lang/Boolean;

    .line 213
    .line 214
    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 215
    .line 216
    invoke-static {v5, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    if-eqz v6, :cond_2

    .line 221
    .line 222
    new-instance v0, LU9/l;

    .line 223
    .line 224
    invoke-direct {v0, v2, v3, v4}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 225
    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_2
    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 229
    .line 230
    invoke-static {v5, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result v6

    .line 234
    if-eqz v6, :cond_3

    .line 235
    .line 236
    new-instance v0, LU9/h;

    .line 237
    .line 238
    invoke-direct {v0, v2, v3, v4}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 239
    .line 240
    .line 241
    goto :goto_1

    .line 242
    :cond_3
    sget-object v6, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 243
    .line 244
    invoke-static {v5, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v6

    .line 248
    if-eqz v6, :cond_4

    .line 249
    .line 250
    new-instance v0, LU9/i;

    .line 251
    .line 252
    invoke-direct {v0, v2, v3, v4}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 253
    .line 254
    .line 255
    goto :goto_1

    .line 256
    :cond_4
    sget-object v6, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 257
    .line 258
    invoke-static {v5, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v6

    .line 262
    if-eqz v6, :cond_5

    .line 263
    .line 264
    new-instance v0, LU9/j;

    .line 265
    .line 266
    invoke-direct {v0, v2, v3, v4}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 267
    .line 268
    .line 269
    goto :goto_1

    .line 270
    :cond_5
    invoke-static {v5, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-eqz v0, :cond_6

    .line 275
    .line 276
    new-instance v0, LU9/n;

    .line 277
    .line 278
    invoke-direct {v0, v2, v3, v4}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 279
    .line 280
    .line 281
    goto :goto_1

    .line 282
    :cond_6
    new-instance v0, LU9/s;

    .line 283
    .line 284
    invoke-direct {v0, v2, v3, v4}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 285
    .line 286
    .line 287
    :goto_1
    invoke-virtual {v1}, LX9/g;->n()Ljava/util/Map;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    invoke-interface {v3, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v1}, LW9/a;->w()LW9/e;

    .line 295
    .line 296
    .line 297
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 298
    invoke-static {}, Lb3/a;->f()V

    .line 299
    .line 300
    .line 301
    return-object v0

    .line 302
    :goto_2
    invoke-static {}, Lb3/a;->f()V

    .line 303
    .line 304
    .line 305
    throw v0
.end method
