No APK is included in this archive.

The environment this rebrand was prepared in cannot build an Android
application: it has no Android SDK platform 37, cannot reach jitpack.io (where
two required dependencies are published), has 2 GB of RAM against a build that
asks Gradle for 6 GB, and has no Rust toolchain. All four are fatal, and each
is documented with its exact error in ../documentation/BUILD_REPORT.md.

The source tree in ../source is complete and rebuildable. To produce the APKs:

    cd source
    ./gradlew :app:assembleDebug                         # debug, arm64-v8a
    ./gradlew :app:assembleRelease -Pluma.allAbis=true    # per-ABI + universal

or push a tag and let .github/workflows/release.yml build, sign and publish
them. See ../documentation/BUILD_REPORT.md §5 and source/docs/BUILDING.md.
