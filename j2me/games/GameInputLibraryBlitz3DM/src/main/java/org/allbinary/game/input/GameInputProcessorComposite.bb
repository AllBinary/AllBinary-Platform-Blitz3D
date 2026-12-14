; jpackage org.allbinary.game.input
; jclass GameInputProcessorComposite extends PlayerGameInput
; jfield GameInputProcessorComposite name gameInputProcessorInterface NAME_LABEL
Global GameInputProcessorComposite__sinit% = 0
Function GameInputProcessorComposite__clinit%()
    If (GameInputProcessorComposite__sinit <> 0) Then
        Return 0
    EndIf
    GameInputProcessorComposite__sinit = 1
    PlayerGameInput__clinit()
    Return 0
    Return 0
End Function
Function GameInputProcessorComposite__initFields%(this%)
    GameInputProcessorComposite__uset_NAME_LABEL(this, jr_str(jls_079fbd2be23cfe99))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputProcessorComposite__init_2%(this%, p_name%, p_gameInputProcessorInterface%)
    Local l_name%, l_gameInputProcessorInterface%
    l_name = p_name
    l_gameInputProcessorInterface = p_gameInputProcessorInterface
    PlayerGameInput__init_3(this, BasicArrayListD__new_0(), BasicArrayListD__new_0(), ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputProcessorComposite__initFields(this)
    GameInputProcessorComposite__uset_name(this, l_name)
    GameInputProcessorComposite__uset_gameInputProcessorInterface(this, l_gameInputProcessorInterface)
    Return 0
    Return 0
End Function
Function GameInputProcessorComposite__new_2%(p_name%, p_gameInputProcessorInterface%)
    Local this%
    GameInputProcessorComposite__clinit()
    this = jnew(jcid_GameInputProcessorComposite, jsize_GameInputProcessorComposite)
    GameInputProcessorComposite__init_2(this, p_name, p_gameInputProcessorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputProcessorComposite__m_update_0%(this%)
    Local l_list%, jt_0%, l_e%
    Repeat
        l_list = jm_getGameKeyEventList_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_onInput_1__hO__xBasicArrayList(GameInputProcessorComposite__uget_gameInputProcessorInterface(this), l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(GameInputProcessorComposite__uget_logUtil(this), jgetf_EXCEPTION(GameInputProcessorComposite__uget_commonStrings(this)), this, jgetf_UPDATE(GameInputProcessorComposite__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputProcessorComposite__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), PlayerGameInput__m_toString_0(this)), GameInputProcessorComposite__uget_NAME_LABEL(this)), GameInputProcessorComposite__uget_name(this)))
    Return 0
    Return 0
End Function
; jstr jls_079fbd2be23cfe99 " GameInputProcessorInterface: "

