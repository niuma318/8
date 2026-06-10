# OpenRemote Internal Repository

This repository is maintained as an internal/private distribution of the OpenRemote-based platform in this workspace.

## Repository posture

- Private collaboration only
- Internal issue tracking and change review
- Internal deployment and environment management
- No public demo, forum, issue tracker, or contribution workflow references

## Project structure

- `manager/`: backend services and REST resources
- `model/`: shared model classes and utility code
- `ui/`: frontend applications, components, demos, and UI test tooling
- `test/`: integration and system test coverage
- `deployment/`, `container/`, `kubernetes/`: deployment assets

## Local development

1. Use Java and Gradle for backend builds and tests.
2. Use Yarn workspaces for UI packages.
3. Keep environment-specific secrets and endpoints out of version control.
4. Validate changes with targeted tests before merging.

## Internal collaboration

- Use the internal tracker for requirements, bugs, and change requests.
- Use pull requests for code review and traceability.
- Route ownership questions through the internal maintainers listed in review settings and team processes.

## Notes

- Existing license and provenance files are preserved for upstream attribution and compliance review.
- If this repository is mirrored elsewhere, keep mirror visibility restricted and review automation credentials before enabling CI.
