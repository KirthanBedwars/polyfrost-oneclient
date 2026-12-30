#
# FreeType 2 configuration rules for the OS/2 + gcc
#




# include OS/2-specific definitions
include $(TOP_DIR)/builds/os2/os2-def.mk

# include gcc-specific definitions
include $(TOP_DIR)/builds/compiler/gcc.mk

# include linking instructions
include $(TOP_DIR)/builds/link_dos.mk


# EOF
