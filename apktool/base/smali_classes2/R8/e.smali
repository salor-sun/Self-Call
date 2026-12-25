.class public final LR8/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR8/e$a;
    }
.end annotation


# static fields
.field public static final a:LR8/e;

.field private static b:Lcom/facebook/react/z;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LR8/e;

    .line 2
    .line 3
    invoke-direct {v0}, LR8/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LR8/e;->a:LR8/e;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final a(Landroid/content/Context;Lcom/facebook/react/O;)Lcom/facebook/react/z;
    .locals 11

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "reactNativeHost"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p1, LR8/o;

    .line 12
    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    sget-object v0, LR8/e;->b:Lcom/facebook/react/z;

    .line 16
    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    move-object v3, p1

    .line 20
    check-cast v3, LR8/o;

    .line 21
    .line 22
    invoke-virtual {v3}, LR8/t;->f()Z

    .line 23
    .line 24
    .line 25
    move-result v9

    .line 26
    new-instance v1, LR8/e$a;

    .line 27
    .line 28
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 29
    .line 30
    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const/16 v6, 0xc

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v4, 0x0

    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-direct/range {v1 .. v7}, LR8/e$a;-><init>(Ljava/lang/ref/WeakReference;LR8/o;Lcom/facebook/react/runtime/BindingsInstaller;Lcom/facebook/react/V$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 39
    .line 40
    .line 41
    new-instance v7, Lcom/facebook/react/fabric/ComponentFactory;

    .line 42
    .line 43
    invoke-direct {v7}, Lcom/facebook/react/fabric/ComponentFactory;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-static {v7}, Lcom/facebook/react/defaults/DefaultComponentsRegistry;->register(Lcom/facebook/react/fabric/ComponentFactory;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, LR8/t;->s()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    const/4 v10, 0x0

    .line 62
    if-nez v2, :cond_1

    .line 63
    .line 64
    new-instance v4, Lcom/facebook/react/runtime/ReactHostImpl;

    .line 65
    .line 66
    const/4 v8, 0x1

    .line 67
    move-object v5, p0

    .line 68
    move-object v6, v1

    .line 69
    invoke-direct/range {v4 .. v9}, Lcom/facebook/react/runtime/ReactHostImpl;-><init>(Landroid/content/Context;Lh6/f;Lcom/facebook/react/fabric/ComponentFactory;ZZ)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, LR8/t;->s()Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_0

    .line 85
    .line 86
    new-instance p0, LR8/e$b;

    .line 87
    .line 88
    invoke-direct {p0, p1, v9}, LR8/e$b;-><init>(Lcom/facebook/react/O;Z)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v4, p0}, Lcom/facebook/react/runtime/ReactHostImpl;->c0(Lcom/facebook/react/A;)V

    .line 92
    .line 93
    .line 94
    sput-object v4, LR8/e;->b:Lcom/facebook/react/z;

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-static {p0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4}, Lcom/facebook/react/runtime/ReactHostImpl;->g()LM5/e;

    .line 105
    .line 106
    .line 107
    throw v10

    .line 108
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-static {p0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    throw v10

    .line 116
    :cond_2
    :goto_0
    sget-object p0, LR8/e;->b:Lcom/facebook/react/z;

    .line 117
    .line 118
    const-string p1, "null cannot be cast to non-null type com.facebook.react.ReactHost"

    .line 119
    .line 120
    invoke-static {p0, p1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    return-object p0

    .line 124
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 125
    .line 126
    const-string p1, "You can call createFromReactNativeHost only with instances of ReactNativeHostWrapper"

    .line 127
    .line 128
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw p0
.end method
