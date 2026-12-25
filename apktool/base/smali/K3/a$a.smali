.class public LK3/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private final a:LJ3/m;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LJ3/m;

    .line 5
    .line 6
    const-wide/16 v1, 0x1f4

    .line 7
    .line 8
    invoke-direct {v0, v1, v2}, LJ3/m;-><init>(J)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LK3/a$a;->a:LJ3/m;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public c(LJ3/r;)LJ3/n;
    .locals 1

    .line 1
    new-instance p1, LK3/a;

    .line 2
    .line 3
    iget-object v0, p0, LK3/a$a;->a:LJ3/m;

    .line 4
    .line 5
    invoke-direct {p1, v0}, LK3/a;-><init>(LJ3/m;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public e()V
    .locals 0

    .line 1
    return-void
.end method
