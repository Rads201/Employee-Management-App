import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { MatDialogModule, MatDialog } from '@angular/material/dialog';
import { ProjectService, ProjectDto } from '../services/project.service';
import { CreateProjectModalComponent } from './create-project-modal/create-project-modal';
import { EditProjectModalComponent } from './edit-project-modal/edit-project-modal';
import { Router, ActivatedRoute } from '@angular/router';
import { AuthService } from '../services/auth.service';
import { NavbarComponent } from '../shared/navbar/navbar.component';

@Component({
  selector: 'app-projects',
  standalone: true,
  imports: [CommonModule, MatButtonModule, MatDialogModule, NavbarComponent],
  templateUrl: './projects.html',
  styleUrl: './projects.css',
})
export class Projects implements OnInit {
  projects: ProjectDto[] = [];
  isLoading: boolean = true;
  errorMessage: string = '';
  isAdmin: boolean = false;
  username: string = '';
  companyId: number = 1; // Will be set from query params
  teamId: number = 1; // Will be set from query params
  teamName: string = 'Team 1'; // Will be set from query params
  userId: number = 1; // Will be set from auth service

  constructor(
    private projectService: ProjectService,
    private dialog: MatDialog,
    private router: Router,
    private route: ActivatedRoute,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    // Get user data from auth service
    const userData = this.authService.getUserData();
    if (userData) {
      this.username = userData.username;
      this.isAdmin = userData.admin;
      this.userId = userData.id;
    }

    // Try to get companyId and teamId from query params
    this.route.queryParams.subscribe(params => {
      if (params['companyId']) {
        this.companyId = +params['companyId'];
      }
      if (params['teamId']) {
        this.teamId = +params['teamId'];
      }
      if (params['teamName']) {
        this.teamName = params['teamName'];
      }
    });

    this.loadProjects();
  }

  loadProjects(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.projectService.getAllProjects(this.companyId, this.teamId).subscribe({
      next: (projects) => {
        this.projects = projects;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Failed to load projects:', error);
        this.errorMessage = 'Failed to load projects. Please try again.';
        this.isLoading = false;
      },
    });
  }

  openCreateModal(): void {
    const dialogRef = this.dialog.open(CreateProjectModalComponent, {
      width: '500px',
      panelClass: 'custom-modal',
      data: {
        companyId: this.companyId,
        teamId: this.teamId,
        userId: this.userId
      }
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.loadProjects();
      }
    });
  }

  openEditModal(project: ProjectDto): void {
    const dialogRef = this.dialog.open(EditProjectModalComponent, {
      width: '500px',
      panelClass: 'custom-modal',
      data: {
        companyId: this.companyId,
        teamId: this.teamId,
        project: project,
        userId: this.userId
      }
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.loadProjects();
      }
    });
  }

  navigateTo(route: string): void {
    // Preserve companyId when navigating
    this.router.navigate([route], { queryParams: { companyId: this.companyId } });
  }

  goBack(): void {
    this.router.navigate(['/teams'], { queryParams: { companyId: this.companyId } });
  }

  logout(): void {
    this.authService.logout().subscribe({
      next: () => {
        this.router.navigate(['/']);
      },
      error: (error) => {
        console.error('Logout failed:', error);
        // Clear local data and navigate anyway
        this.authService.clearUserData();
        this.router.navigate(['/']);
      }
    });
  }
}
