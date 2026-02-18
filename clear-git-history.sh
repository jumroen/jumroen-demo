# WARNING: This script deletes all git history except the current state.
# Run this only if you are sure you don't need previous commit versions.

# 1. Check if we are in a git repo
if [ ! -d .git ]; then
    echo "Error: Not a git repository."
    exit 1
fi

# Get current branch name (e.g., main or master)
CURRENT_BRANCH=$(git rev-parse --abbrev-ref HEAD)

echo "Resetting history for branch: $CURRENT_BRANCH..."

# 2. Checkout a temporary 'orphan' branch (it has no parents)
git checkout --orphan temp_branch

# 3. Add all files to the new branch
git add -A

# 4. Create the new 'initial' commit
git commit -m "Initial commit (History cleared)"

# 5. Delete the old branch
git branch -D "$CURRENT_BRANCH"

# 6. Rename the temporary branch to the original branch name
git branch -m "$CURRENT_BRANCH"

echo "------------------------------------------------"
echo "Success! History cleared. Only the last state remains."
echo "Note: If you have a remote (GitHub), you must run:"
echo "git push -f origin $CURRENT_BRANCH"
