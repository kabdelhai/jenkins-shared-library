def call(String image, String ec2Instance, String credentialsId) {
    sshagent([credentialsId]) {
        sh "scp -o StrictHostKeyChecking=no server-cmds.sh docker-compose.yaml ${ec2Instance}:"
        sh "ssh -o StrictHostKeyChecking=no ${ec2Instance} 'bash ./server-cmds.sh ${image}'"
    }
}
