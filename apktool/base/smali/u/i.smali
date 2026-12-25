.class public final synthetic Lu/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lw/k;

.field public final synthetic r:Lw/h;


# direct methods
.method public synthetic constructor <init>(Lw/k;Lw/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu/i;->q:Lw/k;

    iput-object p2, p0, Lu/i;->r:Lw/h;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lu/i;->q:Lw/k;

    iget-object v1, p0, Lu/i;->r:Lw/h;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, v1, p1}, Lu/k;->T1(Lw/k;Lw/h;Ljava/lang/Throwable;)LMa/D;

    move-result-object p1

    return-object p1
.end method
