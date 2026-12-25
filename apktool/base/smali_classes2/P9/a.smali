.class public final synthetic LP9/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lib/g;


# direct methods
.method public synthetic constructor <init>(Lib/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP9/a;->q:Lib/g;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LP9/a;->q:Lib/g;

    check-cast p1, [Ljava/lang/Object;

    invoke-static {v0, p1}, LP9/c;->v(Lib/g;[Ljava/lang/Object;)LMa/D;

    move-result-object p1

    return-object p1
.end method
