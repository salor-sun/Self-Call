.class public final LL9/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:LW9/c;

.field private final b:LW9/e;

.field private c:Z

.field private final d:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(LW9/c;)V
    .locals 1

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LL9/p;->a:LW9/c;

    .line 10
    .line 11
    invoke-virtual {p1}, LW9/c;->d()LW9/e;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, LL9/p;->b:LW9/e;

    .line 16
    .line 17
    new-instance p1, LL9/o;

    .line 18
    .line 19
    invoke-direct {p1, p0}, LL9/o;-><init>(LL9/p;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, LL9/p;->d:Lkotlin/Lazy;

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic a(LL9/p;)Lexpo/modules/kotlin/jni/JavaScriptModuleObject;
    .locals 0

    .line 1
    invoke-static {p0}, LL9/p;->j(LL9/p;)Lexpo/modules/kotlin/jni/JavaScriptModuleObject;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic b(LL9/p;LL9/c;LX9/i;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LL9/p;->c(LL9/c;LX9/i;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final c(LL9/c;LX9/i;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v2, "ExpoModulesCore"

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v3, "] "

    .line 17
    .line 18
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v4, "Exporting constants"

    .line 22
    .line 23
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lb3/a;->c(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :try_start_0
    invoke-virtual {p2}, LX9/i;->f()Lab/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/util/Map;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/facebook/react/bridge/Arguments;->makeNativeMap(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableNativeMap;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v4, "makeNativeMap(...)"

    .line 48
    .line 49
    invoke-static {v0, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p3, v0}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerConstants(Lcom/facebook/react/bridge/NativeMap;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2}, LX9/i;->c()Ljava/util/Map;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_0

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Ljava/util/Map$Entry;

    .line 78
    .line 79
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, LX9/b;

    .line 84
    .line 85
    invoke-virtual {v4, p3}, LX9/b;->b(Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catchall_0
    move-exception p1

    .line 90
    goto/16 :goto_5

    .line 91
    .line 92
    :cond_0
    sget-object v0, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    invoke-static {}, Lb3/a;->f()V

    .line 95
    .line 96
    .line 97
    new-instance v0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v4, "Attaching functions"

    .line 112
    .line 113
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-static {v0}, Lb3/a;->c(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :try_start_1
    invoke-virtual {p2}, LX9/i;->e()LL9/d;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-eqz v4, :cond_1

    .line 132
    .line 133
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    check-cast v4, LU9/a;

    .line 138
    .line 139
    invoke-virtual {v4, p1, p3, p4}, LU9/a;->a(LL9/c;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :catchall_1
    move-exception p1

    .line 144
    goto :goto_4

    .line 145
    :cond_1
    sget-object p4, LMa/D;->a:LMa/D;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 146
    .line 147
    invoke-static {}, Lb3/a;->f()V

    .line 148
    .line 149
    .line 150
    new-instance p4, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-string v0, "Attaching properties"

    .line 165
    .line 166
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p4

    .line 173
    invoke-static {p4}, Lb3/a;->c(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    :try_start_2
    invoke-virtual {p2}, LX9/i;->g()Ljava/util/Map;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result p4

    .line 192
    if-eqz p4, :cond_2

    .line 193
    .line 194
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p4

    .line 198
    check-cast p4, Ljava/util/Map$Entry;

    .line 199
    .line 200
    invoke-interface {p4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p4

    .line 204
    check-cast p4, LX9/l;

    .line 205
    .line 206
    invoke-virtual {p4, p1, p3}, LX9/l;->c(LL9/c;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V

    .line 207
    .line 208
    .line 209
    goto :goto_2

    .line 210
    :catchall_2
    move-exception p1

    .line 211
    goto :goto_3

    .line 212
    :cond_2
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 213
    .line 214
    invoke-static {}, Lb3/a;->f()V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :goto_3
    invoke-static {}, Lb3/a;->f()V

    .line 219
    .line 220
    .line 221
    throw p1

    .line 222
    :goto_4
    invoke-static {}, Lb3/a;->f()V

    .line 223
    .line 224
    .line 225
    throw p1

    .line 226
    :goto_5
    invoke-static {}, Lb3/a;->f()V

    .line 227
    .line 228
    .line 229
    throw p1
.end method

.method private static final j(LL9/p;)Lexpo/modules/kotlin/jni/JavaScriptModuleObject;
    .locals 14

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LL9/p;->c:Z

    .line 3
    .line 4
    invoke-virtual {p0}, LL9/p;->h()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v0, ".jsObject"

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "["

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v3, "ExpoModulesCore"

    .line 36
    .line 37
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v4, "] "

    .line 41
    .line 42
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v0}, Lb3/a;->c(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :try_start_0
    invoke-virtual {p0}, LL9/p;->g()LW9/c;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, LW9/c;->a()LL9/c;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0}, LL9/p;->g()LW9/c;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, LW9/c;->f()LL9/x;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, LL9/x;->e()Lexpo/modules/kotlin/jni/JNIDeallocator;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    new-instance v5, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;

    .line 76
    .line 77
    invoke-direct {v5, v1}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, LL9/p;->e()LW9/e;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-virtual {v6}, LW9/e;->f()LX9/i;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {p0}, LL9/p;->h()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    invoke-static {p0, v0, v6, v5, v7}, LL9/p;->b(LL9/p;LL9/c;LX9/i;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string v6, "__expo_module_name__"

    .line 96
    .line 97
    const/4 v13, 0x0

    .line 98
    new-array v8, v13, [Lexpo/modules/kotlin/jni/ExpectedType;

    .line 99
    .line 100
    new-instance v9, LL9/p$a;

    .line 101
    .line 102
    invoke-direct {v9, p0}, LL9/p$a;-><init>(LL9/p;)V

    .line 103
    .line 104
    .line 105
    new-array v11, v13, [Lexpo/modules/kotlin/jni/ExpectedType;

    .line 106
    .line 107
    const/4 v12, 0x0

    .line 108
    const/4 v7, 0x0

    .line 109
    const/4 v10, 0x0

    .line 110
    invoke-virtual/range {v5 .. v12}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerProperty(Ljava/lang/String;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V

    .line 111
    .line 112
    .line 113
    new-instance v6, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;

    .line 114
    .line 115
    invoke-direct {v6, v1}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, LL9/p;->e()LW9/e;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    invoke-virtual {v7}, LW9/e;->h()Ljava/util/Map;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    new-instance v8, LL9/p$b;

    .line 127
    .line 128
    invoke-direct {v8, v1, v6, p0, v0}, LL9/p$b;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;LL9/p;LL9/c;)V

    .line 129
    .line 130
    .line 131
    new-instance v9, LL9/p$d;

    .line 132
    .line 133
    invoke-direct {v9, v8}, LL9/p$d;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v7, v9}, Ljava/util/Map;->forEach(Ljava/util/function/BiConsumer;)V

    .line 137
    .line 138
    .line 139
    const-string v7, "ViewPrototypes"

    .line 140
    .line 141
    invoke-virtual {v5, v7, v6}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerObject(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V

    .line 142
    .line 143
    .line 144
    const-string v6, "Attaching classes"

    .line 145
    .line 146
    new-instance v7, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-static {v2}, Lb3/a;->c(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 168
    .line 169
    .line 170
    :try_start_1
    invoke-virtual {p0}, LL9/p;->e()LW9/e;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-virtual {v2}, LW9/e;->b()Ljava/util/List;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-eqz v3, :cond_3

    .line 187
    .line 188
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    check-cast v3, LP9/d;

    .line 193
    .line 194
    new-instance v7, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;

    .line 195
    .line 196
    invoke-direct {v7, v1}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3}, LP9/d;->c()LX9/i;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    invoke-virtual {v3}, LP9/d;->b()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    invoke-static {p0, v0, v4, v7, v6}, LL9/p;->b(LL9/p;LL9/c;LX9/i;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v3}, LP9/d;->a()LU9/r;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    invoke-virtual {v4}, LU9/a;->h()Lib/n;

    .line 215
    .line 216
    .line 217
    move-result-object v6

    .line 218
    const/4 v8, 0x0

    .line 219
    if-eqz v6, :cond_0

    .line 220
    .line 221
    invoke-interface {v6}, Lib/n;->d()Lib/e;

    .line 222
    .line 223
    .line 224
    move-result-object v6

    .line 225
    goto :goto_1

    .line 226
    :cond_0
    move-object v6, v8

    .line 227
    :goto_1
    instance-of v9, v6, Lib/d;

    .line 228
    .line 229
    if-eqz v9, :cond_1

    .line 230
    .line 231
    check-cast v6, Lib/d;

    .line 232
    .line 233
    goto :goto_2

    .line 234
    :cond_1
    move-object v6, v8

    .line 235
    :goto_2
    if-eqz v6, :cond_2

    .line 236
    .line 237
    invoke-static {v6}, LZa/a;->b(Lib/d;)Ljava/lang/Class;

    .line 238
    .line 239
    .line 240
    move-result-object v8

    .line 241
    :cond_2
    move-object v9, v8

    .line 242
    invoke-virtual {v3}, LP9/d;->b()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    invoke-virtual {v4}, LU9/a;->i()Z

    .line 247
    .line 248
    .line 249
    move-result v8

    .line 250
    invoke-virtual {v3}, LP9/d;->d()Z

    .line 251
    .line 252
    .line 253
    move-result v10

    .line 254
    invoke-virtual {v4}, LU9/a;->e()Ljava/util/List;

    .line 255
    .line 256
    .line 257
    move-result-object v11

    .line 258
    new-array v12, v13, [Lexpo/modules/kotlin/jni/ExpectedType;

    .line 259
    .line 260
    invoke-interface {v11, v12}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v11

    .line 264
    check-cast v11, [Lexpo/modules/kotlin/jni/ExpectedType;

    .line 265
    .line 266
    invoke-virtual {v3}, LP9/d;->b()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    invoke-virtual {v4, v3, v0}, LU9/r;->o(Ljava/lang/String;LL9/c;)Lexpo/modules/kotlin/jni/JNIFunctionBody;

    .line 271
    .line 272
    .line 273
    move-result-object v12

    .line 274
    invoke-virtual/range {v5 .. v12}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerClass(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;ZLjava/lang/Class;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V

    .line 275
    .line 276
    .line 277
    goto :goto_0

    .line 278
    :cond_3
    sget-object v0, LMa/D;->a:LMa/D;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 279
    .line 280
    :try_start_2
    invoke-static {}, Lb3/a;->f()V

    .line 281
    .line 282
    .line 283
    new-instance v0, Lexpo/modules/kotlin/jni/JavaScriptModuleObject;

    .line 284
    .line 285
    invoke-virtual {p0}, LL9/p;->h()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p0

    .line 289
    invoke-direct {v0, v1, p0}, Lexpo/modules/kotlin/jni/JavaScriptModuleObject;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v5}, Lexpo/modules/kotlin/jni/JavaScriptModuleObject;->decorate(Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 293
    .line 294
    .line 295
    invoke-static {}, Lb3/a;->f()V

    .line 296
    .line 297
    .line 298
    return-object v0

    .line 299
    :catchall_0
    move-exception v0

    .line 300
    move-object p0, v0

    .line 301
    :try_start_3
    invoke-static {}, Lb3/a;->f()V

    .line 302
    .line 303
    .line 304
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 305
    :catchall_1
    move-exception v0

    .line 306
    move-object p0, v0

    .line 307
    invoke-static {}, Lb3/a;->f()V

    .line 308
    .line 309
    .line 310
    throw p0
.end method


# virtual methods
.method public final d(Ljava/lang/String;[Ljava/lang/Object;LL9/s;)V
    .locals 2

    .line 1
    const-string v0, "methodName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "args"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "promise"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    iget-object v0, p0, LL9/p;->b:LW9/e;

    .line 17
    .line 18
    invoke-virtual {v0}, LW9/e;->a()Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, LU9/g;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    instance-of v1, v0, LU9/e;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    check-cast v0, LU9/e;

    .line 35
    .line 36
    iget-object v1, p0, LL9/p;->a:LW9/c;

    .line 37
    .line 38
    invoke-virtual {v1}, LW9/c;->a()LL9/c;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, p2, p3, v1}, LU9/e;->s([Ljava/lang/Object;LL9/s;LL9/c;)V

    .line 43
    .line 44
    .line 45
    sget-object p1, LMa/D;->a:LMa/D;

    .line 46
    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception p2

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    new-instance p3, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v1, "Cannot call a "

    .line 58
    .line 59
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v0, " method in test context"

    .line 66
    .line 67
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    invoke-direct {p2, p3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p2

    .line 78
    :cond_1
    new-instance p2, LT9/s;

    .line 79
    .line 80
    invoke-direct {p2}, LT9/s;-><init>()V

    .line 81
    .line 82
    .line 83
    throw p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    :goto_0
    instance-of p3, p2, Lexpo/modules/kotlin/exception/CodedException;

    .line 85
    .line 86
    if-nez p3, :cond_3

    .line 87
    .line 88
    instance-of p3, p2, Ld9/a;

    .line 89
    .line 90
    if-eqz p3, :cond_2

    .line 91
    .line 92
    new-instance p3, Lexpo/modules/kotlin/exception/CodedException;

    .line 93
    .line 94
    check-cast p2, Ld9/a;

    .line 95
    .line 96
    invoke-virtual {p2}, Ld9/a;->a()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string v1, "getCode(...)"

    .line 101
    .line 102
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-direct {p3, v0, v1, p2}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_2
    new-instance p3, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 118
    .line 119
    invoke-direct {p3, p2}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_3
    move-object p3, p2

    .line 124
    check-cast p3, Lexpo/modules/kotlin/exception/CodedException;

    .line 125
    .line 126
    :goto_1
    new-instance p2, LT9/o;

    .line 127
    .line 128
    iget-object v0, p0, LL9/p;->b:LW9/e;

    .line 129
    .line 130
    invoke-virtual {v0}, LW9/e;->e()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-direct {p2, p1, v0, p3}, LT9/o;-><init>(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/kotlin/exception/CodedException;)V

    .line 135
    .line 136
    .line 137
    throw p2
.end method

.method public final e()LW9/e;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/p;->b:LW9/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Lexpo/modules/kotlin/jni/JavaScriptModuleObject;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/p;->d:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lexpo/modules/kotlin/jni/JavaScriptModuleObject;

    .line 8
    .line 9
    return-object v0
.end method

.method public final g()LW9/c;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/p;->a:LW9/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LL9/p;->b:LW9/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LW9/e;->e()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final i()Lexpo/modules/kotlin/jni/JavaScriptModuleObject;
    .locals 1

    .line 1
    iget-boolean v0, p0, LL9/p;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LL9/p;->f()Lexpo/modules/kotlin/jni/JavaScriptModuleObject;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public final k(LS9/f;)V
    .locals 1

    .line 1
    const-string v0, "eventName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL9/p;->b:LW9/e;

    .line 7
    .line 8
    invoke-virtual {v0}, LW9/e;->c()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, LS9/c;

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    instance-of v0, p1, LS9/a;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    check-cast p1, LS9/a;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    :goto_0
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p1}, LS9/a;->a()V

    .line 32
    .line 33
    .line 34
    :cond_2
    :goto_1
    return-void
.end method

.method public final l(LS9/f;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "eventName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL9/p;->b:LW9/e;

    .line 7
    .line 8
    invoke-virtual {v0}, LW9/e;->c()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, LS9/c;

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    instance-of v0, p1, LS9/d;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    check-cast p1, LS9/d;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    :goto_0
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p1, p2}, LS9/d;->a(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    :goto_1
    return-void
.end method

.method public final m(LS9/f;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "eventName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL9/p;->b:LW9/e;

    .line 7
    .line 8
    invoke-virtual {v0}, LW9/e;->c()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, LS9/c;

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    instance-of v0, p1, LS9/e;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    check-cast p1, LS9/e;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    :goto_0
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p1, p2, p3}, LS9/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    :goto_1
    return-void
.end method

.method public final n()V
    .locals 8

    .line 1
    iget-object v0, p0, LL9/p;->b:LW9/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LW9/e;->g()Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LL9/p;->a:LW9/c;

    .line 10
    .line 11
    invoke-virtual {v1}, LW9/c;->a()LL9/c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, LL9/c;->u()Lxc/N;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    new-instance v5, LL9/p$c;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v5, v0, p0, v1}, LL9/p$c;-><init>(Lkotlin/jvm/functions/Function2;LL9/p;LQa/e;)V

    .line 23
    .line 24
    .line 25
    const/4 v6, 0x3

    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-static/range {v2 .. v7}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method
