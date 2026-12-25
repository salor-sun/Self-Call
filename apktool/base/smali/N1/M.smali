.class public final synthetic LN1/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN1/i$f;


# instance fields
.field public final synthetic a:LN1/P;


# direct methods
.method public synthetic constructor <init>(LN1/P;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/M;->a:LN1/P;

    return-void
.end method


# virtual methods
.method public final a(LN1/e;)V
    .locals 1

    .line 1
    iget-object v0, p0, LN1/M;->a:LN1/P;

    invoke-virtual {v0, p1}, LN1/P;->n0(LN1/e;)V

    return-void
.end method
