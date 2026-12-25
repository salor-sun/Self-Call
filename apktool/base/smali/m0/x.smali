.class public abstract Lm0/x;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LG/W0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Lm0/x$a;->r:Lm0/x$a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {v2, v0, v1, v2}, LG/H;->h(LG/P1;Lab/a;ILjava/lang/Object;)LG/W0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lm0/x;->a:LG/W0;

    .line 10
    .line 11
    return-void
.end method

.method public static final a()LG/W0;
    .locals 1

    .line 1
    sget-object v0, Lm0/x;->a:LG/W0;

    .line 2
    .line 3
    return-object v0
.end method
