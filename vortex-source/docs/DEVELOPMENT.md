# Development Workflow and AI Contributor Rules

## Workflow
1. Read project documentation and relevant source.
2. Inspect the actual branch, code, upstream version, and conventions.
3. For significant changes, outline a plan and likely files.
4. Make small, focused edits.
5. Preserve existing working behavior.
6. Run available build, test, and lint checks.
7. Report precisely what was tested and what was not.
8. Update documentation when behavior or setup changes.

## AI assistant rules
- The actual repository is authoritative; documentation may be outdated.
- Do not invent files, APIs, scripts, commands, options, or features.
- Verify runtime and driver settings against the integrated version.
- Avoid sweeping rewrites without a specific reason and approval.
- Do not delete or overwrite unrelated user work.
- Explain new dependencies, their purpose, licensing, size, and security implications.
- Never commit tokens, signing keys, credentials, private logs, or personal data.
- Preserve license and attribution notices.
- Do not claim performance improvements without repeatable testing.
- Make optimization conservative, explainable, and reversible.
- If uncertain, inspect first or clearly label uncertainty.

## Change report
For each meaningful change, summarize:
- What changed and why.
- Files affected.
- Build/test commands actually run and their result.
- Device/game testing status.
- Known limitations and risks.
- Commit or pull request reference, if created.

## Suggested conventions
Branch names: feature/name, fix/name, docs/name.  
Commit prefixes: docs, feat, fix, refactor, test, build.

## Mobile-first development
The owner primarily develops and tests from Android. Prefer phone-accessible workflows. If a task requires desktop tooling, explain why and identify practical alternatives when possible.