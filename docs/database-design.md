# Database Design

This document describes the first PMPlatform database schema. The related migration script starts with:

```text
database/V1__init_project_task.sql
```

## Design Goals

The first schema focuses on project development workflows: task planning, file registration, design asset tracking, and activity history. The model stays intentionally small so it can serve individuals and small teams first, then grow through later iterations.

## Tables

### pm_project

Stores project code, name, status, owner, and planned start/end dates. A project can contain members, tasks, files, design assets, and activity logs.

### pm_project_member

Stores the relationship between a project and external user identifiers. The first version does not include a local user table, leaving room for unified identity integration later.

### pm_task

Stores project tasks, optional parent tasks, assignees, reporters, status, priority, type, and due dates.

### pm_task_comment

Stores discussion and handling notes for tasks. The table keeps both `task_id` and `project_id` to support project-level comment queries.

### pm_file_reference

Stores metadata and paths for project or task files. It does not store file binaries; actual files can live on a file server, NAS, object storage, or a future file service.

### pm_design_asset

Stores design outputs such as schematics, PCB files, mechanical models, firmware packages, and test documents.

### pm_activity_log

Stores project and task activity records for audit trails, timelines, and recent activity views.

## Relationships

```text
pm_project 1 --- n pm_project_member
pm_project 1 --- n pm_task
pm_project 1 --- n pm_file_reference
pm_project 1 --- n pm_design_asset
pm_project 1 --- n pm_activity_log

pm_task 1 --- n pm_task_comment
pm_task 1 --- n pm_file_reference
pm_task 1 --- n pm_design_asset
pm_task 1 --- n pm_activity_log
pm_task 1 --- n pm_task (parent_task_id)
```

## Common Fields

Business tables use common fields:

- `id`: primary key, generated as an identity column
- `created_at`: creation time
- `updated_at`: update time
- `deleted`: logical deletion flag, default `false`

The first version leaves `updated_at` maintenance to the backend service or a later shared database trigger.

## Index Strategy

Indexes cover common query fields such as project, task, assignee, owner, user, author, actor, status, and logical deletion flags.

## Future Extensions

- Add a local user table or integrate a unified identity system
- Track task state transitions
- Add file versioning
- Add design asset review and approval records
- Add roles and permission tables
- Expand database migration automation with Flyway