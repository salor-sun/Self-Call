.class public final synthetic LW8/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD1/N;

    invoke-static {p1}, Lexpo/modules/audio/service/AudioControlsService;->B(LD1/N;)LMa/D;

    move-result-object p1

    return-object p1
.end method
