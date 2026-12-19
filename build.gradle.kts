defaultTasks("clean", "build")

tasks.wrapper {
    gradleVersion = "9.9.4"
    distributionType = Wrapper.DistributionType.ALL
}
