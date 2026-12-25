.class public final synthetic LM8/E0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lcom/android/billingclient/api/a;

.field public final synthetic r:I

.field public final synthetic s:LM8/i0;

.field public final synthetic t:LM8/i;

.field public final synthetic u:Lxc/N;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/a;ILM8/i0;LM8/i;Lxc/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/E0;->q:Lcom/android/billingclient/api/a;

    iput p2, p0, LM8/E0;->r:I

    iput-object p3, p0, LM8/E0;->s:LM8/i0;

    iput-object p4, p0, LM8/E0;->t:LM8/i;

    iput-object p5, p0, LM8/E0;->u:Lxc/N;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LM8/E0;->q:Lcom/android/billingclient/api/a;

    iget v1, p0, LM8/E0;->r:I

    iget-object v2, p0, LM8/E0;->s:LM8/i0;

    iget-object v3, p0, LM8/E0;->t:LM8/i;

    iget-object v4, p0, LM8/E0;->u:Lxc/N;

    move-object v5, p1

    check-cast v5, LN8/f;

    invoke-static/range {v0 .. v5}, LM8/i0$A;->z(Lcom/android/billingclient/api/a;ILM8/i0;LM8/i;Lxc/N;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
