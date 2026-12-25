.class public interface abstract Lm3/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm3/b$a;,
        Lm3/b$b;,
        Lm3/b$c;
    }
.end annotation


# static fields
.field public static final a:Lm3/b$a;

.field public static final b:Lm3/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lm3/b$a;->a:Lm3/b$a;

    .line 2
    .line 3
    sput-object v0, Lm3/b;->a:Lm3/b$a;

    .line 4
    .line 5
    new-instance v0, Ln3/a;

    .line 6
    .line 7
    invoke-direct {v0}, Ln3/a;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lm3/b;->b:Lm3/b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public abstract a(Lm3/q;Lm3/o;Lq3/o;LQa/e;)Ljava/lang/Object;
.end method

.method public abstract b(Lm3/q;Lm3/o;Lm3/q;Lq3/o;LQa/e;)Ljava/lang/Object;
.end method
