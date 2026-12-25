.class public abstract LVc/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LWc/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LWc/k;->t:LWc/k$a;

    .line 2
    .line 3
    const-string v1, "000000ffff"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LWc/k$a;->e(Ljava/lang/String;)LWc/k;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, LVc/b;->a:LWc/k;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic a()LWc/k;
    .locals 1

    .line 1
    sget-object v0, LVc/b;->a:LWc/k;

    .line 2
    .line 3
    return-object v0
.end method
