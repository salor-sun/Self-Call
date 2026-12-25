.class Lcom/facebook/react/uimanager/y$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/uimanager/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation


# instance fields
.field a:F

.field b:Lcom/facebook/yoga/w;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/facebook/react/uimanager/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/y$b;-><init>()V

    return-void
.end method


# virtual methods
.method a(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->isNull()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/facebook/yoga/w;->r:Lcom/facebook/yoga/w;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/facebook/react/uimanager/y$b;->b:Lcom/facebook/yoga/w;

    .line 12
    .line 13
    iput v1, p0, Lcom/facebook/react/uimanager/y$b;->a:F

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v2, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    .line 21
    .line 22
    if-ne v0, v2, :cond_3

    .line 23
    .line 24
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, "auto"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    sget-object p1, Lcom/facebook/yoga/w;->u:Lcom/facebook/yoga/w;

    .line 37
    .line 38
    iput-object p1, p0, Lcom/facebook/react/uimanager/y$b;->b:Lcom/facebook/yoga/w;

    .line 39
    .line 40
    iput v1, p0, Lcom/facebook/react/uimanager/y$b;->a:F

    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    const-string v0, "%"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    sget-object v0, Lcom/facebook/yoga/w;->t:Lcom/facebook/yoga/w;

    .line 52
    .line 53
    iput-object v0, p0, Lcom/facebook/react/uimanager/y$b;->b:Lcom/facebook/yoga/w;

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    add-int/lit8 v0, v0, -0x1

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    iput p1, p0, Lcom/facebook/react/uimanager/y$b;->a:F

    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    const-string v2, "Unknown value: "

    .line 79
    .line 80
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const-string v0, "ReactNative"

    .line 91
    .line 92
    invoke-static {v0, p1}, Lk4/a;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sget-object p1, Lcom/facebook/yoga/w;->r:Lcom/facebook/yoga/w;

    .line 96
    .line 97
    iput-object p1, p0, Lcom/facebook/react/uimanager/y$b;->b:Lcom/facebook/yoga/w;

    .line 98
    .line 99
    iput v1, p0, Lcom/facebook/react/uimanager/y$b;->a:F

    .line 100
    .line 101
    return-void

    .line 102
    :cond_3
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    sget-object v2, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    .line 107
    .line 108
    if-ne v0, v2, :cond_4

    .line 109
    .line 110
    sget-object v0, Lcom/facebook/yoga/w;->s:Lcom/facebook/yoga/w;

    .line 111
    .line 112
    iput-object v0, p0, Lcom/facebook/react/uimanager/y$b;->b:Lcom/facebook/yoga/w;

    .line 113
    .line 114
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    .line 115
    .line 116
    .line 117
    move-result-wide v0

    .line 118
    invoke-static {v0, v1}, Lcom/facebook/react/uimanager/J;->h(D)F

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    iput p1, p0, Lcom/facebook/react/uimanager/y$b;->a:F

    .line 123
    .line 124
    return-void

    .line 125
    :cond_4
    sget-object p1, Lcom/facebook/yoga/w;->r:Lcom/facebook/yoga/w;

    .line 126
    .line 127
    iput-object p1, p0, Lcom/facebook/react/uimanager/y$b;->b:Lcom/facebook/yoga/w;

    .line 128
    .line 129
    iput v1, p0, Lcom/facebook/react/uimanager/y$b;->a:F

    .line 130
    .line 131
    return-void
.end method
