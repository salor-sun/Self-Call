.class public final synthetic Ls/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Ls/b;

.field public final synthetic r:Ls/k;

.field public final synthetic s:Lkotlin/jvm/functions/Function1;

.field public final synthetic t:Lbb/z;


# direct methods
.method public synthetic constructor <init>(Ls/b;Ls/k;Lkotlin/jvm/functions/Function1;Lbb/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls/a;->q:Ls/b;

    iput-object p2, p0, Ls/a;->r:Ls/k;

    iput-object p3, p0, Ls/a;->s:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Ls/a;->t:Lbb/z;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Ls/a;->q:Ls/b;

    iget-object v1, p0, Ls/a;->r:Ls/k;

    iget-object v2, p0, Ls/a;->s:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Ls/a;->t:Lbb/z;

    check-cast p1, Ls/h;

    invoke-static {v0, v1, v2, v3, p1}, Ls/b$a;->z(Ls/b;Ls/k;Lkotlin/jvm/functions/Function1;Lbb/z;Ls/h;)LMa/D;

    move-result-object p1

    return-object p1
.end method
