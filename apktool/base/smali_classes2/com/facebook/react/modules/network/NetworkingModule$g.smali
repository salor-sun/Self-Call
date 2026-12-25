.class public final Lcom/facebook/react/modules/network/NetworkingModule$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHc/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/modules/network/NetworkingModule;->sendRequestInternal(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lcom/facebook/react/modules/network/NetworkingModule;

.field final synthetic r:I

.field final synthetic s:Lcom/facebook/react/bridge/ReactApplicationContext;

.field final synthetic t:Ljava/lang/String;

.field final synthetic u:Z


# direct methods
.method constructor <init>(Lcom/facebook/react/modules/network/NetworkingModule;ILcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->q:Lcom/facebook/react/modules/network/NetworkingModule;

    .line 2
    .line 3
    iput p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->t:Ljava/lang/String;

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->u:Z

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public e(LHc/e;Ljava/io/IOException;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "e"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->q:Lcom/facebook/react/modules/network/NetworkingModule;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/facebook/react/modules/network/NetworkingModule;->access$getShuttingDown$p(Lcom/facebook/react/modules/network/NetworkingModule;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->q:Lcom/facebook/react/modules/network/NetworkingModule;

    .line 21
    .line 22
    iget v0, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 23
    .line 24
    invoke-static {p1, v0}, Lcom/facebook/react/modules/network/NetworkingModule;->access$removeRequest(Lcom/facebook/react/modules/network/NetworkingModule;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v0, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v1, "Error while executing request: "

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    :cond_1
    iget-object v0, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 59
    .line 60
    iget v1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 61
    .line 62
    invoke-static {v0, v1, p1, p2}, Le6/l;->f(Lcom/facebook/react/bridge/ReactApplicationContext;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public m(LHc/e;LHc/D;)V
    .locals 7

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "response"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->q:Lcom/facebook/react/modules/network/NetworkingModule;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/facebook/react/modules/network/NetworkingModule;->access$getShuttingDown$p(Lcom/facebook/react/modules/network/NetworkingModule;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto/16 :goto_2

    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->q:Lcom/facebook/react/modules/network/NetworkingModule;

    .line 22
    .line 23
    iget v0, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 24
    .line 25
    invoke-static {p1, v0}, Lcom/facebook/react/modules/network/NetworkingModule;->access$removeRequest(Lcom/facebook/react/modules/network/NetworkingModule;I)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 29
    .line 30
    iget v0, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 31
    .line 32
    invoke-virtual {p2}, LHc/D;->b()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    sget-object v2, Lcom/facebook/react/modules/network/NetworkingModule;->Companion:Lcom/facebook/react/modules/network/NetworkingModule$a;

    .line 37
    .line 38
    invoke-virtual {p2}, LHc/D;->e()LHc/t;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-static {v2, v3}, Lcom/facebook/react/modules/network/NetworkingModule$a;->c(Lcom/facebook/react/modules/network/NetworkingModule$a;LHc/t;)Lcom/facebook/react/bridge/WritableMap;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {p2}, LHc/D;->j()LHc/B;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v3}, LHc/B;->b()LHc/u;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3}, LHc/u;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-static {p1, v0, v1, v2, v3}, Le6/l;->h(Lcom/facebook/react/bridge/ReactApplicationContext;IILcom/facebook/react/bridge/WritableMap;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :try_start_0
    invoke-virtual {p2}, LHc/D;->a()LHc/E;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const/4 v0, 0x0

    .line 66
    if-nez p1, :cond_1

    .line 67
    .line 68
    iget-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 69
    .line 70
    iget p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 71
    .line 72
    const-string v1, "Response body is null"

    .line 73
    .line 74
    invoke-static {p1, p2, v1, v0}, Le6/l;->f(Lcom/facebook/react/bridge/ReactApplicationContext;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :catch_0
    move-exception p1

    .line 79
    goto/16 :goto_1

    .line 80
    .line 81
    :cond_1
    const-string v1, "gzip"

    .line 82
    .line 83
    const-string v2, "Content-Encoding"

    .line 84
    .line 85
    const/4 v3, 0x2

    .line 86
    invoke-static {p2, v2, v0, v3, v0}, LHc/D;->P(LHc/D;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    const/4 v4, 0x1

    .line 91
    invoke-static {v1, v2, v4}, Lvc/q;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_3

    .line 96
    .line 97
    new-instance v1, LWc/t;

    .line 98
    .line 99
    invoke-virtual {p1}, LHc/E;->P0()LWc/j;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-direct {v1, p1}, LWc/t;-><init>(LWc/a0;)V

    .line 104
    .line 105
    .line 106
    const-string p1, "Content-Type"

    .line 107
    .line 108
    invoke-static {p2, p1, v0, v3, v0}, LHc/D;->P(LHc/D;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_2

    .line 113
    .line 114
    sget-object v0, LHc/x;->e:LHc/x$a;

    .line 115
    .line 116
    invoke-virtual {v0, p1}, LHc/x$a;->a(Ljava/lang/String;)LHc/x;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    :cond_2
    sget-object p1, LHc/E;->q:LHc/E$a;

    .line 121
    .line 122
    invoke-static {}, LWc/c;->a()LWc/b;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v2, v1}, LWc/b;->b(LWc/a0;)LWc/j;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    const-wide/16 v5, -0x1

    .line 131
    .line 132
    invoke-virtual {p1, v0, v5, v6, v1}, LHc/E$a;->a(LHc/x;JLWc/j;)LHc/E;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    :cond_3
    if-eqz p1, :cond_9

    .line 137
    .line 138
    iget-object v0, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->q:Lcom/facebook/react/modules/network/NetworkingModule;

    .line 139
    .line 140
    invoke-static {v0}, Lcom/facebook/react/modules/network/NetworkingModule;->access$getResponseHandlers$p(Lcom/facebook/react/modules/network/NetworkingModule;)Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_5

    .line 153
    .line 154
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    check-cast v1, Lcom/facebook/react/modules/network/NetworkingModule$c;

    .line 159
    .line 160
    iget-object v2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->t:Ljava/lang/String;

    .line 161
    .line 162
    invoke-interface {v1, v2}, Lcom/facebook/react/modules/network/NetworkingModule$c;->b(Ljava/lang/String;)Z

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-eqz v2, :cond_4

    .line 167
    .line 168
    invoke-interface {v1, p1}, Lcom/facebook/react/modules/network/NetworkingModule$c;->a(LHc/E;)Lcom/facebook/react/bridge/WritableMap;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    iget-object p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 173
    .line 174
    iget v0, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 175
    .line 176
    invoke-static {p2, v0, p1}, Le6/l;->a(Lcom/facebook/react/bridge/ReactApplicationContext;ILcom/facebook/react/bridge/WritableMap;)V

    .line 177
    .line 178
    .line 179
    iget-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 180
    .line 181
    iget p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 182
    .line 183
    invoke-static {p1, p2}, Le6/l;->g(Lcom/facebook/react/bridge/ReactApplicationContext;I)V

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :cond_5
    iget-boolean v0, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->u:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 188
    .line 189
    const-string v1, "text"

    .line 190
    .line 191
    if-eqz v0, :cond_6

    .line 192
    .line 193
    :try_start_1
    iget-object v0, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->t:Ljava/lang/String;

    .line 194
    .line 195
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-eqz v0, :cond_6

    .line 200
    .line 201
    iget-object p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->q:Lcom/facebook/react/modules/network/NetworkingModule;

    .line 202
    .line 203
    iget v0, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 204
    .line 205
    invoke-static {p2, v0, p1}, Lcom/facebook/react/modules/network/NetworkingModule;->access$readWithProgress(Lcom/facebook/react/modules/network/NetworkingModule;ILHc/E;)V

    .line 206
    .line 207
    .line 208
    iget-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 209
    .line 210
    iget p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 211
    .line 212
    invoke-static {p1, p2}, Le6/l;->g(Lcom/facebook/react/bridge/ReactApplicationContext;I)V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :cond_6
    const-string v0, ""

    .line 217
    .line 218
    iget-object v2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->t:Ljava/lang/String;

    .line 219
    .line 220
    invoke-static {v2, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 224
    if-eqz v1, :cond_7

    .line 225
    .line 226
    :try_start_2
    invoke-virtual {p1}, LHc/E;->o()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 230
    goto :goto_0

    .line 231
    :catch_1
    move-exception p1

    .line 232
    :try_start_3
    invoke-virtual {p2}, LHc/D;->j()LHc/B;

    .line 233
    .line 234
    .line 235
    move-result-object p2

    .line 236
    invoke-virtual {p2}, LHc/B;->a()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    const-string v1, "HEAD"

    .line 241
    .line 242
    invoke-static {p2, v1, v4}, Lvc/q;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 243
    .line 244
    .line 245
    move-result p2

    .line 246
    if-nez p2, :cond_8

    .line 247
    .line 248
    iget-object p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 249
    .line 250
    iget v1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 251
    .line 252
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-static {p2, v1, v2, p1}, Le6/l;->f(Lcom/facebook/react/bridge/ReactApplicationContext;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 257
    .line 258
    .line 259
    goto :goto_0

    .line 260
    :cond_7
    iget-object p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->t:Ljava/lang/String;

    .line 261
    .line 262
    const-string v1, "base64"

    .line 263
    .line 264
    invoke-static {p2, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result p2

    .line 268
    if-eqz p2, :cond_8

    .line 269
    .line 270
    invoke-virtual {p1}, LHc/E;->b()[B

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    invoke-static {p1, v3}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    :cond_8
    :goto_0
    iget-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 279
    .line 280
    iget p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 281
    .line 282
    invoke-static {p1, p2, v0}, Le6/l;->b(Lcom/facebook/react/bridge/ReactApplicationContext;ILjava/lang/String;)V

    .line 283
    .line 284
    .line 285
    iget-object p1, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 286
    .line 287
    iget p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 288
    .line 289
    invoke-static {p1, p2}, Le6/l;->g(Lcom/facebook/react/bridge/ReactApplicationContext;I)V

    .line 290
    .line 291
    .line 292
    goto :goto_2

    .line 293
    :cond_9
    const-string p1, "Required value was null."

    .line 294
    .line 295
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 296
    .line 297
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    throw p2
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 301
    :goto_1
    iget-object p2, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->s:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 302
    .line 303
    iget v0, p0, Lcom/facebook/react/modules/network/NetworkingModule$g;->r:I

    .line 304
    .line 305
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    invoke-static {p2, v0, v1, p1}, Le6/l;->f(Lcom/facebook/react/bridge/ReactApplicationContext;ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 310
    .line 311
    .line 312
    :goto_2
    return-void
.end method
