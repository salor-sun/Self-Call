.class public final LV8/d$q1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV8/d;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LV8/d;


# direct methods
.method public constructor <init>(LV8/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV8/d$q1;->q:LV8/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object v0, p1, v0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    aget-object p1, p1, v1

    .line 11
    .line 12
    check-cast p1, Lexpo/modules/audio/RecordOptions;

    .line 13
    .line 14
    check-cast v0, Lexpo/modules/audio/AudioRecorder;

    .line 15
    .line 16
    iget-object v1, p0, LV8/d$q1;->q:LV8/d;

    .line 17
    .line 18
    invoke-static {v1}, LV8/d;->o(LV8/d;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lexpo/modules/audio/AudioRecorder;->M0()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Lexpo/modules/audio/RecordOptions;->getAtTime()Ljava/lang/Double;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v2, v1

    .line 36
    :goto_0
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p1}, Lexpo/modules/audio/RecordOptions;->getForDuration()Ljava/lang/Double;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    :cond_1
    invoke-virtual {v0, v2, v1}, Lexpo/modules/audio/AudioRecorder;->X0(Ljava/lang/Double;Ljava/lang/Double;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    sget-object p1, LMa/D;->a:LMa/D;

    .line 46
    .line 47
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV8/d$q1;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
