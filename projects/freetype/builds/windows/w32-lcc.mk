#
# FreeType 2 configuration rules for Win32 + LCC
#




SEP := /
include $(TOP_DIR)/builds/windows/win32-def.mk
include $(TOP_DIR)/builds/compiler/win-lcc.mk

# include linking instructions
include $(TOP_DIR)/builds/link_dos.mk

# EOF

