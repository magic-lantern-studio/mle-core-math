# COPYRIGHT_BEGIN
#
# The MIT License (MIT)
#
# Copyright (c) 2026 Wizzer Works
#
# Permission is hereby granted, free of charge, to any person obtaining a copy
# of this software and associated documentation files (the "Software"), to deal
# in the Software without restriction, including without limitation the rights
# to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
# copies of the Software, and to permit persons to whom the Software is
# furnished to do so, subject to the following conditions:
#
# The above copyright notice and this permission notice shall be included in all
# copies or substantial portions of the Software.
#
# THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
# IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
# FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
# AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
# LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
# OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
# SOFTWARE.
#
#  For information concerning this header file, contact Mark S. Millard,
#  of Wizzer Works at msm@wizzerworks.com.
#
#  More information concerning Wizzer Works may be found at
#
#      http://www.wizzerworks.com
#
# COPYRIGHT_END

# Unit tests of libmlmath for Windows 11, built with Visual Studio 2022 or
# later. See README.md for how to build and run them.

cmake_minimum_required(VERSION 3.20 FATAL_ERROR)

project(mlmath-test VERSION 1.0.0 LANGUAGES CXX)

if (NOT WIN32 OR NOT MSVC)
  message(FATAL_ERROR
    "These tests are for Windows. The Linux tests are in math/linux/libmlmathtest.")
endif()
if (NOT CMAKE_SIZEOF_VOID_P EQUAL 8)
  message(FATAL_ERROR "libmlmath is built for x64. Configure with -A x64.")
endif()

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_EXTENSIONS OFF)
set(CMAKE_CXX_STANDARD_REQUIRED ON)
set(CMAKE_CONFIGURATION_TYPES Debug Release CACHE STRING "" FORCE)

# The static libraries link the C runtime statically. The tests must use the
# same one.
set(CMAKE_MSVC_RUNTIME_LIBRARY "MultiThreaded$<$<CONFIG:Debug>:Debug>")

# The tests run against the static libmlmath that the Debug and Release
# configurations of mlmath.sln install into MLE_ROOT\lib64\tools: mlmathd.lib
# for Debug and mlmath.lib for Release. The headers of mlutil must be there too.
set(MLE_ROOT "$ENV{MLE_ROOT}" CACHE PATH "The Magic Lantern installation to test")
file(TO_CMAKE_PATH "${MLE_ROOT}" root)
set(MLE_LIB_DIR ${root}/lib64/tools)
if (NOT EXISTS ${MLE_LIB_DIR}/mlmath.lib AND NOT EXISTS ${MLE_LIB_DIR}/mlmathd.lib)
  message(FATAL_ERROR
    "Could not find libmlmath in '${MLE_LIB_DIR}'. "
    "Set MLE_ROOT, and build math/win32/build/msvc17/mlmath.sln first.")
endif()
message(STATUS "Using libmlmath in ${MLE_LIB_DIR}")

include(FetchContent)
set(gtest_force_shared_crt OFF CACHE BOOL "" FORCE)
set(INSTALL_GTEST OFF CACHE BOOL "" FORCE)
set(BUILD_GMOCK OFF CACHE BOOL "" FORCE)
FetchContent_Declare(googletest
  GIT_REPOSITORY https://github.com/google/googletest.git
  GIT_TAG v1.17.0
  GIT_SHALLOW ON)
FetchContent_MakeAvailable(googletest)

add_executable(mlmathTest
  mlmathtest/testMlScalarWin32.cxx
  mlmathtest/testMlVectorWin32.cxx
  mlmathtest/testMlTransformWin32.cxx)

# The Linux tests treat MlScalar as a float, which it is only in the Release
# library, so only the Release build compiles them. They are not changed here.
set(linux_tests ../../linux/libmlmathtest/libmlmathtest)
target_sources(mlmathTest PRIVATE
  $<$<CONFIG:Release>:
    ${CMAKE_CURRENT_SOURCE_DIR}/${linux_tests}/testMlVector2.cxx
    ${CMAKE_CURRENT_SOURCE_DIR}/${linux_tests}/testMlVector3.cxx
    ${CMAKE_CURRENT_SOURCE_DIR}/${linux_tests}/testMlVector4.cxx
    ${CMAKE_CURRENT_SOURCE_DIR}/${linux_tests}/testMlTransform.cxx
    ${CMAKE_CURRENT_SOURCE_DIR}/${linux_tests}/testMlRotation.cxx>)

# The definitions of the "Tools Float" configurations in mlmath.vcxproj.
target_compile_definitions(mlmathTest PRIVATE
  _WINDOWS
  ML_CDECL
  ML_FIXED_POINT=0
  MLE_NOT_MATH_DLL
  $<IF:$<CONFIG:Debug>,ML_DEBUG;ML_MATH_DEBUG=1,ML_MATH_DEBUG=0>)

# The headers come from the repository, so that they match the tests.
target_include_directories(mlmathTest PRIVATE
  ../../common/include
  ${root}/include)

target_link_libraries(mlmathTest PRIVATE
  ${MLE_LIB_DIR}/mlmath$<$<CONFIG:Debug>:d>.lib
  GTest::gtest_main)

enable_testing()
add_test(NAME mlmath-test COMMAND mlmathTest)
