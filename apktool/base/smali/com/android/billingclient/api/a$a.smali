.class public final Lcom/android/billingclient/api/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/billingclient/api/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private volatile a:Lcom/android/billingclient/api/h;

.field private final b:Landroid/content/Context;

.field private volatile c:Lx3/C;

.field private volatile d:Lx3/E;

.field private volatile e:Lx3/s;

.field private volatile f:Z

.field private volatile g:Z

.field private volatile h:Z

.field private volatile i:Z

.field private volatile j:Z

.field private volatile k:Z

.field volatile l:Z


# direct methods
.method synthetic constructor <init>(Landroid/content/Context;Lx3/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/a$a;->b:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method

.method private final d()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/a$a;->b:Landroid/content/Context;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/16 v3, 0x80

    .line 13
    .line 14
    invoke-virtual {v2, v1, v3}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v1, v1, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 19
    .line 20
    const-string v2, "com.google.android.play.billingclient.enableBillingOverridesTesting"

    .line 21
    .line 22
    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    return v0

    .line 27
    :catch_0
    move-exception v1

    .line 28
    const-string v2, "BillingClient"

    .line 29
    .line 30
    const-string v3, "Unable to retrieve metadata value for enableBillingOverridesTesting."

    .line 31
    .line 32
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    return v0
.end method


# virtual methods
.method public a()Lcom/android/billingclient/api/a;
    .locals 10

    .line 1
    iget-object v3, p0, Lcom/android/billingclient/api/a$a;->b:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v3, :cond_b

    .line 4
    .line 5
    iget-object v0, p0, Lcom/android/billingclient/api/a$a;->c:Lx3/C;

    .line 6
    .line 7
    if-nez v0, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, Lcom/android/billingclient/api/a$a;->d:Lx3/E;

    .line 10
    .line 11
    if-nez v0, :cond_3

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/android/billingclient/api/a$a;->k:Z

    .line 14
    .line 15
    if-nez v0, :cond_3

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/android/billingclient/api/a$a;->f:Z

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/android/billingclient/api/a$a;->g:Z

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-boolean v0, p0, Lcom/android/billingclient/api/a$a;->h:Z

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-boolean v0, p0, Lcom/android/billingclient/api/a$a;->i:Z

    .line 30
    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    iget-boolean v0, p0, Lcom/android/billingclient/api/a$a;->j:Z

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    const-string v1, "Please provide a valid listener for purchases updates."

    .line 41
    .line 42
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :cond_1
    :goto_0
    invoke-direct {p0}, Lcom/android/billingclient/api/a$a;->d()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    new-instance v0, Lcom/android/billingclient/api/X;

    .line 53
    .line 54
    move-object v2, v3

    .line 55
    const/4 v3, 0x0

    .line 56
    const/4 v4, 0x0

    .line 57
    const/4 v1, 0x0

    .line 58
    move-object v5, p0

    .line 59
    invoke-direct/range {v0 .. v5}, Lcom/android/billingclient/api/X;-><init>(Ljava/lang/String;Landroid/content/Context;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V

    .line 60
    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_2
    new-instance v0, Lcom/android/billingclient/api/b;

    .line 64
    .line 65
    move-object v2, v3

    .line 66
    const/4 v3, 0x0

    .line 67
    const/4 v4, 0x0

    .line 68
    const/4 v1, 0x0

    .line 69
    move-object v5, p0

    .line 70
    invoke-direct/range {v0 .. v5}, Lcom/android/billingclient/api/b;-><init>(Ljava/lang/String;Landroid/content/Context;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V

    .line 71
    .line 72
    .line 73
    move-object v7, v5

    .line 74
    return-object v0

    .line 75
    :cond_3
    move-object v7, p0

    .line 76
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 77
    .line 78
    const-string v1, "Please provide a valid listener for Google Play Billing purchases updates when enabling user choice billing or billing choice."

    .line 79
    .line 80
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :cond_4
    move-object v7, p0

    .line 85
    iget-object v0, v7, Lcom/android/billingclient/api/a$a;->a:Lcom/android/billingclient/api/h;

    .line 86
    .line 87
    if-eqz v0, :cond_a

    .line 88
    .line 89
    iget-object v0, v7, Lcom/android/billingclient/api/a$a;->a:Lcom/android/billingclient/api/h;

    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/android/billingclient/api/h;->a()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_a

    .line 96
    .line 97
    iget-object v0, v7, Lcom/android/billingclient/api/a$a;->c:Lx3/C;

    .line 98
    .line 99
    if-eqz v0, :cond_8

    .line 100
    .line 101
    iget-object v0, v7, Lcom/android/billingclient/api/a$a;->d:Lx3/E;

    .line 102
    .line 103
    if-nez v0, :cond_6

    .line 104
    .line 105
    iget-object v0, v7, Lcom/android/billingclient/api/a$a;->e:Lx3/s;

    .line 106
    .line 107
    if-nez v0, :cond_6

    .line 108
    .line 109
    iget-object v2, v7, Lcom/android/billingclient/api/a$a;->a:Lcom/android/billingclient/api/h;

    .line 110
    .line 111
    iget-object v4, v7, Lcom/android/billingclient/api/a$a;->c:Lx3/C;

    .line 112
    .line 113
    invoke-direct {p0}, Lcom/android/billingclient/api/a$a;->d()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_5

    .line 118
    .line 119
    new-instance v0, Lcom/android/billingclient/api/X;

    .line 120
    .line 121
    const/4 v5, 0x0

    .line 122
    const/4 v6, 0x0

    .line 123
    const/4 v1, 0x0

    .line 124
    invoke-direct/range {v0 .. v7}, Lcom/android/billingclient/api/X;-><init>(Ljava/lang/String;Lcom/android/billingclient/api/h;Landroid/content/Context;Lx3/C;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V

    .line 125
    .line 126
    .line 127
    return-object v0

    .line 128
    :cond_5
    new-instance v0, Lcom/android/billingclient/api/b;

    .line 129
    .line 130
    const/4 v5, 0x0

    .line 131
    const/4 v6, 0x0

    .line 132
    const/4 v1, 0x0

    .line 133
    move-object v7, p0

    .line 134
    invoke-direct/range {v0 .. v7}, Lcom/android/billingclient/api/b;-><init>(Ljava/lang/String;Lcom/android/billingclient/api/h;Landroid/content/Context;Lx3/C;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V

    .line 135
    .line 136
    .line 137
    return-object v0

    .line 138
    :cond_6
    iget-object v2, v7, Lcom/android/billingclient/api/a$a;->a:Lcom/android/billingclient/api/h;

    .line 139
    .line 140
    iget-object v4, v7, Lcom/android/billingclient/api/a$a;->c:Lx3/C;

    .line 141
    .line 142
    iget-object v5, v7, Lcom/android/billingclient/api/a$a;->d:Lx3/E;

    .line 143
    .line 144
    iget-object v6, v7, Lcom/android/billingclient/api/a$a;->e:Lx3/s;

    .line 145
    .line 146
    invoke-direct {p0}, Lcom/android/billingclient/api/a$a;->d()Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_7

    .line 151
    .line 152
    new-instance v0, Lcom/android/billingclient/api/X;

    .line 153
    .line 154
    const/4 v7, 0x0

    .line 155
    const/4 v8, 0x0

    .line 156
    const/4 v1, 0x0

    .line 157
    move-object v9, p0

    .line 158
    invoke-direct/range {v0 .. v9}, Lcom/android/billingclient/api/X;-><init>(Ljava/lang/String;Lcom/android/billingclient/api/h;Landroid/content/Context;Lx3/C;Lx3/E;Lx3/s;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V

    .line 159
    .line 160
    .line 161
    return-object v0

    .line 162
    :cond_7
    new-instance v0, Lcom/android/billingclient/api/b;

    .line 163
    .line 164
    const/4 v7, 0x0

    .line 165
    const/4 v8, 0x0

    .line 166
    const/4 v1, 0x0

    .line 167
    move-object v9, p0

    .line 168
    invoke-direct/range {v0 .. v9}, Lcom/android/billingclient/api/b;-><init>(Ljava/lang/String;Lcom/android/billingclient/api/h;Landroid/content/Context;Lx3/C;Lx3/E;Lx3/s;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V

    .line 169
    .line 170
    .line 171
    move-object v7, v9

    .line 172
    return-object v0

    .line 173
    :cond_8
    iget-object v2, v7, Lcom/android/billingclient/api/a$a;->a:Lcom/android/billingclient/api/h;

    .line 174
    .line 175
    invoke-direct {p0}, Lcom/android/billingclient/api/a$a;->d()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_9

    .line 180
    .line 181
    new-instance v0, Lcom/android/billingclient/api/X;

    .line 182
    .line 183
    const/4 v5, 0x0

    .line 184
    const/4 v6, 0x0

    .line 185
    const/4 v1, 0x0

    .line 186
    const/4 v4, 0x0

    .line 187
    invoke-direct/range {v0 .. v7}, Lcom/android/billingclient/api/X;-><init>(Ljava/lang/String;Lcom/android/billingclient/api/h;Landroid/content/Context;Lx3/Q;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V

    .line 188
    .line 189
    .line 190
    return-object v0

    .line 191
    :cond_9
    new-instance v0, Lcom/android/billingclient/api/b;

    .line 192
    .line 193
    const/4 v5, 0x0

    .line 194
    const/4 v6, 0x0

    .line 195
    const/4 v1, 0x0

    .line 196
    const/4 v4, 0x0

    .line 197
    move-object v7, p0

    .line 198
    invoke-direct/range {v0 .. v7}, Lcom/android/billingclient/api/b;-><init>(Ljava/lang/String;Lcom/android/billingclient/api/h;Landroid/content/Context;Lx3/Q;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V

    .line 199
    .line 200
    .line 201
    return-object v0

    .line 202
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 203
    .line 204
    const-string v1, "Pending purchases for one-time products must be supported."

    .line 205
    .line 206
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw v0

    .line 210
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 211
    .line 212
    const-string v1, "Please provide a valid Context."

    .line 213
    .line 214
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw v0
.end method

.method public b(Lcom/android/billingclient/api/h;)Lcom/android/billingclient/api/a$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/a$a;->a:Lcom/android/billingclient/api/h;

    return-object p0
.end method

.method public c(Lx3/C;)Lcom/android/billingclient/api/a$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/a$a;->c:Lx3/C;

    .line 2
    .line 3
    return-object p0
.end method
