#
# FreeType 2 Borland C++ on Win32 + debugging
#




DEVEL_DIR := $(TOP_DIR)/devel

include $(TOP_DIR)/builds/windows/win32-def.mk

include $(TOP_DIR)/builds/compiler/bcc-dev.mk

# include linking instructions
include $(TOP_DIR)/builds/link_dos.mk


# EOF
