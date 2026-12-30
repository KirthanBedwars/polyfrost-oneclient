#
# FreeType 2 configuration rules for OS/2 + GCC
#
#   Development version without optimizations.
#




DEVEL_DIR := $(TOP_DIR)/devel

# include OS/2-specific definitions
include $(TOP_DIR)/builds/os2/os2-def.mk

# include gcc-specific definitions
include $(TOP_DIR)/builds/compiler/gcc-dev.mk

# include linking instructions
include $(TOP_DIR)/builds/link_dos.mk


# EOF
