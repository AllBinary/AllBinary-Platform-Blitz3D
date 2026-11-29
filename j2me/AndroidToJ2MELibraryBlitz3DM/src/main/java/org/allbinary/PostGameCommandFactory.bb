; jpackage org.allbinary
; jclass PostGameCommandFactory extends Object
Global PostGameCommandFactory__sinit% = 0
Global PostGameCommandFactory__sv_instance% = 0
Function PostGameCommandFactory__sget_instance%()
    PostGameCommandFactory__clinit()
    Return PostGameCommandFactory__sv_instance
    Return 0
End Function
Function PostGameCommandFactory__sset_instance%(v%)
    PostGameCommandFactory__clinit()
    PostGameCommandFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PostGameCommandFactory__clinit%()
    If (PostGameCommandFactory__sinit <> 0) Then
        Return 0
    EndIf
    PostGameCommandFactory__sinit = 1
    Object__clinit()
    PostGameCommandFactory__sv_instance = PostGameCommandFactory__new_0()
    Return 0
    Return 0
End Function
Function PostGameCommandFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PostGameCommandFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PostGameCommandFactory__initFields(this)
    Return 0
End Function
Function PostGameCommandFactory__new_0%()
    Local this%
    PostGameCommandFactory__clinit()
    this = jnew(jcid_PostGameCommandFactory, jsize_PostGameCommandFactory)
    PostGameCommandFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PostGameCommandFactory__s_getInstance_0%()
    PostGameCommandFactory__clinit()
    Return PostGameCommandFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PostGameCommandFactory__m_addCommands_1__pO%(this%, p_canvas%)
    Local l_canvas%, l_operatingSystemInterface%, l_gameCommandsFactory%
    l_canvas = p_canvas
    l_operatingSystemInterface = jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameCommandsFactory = GameCommandsFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isOverScan_0(l_operatingSystemInterface) = 0) Then
        jm_addCommand_1__hU(l_canvas, jgetf_TOGGLE_KEYBOARD(l_gameCommandsFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_addCommands_1__hO(MultiPlayerGameFeatureFactory__s_getInstance_0(), l_canvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

