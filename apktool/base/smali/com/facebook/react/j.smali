.class public Lcom/facebook/react/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lcom/facebook/react/O;


# direct methods
.method public constructor <init>(Lcom/facebook/react/O;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/j;-><init>(Lcom/facebook/react/O;Lj6/a;)V

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/O;Lj6/a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/facebook/react/j;->a:Lcom/facebook/react/O;

    return-void
.end method


# virtual methods
.method public a()Ljava/util/ArrayList;
    .locals 12

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lj6/t;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2}, Lj6/t;-><init>(Lj6/a;)V

    .line 7
    .line 8
    .line 9
    new-instance v2, Lcom/reactcommunity/rndatetimepicker/n;

    .line 10
    .line 11
    invoke-direct {v2}, Lcom/reactcommunity/rndatetimepicker/n;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v3, LR8/c;

    .line 15
    .line 16
    invoke-direct {v3}, LR8/c;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v4, Lcom/learnium/RNDeviceInfo/b;

    .line 20
    .line 21
    invoke-direct {v4}, Lcom/learnium/RNDeviceInfo/b;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v5, Lz8/e;

    .line 25
    .line 26
    invoke-direct {v5}, Lz8/e;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v6, Lx8/b;

    .line 30
    .line 31
    invoke-direct {v6}, Lx8/b;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v7, Lcom/swmansion/reanimated/ReanimatedPackage;

    .line 35
    .line 36
    invoke-direct {v7}, Lcom/swmansion/reanimated/ReanimatedPackage;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v8, Lcom/th3rdwave/safeareacontext/e;

    .line 40
    .line 41
    invoke-direct {v8}, Lcom/th3rdwave/safeareacontext/e;-><init>()V

    .line 42
    .line 43
    .line 44
    new-instance v9, Lcom/swmansion/rnscreens/r;

    .line 45
    .line 46
    invoke-direct {v9}, Lcom/swmansion/rnscreens/r;-><init>()V

    .line 47
    .line 48
    .line 49
    const/16 v10, 0x9

    .line 50
    .line 51
    new-array v10, v10, [Lcom/facebook/react/P;

    .line 52
    .line 53
    const/4 v11, 0x0

    .line 54
    aput-object v1, v10, v11

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    aput-object v2, v10, v1

    .line 58
    .line 59
    const/4 v1, 0x2

    .line 60
    aput-object v3, v10, v1

    .line 61
    .line 62
    const/4 v1, 0x3

    .line 63
    aput-object v4, v10, v1

    .line 64
    .line 65
    const/4 v1, 0x4

    .line 66
    aput-object v5, v10, v1

    .line 67
    .line 68
    const/4 v1, 0x5

    .line 69
    aput-object v6, v10, v1

    .line 70
    .line 71
    const/4 v1, 0x6

    .line 72
    aput-object v7, v10, v1

    .line 73
    .line 74
    const/4 v1, 0x7

    .line 75
    aput-object v8, v10, v1

    .line 76
    .line 77
    const/16 v1, 0x8

    .line 78
    .line 79
    aput-object v9, v10, v1

    .line 80
    .line 81
    invoke-static {v10}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 86
    .line 87
    .line 88
    return-object v0
.end method
