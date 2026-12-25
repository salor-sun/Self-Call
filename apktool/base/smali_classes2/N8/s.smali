.class public final synthetic LN8/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lcom/android/billingclient/api/a;

.field public final synthetic r:Lcom/android/billingclient/api/j;

.field public final synthetic s:Ljava/util/List;

.field public final synthetic t:Ljava/lang/String;

.field public final synthetic u:Ljava/util/List;

.field public final synthetic v:LN8/v;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/j;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN8/s;->q:Lcom/android/billingclient/api/a;

    iput-object p2, p0, LN8/s;->r:Lcom/android/billingclient/api/j;

    iput-object p3, p0, LN8/s;->s:Ljava/util/List;

    iput-object p4, p0, LN8/s;->t:Ljava/lang/String;

    iput-object p5, p0, LN8/s;->u:Ljava/util/List;

    iput-object p6, p0, LN8/s;->v:LN8/v;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LN8/s;->q:Lcom/android/billingclient/api/a;

    iget-object v1, p0, LN8/s;->r:Lcom/android/billingclient/api/j;

    iget-object v2, p0, LN8/s;->s:Ljava/util/List;

    iget-object v3, p0, LN8/s;->t:Ljava/lang/String;

    iget-object v4, p0, LN8/s;->u:Ljava/util/List;

    iget-object v5, p0, LN8/s;->v:LN8/v;

    move-object v6, p1

    check-cast v6, LN8/f;

    invoke-static/range {v0 .. v6}, LN8/v;->b(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/j;Ljava/util/List;Ljava/lang/String;Ljava/util/List;LN8/v;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
