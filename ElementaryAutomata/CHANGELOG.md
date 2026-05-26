# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [Unreleased]

### Fixed
- Replaced magic number `375` in `GridPanel` with named constant `WINDOW_SIZE` for clarity
- Fixed aliasing bug in `Grid.next()`: `nextGrid` previously pointed to `blankGrid`, causing both to reference the same array. Removed `blankGrid`; `nextGrid` is now allocated locally each step and copied back with `System.arraycopy`.

## [0.1.0] - 2026-05-25

### Added
- Initial implementation of `Grid`, `Draw`, and `MyProgram`
- Conway's Game of Life rules with configurable survive/birth rule arrays
- Noise seeding via `Grid.noise(int c)`
- Swing-based visualization with `GridPanel`
