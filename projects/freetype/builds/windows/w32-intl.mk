#
# FreeType 2 configuration rules for Intel C/C++ on Win32
#



# default definitions of the export list
#
EXPORTS_LIST      = $(OBJ_DIR)/freetype.def
EXPORTS_OPTIONS   = /DEF:$(EXPORTS_LIST)
APINAMES_OPTIONS := -dfreetype.dll -w

include $(TOP_DIR)/builds/windows/win32-def.mk
include $(TOP_DIR)/builds/compiler/intelc.mk

# include linking instructions
include $(TOP_DIR)/builds/link_dos.mk


# EOF
