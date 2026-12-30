#
# FreeType 2 Configuration rules for Unix + GCC
#
#   Development version without optimizations & libtool
#   and no installation.
#




DEVEL_DIR := $(TOP_DIR)/devel

include $(TOP_DIR)/builds/unix/unixddef.mk
include $(TOP_DIR)/builds/compiler/gcc-dev.mk
include $(TOP_DIR)/builds/link_std.mk


# EOF
