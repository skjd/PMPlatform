# Migration Log

The public PMPlatform repository was migrated from the local `ProjectManagementPlatform` source repository.

Migration decisions:

- Replayed 30 source commits in chronological order as new English commits.
- Converted Chinese commit messages into concise English conventional-style messages.
- Rewrote public documentation, comments, and user-facing UI text in English.
- Added an MIT License.
- Added stage-level GitHub issues for bootstrap, database/deployment, backend, frontend, and release readiness.

Stage issues:

- #1 Project bootstrap and repository setup
- #2 Database and deployment foundation
- #3 Backend API implementation
- #4 Frontend project and task workflow
- #5 Documentation and release readiness

GitHub wiki fallback:

The GitHub wiki remote `git@github.com:skjd/PMPlatform.wiki.git` was unavailable during migration, so these wiki pages are stored under `docs/wiki/` until the GitHub wiki is enabled.
