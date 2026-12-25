.class public abstract LF0/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LF0/r;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF0/r;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LF0/r;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LF0/q;->a:LF0/r;

    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic a()LF0/r;
    .locals 1

    .line 1
    sget-object v0, LF0/q;->a:LF0/r;

    .line 2
    .line 3
    return-object v0
.end method
