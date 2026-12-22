def call (String appDir) {
    dir(appDir) {
        sh 'npm version minor --no-git-tag-version'
        def matcher = readFile('package.json') =~ '"version": "(.+)"'
        def version = matcher[0][1]
        matcher = null
        env.IMAGE_VERSION = "$version-$BUILD_NUMBER"
        echo "New version: ${env.IMAGE_VERSION}"
    }
}