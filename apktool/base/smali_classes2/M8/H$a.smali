.class public final LM8/H$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM8/H;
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
    invoke-direct {p0}, LM8/H$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)LM8/H;
    .locals 3

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sparse-switch v0, :sswitch_data_0

    .line 11
    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :sswitch_0
    const-string v0, "inauthentic"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    sget-object p1, LM8/H;->A:LM8/H;

    .line 24
    .line 25
    return-object p1

    .line 26
    :sswitch_1
    const-string v0, "Unknown"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    sget-object p1, LM8/H;->z:LM8/H;

    .line 35
    .line 36
    return-object p1

    .line 37
    :sswitch_2
    const-string v0, "ReadyToConsume"

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    sget-object p1, LM8/H;->x:LM8/H;

    .line 46
    .line 47
    return-object p1

    .line 48
    :sswitch_3
    const-string v0, "Pending"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    sget-object p1, LM8/H;->u:LM8/H;

    .line 57
    .line 58
    return-object p1

    .line 59
    :sswitch_4
    const-string v0, "Expired"

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_0

    .line 66
    .line 67
    sget-object p1, LM8/H;->w:LM8/H;

    .line 68
    .line 69
    return-object p1

    .line 70
    :sswitch_5
    const-string v0, "Canceled"

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_0

    .line 77
    .line 78
    sget-object p1, LM8/H;->v:LM8/H;

    .line 79
    .line 80
    return-object p1

    .line 81
    :sswitch_6
    const-string v0, "canceled"

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_0

    .line 88
    .line 89
    sget-object p1, LM8/H;->v:LM8/H;

    .line 90
    .line 91
    return-object p1

    .line 92
    :sswitch_7
    const-string v0, "unknown"

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_0

    .line 99
    .line 100
    sget-object p1, LM8/H;->z:LM8/H;

    .line 101
    .line 102
    return-object p1

    .line 103
    :sswitch_8
    const-string v0, "ready-to-consume"

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_0

    .line 110
    .line 111
    sget-object p1, LM8/H;->x:LM8/H;

    .line 112
    .line 113
    return-object p1

    .line 114
    :sswitch_9
    const-string v0, "Consumed"

    .line 115
    .line 116
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_0

    .line 121
    .line 122
    sget-object p1, LM8/H;->y:LM8/H;

    .line 123
    .line 124
    return-object p1

    .line 125
    :sswitch_a
    const-string v0, "consumed"

    .line 126
    .line 127
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_0

    .line 132
    .line 133
    sget-object p1, LM8/H;->y:LM8/H;

    .line 134
    .line 135
    return-object p1

    .line 136
    :sswitch_b
    const-string v0, "pending"

    .line 137
    .line 138
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_0

    .line 143
    .line 144
    sget-object p1, LM8/H;->u:LM8/H;

    .line 145
    .line 146
    return-object p1

    .line 147
    :sswitch_c
    const-string v0, "pending-acknowledgment"

    .line 148
    .line 149
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_0

    .line 154
    .line 155
    sget-object p1, LM8/H;->t:LM8/H;

    .line 156
    .line 157
    return-object p1

    .line 158
    :sswitch_d
    const-string v0, "Inauthentic"

    .line 159
    .line 160
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_0

    .line 165
    .line 166
    sget-object p1, LM8/H;->A:LM8/H;

    .line 167
    .line 168
    return-object p1

    .line 169
    :sswitch_e
    const-string v0, "expired"

    .line 170
    .line 171
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eqz v0, :cond_0

    .line 176
    .line 177
    sget-object p1, LM8/H;->w:LM8/H;

    .line 178
    .line 179
    return-object p1

    .line 180
    :sswitch_f
    const-string v0, "PendingAcknowledgment"

    .line 181
    .line 182
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_0

    .line 187
    .line 188
    sget-object p1, LM8/H;->t:LM8/H;

    .line 189
    .line 190
    return-object p1

    .line 191
    :sswitch_10
    const-string v0, "Entitled"

    .line 192
    .line 193
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_0

    .line 198
    .line 199
    sget-object p1, LM8/H;->s:LM8/H;

    .line 200
    .line 201
    return-object p1

    .line 202
    :sswitch_11
    const-string v0, "entitled"

    .line 203
    .line 204
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_0

    .line 209
    .line 210
    sget-object p1, LM8/H;->s:LM8/H;

    .line 211
    .line 212
    return-object p1

    .line 213
    :cond_0
    :goto_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 214
    .line 215
    new-instance v1, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 218
    .line 219
    .line 220
    const-string v2, "Unknown IapkitPurchaseState value: "

    .line 221
    .line 222
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw v0

    .line 236
    nop

    .line 237
    :sswitch_data_0
    .sparse-switch
        -0x7d4bad0b -> :sswitch_11
        -0x797148eb -> :sswitch_10
        -0x5a067ae2 -> :sswitch_f
        -0x4e0958db -> :sswitch_e
        -0x3bd4f908 -> :sswitch_d
        -0x3bbf2943 -> :sswitch_c
        -0x28af7669 -> :sswitch_b
        -0x21d77c18 -> :sswitch_a
        -0x1dfd17f8 -> :sswitch_9
        -0x13d87eec -> :sswitch_8
        -0x10fa53b6 -> :sswitch_7
        -0x7577b67 -> :sswitch_6
        -0x37d1747 -> :sswitch_5
        0x152f3f05 -> :sswitch_4
        0x3a892177 -> :sswitch_3
        0x4a1e8ebe -> :sswitch_2
        0x523e442a -> :sswitch_1
        0x60c15f18 -> :sswitch_0
    .end sparse-switch
.end method
