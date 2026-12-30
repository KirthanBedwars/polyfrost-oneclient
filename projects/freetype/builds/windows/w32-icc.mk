#
# FreeType 2 configuration rules for Win32 + IBM Visual Age C++
#



# default definitions of the export list
#
EXPORTS_LIST      = $(OBJ_DIR)/freetype.def
EXPORTS_OPTIONS   = /DEF:$(EXPORTS_LIST)
APINAMES_OPTIONS := -dfreetype.dll -w

include $(TOP_DIR)/builds/windows/win32-def.mk
include $(TOP_DIR)/builds/compiler/visualage.mk

# include linking instructions
include $(TOP_DIR)/builds/link_dos.mk


# EOF
