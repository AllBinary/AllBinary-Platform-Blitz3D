; jpackage org.allbinary.game.configuration
; jclass GameOptionsFormFactory extends Object
; jfield GameOptionsFormFactory logUtil
Global GameOptionsFormFactory__sinit% = 0
Global GameOptionsFormFactory__sv_instance% = 0
Function GameOptionsFormFactory__sget_instance%()
    GameOptionsFormFactory__clinit()
    Return GameOptionsFormFactory__sv_instance
    Return 0
End Function
Function GameOptionsFormFactory__sset_instance%(v%)
    GameOptionsFormFactory__clinit()
    GameOptionsFormFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameOptionsFormFactory__clinit%()
    If (GameOptionsFormFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameOptionsFormFactory__sinit = 1
    Object__clinit()
    GameOptionsFormFactory__sv_instance = GameOptionsFormFactory__new_0()
    Return 0
    Return 0
End Function
Function GameOptionsFormFactory__initFields%(this%)
    GameOptionsFormFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameOptionsFormFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameOptionsFormFactory__initFields(this)
    Return 0
    Return 0
End Function
Function GameOptionsFormFactory__new_0%()
    Local this%
    GameOptionsFormFactory__clinit()
    this = jnew(jcid_GameOptionsFormFactory, jsize_GameOptionsFormFactory)
    GameOptionsFormFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameOptionsFormFactory__s_getInstance_0%()
    GameOptionsFormFactory__clinit()
    Return GameOptionsFormFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GameOptionsFormFactory__m_init_4__pOSOO%(this%, p_commandListener%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_commandListener%, l_title%, l_backgrounBasicColor%, l_foregroundBasicColor%, jt_0%
    Local l_e%, l_commonStrings%
    l_commandListener = p_commandListener
    l_title = p_title
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    Repeat
        Return GameOptionsForm__new_4(l_commandListener, l_title, l_backgrounBasicColor, l_foregroundBasicColor)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(GameOptionsFormFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_INIT(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return CommandForm__s_getNullCommandForm_0()
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

