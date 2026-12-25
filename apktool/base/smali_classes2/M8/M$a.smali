.class public final LM8/M$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM8/M;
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
    invoke-direct {p0}, LM8/M$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;)LM8/M;
    .locals 4

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "alternativeBillingModeAndroid"

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v1, v0, Ljava/lang/String;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, Ljava/lang/String;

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
    sget-object v1, LM8/d;->r:LM8/d$a;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, LM8/d$a;->a(Ljava/lang/String;)LM8/d;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v0, v2

    .line 31
    :goto_1
    const-string v1, "billingChoiceScreenTypeAndroid"

    .line 32
    .line 33
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    instance-of v3, v1, Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v3, :cond_2

    .line 40
    .line 41
    check-cast v1, Ljava/lang/String;

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move-object v1, v2

    .line 45
    :goto_2
    if-eqz v1, :cond_3

    .line 46
    .line 47
    sget-object v3, LM8/h;->r:LM8/h$a;

    .line 48
    .line 49
    invoke-virtual {v3, v1}, LM8/h$a;->a(Ljava/lang/String;)LM8/h;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-nez v1, :cond_4

    .line 54
    .line 55
    :cond_3
    sget-object v1, LM8/h;->u:LM8/h;

    .line 56
    .line 57
    :cond_4
    const-string v3, "enableBillingProgramAndroid"

    .line 58
    .line 59
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    instance-of v3, p1, Ljava/lang/String;

    .line 64
    .line 65
    if-eqz v3, :cond_5

    .line 66
    .line 67
    check-cast p1, Ljava/lang/String;

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_5
    move-object p1, v2

    .line 71
    :goto_3
    if-eqz p1, :cond_6

    .line 72
    .line 73
    sget-object v2, LM8/i;->r:LM8/i$a;

    .line 74
    .line 75
    invoke-virtual {v2, p1}, LM8/i$a;->a(Ljava/lang/String;)LM8/i;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    :cond_6
    new-instance p1, LM8/M;

    .line 80
    .line 81
    invoke-direct {p1, v0, v1, v2}, LM8/M;-><init>(LM8/d;LM8/h;LM8/i;)V

    .line 82
    .line 83
    .line 84
    return-object p1
.end method
