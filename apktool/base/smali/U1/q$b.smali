.class public interface abstract LU1/q$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU1/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation


# static fields
.field public static final a:LU1/q$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LU1/j;

    .line 2
    .line 3
    invoke-direct {v0}, LU1/j;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LU1/q$b;->a:LU1/q$b;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Landroid/content/Context;)LU1/q$b;
    .locals 1

    .line 1
    new-instance v0, LU1/j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LU1/j;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract b(LU1/q$a;)LU1/q;
.end method
