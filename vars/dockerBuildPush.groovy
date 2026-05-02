def call(Map config = [:]) {

    sh """

    echo "Building Docker Image"

    docker build -t ${config.imageName}:${config.imageTag} .

    docker tag ${config.imageName}:${config.imageTag} \
    us-central1-docker.pkg.dev/${config.projectId}/${config.repoName}/${config.imageName}:${config.imageTag}

    docker push \
    us-central1-docker.pkg.dev/${config.projectId}/${config.repoName}/${config.imageName}:${config.imageTag}

    """
}
