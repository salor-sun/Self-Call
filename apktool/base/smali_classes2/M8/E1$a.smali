.class public final LM8/E1$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM8/E1;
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
    invoke-direct {p0}, LM8/E1$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;)LM8/E1;
    .locals 9

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "amazon"

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v1, v0, Ljava/util/Map;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, Ljava/util/Map;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, v2

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    sget-object v1, LM8/B1;->d:LM8/B1$a;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, LM8/B1$a;->a(Ljava/util/Map;)LM8/B1;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    move-object v4, v0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object v4, v2

    .line 32
    :goto_1
    const-string v0, "apiKey"

    .line 33
    .line 34
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    instance-of v1, v0, Ljava/lang/String;

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    check-cast v0, Ljava/lang/String;

    .line 43
    .line 44
    move-object v5, v0

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    move-object v5, v2

    .line 47
    :goto_2
    const-string v0, "apple"

    .line 48
    .line 49
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    instance-of v1, v0, Ljava/util/Map;

    .line 54
    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    check-cast v0, Ljava/util/Map;

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_3
    move-object v0, v2

    .line 61
    :goto_3
    if-eqz v0, :cond_4

    .line 62
    .line 63
    sget-object v1, LM8/C1;->b:LM8/C1$a;

    .line 64
    .line 65
    invoke-virtual {v1, v0}, LM8/C1$a;->a(Ljava/util/Map;)LM8/C1;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object v6, v0

    .line 70
    goto :goto_4

    .line 71
    :cond_4
    move-object v6, v2

    .line 72
    :goto_4
    const-string v0, "baseUrl"

    .line 73
    .line 74
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    instance-of v1, v0, Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v1, :cond_5

    .line 81
    .line 82
    check-cast v0, Ljava/lang/String;

    .line 83
    .line 84
    move-object v7, v0

    .line 85
    goto :goto_5

    .line 86
    :cond_5
    move-object v7, v2

    .line 87
    :goto_5
    const-string v0, "google"

    .line 88
    .line 89
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    instance-of v0, p1, Ljava/util/Map;

    .line 94
    .line 95
    if-eqz v0, :cond_6

    .line 96
    .line 97
    check-cast p1, Ljava/util/Map;

    .line 98
    .line 99
    goto :goto_6

    .line 100
    :cond_6
    move-object p1, v2

    .line 101
    :goto_6
    if-eqz p1, :cond_7

    .line 102
    .line 103
    sget-object v0, LM8/D1;->b:LM8/D1$a;

    .line 104
    .line 105
    invoke-virtual {v0, p1}, LM8/D1$a;->a(Ljava/util/Map;)LM8/D1;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    :cond_7
    move-object v8, v2

    .line 110
    new-instance v3, LM8/E1;

    .line 111
    .line 112
    invoke-direct/range {v3 .. v8}, LM8/E1;-><init>(LM8/B1;Ljava/lang/String;LM8/C1;Ljava/lang/String;LM8/D1;)V

    .line 113
    .line 114
    .line 115
    return-object v3
.end method
