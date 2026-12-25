.class public final Lcom/facebook/react/views/textinput/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# instance fields
.field private final q:Lcom/facebook/react/views/textinput/j;

.field private final r:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field private final s:I

.field private t:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;Lcom/facebook/react/views/textinput/j;)V
    .locals 1

    .line 1
    const-string v0, "reactContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "editText"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/facebook/react/views/textinput/H;->q:Lcom/facebook/react/views/textinput/j;

    .line 15
    .line 16
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-static {p1, p2}, Lcom/facebook/react/uimanager/q0;->c(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iput-object p2, p0, Lcom/facebook/react/views/textinput/H;->r:Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/facebook/react/uimanager/q0;->e(Landroid/content/Context;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iput p1, p0, Lcom/facebook/react/views/textinput/H;->s:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    const-string v0, "s"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    const-string p2, "s"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/facebook/react/views/textinput/H;->t:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 4

    .line 1
    const-string v0, "s"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/react/views/textinput/H;->q:Lcom/facebook/react/views/textinput/j;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/facebook/react/views/textinput/j;->getDisableTextDiffing$ReactAndroid_release()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    if-nez p4, :cond_1

    .line 16
    .line 17
    if-nez p3, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    add-int v1, p2, p4

    .line 25
    .line 26
    invoke-virtual {v0, p2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "substring(...)"

    .line 31
    .line 32
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lcom/facebook/react/views/textinput/H;->t:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v2, :cond_5

    .line 38
    .line 39
    add-int v3, p2, p3

    .line 40
    .line 41
    invoke-virtual {v2, p2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-static {p2, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    if-ne p4, p3, :cond_2

    .line 49
    .line 50
    invoke-static {v0, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_2

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    iget-object p2, p0, Lcom/facebook/react/views/textinput/H;->q:Lcom/facebook/react/views/textinput/j;

    .line 58
    .line 59
    invoke-virtual {p2}, Lcom/facebook/react/views/textinput/j;->getStateWrapper()Lcom/facebook/react/uimanager/l0;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    if-eqz p2, :cond_3

    .line 64
    .line 65
    new-instance p3, Lcom/facebook/react/bridge/WritableNativeMap;

    .line 66
    .line 67
    invoke-direct {p3}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    .line 68
    .line 69
    .line 70
    iget-object p4, p0, Lcom/facebook/react/views/textinput/H;->q:Lcom/facebook/react/views/textinput/j;

    .line 71
    .line 72
    invoke-virtual {p4}, Lcom/facebook/react/views/textinput/j;->B()I

    .line 73
    .line 74
    .line 75
    move-result p4

    .line 76
    const-string v0, "mostRecentEventCount"

    .line 77
    .line 78
    invoke-interface {p3, v0, p4}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    iget-object p4, p0, Lcom/facebook/react/views/textinput/H;->q:Lcom/facebook/react/views/textinput/j;

    .line 82
    .line 83
    invoke-virtual {p4}, Landroid/view/View;->getId()I

    .line 84
    .line 85
    .line 86
    move-result p4

    .line 87
    const-string v0, "opaqueCacheId"

    .line 88
    .line 89
    invoke-interface {p3, v0, p4}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 90
    .line 91
    .line 92
    invoke-interface {p2, p3}, Lcom/facebook/react/uimanager/l0;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    .line 93
    .line 94
    .line 95
    :cond_3
    iget-object p2, p0, Lcom/facebook/react/views/textinput/H;->r:Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 96
    .line 97
    if-eqz p2, :cond_4

    .line 98
    .line 99
    new-instance p3, Lcom/facebook/react/views/textinput/l;

    .line 100
    .line 101
    iget p4, p0, Lcom/facebook/react/views/textinput/H;->s:I

    .line 102
    .line 103
    iget-object v0, p0, Lcom/facebook/react/views/textinput/H;->q:Lcom/facebook/react/views/textinput/j;

    .line 104
    .line 105
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iget-object v1, p0, Lcom/facebook/react/views/textinput/H;->q:Lcom/facebook/react/views/textinput/j;

    .line 114
    .line 115
    invoke-virtual {v1}, Lcom/facebook/react/views/textinput/j;->B()I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    invoke-direct {p3, p4, v0, p1, v1}, Lcom/facebook/react/views/textinput/l;-><init>(IILjava/lang/String;I)V

    .line 120
    .line 121
    .line 122
    invoke-interface {p2, p3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->d(Lp6/d;)V

    .line 123
    .line 124
    .line 125
    :cond_4
    :goto_0
    return-void

    .line 126
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 127
    .line 128
    const-string p2, "Required value was null."

    .line 129
    .line 130
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p1
.end method
