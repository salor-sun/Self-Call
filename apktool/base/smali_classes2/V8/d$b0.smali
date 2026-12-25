.class public final LV8/d$b0;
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
    iput-object p1, p0, LV8/d$b0;->q:LV8/d;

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
    .locals 5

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
    aget-object v1, p1, v1

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    aget-object v2, p1, v2

    .line 14
    .line 15
    const/4 v3, 0x3

    .line 16
    aget-object p1, p1, v3

    .line 17
    .line 18
    check-cast p1, Lexpo/modules/audio/AudioLockScreenOptions;

    .line 19
    .line 20
    check-cast v2, Lexpo/modules/audio/Metadata;

    .line 21
    .line 22
    check-cast v1, Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    check-cast v0, Lexpo/modules/audio/AudioPlayer;

    .line 29
    .line 30
    iget-object v3, p0, LV8/d$b0;->q:LV8/d;

    .line 31
    .line 32
    new-instance v4, LV8/d$n;

    .line 33
    .line 34
    invoke-direct {v4, v0, v1, v2, p1}, LV8/d$n;-><init>(Lexpo/modules/audio/AudioPlayer;ZLexpo/modules/audio/Metadata;Lexpo/modules/audio/AudioLockScreenOptions;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v3, v4}, LV8/d;->D(LV8/d;Lab/a;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    sget-object p1, LMa/D;->a:LMa/D;

    .line 41
    .line 42
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV8/d$b0;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
