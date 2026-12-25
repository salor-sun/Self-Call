package p079f7;

import Y6.o;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
import p036c7.a;
import p093g7.InterfaceC2420d;

/* JADX INFO: loaded from: classes2.dex */
public class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f35518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2420d f35519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f35520c;

    public d(Context context, InterfaceC2420d interfaceC2420d, f fVar) {
        this.f35518a = context;
        this.f35519b = interfaceC2420d;
        this.f35520c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i10, int i11) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i12 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i10) {
                if (i12 >= i11) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p079f7.x
    public void a(o oVar, int i10) {
        b(oVar, i10, false);
    }

    @Override // p079f7.x
    public void b(o oVar, int i10, boolean z10) {
        ComponentName componentName = new ComponentName(this.f35518a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f35518a.getSystemService("jobscheduler");
        int iC = c(oVar);
        if (!z10 && d(jobScheduler, iC, i10)) {
            a.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", oVar);
            return;
        }
        long jV = this.f35519b.v(oVar);
        JobInfo.Builder builderC = this.f35520c.c(new JobInfo.Builder(iC, componentName), oVar.d(), jV, i10);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", oVar.b());
        persistableBundle.putInt("priority", p135j7.a.a(oVar.d()));
        if (oVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(oVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        a.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", oVar, Integer.valueOf(iC), Long.valueOf(this.f35520c.g(oVar.d(), jV, i10)), Long.valueOf(jV), Integer.valueOf(i10));
        jobScheduler.schedule(builderC.build());
    }

    int c(o oVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f35518a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(oVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(p135j7.a.a(oVar.d())).array());
        if (oVar.c() != null) {
            adler32.update(oVar.c());
        }
        return (int) adler32.getValue();
    }
}
