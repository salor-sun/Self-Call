.class final LJ3/t$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ3/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ3/t$a;->a:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(LJ3/r;)LJ3/n;
    .locals 4

    .line 1
    new-instance v0, LJ3/t;

    .line 2
    .line 3
    iget-object v1, p0, LJ3/t$a;->a:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Ljava/lang/Integer;

    .line 6
    .line 7
    const-class v3, Landroid/content/res/AssetFileDescriptor;

    .line 8
    .line 9
    invoke-virtual {p1, v2, v3}, LJ3/r;->d(Ljava/lang/Class;Ljava/lang/Class;)LJ3/n;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v0, v1, p1}, LJ3/t;-><init>(Landroid/content/Context;LJ3/n;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public e()V
    .locals 0

    .line 1
    return-void
.end method
