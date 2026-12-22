# Windows 11 unit tests

Google Test unit tests for the static `mlmath` library on 64-bit Windows.
They need Visual Studio 2022 or later with C++, CMake 3.20 or later, Git and
an internet connection, because CMake downloads Google Test.

Build `math/win32/build/msvc17/mlmath.sln` first, which installs `mlmath` into
`MLE_ROOT`. It needs the headers of `mle-core-util` there. Then, from the root
of the repository:

```
cmake -S math/win32/test -B build/mlmath-test -A x64
cmake --build build/mlmath-test --config Debug
ctest --test-dir build/mlmath-test -C Debug --output-on-failure
```

Use `Release` in place of `Debug` to test the Release library.

* The tests use the static libraries in `MLE_ROOT\lib64\tools`, not the DLLs.
* `mlmathtest` holds the tests written for Windows. They run in both
  configurations, although `MlScalar` is a class in the Debug library and a
  `float` in the Release library.
* The `Release` build also compiles the tests in
  `math/linux/libmlmathtest/libmlmathtest`, so a change there affects both
  platforms.
* One test is disabled: `mlPowInt()` returns a negative result for a negative
  base raised to an even power.

The GitHub Action *Unit Tests (Windows 11)* runs these tests after the Windows
build of `master` has completed.
