#
# FreeType 2 configuration rules for Win32 + GCC
#
#   Development version without optimizations.
#




# NOTE: This version requires that GNU Make is invoked from the Windows
#       Shell (_not_ Cygwin BASH)!
#

DEVEL_DIR := $(TOP_DIR)/devel

include $(TOP_DIR)/builds/windows/win32-def.mk

include $(TOP_DIR)/builds/compiler/gcc-dev.mk

# include linking instructions
include $(TOP_DIR)/builds/link_dos.mk


# EOF
