.class public final LHc/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LHc/D$a;
    }
.end annotation


# instance fields
.field private final A:J

.field private final B:J

.field private final C:LMc/c;

.field private D:LHc/d;

.field private final q:LHc/B;

.field private final r:LHc/A;

.field private final s:Ljava/lang/String;

.field private final t:I

.field private final u:LHc/s;

.field private final v:LHc/t;

.field private final w:LHc/E;

.field private final x:LHc/D;

.field private final y:LHc/D;

.field private final z:LHc/D;


# direct methods
.method public constructor <init>(LHc/B;LHc/A;Ljava/lang/String;ILHc/s;LHc/t;LHc/E;LHc/D;LHc/D;LHc/D;JJLMc/c;)V
    .locals 1

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "protocol"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "message"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "headers"

    .line 17
    .line 18
    invoke-static {p6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LHc/D;->q:LHc/B;

    .line 25
    .line 26
    iput-object p2, p0, LHc/D;->r:LHc/A;

    .line 27
    .line 28
    iput-object p3, p0, LHc/D;->s:Ljava/lang/String;

    .line 29
    .line 30
    iput p4, p0, LHc/D;->t:I

    .line 31
    .line 32
    iput-object p5, p0, LHc/D;->u:LHc/s;

    .line 33
    .line 34
    iput-object p6, p0, LHc/D;->v:LHc/t;

    .line 35
    .line 36
    iput-object p7, p0, LHc/D;->w:LHc/E;

    .line 37
    .line 38
    iput-object p8, p0, LHc/D;->x:LHc/D;

    .line 39
    .line 40
    iput-object p9, p0, LHc/D;->y:LHc/D;

    .line 41
    .line 42
    iput-object p10, p0, LHc/D;->z:LHc/D;

    .line 43
    .line 44
    iput-wide p11, p0, LHc/D;->A:J

    .line 45
    .line 46
    iput-wide p13, p0, LHc/D;->B:J

    .line 47
    .line 48
    move-object/from16 p1, p15

    .line 49
    .line 50
    iput-object p1, p0, LHc/D;->C:LMc/c;

    .line 51
    .line 52
    return-void
.end method

.method public static synthetic P(LHc/D;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, LHc/D;->M(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final B()LMc/c;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->C:LMc/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final E()LHc/s;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->u:LHc/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public final J(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-static {p0, p1, v0, v1, v0}, LHc/D;->P(LHc/D;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final M(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LHc/D;->v:LHc/t;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LHc/t;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    return-object p2

    .line 15
    :cond_0
    return-object p1
.end method

.method public final S()LHc/t;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->v:LHc/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public final T()Z
    .locals 2

    .line 1
    iget v0, p0, LHc/D;->t:I

    .line 2
    .line 3
    const/16 v1, 0x133

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v1, 0x134

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_0
    :pswitch_0
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    nop

    :pswitch_data_0
    .packed-switch 0x12c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final U()Z
    .locals 3

    .line 1
    iget v0, p0, LHc/D;->t:I

    .line 2
    .line 3
    const/16 v1, 0xc8

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-gt v1, v0, :cond_0

    .line 7
    .line 8
    const/16 v1, 0x12c

    .line 9
    .line 10
    if-ge v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    return v2
.end method

.method public final W()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Y()LHc/D;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->x:LHc/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public final a()LHc/E;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->w:LHc/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public final a0()LHc/D$a;
    .locals 1

    .line 1
    new-instance v0, LHc/D$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LHc/D$a;-><init>(LHc/D;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, LHc/D;->t:I

    .line 2
    .line 3
    return v0
.end method

.method public final b0()LHc/D;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->z:LHc/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, LHc/D;->w:LHc/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LHc/E;->close()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string v1, "response is not eligible for a body and must not be closed"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method

.method public final e()LHc/t;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->v:LHc/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()LHc/B;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->q:LHc/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()LHc/E;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->w:LHc/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()LHc/d;
    .locals 2

    .line 1
    iget-object v0, p0, LHc/D;->D:LHc/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LHc/d;->n:LHc/d$b;

    .line 6
    .line 7
    iget-object v1, p0, LHc/D;->v:LHc/t;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LHc/d$b;->b(LHc/t;)LHc/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LHc/D;->D:LHc/d;

    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public final o0()LHc/A;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->r:LHc/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p0()J
    .locals 2

    .line 1
    iget-wide v0, p0, LHc/D;->B:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final r0()LHc/B;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->q:LHc/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()LHc/D;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/D;->y:LHc/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Response{protocol="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LHc/D;->r:LHc/A;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", code="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, LHc/D;->t:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", message="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, LHc/D;->s:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", url="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, LHc/D;->q:LHc/B;

    .line 42
    .line 43
    invoke-virtual {v1}, LHc/B;->n()LHc/u;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const/16 v1, 0x7d

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    return-object v0
.end method

.method public final u()Ljava/util/List;
    .locals 3

    .line 1
    iget-object v0, p0, LHc/D;->v:LHc/t;

    .line 2
    .line 3
    iget v1, p0, LHc/D;->t:I

    .line 4
    .line 5
    const/16 v2, 0x191

    .line 6
    .line 7
    if-eq v1, v2, :cond_1

    .line 8
    .line 9
    const/16 v2, 0x197

    .line 10
    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    const-string v1, "Proxy-Authenticate"

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const-string v1, "WWW-Authenticate"

    .line 22
    .line 23
    :goto_0
    invoke-static {v0, v1}, LNc/e;->a(LHc/t;Ljava/lang/String;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public final v0()J
    .locals 2

    .line 1
    iget-wide v0, p0, LHc/D;->A:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final z()I
    .locals 1

    .line 1
    iget v0, p0, LHc/D;->t:I

    .line 2
    .line 3
    return v0
.end method
