.class final Lcom/google/android/gms/internal/play_billing/H2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final b:Lcom/google/android/gms/internal/play_billing/H2;


# instance fields
.field private final a:Ljava/util/concurrent/ConcurrentMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/play_billing/H2;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/play_billing/H2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/play_billing/H2;->b:Lcom/google/android/gms/internal/play_billing/H2;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/H2;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 10
    .line 11
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/Z1;->a()Lcom/google/android/gms/internal/play_billing/Z1;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method static a()Lcom/google/android/gms/internal/play_billing/H2;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/H2;->b:Lcom/google/android/gms/internal/play_billing/H2;

    return-object v0
.end method

.method private c(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/L2;
    .locals 10

    .line 1
    sget v0, Lcom/google/android/gms/internal/play_billing/M2;->b:I

    .line 2
    .line 3
    const-class v0, Lcom/google/android/gms/internal/play_billing/c2;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    sget v1, Lcom/google/android/gms/internal/play_billing/t1;->a:I

    .line 12
    .line 13
    :cond_0
    sget v1, Lcom/google/android/gms/internal/play_billing/t1;->a:I

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_4

    .line 20
    .line 21
    :try_start_0
    invoke-virtual {p1, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/c2;->t(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/c2;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x3

    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-virtual {v0, v1, v2, v2}, Lcom/google/android/gms/internal/play_billing/c2;->o(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    move-object v4, v0

    .line 36
    check-cast v4, Lcom/google/android/gms/internal/play_billing/y2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    invoke-interface {v4}, Lcom/google/android/gms/internal/play_billing/y2;->d()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/M2;->r()Lcom/google/android/gms/internal/play_billing/Z2;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/V1;->a()Lcom/google/android/gms/internal/play_billing/T1;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v4}, Lcom/google/android/gms/internal/play_billing/y2;->c()Lcom/google/android/gms/internal/play_billing/A2;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {v0, v1, v2}, Lcom/google/android/gms/internal/play_billing/E2;->j(Lcom/google/android/gms/internal/play_billing/Z2;Lcom/google/android/gms/internal/play_billing/T1;Lcom/google/android/gms/internal/play_billing/A2;)Lcom/google/android/gms/internal/play_billing/E2;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    move-object v3, p1

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/G2;->a()Lcom/google/android/gms/internal/play_billing/F2;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/p2;->a()Lcom/google/android/gms/internal/play_billing/o2;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/M2;->r()Lcom/google/android/gms/internal/play_billing/Z2;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-interface {v4}, Lcom/google/android/gms/internal/play_billing/y2;->g()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    add-int/lit8 v0, v0, -0x1

    .line 79
    .line 80
    const/4 v1, 0x1

    .line 81
    if-eq v0, v1, :cond_2

    .line 82
    .line 83
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/V1;->a()Lcom/google/android/gms/internal/play_billing/T1;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    :cond_2
    move-object v8, v2

    .line 88
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/x2;->a()Lcom/google/android/gms/internal/play_billing/w2;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    move-object v3, p1

    .line 93
    invoke-static/range {v3 .. v9}, Lcom/google/android/gms/internal/play_billing/D2;->B(Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/y2;Lcom/google/android/gms/internal/play_billing/F2;Lcom/google/android/gms/internal/play_billing/o2;Lcom/google/android/gms/internal/play_billing/Z2;Lcom/google/android/gms/internal/play_billing/T1;Lcom/google/android/gms/internal/play_billing/w2;)Lcom/google/android/gms/internal/play_billing/D2;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    :goto_0
    iget-object p1, p0, Lcom/google/android/gms/internal/play_billing/H2;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 98
    .line 99
    invoke-interface {p1, v3, v0}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Lcom/google/android/gms/internal/play_billing/L2;

    .line 104
    .line 105
    if-eqz p1, :cond_3

    .line 106
    .line 107
    return-object p1

    .line 108
    :cond_3
    return-object v0

    .line 109
    :catch_0
    move-exception v0

    .line 110
    move-object v3, p1

    .line 111
    move-object p1, v0

    .line 112
    new-instance v0, Ljava/lang/RuntimeException;

    .line 113
    .line 114
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    const-string v2, "Unable to get message info for "

    .line 119
    .line 120
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-direct {v0, v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    throw v0

    .line 128
    :cond_4
    move-object v3, p1

    .line 129
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 130
    .line 131
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const-string v1, "Unsupported message type: "

    .line 136
    .line 137
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw p1
.end method


# virtual methods
.method final b(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/L2;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/H2;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/play_billing/H2;->c(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/L2;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    check-cast v0, Lcom/google/android/gms/internal/play_billing/L2;

    .line 15
    .line 16
    return-object v0
.end method
