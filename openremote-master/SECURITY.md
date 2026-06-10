# Security Handling

## Scope

This repository is operated as a private codebase. Security findings, secret exposure, dependency risk, and suspicious access should be handled through internal security channels only.

## Reporting

- Do not disclose vulnerabilities in commit messages, public mirrors, or external issue trackers.
- Report findings through the internal security process used by your team.
- If a fix is already prepared, attach the patch or branch reference in the internal report.

## Response expectations

- Prioritize credential leaks, authentication bypass, authorization flaws, remote code execution, and tenant isolation issues.
- Rotate or revoke exposed secrets before publishing remediation details to a wider audience.
- Review CI/CD variables, deployment manifests, and generated artifacts whenever a security-sensitive change lands.
