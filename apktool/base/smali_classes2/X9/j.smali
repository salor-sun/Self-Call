.class public final synthetic LX9/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lexpo/modules/kotlin/jni/JNIFunctionBody;


# instance fields
.field public final synthetic a:LX9/l;

.field public final synthetic b:LL9/c;


# direct methods
.method public synthetic constructor <init>(LX9/l;LL9/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX9/j;->a:LX9/l;

    iput-object p2, p0, LX9/j;->b:LL9/c;

    return-void
.end method


# virtual methods
.method public final invoke([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LX9/j;->a:LX9/l;

    iget-object v1, p0, LX9/j;->b:LL9/c;

    invoke-static {v0, v1, p1}, LX9/l;->a(LX9/l;LL9/c;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
