.class public final synthetic LM8/L0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field public final synthetic a:LM8/i0;

.field public final synthetic b:LN8/f;


# direct methods
.method public synthetic constructor <init>(LM8/i0;LN8/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/L0;->a:LM8/i0;

    iput-object p2, p0, LM8/L0;->b:LN8/f;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LM8/L0;->a:LM8/i0;

    iget-object v1, p0, LM8/L0;->b:LN8/f;

    invoke-static {v0, v1, p1, p2, p3}, LM8/i0$S;->A(LM8/i0;LN8/f;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
