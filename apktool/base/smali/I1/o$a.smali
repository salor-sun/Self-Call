.class public final LI1/o$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI1/f$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI1/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:LI1/f$a;

.field private c:LI1/B;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, LI1/p$b;

    invoke-direct {v0}, LI1/p$b;-><init>()V

    invoke-direct {p0, p1, v0}, LI1/o$a;-><init>(Landroid/content/Context;LI1/f$a;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LI1/f$a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LI1/o$a;->a:Landroid/content/Context;

    .line 4
    invoke-static {p2}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LI1/f$a;

    iput-object p1, p0, LI1/o$a;->b:LI1/f$a;

    return-void
.end method


# virtual methods
.method public bridge synthetic a()LI1/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI1/o$a;->b()LI1/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b()LI1/o;
    .locals 3

    .line 1
    new-instance v0, LI1/o;

    .line 2
    .line 3
    iget-object v1, p0, LI1/o$a;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, LI1/o$a;->b:LI1/f$a;

    .line 6
    .line 7
    invoke-interface {v2}, LI1/f$a;->a()LI1/f;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2}, LI1/o;-><init>(Landroid/content/Context;LI1/f;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, LI1/o$a;->c:LI1/B;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LI1/o;->i(LI1/B;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object v0
.end method
