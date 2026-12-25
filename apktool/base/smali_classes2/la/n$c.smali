.class final Lla/n$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/n;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Lla/n;


# direct methods
.method constructor <init>(Lla/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lla/n$c;->q:Lla/n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lla/n$c;->q:Lla/n;

    .line 2
    .line 3
    invoke-static {v0}, Lla/n;->q(Lla/n;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lla/n$c;->q:Lla/n;

    .line 12
    .line 13
    invoke-static {v1}, Lla/n;->r(Lla/n;)Lla/n$a;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget-object v3, p0, Lla/n$c;->q:Lla/n;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v3, v2}, Lla/n;->y(Lla/n;Lla/n$a;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v1, p0, Lla/n$c;->q:Lla/n;

    .line 29
    .line 30
    invoke-static {v1}, Lla/n;->t(Lla/n;)Lla/n$a;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-object v3, p0, Lla/n$c;->q:Lla/n;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v3, v2}, Lla/n;->z(Lla/n;Lla/n$a;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lla/n$c;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
