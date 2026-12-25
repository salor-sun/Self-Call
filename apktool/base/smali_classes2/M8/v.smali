.class public final LM8/v;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM8/v$a;
    }
.end annotation


# static fields
.field public static final q:LM8/v$a;

.field public static final r:I


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/String;

.field private final d:Ljava/lang/String;

.field private final e:Ljava/lang/String;

.field private final f:Ljava/lang/String;

.field private final g:LM8/P;

.field private final h:Ljava/util/List;

.field private final i:Ljava/lang/String;

.field private final j:Ljava/lang/Integer;

.field private final k:LM8/S0;

.field private final l:D

.field private final m:Ljava/lang/String;

.field private final n:LM8/r1;

.field private final o:LM8/w;

.field private final p:LM8/P1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM8/v$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM8/v$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM8/v;->q:LM8/v$a;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, LM8/v;->r:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM8/P;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;LM8/S0;DLjava/lang/String;LM8/r1;LM8/w;LM8/P1;)V
    .locals 2

    move-object/from16 v0, p16

    const-string v1, "currency"

    invoke-static {p1, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "displayPrice"

    invoke-static {p3, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "type"

    invoke-static {v0, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LM8/v;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, LM8/v;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, LM8/v;->c:Ljava/lang/String;

    .line 5
    iput-object p4, p0, LM8/v;->d:Ljava/lang/String;

    .line 6
    iput-object p5, p0, LM8/v;->e:Ljava/lang/String;

    .line 7
    iput-object p6, p0, LM8/v;->f:Ljava/lang/String;

    .line 8
    iput-object p7, p0, LM8/v;->g:LM8/P;

    .line 9
    iput-object p8, p0, LM8/v;->h:Ljava/util/List;

    .line 10
    iput-object p9, p0, LM8/v;->i:Ljava/lang/String;

    .line 11
    iput-object p10, p0, LM8/v;->j:Ljava/lang/Integer;

    .line 12
    iput-object p11, p0, LM8/v;->k:LM8/S0;

    .line 13
    iput-wide p12, p0, LM8/v;->l:D

    move-object/from16 p1, p14

    .line 14
    iput-object p1, p0, LM8/v;->m:Ljava/lang/String;

    move-object/from16 p1, p15

    .line 15
    iput-object p1, p0, LM8/v;->n:LM8/r1;

    .line 16
    iput-object v0, p0, LM8/v;->o:LM8/w;

    move-object/from16 p1, p17

    .line 17
    iput-object p1, p0, LM8/v;->p:LM8/P1;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "__typename"

    .line 4
    .line 5
    const-string v2, "DiscountOffer"

    .line 6
    .line 7
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const-string v1, "currency"

    .line 12
    .line 13
    iget-object v2, v0, LM8/v;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-string v1, "discountAmountMicrosAndroid"

    .line 20
    .line 21
    iget-object v2, v0, LM8/v;->b:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    const-string v1, "displayPrice"

    .line 28
    .line 29
    iget-object v2, v0, LM8/v;->c:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    const-string v1, "formattedDiscountAmountAndroid"

    .line 36
    .line 37
    iget-object v2, v0, LM8/v;->d:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    const-string v1, "fullPriceMicrosAndroid"

    .line 44
    .line 45
    iget-object v2, v0, LM8/v;->e:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    const-string v1, "id"

    .line 52
    .line 53
    iget-object v2, v0, LM8/v;->f:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    iget-object v1, v0, LM8/v;->g:LM8/P;

    .line 60
    .line 61
    if-eqz v1, :cond_0

    .line 62
    .line 63
    invoke-virtual {v1}, LM8/P;->a()Ljava/util/Map;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const/4 v1, 0x0

    .line 69
    :goto_0
    const-string v10, "limitedQuantityInfoAndroid"

    .line 70
    .line 71
    invoke-static {v10, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    const-string v1, "offerTagsAndroid"

    .line 76
    .line 77
    iget-object v11, v0, LM8/v;->h:Ljava/util/List;

    .line 78
    .line 79
    invoke-static {v1, v11}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    const-string v1, "offerTokenAndroid"

    .line 84
    .line 85
    iget-object v12, v0, LM8/v;->i:Ljava/lang/String;

    .line 86
    .line 87
    invoke-static {v1, v12}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 88
    .line 89
    .line 90
    move-result-object v12

    .line 91
    const-string v1, "percentageDiscountAndroid"

    .line 92
    .line 93
    iget-object v13, v0, LM8/v;->j:Ljava/lang/Integer;

    .line 94
    .line 95
    invoke-static {v1, v13}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 96
    .line 97
    .line 98
    move-result-object v13

    .line 99
    iget-object v1, v0, LM8/v;->k:LM8/S0;

    .line 100
    .line 101
    if-eqz v1, :cond_1

    .line 102
    .line 103
    invoke-virtual {v1}, LM8/S0;->a()Ljava/util/Map;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    goto :goto_1

    .line 108
    :cond_1
    const/4 v1, 0x0

    .line 109
    :goto_1
    const-string v14, "preorderDetailsAndroid"

    .line 110
    .line 111
    invoke-static {v14, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 112
    .line 113
    .line 114
    move-result-object v14

    .line 115
    move-object v1, v3

    .line 116
    iget-wide v2, v0, LM8/v;->l:D

    .line 117
    .line 118
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    const-string v3, "price"

    .line 123
    .line 124
    invoke-static {v3, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    const-string v3, "purchaseOptionIdAndroid"

    .line 129
    .line 130
    iget-object v15, v0, LM8/v;->m:Ljava/lang/String;

    .line 131
    .line 132
    invoke-static {v3, v15}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    iget-object v15, v0, LM8/v;->n:LM8/r1;

    .line 137
    .line 138
    if-eqz v15, :cond_2

    .line 139
    .line 140
    invoke-virtual {v15}, LM8/r1;->a()Ljava/util/Map;

    .line 141
    .line 142
    .line 143
    move-result-object v15

    .line 144
    :goto_2
    move-object/from16 v17, v1

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_2
    const/4 v15, 0x0

    .line 148
    goto :goto_2

    .line 149
    :goto_3
    const-string v1, "rentalDetailsAndroid"

    .line 150
    .line 151
    invoke-static {v1, v15}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    iget-object v15, v0, LM8/v;->o:LM8/w;

    .line 156
    .line 157
    invoke-virtual {v15}, LM8/w;->f()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v15

    .line 161
    move-object/from16 v18, v1

    .line 162
    .line 163
    const-string v1, "type"

    .line 164
    .line 165
    invoke-static {v1, v15}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    iget-object v15, v0, LM8/v;->p:LM8/P1;

    .line 170
    .line 171
    if-eqz v15, :cond_3

    .line 172
    .line 173
    invoke-virtual {v15}, LM8/P1;->a()Ljava/util/Map;

    .line 174
    .line 175
    .line 176
    move-result-object v15

    .line 177
    goto :goto_4

    .line 178
    :cond_3
    const/4 v15, 0x0

    .line 179
    :goto_4
    const-string v0, "validTimeWindowAndroid"

    .line 180
    .line 181
    invoke-static {v0, v15}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 182
    .line 183
    .line 184
    move-result-object v19

    .line 185
    move-object v15, v2

    .line 186
    move-object/from16 v16, v3

    .line 187
    .line 188
    move-object/from16 v3, v17

    .line 189
    .line 190
    move-object/from16 v17, v18

    .line 191
    .line 192
    move-object/from16 v18, v1

    .line 193
    .line 194
    filled-new-array/range {v3 .. v19}, [Lkotlin/Pair;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-static {v0}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, LM8/v;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, LM8/v;

    .line 12
    .line 13
    iget-object v1, p0, LM8/v;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, LM8/v;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, LM8/v;->b:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, LM8/v;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, LM8/v;->c:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, LM8/v;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, LM8/v;->d:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, LM8/v;->d:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, LM8/v;->e:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v3, p1, LM8/v;->e:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    iget-object v1, p0, LM8/v;->f:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v3, p1, LM8/v;->f:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_7

    .line 77
    .line 78
    return v2

    .line 79
    :cond_7
    iget-object v1, p0, LM8/v;->g:LM8/P;

    .line 80
    .line 81
    iget-object v3, p1, LM8/v;->g:LM8/P;

    .line 82
    .line 83
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_8

    .line 88
    .line 89
    return v2

    .line 90
    :cond_8
    iget-object v1, p0, LM8/v;->h:Ljava/util/List;

    .line 91
    .line 92
    iget-object v3, p1, LM8/v;->h:Ljava/util/List;

    .line 93
    .line 94
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_9

    .line 99
    .line 100
    return v2

    .line 101
    :cond_9
    iget-object v1, p0, LM8/v;->i:Ljava/lang/String;

    .line 102
    .line 103
    iget-object v3, p1, LM8/v;->i:Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-nez v1, :cond_a

    .line 110
    .line 111
    return v2

    .line 112
    :cond_a
    iget-object v1, p0, LM8/v;->j:Ljava/lang/Integer;

    .line 113
    .line 114
    iget-object v3, p1, LM8/v;->j:Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_b

    .line 121
    .line 122
    return v2

    .line 123
    :cond_b
    iget-object v1, p0, LM8/v;->k:LM8/S0;

    .line 124
    .line 125
    iget-object v3, p1, LM8/v;->k:LM8/S0;

    .line 126
    .line 127
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-nez v1, :cond_c

    .line 132
    .line 133
    return v2

    .line 134
    :cond_c
    iget-wide v3, p0, LM8/v;->l:D

    .line 135
    .line 136
    iget-wide v5, p1, LM8/v;->l:D

    .line 137
    .line 138
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_d

    .line 143
    .line 144
    return v2

    .line 145
    :cond_d
    iget-object v1, p0, LM8/v;->m:Ljava/lang/String;

    .line 146
    .line 147
    iget-object v3, p1, LM8/v;->m:Ljava/lang/String;

    .line 148
    .line 149
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-nez v1, :cond_e

    .line 154
    .line 155
    return v2

    .line 156
    :cond_e
    iget-object v1, p0, LM8/v;->n:LM8/r1;

    .line 157
    .line 158
    iget-object v3, p1, LM8/v;->n:LM8/r1;

    .line 159
    .line 160
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-nez v1, :cond_f

    .line 165
    .line 166
    return v2

    .line 167
    :cond_f
    iget-object v1, p0, LM8/v;->o:LM8/w;

    .line 168
    .line 169
    iget-object v3, p1, LM8/v;->o:LM8/w;

    .line 170
    .line 171
    if-eq v1, v3, :cond_10

    .line 172
    .line 173
    return v2

    .line 174
    :cond_10
    iget-object v1, p0, LM8/v;->p:LM8/P1;

    .line 175
    .line 176
    iget-object p1, p1, LM8/v;->p:LM8/P1;

    .line 177
    .line 178
    invoke-static {v1, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-nez p1, :cond_11

    .line 183
    .line 184
    return v2

    .line 185
    :cond_11
    return v0
.end method

.method public hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, LM8/v;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, LM8/v;->b:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    move v1, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    :goto_0
    add-int/2addr v0, v1

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 22
    .line 23
    iget-object v1, p0, LM8/v;->c:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/2addr v0, v1

    .line 30
    mul-int/lit8 v0, v0, 0x1f

    .line 31
    .line 32
    iget-object v1, p0, LM8/v;->d:Ljava/lang/String;

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    move v1, v2

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    :goto_1
    add-int/2addr v0, v1

    .line 43
    mul-int/lit8 v0, v0, 0x1f

    .line 44
    .line 45
    iget-object v1, p0, LM8/v;->e:Ljava/lang/String;

    .line 46
    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    move v1, v2

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    :goto_2
    add-int/2addr v0, v1

    .line 56
    mul-int/lit8 v0, v0, 0x1f

    .line 57
    .line 58
    iget-object v1, p0, LM8/v;->f:Ljava/lang/String;

    .line 59
    .line 60
    if-nez v1, :cond_3

    .line 61
    .line 62
    move v1, v2

    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    :goto_3
    add-int/2addr v0, v1

    .line 69
    mul-int/lit8 v0, v0, 0x1f

    .line 70
    .line 71
    iget-object v1, p0, LM8/v;->g:LM8/P;

    .line 72
    .line 73
    if-nez v1, :cond_4

    .line 74
    .line 75
    move v1, v2

    .line 76
    goto :goto_4

    .line 77
    :cond_4
    invoke-virtual {v1}, LM8/P;->hashCode()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    :goto_4
    add-int/2addr v0, v1

    .line 82
    mul-int/lit8 v0, v0, 0x1f

    .line 83
    .line 84
    iget-object v1, p0, LM8/v;->h:Ljava/util/List;

    .line 85
    .line 86
    if-nez v1, :cond_5

    .line 87
    .line 88
    move v1, v2

    .line 89
    goto :goto_5

    .line 90
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    :goto_5
    add-int/2addr v0, v1

    .line 95
    mul-int/lit8 v0, v0, 0x1f

    .line 96
    .line 97
    iget-object v1, p0, LM8/v;->i:Ljava/lang/String;

    .line 98
    .line 99
    if-nez v1, :cond_6

    .line 100
    .line 101
    move v1, v2

    .line 102
    goto :goto_6

    .line 103
    :cond_6
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    :goto_6
    add-int/2addr v0, v1

    .line 108
    mul-int/lit8 v0, v0, 0x1f

    .line 109
    .line 110
    iget-object v1, p0, LM8/v;->j:Ljava/lang/Integer;

    .line 111
    .line 112
    if-nez v1, :cond_7

    .line 113
    .line 114
    move v1, v2

    .line 115
    goto :goto_7

    .line 116
    :cond_7
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    :goto_7
    add-int/2addr v0, v1

    .line 121
    mul-int/lit8 v0, v0, 0x1f

    .line 122
    .line 123
    iget-object v1, p0, LM8/v;->k:LM8/S0;

    .line 124
    .line 125
    if-nez v1, :cond_8

    .line 126
    .line 127
    move v1, v2

    .line 128
    goto :goto_8

    .line 129
    :cond_8
    invoke-virtual {v1}, LM8/S0;->hashCode()I

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    :goto_8
    add-int/2addr v0, v1

    .line 134
    mul-int/lit8 v0, v0, 0x1f

    .line 135
    .line 136
    iget-wide v3, p0, LM8/v;->l:D

    .line 137
    .line 138
    invoke-static {v3, v4}, Ljava/lang/Double;->hashCode(D)I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    add-int/2addr v0, v1

    .line 143
    mul-int/lit8 v0, v0, 0x1f

    .line 144
    .line 145
    iget-object v1, p0, LM8/v;->m:Ljava/lang/String;

    .line 146
    .line 147
    if-nez v1, :cond_9

    .line 148
    .line 149
    move v1, v2

    .line 150
    goto :goto_9

    .line 151
    :cond_9
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    :goto_9
    add-int/2addr v0, v1

    .line 156
    mul-int/lit8 v0, v0, 0x1f

    .line 157
    .line 158
    iget-object v1, p0, LM8/v;->n:LM8/r1;

    .line 159
    .line 160
    if-nez v1, :cond_a

    .line 161
    .line 162
    move v1, v2

    .line 163
    goto :goto_a

    .line 164
    :cond_a
    invoke-virtual {v1}, LM8/r1;->hashCode()I

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    :goto_a
    add-int/2addr v0, v1

    .line 169
    mul-int/lit8 v0, v0, 0x1f

    .line 170
    .line 171
    iget-object v1, p0, LM8/v;->o:LM8/w;

    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    add-int/2addr v0, v1

    .line 178
    mul-int/lit8 v0, v0, 0x1f

    .line 179
    .line 180
    iget-object v1, p0, LM8/v;->p:LM8/P1;

    .line 181
    .line 182
    if-nez v1, :cond_b

    .line 183
    .line 184
    goto :goto_b

    .line 185
    :cond_b
    invoke-virtual {v1}, LM8/P1;->hashCode()I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    :goto_b
    add-int/2addr v0, v2

    .line 190
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LM8/v;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, v0, LM8/v;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, v0, LM8/v;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, v0, LM8/v;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, v0, LM8/v;->e:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v0, LM8/v;->f:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v0, LM8/v;->g:LM8/P;

    .line 16
    .line 17
    iget-object v8, v0, LM8/v;->h:Ljava/util/List;

    .line 18
    .line 19
    iget-object v9, v0, LM8/v;->i:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v0, LM8/v;->j:Ljava/lang/Integer;

    .line 22
    .line 23
    iget-object v11, v0, LM8/v;->k:LM8/S0;

    .line 24
    .line 25
    iget-wide v12, v0, LM8/v;->l:D

    .line 26
    .line 27
    iget-object v14, v0, LM8/v;->m:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v15, v0, LM8/v;->n:LM8/r1;

    .line 30
    .line 31
    move-object/from16 v16, v15

    .line 32
    .line 33
    iget-object v15, v0, LM8/v;->o:LM8/w;

    .line 34
    .line 35
    move-object/from16 v17, v15

    .line 36
    .line 37
    iget-object v15, v0, LM8/v;->p:LM8/P1;

    .line 38
    .line 39
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    move-object/from16 v18, v15

    .line 45
    .line 46
    const-string v15, "DiscountOffer(currency="

    .line 47
    .line 48
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v1, ", discountAmountMicrosAndroid="

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v1, ", displayPrice="

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v1, ", formattedDiscountAmountAndroid="

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v1, ", fullPriceMicrosAndroid="

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v1, ", id="

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v1, ", limitedQuantityInfoAndroid="

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string v1, ", offerTagsAndroid="

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v1, ", offerTokenAndroid="

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v1, ", percentageDiscountAndroid="

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v1, ", preorderDetailsAndroid="

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v1, ", price="

    .line 135
    .line 136
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v12, v13}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string v1, ", purchaseOptionIdAndroid="

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    const-string v1, ", rentalDetailsAndroid="

    .line 151
    .line 152
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    move-object/from16 v1, v16

    .line 156
    .line 157
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    const-string v1, ", type="

    .line 161
    .line 162
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    move-object/from16 v1, v17

    .line 166
    .line 167
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v1, ", validTimeWindowAndroid="

    .line 171
    .line 172
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    move-object/from16 v1, v18

    .line 176
    .line 177
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v1, ")"

    .line 181
    .line 182
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    return-object v0
.end method
