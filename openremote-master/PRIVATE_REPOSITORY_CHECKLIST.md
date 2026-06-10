# Private Repository Checklist

Use this checklist when moving or maintaining this codebase as a private repository.

## Required repository settings

- Set repository visibility to `Private`
- Restrict repository forking if your Git hosting supports it
- Require pull request review for protected branches
- Require status checks for protected branches
- Restrict who can push to protected branches
- Restrict workflow and environment secret administration

## Secrets and credentials

- Rotate any credentials inherited from the public upstream or demo environments
- Move tokens, certificates, and private endpoints into managed secrets
- Review GitHub Actions, container registry, and deployment credentials

## Automation review

- Disable workflows that publish public artifacts if they are not needed internally
- Review release, deployment, and package publishing jobs before enabling them
- Confirm package registries and image registries point to private destinations

## Documentation review

- Remove or replace public demo links, public support channels, and public contribution guidance
- Keep provenance and license files for compliance review
- Document internal support and escalation paths
