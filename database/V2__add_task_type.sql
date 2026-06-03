-- V2: add task type for task classification.

alter table pm_task
    add column task_type varchar(32) not null default 'OTHER';

comment on column pm_task.task_type is 'Task type, such as hardware, firmware, software, testing, documentation, production, or other.';

create index idx_pm_task_task_type on pm_task (task_type);
