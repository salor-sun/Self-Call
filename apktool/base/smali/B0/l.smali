.class public abstract LB0/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LB0/G;

.field private static final b:LB0/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LB0/G;

    .line 2
    .line 3
    invoke-direct {v0}, LB0/G;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LB0/l;->a:LB0/G;

    .line 7
    .line 8
    new-instance v0, LB0/e;

    .line 9
    .line 10
    invoke-direct {v0}, LB0/e;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LB0/l;->b:LB0/e;

    .line 14
    .line 15
    return-void
.end method

.method public static final a()LB0/e;
    .locals 1

    .line 1
    sget-object v0, LB0/l;->b:LB0/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final b()LB0/G;
    .locals 1

    .line 1
    sget-object v0, LB0/l;->a:LB0/G;

    .line 2
    .line 3
    return-object v0
.end method
