# Security policy

- Do not commit Termux session transcripts, private keys, GitHub tokens, passwords or personal rootfs backups.
- The app requests Termux command execution only through Termux's explicit `RUN_COMMAND` permission.
- Review scripts before running them. Linux distribution install scripts download root filesystems from upstream registries.
- Report security issues privately to the repository maintainer rather than opening a public issue containing exploit details.
