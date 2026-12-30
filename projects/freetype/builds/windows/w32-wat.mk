#
# FreeType 2 configuration rules for Watcom C/C++
#



# redefine export symbol definitions
#
EXPORTS_LIST      = $(OBJ_DIR)/watcom-ftexports.lbc
EXPORTS_OPTIONS   = -\"export @$(EXPORTS_LIST)\"-
APINAMES_OPTIONS := -wW

include $(TOP_DIR)/builds/windows/win32-def.mk
include $(TOP_DIR)/builds/compiler/watcom.mk

# include linking instructions
include $(TOP_DIR)/builds/link_dos.mk


# EOF
