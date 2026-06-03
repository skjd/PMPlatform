-- V5: extend activity logs for business operation tracking.

alter table pm_activity_log
    add column object_type varchar(64),
    add column object_id bigint,
    add column action varchar(64),
    add column old_value text,
    add column new_value text,
    add column operator_id bigint;

comment on column pm_activity_log.object_type is 'PMPlatform schema metadata.';
comment on column pm_activity_log.object_id is 'PMPlatform schema metadata.';
comment on column pm_activity_log.action is 'PMPlatform schema metadata.';
comment on column pm_activity_log.old_value is 'PMPlatform schema metadata.';
comment on column pm_activity_log.new_value is 'PMPlatform schema metadata.';
comment on column pm_activity_log.operator_id is 'PMPlatform schema metadata.';

create index idx_pm_activity_log_object on pm_activity_log (object_type, object_id);
create index idx_pm_activity_log_operator_id on pm_activity_log (operator_id);
