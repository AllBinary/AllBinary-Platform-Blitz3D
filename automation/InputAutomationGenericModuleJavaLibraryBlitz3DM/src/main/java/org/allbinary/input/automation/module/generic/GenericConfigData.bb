; jpackage org.allbinary.input.automation.module.generic
; jclass GenericConfigData extends Object
Global GenericConfigData__sinit% = 0
Global GenericConfigData__sv_RELATIVE_PATH% = 0
Function GenericConfigData__sget_RELATIVE_PATH%()
    GenericConfigData__clinit()
    Return GenericConfigData__sv_RELATIVE_PATH
    Return 0
End Function
Function GenericConfigData__sset_RELATIVE_PATH%(v%)
    GenericConfigData__clinit()
    GenericConfigData__sv_RELATIVE_PATH = v
    Return v
    Return 0
End Function
Global GenericConfigData__sv_CONFIG_PATH% = 0
Function GenericConfigData__sget_CONFIG_PATH%()
    GenericConfigData__clinit()
    Return GenericConfigData__sv_CONFIG_PATH
    Return 0
End Function
Function GenericConfigData__sset_CONFIG_PATH%(v%)
    GenericConfigData__clinit()
    GenericConfigData__sv_CONFIG_PATH = v
    Return v
    Return 0
End Function
Global GenericConfigData__sv_MODULE_RELATIVE_PATH% = 0
Function GenericConfigData__sget_MODULE_RELATIVE_PATH%()
    GenericConfigData__clinit()
    Return GenericConfigData__sv_MODULE_RELATIVE_PATH
    Return 0
End Function
Function GenericConfigData__sset_MODULE_RELATIVE_PATH%(v%)
    GenericConfigData__clinit()
    GenericConfigData__sv_MODULE_RELATIVE_PATH = v
    Return v
    Return 0
End Function
Global GenericConfigData__sv_GAME_MODULE_RELATIVE_PATH% = 0
Function GenericConfigData__sget_GAME_MODULE_RELATIVE_PATH%()
    GenericConfigData__clinit()
    Return GenericConfigData__sv_GAME_MODULE_RELATIVE_PATH
    Return 0
End Function
Function GenericConfigData__sset_GAME_MODULE_RELATIVE_PATH%(v%)
    GenericConfigData__clinit()
    GenericConfigData__sv_GAME_MODULE_RELATIVE_PATH = v
    Return v
    Return 0
End Function
Global GenericConfigData__sv_MMO_GAME_MODULE_RELATIVE_PATH% = 0
Function GenericConfigData__sget_MMO_GAME_MODULE_RELATIVE_PATH%()
    GenericConfigData__clinit()
    Return GenericConfigData__sv_MMO_GAME_MODULE_RELATIVE_PATH
    Return 0
End Function
Function GenericConfigData__sset_MMO_GAME_MODULE_RELATIVE_PATH%(v%)
    GenericConfigData__clinit()
    GenericConfigData__sv_MMO_GAME_MODULE_RELATIVE_PATH = v
    Return v
    Return 0
End Function
Global GenericConfigData__sv_FREE_MMO_GAME_MODULE_RELATIVE_PATH% = 0
Function GenericConfigData__sget_FREE_MMO_GAME_MODULE_RELATIVE_PATH%()
    GenericConfigData__clinit()
    Return GenericConfigData__sv_FREE_MMO_GAME_MODULE_RELATIVE_PATH
    Return 0
End Function
Function GenericConfigData__sset_FREE_MMO_GAME_MODULE_RELATIVE_PATH%(v%)
    GenericConfigData__clinit()
    GenericConfigData__sv_FREE_MMO_GAME_MODULE_RELATIVE_PATH = v
    Return v
    Return 0
End Function
Function GenericConfigData__clinit%()
    If (GenericConfigData__sinit <> 0) Then
        Return 0
    EndIf
    GenericConfigData__sinit = 1
    Object__clinit()
    GenericConfigData__sv_RELATIVE_PATH = jr_str(jls_0374ec857381230f)
    GenericConfigData__sv_CONFIG_PATH = jr_str(jls_9188fad2c781380b)
    GenericConfigData__sv_MODULE_RELATIVE_PATH = jr_concat(jr_concat(GenericConfigData__sget_RELATIVE_PATH(), GenericConfigData__sget_CONFIG_PATH()), jr_str(jls_8d231ebb97f52dc1))
    GenericConfigData__sv_GAME_MODULE_RELATIVE_PATH = jr_concat(GenericConfigData__sget_MODULE_RELATIVE_PATH(), jr_str(jls_37c6514aeece9529))
    GenericConfigData__sv_MMO_GAME_MODULE_RELATIVE_PATH = jr_concat(GenericConfigData__sget_GAME_MODULE_RELATIVE_PATH(), jr_str(jls_978078f34c753be3))
    GenericConfigData__sv_FREE_MMO_GAME_MODULE_RELATIVE_PATH = jr_str(jls_9020855311d51300)
    Return 0
    Return 0
End Function
Function GenericConfigData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericConfigData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericConfigData__initFields(this)
    Return 0
    Return 0
End Function
Function GenericConfigData__new_0%()
    Local this%
    GenericConfigData__clinit()
    this = jnew(jcid_GenericConfigData, jsize_GenericConfigData)
    GenericConfigData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0374ec857381230f "./"
; jstr jls_37c6514aeece9529 "game/"
; jstr jls_8d231ebb97f52dc1 "allbinary/input/automation/module/"
; jstr jls_9020855311d51300 "free/"
; jstr jls_9188fad2c781380b "modules/configs/"
; jstr jls_978078f34c753be3 "mmog/"

