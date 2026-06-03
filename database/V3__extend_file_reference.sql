-- V3: extend file references for path-based document management.

alter table pm_file_reference
    add column version varchar(64),
    add column description text;

comment on column pm_file_reference.version is 'PMPlatform schema metadata.';
comment on column pm_file_reference.description is 'PMPlatform schema metadata.';
