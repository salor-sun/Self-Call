.class final Lexpo/modules/audio/AudioRecorder$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/audio/AudioRecorder;->X0(Ljava/lang/Double;Ljava/lang/Double;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:D

.field final synthetic w:Lexpo/modules/audio/AudioRecorder;


# direct methods
.method constructor <init>(DLexpo/modules/audio/AudioRecorder;LQa/e;)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lexpo/modules/audio/AudioRecorder$a;->v:D

    .line 2
    .line 3
    iput-object p3, p0, Lexpo/modules/audio/AudioRecorder$a;->w:Lexpo/modules/audio/AudioRecorder;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance p1, Lexpo/modules/audio/AudioRecorder$a;

    .line 2
    .line 3
    iget-wide v0, p0, Lexpo/modules/audio/AudioRecorder$a;->v:D

    .line 4
    .line 5
    iget-object v2, p0, Lexpo/modules/audio/AudioRecorder$a;->w:Lexpo/modules/audio/AudioRecorder;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, v2, p2}, Lexpo/modules/audio/AudioRecorder$a;-><init>(DLexpo/modules/audio/AudioRecorder;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lexpo/modules/audio/AudioRecorder$a;->u:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-wide v3, p0, Lexpo/modules/audio/AudioRecorder$a;->v:D

    .line 28
    .line 29
    const/16 p1, 0x3e8

    .line 30
    .line 31
    int-to-double v5, p1

    .line 32
    mul-double/2addr v3, v5

    .line 33
    double-to-long v3, v3

    .line 34
    iput v2, p0, Lexpo/modules/audio/AudioRecorder$a;->u:I

    .line 35
    .line 36
    invoke-static {v3, v4, p0}, Lxc/Y;->a(JLQa/e;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-ne p1, v0, :cond_2

    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_2
    :goto_0
    iget-object p1, p0, Lexpo/modules/audio/AudioRecorder$a;->w:Lexpo/modules/audio/AudioRecorder;

    .line 44
    .line 45
    invoke-virtual {p1}, Lexpo/modules/audio/AudioRecorder;->N0()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_3

    .line 50
    .line 51
    iget-object p1, p0, Lexpo/modules/audio/AudioRecorder$a;->w:Lexpo/modules/audio/AudioRecorder;

    .line 52
    .line 53
    invoke-virtual {p1}, Lexpo/modules/audio/AudioRecorder;->G0()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_4

    .line 58
    .line 59
    :cond_3
    iget-object p1, p0, Lexpo/modules/audio/AudioRecorder$a;->w:Lexpo/modules/audio/AudioRecorder;

    .line 60
    .line 61
    invoke-virtual {p1}, Lexpo/modules/audio/AudioRecorder;->e1()Landroid/os/Bundle;

    .line 62
    .line 63
    .line 64
    :cond_4
    sget-object p1, LMa/D;->a:LMa/D;

    .line 65
    .line 66
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    check-cast p2, LQa/e;

    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioRecorder$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/audio/AudioRecorder$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lexpo/modules/audio/AudioRecorder$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lexpo/modules/audio/AudioRecorder$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
