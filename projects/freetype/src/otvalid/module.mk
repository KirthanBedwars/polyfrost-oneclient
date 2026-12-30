#
# FreeType 2 otvalid module definition
#




FTMODULE_H_COMMANDS += OTVALID_MODULE

define OTVALID_MODULE
$(OPEN_DRIVER) FT_Module_Class, otv_module_class $(CLOSE_DRIVER)
$(ECHO_DRIVER)otvalid   $(ECHO_DRIVER_DESC)OpenType validation module$(ECHO_DRIVER_DONE)
endef

# EOF
