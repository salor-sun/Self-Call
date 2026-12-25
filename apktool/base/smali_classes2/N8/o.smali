.class public final synthetic LN8/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lcom/android/billingclient/api/a;

.field public final synthetic r:Lx3/D;

.field public final synthetic s:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/a;Lx3/D;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN8/o;->q:Lcom/android/billingclient/api/a;

    iput-object p2, p0, LN8/o;->r:Lx3/D;

    iput-object p3, p0, LN8/o;->s:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LN8/o;->q:Lcom/android/billingclient/api/a;

    iget-object v1, p0, LN8/o;->r:Lx3/D;

    iget-object v2, p0, LN8/o;->s:Ljava/lang/String;

    check-cast p1, LN8/f;

    invoke-static {v0, v1, v2, p1}, LN8/r;->a(Lcom/android/billingclient/api/a;Lx3/D;Ljava/lang/String;LN8/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
