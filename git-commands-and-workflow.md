# Git Fundamentals, Branching & Merging

Simple notes and everyday commands for Git, GitHub SSH setup, branching, merging, rebasing, and resolving conflicts.

---

## 1. Basic Git Workflow

```bash
# Start a new Git repo in current folder
git init

# Download an existing repo from GitHub
git clone https://github.com/username/repo-name.git

# Check modified and staged files
git status

# Stage one file or all files
git add filename.java
git add .

# Save staged changes with a message
git commit -m "Add Java topic files"

# View commit history
git log --oneline

# Connect local repo to GitHub and push
git remote add origin https://github.com/username/repo-name.git
git branch -M main
git push -u origin main

# Get latest changes from GitHub
git pull origin main
```

---

## 2. `.gitignore`

Create a file named `.gitignore` in your project root to stop Git from tracking unwanted files:

```gitignore
# Compiled files
*.class
*.jar

# Build folders
target/
build/

# IDE and OS files
.vscode/
.idea/
.DS_Store
```

---

## 3. SSH Setup for GitHub

SSH lets you push and pull without typing passwords every time.

```bash
# 1. Generate a new SSH key
ssh-keygen -t ed25519 -C "your-email@example.com"

# 2. Start SSH agent and add the key (PowerShell / Git Bash)
eval "$(ssh-agent -s)"
ssh-add ~/.ssh/id_ed25519

# 3. Copy the public key and paste it in GitHub -> Settings -> SSH and GPG keys
cat ~/.ssh/id_ed25519.pub

# 4. Test connection
ssh -T git@github.com
```

---

## 4. Branching

Branches let you work on new features without breaking the `main` branch.

```bash
# List all branches
git branch

# Create and switch to a new branch
git checkout -b feature-login
# Or using newer syntax:
git switch -c feature-login

# Switch back to main
git switch main

# Delete a merged branch
git branch -d feature-login
```

---

## 5. Merging vs Rebasing

```bash
# Merge: combines feature branch into main (keeps branch history)
git switch main
git merge feature-login

# Rebase: moves your branch commits on top of latest main (clean linear history)
git switch feature-login
git rebase main
```

*Tip: Avoid rebasing commits that are already pushed to a shared branch.*

---

## 6. Resolving Merge Conflicts

When two branches edit the same lines, Git pauses and adds conflict markers inside the file:

```text
<<<<<<< HEAD
int price = 100;
=======
int price = 120;
>>>>>>> feature-login
```

Steps to fix it:
1. Open the conflicted file and choose or combine the code you want to keep.
2. Delete the `<<<<<<<`, `=======`, and `>>>>>>>` marker lines.
3. Stage and commit the fixed file:

```bash
git add conflicted-file.java
git commit -m "Resolve merge conflict in price calculation"
```
