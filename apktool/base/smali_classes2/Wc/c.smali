.class public abstract LWc/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LWc/b;

.field private static final b:LWc/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LWc/b;->a:LWc/b;

    .line 2
    .line 3
    sput-object v0, LWc/c;->a:LWc/b;

    .line 4
    .line 5
    sget-object v0, LWc/d;->a:LWc/d;

    .line 6
    .line 7
    sput-object v0, LWc/c;->b:LWc/d;

    .line 8
    .line 9
    return-void
.end method

.method public static final a()LWc/b;
    .locals 1

    .line 1
    sget-object v0, LWc/c;->a:LWc/b;

    .line 2
    .line 3
    return-object v0
.end method
