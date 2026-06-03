---
name: project-workflow
description: Use for work in this repository. Keeps changes focused, commits small, and public project history readable.
---

# Project Workflow

Apply this skill whenever working in this repository.

## Git Workflow

- Keep changes scoped and commit in small, reviewable steps.
- Prefer one commit per logical change, such as configuration, documentation, schema, or verification fixes.
- Before each commit, inspect `git status --short` and stage only files related to that logical change.
- Use clear English conventional-style commit messages.
- Do not commit generated runtime data, database files, dependency caches, or local secrets.

## Safety

- Do not rewrite or revert unrelated user changes.
- Keep public documentation and comments in English.
- Verify the working tree is clean after the final commit unless the user asked to leave changes unstaged.