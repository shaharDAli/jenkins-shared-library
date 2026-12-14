def call() {
    def buildNumber = env.BUILD_NUMBER
    def jobName = env.JOB_NAME
    def buildId = env.BUILD_ID
    def buildURL = env.BUILD_URL

    echo """
        
        ========================================
         BUILD INFORMATION
        ========================================
        Job Name     : ${jobName}
        Build Number : ${buildNumber}
        Build ID     : ${buildId}
        Build URL    : ${buildURL}
        ========================================

    """
}