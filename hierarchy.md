Account (your login, e.g. your GitHub-linked Bitrise user)
  └── Workspace (billing + team unit — "bitrise-io" org-like container)
        ├── Members, shared integrations, billing plan live here
        └── Projects (one per app/repo — e.g. your "bitrise-poc")
              └── Each Project = Bitrise CI config + Release Management


Account: you, personally. One login, can belong to multiple workspaces.
Workspace: the billing/team boundary. Holds your Hobby plan, build minutes, shared Secrets/integrations across all its projects. Right now you probably have one auto-created workspace.
Project: tied to one Git repository (your bitrise-poc). Contains its own bitrise.yml, build history, artifacts, and settings. You're looking at the Project level now (left sidebar: Builds, Artifacts, Agents...).


| Term | Meaning |
|---|---|
| **Workflow** | A named sequence of Steps (e.g. `primary`, `run_tests`). You saw `run_tests` already ran on setup. |
| **Step** | One task in a workflow — e.g. "Git Clone", "Android Build", "Deploy to Bitrise.io". Steps are reusable, versioned, pulled from the **StepLib** (Bitrise's public step marketplace). |
| **Pipeline** | A higher-level construct chaining multiple Workflows together (e.g. build → test → deploy as separate stages, possibly parallel). Not needed yet for your POC. |
| **Trigger** | A rule like "on push to `main`, run workflow X" — Day 2 topic. |
| **Stack** | The VM image Bitrise runs your workflow on (e.g. `linux-docker-android-...` for Android, macOS stacks for iOS). |
| **bitrise.yml** | The YAML file that is the actual source of truth for all Workflows/Steps/Triggers. The GUI drag-and-drop editor is just a visual layer that reads/writes this file for you. |
| **Artifact** | Output file from a build — your `.apk` in this case, downloadable from the Artifacts tab. |
| **Secrets** | Encrypted env vars (API keys, keystore passwords) — Day 2/3 topic. |