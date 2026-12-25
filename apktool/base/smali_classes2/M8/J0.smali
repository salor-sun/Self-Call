.class public final synthetic LM8/J0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field public final synthetic a:LN8/f;

.field public final synthetic b:LM8/i0;


# direct methods
.method public synthetic constructor <init>(LN8/f;LM8/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/J0;->a:LN8/f;

    iput-object p2, p0, LM8/J0;->b:LM8/i0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LM8/J0;->a:LN8/f;

    iget-object v1, p0, LM8/J0;->b:LM8/i0;

    invoke-static {v0, v1, p1, p2, p3}, LM8/i0$R;->z(LN8/f;LM8/i0;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
