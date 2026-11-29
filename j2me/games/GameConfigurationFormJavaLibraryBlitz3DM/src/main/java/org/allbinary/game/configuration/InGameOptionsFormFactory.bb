; jpackage org.allbinary.game.configuration
; jclass InGameOptionsFormFactory extends Object
; jfield InGameOptionsFormFactory logUtil SINGLETON
Global InGameOptionsFormFactory__sinit% = 0
Global InGameOptionsFormFactory__sv_instance% = 0
Function InGameOptionsFormFactory__sget_instance%()
    InGameOptionsFormFactory__clinit()
    Return InGameOptionsFormFactory__sv_instance
    Return 0
End Function
Function InGameOptionsFormFactory__sset_instance%(v%)
    InGameOptionsFormFactory__clinit()
    InGameOptionsFormFactory__sv_instance = v
    Return v
    Return 0
End Function
Function InGameOptionsFormFactory__clinit%()
    If (InGameOptionsFormFactory__sinit <> 0) Then
        Return 0
    EndIf
    InGameOptionsFormFactory__sinit = 1
    Object__clinit()
    InGameOptionsFormFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function InGameOptionsFormFactory__initFields%(this%)
    InGameOptionsFormFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InGameOptionsFormFactory__uset_SINGLETON(this, CommandForm__s_getNullCommandForm_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InGameOptionsFormFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InGameOptionsFormFactory__initFields(this)
    Return 0
End Function
Function InGameOptionsFormFactory__new_0%()
    Local this%
    InGameOptionsFormFactory__clinit()
    this = jnew(jcid_InGameOptionsFormFactory, jsize_InGameOptionsFormFactory)
    InGameOptionsFormFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InGameOptionsFormFactory__s_getInstance_0%()
    InGameOptionsFormFactory__clinit()
    If (InGameOptionsFormFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        InGameOptionsFormFactory__sset_instance(InGameOptionsFormFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return InGameOptionsFormFactory__sget_instance()
    Return 0
    Return 0
End Function
Function InGameOptionsFormFactory__m_init_5__pOOSOO%(this%, p_commandListener%, p_initInterface%, p_title%, p_backgrounBasicColor%, p_foregroundBasicColor%)
    Local l_commandListener%, l_initInterface%, l_title%, l_backgrounBasicColor%, l_foregroundBasicColor%
    Local jt_0%, l_e%, l_commonStrings%
    l_commandListener = p_commandListener
    l_initInterface = p_initInterface
    l_title = p_title
    l_backgrounBasicColor = p_backgrounBasicColor
    l_foregroundBasicColor = p_foregroundBasicColor
    Repeat
        If (InGameOptionsFormFactory__uget_SINGLETON(this) = CommandForm__s_getNullCommandForm_0()) Then
            jm_init_0(l_initInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            InGameOptionsFormFactory__uset_SINGLETON(this, InGameOptionsForm__new_4(l_commandListener, l_title, l_backgrounBasicColor, l_foregroundBasicColor))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(InGameOptionsFormFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_INIT(l_commonStrings), l_e)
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
Function InGameOptionsFormFactory__m_get_0%(this%)
    Return InGameOptionsFormFactory__uget_SINGLETON(this)
    Return 0
    Return 0
End Function

