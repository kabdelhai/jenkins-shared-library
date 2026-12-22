def call(String repo, String appDir, String credentialsId, String branch) {
    withCredentials([usernamePassword(credentialsId: credentialsId, usernameVariable: 'USER', passwordVariable: 'PASS')]) {
        sh 'git config user.name "jenkins"'
        sh 'git config user.email "jenkins@example.com"'
        sh "git remote set-url origin https://\$USER:\$PASS@${repo}"
        sh "git add ${appDir}/package.json ${appDir}/package-lock.json"
        sh 'git commit -m "ci: version bump"'
        sh "git push origin HEAD:${branch}"
    }
}