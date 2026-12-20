package cat.freya.lodestone.shadow

class ShadowArguments {
    val relocations = mutableListOf<String>()
    var includeKotlin = false
    var includeProjectName = false
    var includeGitCommitForSnapshots = false
    var extraVersion = ""
}
