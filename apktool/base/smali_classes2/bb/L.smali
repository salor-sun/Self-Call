.class public final synthetic Lbb/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lbb/M;


# direct methods
.method public synthetic constructor <init>(Lbb/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbb/L;->q:Lbb/M;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lbb/L;->q:Lbb/M;

    check-cast p1, Lib/p;

    invoke-static {v0, p1}, Lbb/M;->c(Lbb/M;Lib/p;)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1
.end method
