import { Routes } from '@angular/router';
import { PcsComponent } from './pcs/pcs.component';
import { canActivateAuthRole } from './guards/auth-role.guard';
import { ForbiddenComponent } from './forbidden/forbidden.component';
import { UserProfileComponent } from './user-profile/user-profile.component';

export const routes: Routes = [

    {
        path: "pcs",
        component: PcsComponent,
        canActivate: [canActivateAuthRole],
        data: { role: 'ADMIN' }
    },
    { path: 'profile', component: UserProfileComponent },
    { path: 'forbidden', component: ForbiddenComponent }

];
