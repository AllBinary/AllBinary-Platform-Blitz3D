; jpackage org.allbinary.logic.communication.log.config.type
; jclass LogConfigTypeFactory extends Object
; jfield LogConfigTypeFactory NO_DESCRIPTION INIT_SERVER LOBBY_SERVER GAME_SERVER GAME_SIMULATOR CUSTOM_TYPES
Global LogConfigTypeFactory__sinit% = 0
Global LogConfigTypeFactory__sv_instance% = 0
Function LogConfigTypeFactory__sget_instance%()
    LogConfigTypeFactory__clinit()
    Return LogConfigTypeFactory__sv_instance
    Return 0
End Function
Function LogConfigTypeFactory__sset_instance%(v%)
    LogConfigTypeFactory__clinit()
    LogConfigTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function LogConfigTypeFactory__clinit%()
    If (LogConfigTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__sinit = 1
    Object__clinit()
    LogConfigTypeFactory__sv_instance = LogConfigTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function LogConfigTypeFactory__initFields%(this%)
    LogConfigTypeFactory__uset_NO_DESCRIPTION(this, jr_str(jls_7e22bdd464b2ce30))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_INIT_SERVER(this, LogConfigType__new_2(jr_str(jls_f04c5e3edca5dee0), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_LOBBY_SERVER(this, LogConfigType__new_2(jr_str(jls_336de6cabf720738), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_GAME_SERVER(this, LogConfigType__new_2(jr_str(jls_a18f557df1f015ff), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_GAME_SIMULATOR(this, LogConfigType__new_2(jr_str(jls_0540ea9abb449b10), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__uset_CUSTOM_TYPES(this, LogConfigType__new_2(jr_str(jls_bc360d13985b48ae), LogConfigTypeFactory__uget_NO_DESCRIPTION(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogConfigTypeFactory__s_getInstance_0%()
    LogConfigTypeFactory__clinit()
    Return LogConfigTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
Function LogConfigTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigTypeFactory__initFields(this)
    jm_add_1__hO(LogConfigTypes__sget_LOGGING(), LogConfigTypeFactory__uget_INIT_SERVER(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogConfigTypeFactory__new_0%()
    Local this%
    LogConfigTypeFactory__clinit()
    this = jnew(jcid_LogConfigTypeFactory, jsize_LogConfigTypeFactory)
    LogConfigTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0540ea9abb449b10 "Game Simulator"
; jstr jls_336de6cabf720738 "Lobby Server"
; jstr jls_7e22bdd464b2ce30 "No Description"
; jstr jls_a18f557df1f015ff "Game Server"
; jstr jls_bc360d13985b48ae "Custom Types"
; jstr jls_f04c5e3edca5dee0 "Init Server"

