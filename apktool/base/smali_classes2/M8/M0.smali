.class public final synthetic LM8/M0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LM8/J;

.field public final synthetic r:LM8/i0;

.field public final synthetic s:Lcom/android/billingclient/api/a;

.field public final synthetic t:Landroid/app/Activity;

.field public final synthetic u:Lxc/N;


# direct methods
.method public synthetic constructor <init>(LM8/J;LM8/i0;Lcom/android/billingclient/api/a;Landroid/app/Activity;Lxc/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/M0;->q:LM8/J;

    iput-object p2, p0, LM8/M0;->r:LM8/i0;

    iput-object p3, p0, LM8/M0;->s:Lcom/android/billingclient/api/a;

    iput-object p4, p0, LM8/M0;->t:Landroid/app/Activity;

    iput-object p5, p0, LM8/M0;->u:Lxc/N;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LM8/M0;->q:LM8/J;

    iget-object v1, p0, LM8/M0;->r:LM8/i0;

    iget-object v2, p0, LM8/M0;->s:Lcom/android/billingclient/api/a;

    iget-object v3, p0, LM8/M0;->t:Landroid/app/Activity;

    iget-object v4, p0, LM8/M0;->u:Lxc/N;

    move-object v5, p1

    check-cast v5, LN8/f;

    invoke-static/range {v0 .. v5}, LM8/i0$T;->A(LM8/J;LM8/i0;Lcom/android/billingclient/api/a;Landroid/app/Activity;Lxc/N;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
