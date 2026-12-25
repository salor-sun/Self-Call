.class public final LD5/k$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD5/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LD5/k$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(LD5/k$a;Lcom/facebook/react/bridge/ReadableArray;)[D
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LD5/k$a;->e(Lcom/facebook/react/bridge/ReadableArray;)[D

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LD5/k$a;Lcom/facebook/react/bridge/ReadableArray;)[I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LD5/k$a;->f(Lcom/facebook/react/bridge/ReadableArray;)[I

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(LD5/k$a;Lcom/facebook/react/bridge/ReadableArray;)[[D
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LD5/k$a;->g(Lcom/facebook/react/bridge/ReadableArray;)[[D

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d(D[D)I
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    move v1, v0

    .line 3
    :goto_0
    array-length v2, p3

    .line 4
    sub-int/2addr v2, v0

    .line 5
    if-ge v1, v2, :cond_1

    .line 6
    .line 7
    aget-wide v2, p3, v1

    .line 8
    .line 9
    cmpl-double v2, v2, p1

    .line 10
    .line 11
    if-ltz v2, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    :goto_1
    sub-int/2addr v1, v0

    .line 18
    return v1
.end method

.method private final e(Lcom/facebook/react/bridge/ReadableArray;)[D
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    new-array v2, v1, [D

    .line 9
    .line 10
    :goto_0
    if-ge v0, v1, :cond_0

    .line 11
    .line 12
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    .line 13
    .line 14
    .line 15
    move-result-wide v3

    .line 16
    aput-wide v3, v2, v0

    .line 17
    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-object v2

    .line 22
    :cond_1
    new-array p1, v0, [D

    .line 23
    .line 24
    return-object p1
.end method

.method private final f(Lcom/facebook/react/bridge/ReadableArray;)[I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    new-array v2, v1, [I

    .line 9
    .line 10
    :goto_0
    if-ge v0, v1, :cond_0

    .line 11
    .line 12
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    aput v3, v2, v0

    .line 17
    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-object v2

    .line 22
    :cond_1
    new-array p1, v0, [I

    .line 23
    .line 24
    return-object p1
.end method

.method private final g(Lcom/facebook/react/bridge/ReadableArray;)[[D
    .locals 13

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v1, v0, [[D

    .line 6
    .line 7
    invoke-static {}, LD5/k;->o()Ljava/util/regex/Pattern;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    const-string v5, ""

    .line 17
    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    move-object v4, v5

    .line 21
    :cond_0
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-instance v4, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    const-string v7, "group(...)"

    .line 35
    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    invoke-static {v6, v7}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v6}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 46
    .line 47
    .line 48
    move-result-wide v6

    .line 49
    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    new-array v6, v2, [D

    .line 62
    .line 63
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    move v9, v3

    .line 68
    :goto_1
    if-ge v9, v8, :cond_2

    .line 69
    .line 70
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v10

    .line 74
    check-cast v10, Ljava/lang/Number;

    .line 75
    .line 76
    invoke-virtual {v10}, Ljava/lang/Number;->doubleValue()D

    .line 77
    .line 78
    .line 79
    move-result-wide v10

    .line 80
    aput-wide v10, v6, v9

    .line 81
    .line 82
    add-int/lit8 v9, v9, 0x1

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    aput-object v6, v1, v3

    .line 86
    .line 87
    const/4 v4, 0x1

    .line 88
    :goto_2
    if-ge v4, v0, :cond_5

    .line 89
    .line 90
    new-array v6, v2, [D

    .line 91
    .line 92
    invoke-static {}, LD5/k;->o()Ljava/util/regex/Pattern;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    if-nez v9, :cond_3

    .line 101
    .line 102
    move-object v9, v5

    .line 103
    :cond_3
    invoke-virtual {v8, v9}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    move v9, v3

    .line 108
    :goto_3
    invoke-virtual {v8}, Ljava/util/regex/Matcher;->find()Z

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    if-eqz v10, :cond_4

    .line 113
    .line 114
    if-ge v9, v2, :cond_4

    .line 115
    .line 116
    add-int/lit8 v10, v9, 0x1

    .line 117
    .line 118
    invoke-virtual {v8}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v11

    .line 122
    invoke-static {v11, v7}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-static {v11}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 126
    .line 127
    .line 128
    move-result-wide v11

    .line 129
    aput-wide v11, v6, v9

    .line 130
    .line 131
    move v9, v10

    .line 132
    goto :goto_3

    .line 133
    :cond_4
    aput-object v6, v1, v4

    .line 134
    .line 135
    add-int/lit8 v4, v4, 0x1

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_5
    return-object v1
.end method


# virtual methods
.method public final h(DDDDDLjava/lang/String;Ljava/lang/String;)D
    .locals 11

    .line 1
    move-object/from16 v0, p11

    .line 2
    .line 3
    move-object/from16 v1, p12

    .line 4
    .line 5
    cmpg-double v2, p1, p3

    .line 6
    .line 7
    const-string v3, "Invalid extrapolation type "

    .line 8
    .line 9
    const-string v4, "extend"

    .line 10
    .line 11
    const-string v5, "identity"

    .line 12
    .line 13
    const-string v6, "clamp"

    .line 14
    .line 15
    const v7, 0x5a5a8bb

    .line 16
    .line 17
    .line 18
    const v8, -0x8178f42

    .line 19
    .line 20
    .line 21
    const v9, -0x4cd540e6

    .line 22
    .line 23
    .line 24
    if-gez v2, :cond_3

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 29
    .line 30
    .line 31
    move-result v10

    .line 32
    if-eq v10, v9, :cond_1

    .line 33
    .line 34
    if-eq v10, v8, :cond_0

    .line 35
    .line 36
    if-ne v10, v7, :cond_2

    .line 37
    .line 38
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    move-wide p1, p3

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    return-wide p1

    .line 53
    :cond_1
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v10

    .line 57
    if-eqz v10, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    .line 61
    .line 62
    new-instance p2, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v0, "for left extrapolation"

    .line 74
    .line 75
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p1

    .line 86
    :cond_3
    :goto_0
    cmpl-double v0, p1, p5

    .line 87
    .line 88
    if-lez v0, :cond_7

    .line 89
    .line 90
    if-eqz v1, :cond_6

    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eq v0, v9, :cond_5

    .line 97
    .line 98
    if-eq v0, v8, :cond_4

    .line 99
    .line 100
    if-ne v0, v7, :cond_6

    .line 101
    .line 102
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_6

    .line 107
    .line 108
    move-wide/from16 p1, p5

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_4
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_6

    .line 116
    .line 117
    return-wide p1

    .line 118
    :cond_5
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_6

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_6
    new-instance p1, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;

    .line 126
    .line 127
    new-instance p2, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v0, "for right extrapolation"

    .line 139
    .line 140
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationIllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw p1

    .line 151
    :cond_7
    :goto_1
    cmpg-double v0, p7, p9

    .line 152
    .line 153
    if-nez v0, :cond_8

    .line 154
    .line 155
    return-wide p7

    .line 156
    :cond_8
    cmpg-double v0, p3, p5

    .line 157
    .line 158
    if-nez v0, :cond_a

    .line 159
    .line 160
    if-gtz v2, :cond_9

    .line 161
    .line 162
    return-wide p7

    .line 163
    :cond_9
    return-wide p9

    .line 164
    :cond_a
    sub-double v0, p9, p7

    .line 165
    .line 166
    sub-double/2addr p1, p3

    .line 167
    mul-double/2addr v0, p1

    .line 168
    sub-double p1, p5, p3

    .line 169
    .line 170
    div-double/2addr v0, p1

    .line 171
    add-double p1, p7, v0

    .line 172
    .line 173
    return-wide p1
.end method

.method public final i(D[D[DLjava/lang/String;Ljava/lang/String;)D
    .locals 16

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    const-string v2, "inputRange"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "outputRange"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-direct/range {p0 .. p3}, LD5/k$a;->d(D[D)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    aget-wide v6, v0, v2

    .line 20
    .line 21
    add-int/lit8 v3, v2, 0x1

    .line 22
    .line 23
    aget-wide v8, v0, v3

    .line 24
    .line 25
    aget-wide v10, v1, v2

    .line 26
    .line 27
    aget-wide v12, v1, v3

    .line 28
    .line 29
    move-object/from16 v3, p0

    .line 30
    .line 31
    move-wide/from16 v4, p1

    .line 32
    .line 33
    move-object/from16 v14, p5

    .line 34
    .line 35
    move-object/from16 v15, p6

    .line 36
    .line 37
    invoke-virtual/range {v3 .. v15}, LD5/k$a;->h(DDDDDLjava/lang/String;Ljava/lang/String;)D

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    return-wide v0
.end method

.method public final j(D[D[I)I
    .locals 7

    .line 1
    const-string v0, "inputRange"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "outputRange"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2, p3}, LD5/k$a;->d(D[D)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    aget v1, p4, v0

    .line 16
    .line 17
    add-int/lit8 v2, v0, 0x1

    .line 18
    .line 19
    aget p4, p4, v2

    .line 20
    .line 21
    if-ne v1, p4, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    aget-wide v3, p3, v0

    .line 25
    .line 26
    aget-wide v5, p3, v2

    .line 27
    .line 28
    cmpg-double p3, v3, v5

    .line 29
    .line 30
    if-nez p3, :cond_2

    .line 31
    .line 32
    cmpg-double p1, p1, v3

    .line 33
    .line 34
    if-gtz p1, :cond_1

    .line 35
    .line 36
    :goto_0
    return v1

    .line 37
    :cond_1
    return p4

    .line 38
    :cond_2
    sub-double/2addr p1, v3

    .line 39
    sub-double/2addr v5, v3

    .line 40
    div-double/2addr p1, v5

    .line 41
    double-to-float p1, p1

    .line 42
    invoke-static {v1, p4, p1}, LX0/a;->c(IIF)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    return p1
.end method

.method public final k(Ljava/lang/String;D[D[[DLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 23

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    const-string v3, "pattern"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "inputRange"

    .line 13
    .line 14
    invoke-static {v1, v3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v3, "outputRange"

    .line 18
    .line 19
    invoke-static {v2, v3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    move-object/from16 v4, p0

    .line 23
    .line 24
    move-wide/from16 v5, p2

    .line 25
    .line 26
    invoke-direct {v4, v5, v6, v1}, LD5/k$a;->d(D[D)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    new-instance v7, Ljava/lang/StringBuffer;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, LD5/k;->o()Ljava/util/regex/Pattern;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    invoke-virtual {v8, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v8, 0x0

    .line 48
    :goto_0
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    if-eqz v9, :cond_1

    .line 53
    .line 54
    aget-object v9, v2, v3

    .line 55
    .line 56
    array-length v10, v9

    .line 57
    if-ge v8, v10, :cond_1

    .line 58
    .line 59
    aget-wide v10, v1, v3

    .line 60
    .line 61
    add-int/lit8 v12, v3, 0x1

    .line 62
    .line 63
    aget-wide v13, v1, v12

    .line 64
    .line 65
    aget-wide v15, v9, v8

    .line 66
    .line 67
    aget-object v9, v2, v12

    .line 68
    .line 69
    aget-wide v17, v9, v8

    .line 70
    .line 71
    move-object v1, v7

    .line 72
    move-wide/from16 v19, v15

    .line 73
    .line 74
    move-object/from16 v15, p6

    .line 75
    .line 76
    move-object/from16 v16, p7

    .line 77
    .line 78
    move-wide/from16 v21, v17

    .line 79
    .line 80
    move/from16 v17, v8

    .line 81
    .line 82
    move-wide v7, v10

    .line 83
    move-wide v9, v13

    .line 84
    move-wide/from16 v11, v19

    .line 85
    .line 86
    move-wide/from16 v13, v21

    .line 87
    .line 88
    invoke-virtual/range {v4 .. v16}, LD5/k$a;->h(DDDDDLjava/lang/String;Ljava/lang/String;)D

    .line 89
    .line 90
    .line 91
    move-result-wide v7

    .line 92
    double-to-int v4, v7

    .line 93
    int-to-double v5, v4

    .line 94
    cmpg-double v5, v5, v7

    .line 95
    .line 96
    if-nez v5, :cond_0

    .line 97
    .line 98
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    goto :goto_1

    .line 103
    :cond_0
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    :goto_1
    invoke-virtual {v0, v1, v4}, Ljava/util/regex/Matcher;->appendReplacement(Ljava/lang/StringBuffer;Ljava/lang/String;)Ljava/util/regex/Matcher;

    .line 108
    .line 109
    .line 110
    add-int/lit8 v8, v17, 0x1

    .line 111
    .line 112
    move-object/from16 v4, p0

    .line 113
    .line 114
    move-wide/from16 v5, p2

    .line 115
    .line 116
    move-object v7, v1

    .line 117
    move-object/from16 v1, p4

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_1
    move-object v1, v7

    .line 121
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->appendTail(Ljava/lang/StringBuffer;)Ljava/lang/StringBuffer;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const-string v1, "toString(...)"

    .line 129
    .line 130
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    return-object v0
.end method
