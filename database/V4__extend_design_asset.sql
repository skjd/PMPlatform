-- V4: extend design assets for links and local paths.

alter table pm_design_asset
    add column content_type varchar(64),
    add column external_link text,
    add column local_file_path text,
    add column description text;

comment on column pm_design_asset.content_type is 'PMPlatform schema metadata.';
comment on column pm_design_asset.external_link is 'PMPlatform schema metadata.';
comment on column pm_design_asset.local_file_path is 'PMPlatform schema metadata.';
comment on column pm_design_asset.description is 'PMPlatform schema metadata.';
