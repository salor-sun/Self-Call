.class LS2/g$n$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/g$n;->b(Ljava/lang/String;Lb/b;LS2/g$o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic q:LS2/g$o;

.field final synthetic r:Ljava/lang/String;

.field final synthetic s:Lb/b;

.field final synthetic t:LS2/g$n;


# direct methods
.method constructor <init>(LS2/g$n;LS2/g$o;Ljava/lang/String;Lb/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/g$n$c;->t:LS2/g$n;

    .line 2
    .line 3
    iput-object p2, p0, LS2/g$n$c;->q:LS2/g$o;

    .line 4
    .line 5
    iput-object p3, p0, LS2/g$n$c;->r:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LS2/g$n$c;->s:Lb/b;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, LS2/g$n$c;->q:LS2/g$o;

    .line 2
    .line 3
    invoke-interface {v0}, LS2/g$o;->asBinder()Landroid/os/IBinder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LS2/g$n$c;->t:LS2/g$n;

    .line 8
    .line 9
    iget-object v1, v1, LS2/g$n;->a:LS2/g;

    .line 10
    .line 11
    iget-object v1, v1, LS2/g;->u:Lq/a;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lq/a;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LS2/g$f;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v1, "getMediaItem for callback that isn\'t registered id="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, LS2/g$n$c;->r:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "MBServiceCompat"

    .line 41
    .line 42
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    iget-object v1, p0, LS2/g$n$c;->t:LS2/g$n;

    .line 47
    .line 48
    iget-object v1, v1, LS2/g$n;->a:LS2/g;

    .line 49
    .line 50
    iget-object v2, p0, LS2/g$n$c;->r:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v3, p0, LS2/g$n$c;->s:Lb/b;

    .line 53
    .line 54
    invoke-virtual {v1, v2, v0, v3}, LS2/g;->p(Ljava/lang/String;LS2/g$f;Lb/b;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
