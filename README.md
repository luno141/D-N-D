# D-&-D

D-&-D is a traditional roguelike dungeon crawler maintained and published by **Luno**.

This repository is the Luno-maintained home of the project in this workspace. It is distributed as free and open-source software and keeps upstream attribution intact for inherited code and assets.

## Ownership and Attribution

- Current repository maintainer: **Luno**
- Package namespace and platform identifiers use `com.luno.dnd`
- Upstream attribution from Pixel Dungeon and related inherited work is intentionally preserved where required

See [NOTICE.md](NOTICE.md) for the project ownership note.

## Building

D-&-D builds for Android, iOS, and desktop targets.

### Desktop debug

```bash
./gradlew desktop:debug
```

### Desktop release

```bash
./gradlew desktop:release
```

Platform-specific setup guides are in the [docs](docs) folder.

## FOSS License

D-&-D is already FOSS. This repository is distributed under [GPL-3.0-or-later](LICENSE.txt), and derivative distributions should keep existing attribution notices intact while publishing corresponding source for their changes.
