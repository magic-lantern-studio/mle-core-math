QT -= gui

TEMPLATE = lib
DEFINES += MLMATH_LIBRARY

# The Debug library is named libmlmathd, so that both can be installed.
TARGET = mlmath
CONFIG(debug, debug|release) {
    TARGET = mlmathd
    DEFINES += MLE_DEBUG
}
VERSION = 1.0.0

CONFIG += c++11

# The following define makes your compiler emit warnings if you use
# any Qt feature that has been marked deprecated (the exact warnings
# depend on your compiler). Please consult the documentation of the
# deprecated API in order to know how to port your code away from it.
DEFINES += QT_DEPRECATED_WARNINGS

DEFINES += MLMATH_EXPORTS ML_MATH_DEBUG=0 ML_FIXED_POINT=0

# MLE_ROOT, /opt/MagicLantern if not set, has the headers of the other
# libraries and takes the install.
MLE_ROOT = $$(MLE_ROOT)
isEmpty(MLE_ROOT): MLE_ROOT = /opt/MagicLantern

INCLUDEPATH += $$PWD/../../common/include $$MLE_ROOT/include

# You can also make your code fail to compile if it uses deprecated APIs.
# In order to do so, uncomment the following line.
# You can also select to disable deprecated APIs only up to a certain version of Qt.
#DEFINES += QT_DISABLE_DEPRECATED_BEFORE=0x060000    # disables all the APIs deprecated before Qt 6.0.0

SOURCES += \
    $$PWD/../../common/src/asine.cxx \
    $$PWD/../../common/src/atan.cxx \
    $$PWD/../../common/src/fixed.cxx \
    $$PWD/../../common/src/recip.cxx \
    $$PWD/../../common/src/rotation.cxx \
    $$PWD/../../common/src/scalar.cxx \
    $$PWD/../../common/src/sine.cxx \
    $$PWD/../../common/src/sqrt.cxx \
    $$PWD/../../common/src/transfrm.cxx \
    $$PWD/../../common/src/vector.cxx

HEADERS += \
    $$PWD/../../common/include/math/3dmath.h \
    $$PWD/../../common/include/math/angle.h \
    $$PWD/../../common/include/math/asine.h \
    $$PWD/../../common/include/math/atan.h \
    $$PWD/../../common/include/math/mlmath.h \
    $$PWD/../../common/include/math/recip.h \
    $$PWD/../../common/include/math/rotation.h \
    $$PWD/../../common/include/math/scalar.h \
    $$PWD/../../common/include/math/sine.h \
    $$PWD/../../common/include/math/sqrt.h \
    $$PWD/../../common/include/math/transfrm.h \
    $$PWD/../../common/include/math/trig.h \
    $$PWD/../../common/include/math/vector.h

# Make the static library too, from the objects of the shared one.
unix {
    STATIC_LIB = lib$${TARGET}.a
    QMAKE_POST_LINK = $(DEL_FILE) $$STATIC_LIB && $(AR) $$STATIC_LIB $(OBJECTS)
    QMAKE_CLEAN += $$STATIC_LIB
}

# Default rules for deployment, into MLE_ROOT.
unix {
    target.path = $$MLE_ROOT/lib
    staticlib.path = $$MLE_ROOT/lib
    staticlib.files = $$OUT_PWD/$$STATIC_LIB
    staticlib.CONFIG += no_check_exist
    headers.path = $$MLE_ROOT/include/math
    headers.files = $$HEADERS
    INSTALLS += target staticlib headers
}
