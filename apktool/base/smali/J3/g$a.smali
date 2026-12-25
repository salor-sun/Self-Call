.class public abstract LJ3/g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ3/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private final a:LJ3/g$d;


# direct methods
.method public constructor <init>(LJ3/g$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ3/g$a;->a:LJ3/g$d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(LJ3/r;)LJ3/n;
    .locals 1

    .line 1
    new-instance p1, LJ3/g;

    .line 2
    .line 3
    iget-object v0, p0, LJ3/g$a;->a:LJ3/g$d;

    .line 4
    .line 5
    invoke-direct {p1, v0}, LJ3/g;-><init>(LJ3/g$d;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final e()V
    .locals 0

    .line 1
    return-void
.end method
