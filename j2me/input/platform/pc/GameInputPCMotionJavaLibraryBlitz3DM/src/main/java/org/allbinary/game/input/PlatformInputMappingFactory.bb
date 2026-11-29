; jpackage org.allbinary.game.input
; jclass PlatformInputMappingFactory extends Object
; jfield PlatformInputMappingFactory logUtil inputToGameKeyMapping
Global PlatformInputMappingFactory__sinit% = 0
Global PlatformInputMappingFactory__sv_instance% = 0
Function PlatformInputMappingFactory__sget_instance%()
    PlatformInputMappingFactory__clinit()
    Return PlatformInputMappingFactory__sv_instance
    Return 0
End Function
Function PlatformInputMappingFactory__sset_instance%(v%)
    PlatformInputMappingFactory__clinit()
    PlatformInputMappingFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PlatformInputMappingFactory__clinit%()
    If (PlatformInputMappingFactory__sinit <> 0) Then
        Return 0
    EndIf
    PlatformInputMappingFactory__sinit = 1
    Object__clinit()
    PlatformInputMappingFactory__sv_instance = PlatformInputMappingFactory__new_0()
    Return 0
    Return 0
End Function
Function PlatformInputMappingFactory__initFields%(this%)
    PlatformInputMappingFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlatformInputMappingFactory__uset_inputToGameKeyMapping(this, PersistentInputMapping__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlatformInputMappingFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformInputMappingFactory__initFields(this)
    Return 0
End Function
Function PlatformInputMappingFactory__new_0%()
    Local this%
    PlatformInputMappingFactory__clinit()
    this = jnew(jcid_PlatformInputMappingFactory, jsize_PlatformInputMappingFactory)
    PlatformInputMappingFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlatformInputMappingFactory__s_getInstance_0%()
    PlatformInputMappingFactory__clinit()
    Return PlatformInputMappingFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PlatformInputMappingFactory__m_getPersistentInputMappingInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        If (PlatformInputMappingFactory__uget_inputToGameKeyMapping(this) = PersistentInputMapping__s_getNullInstance_0()) Then
            PlatformInputMappingFactory__uset_inputToGameKeyMapping(this, MotionLaptopGameInputMapping__new_0())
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
        jm_put_4__hSOSU(PlatformInputMappingFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformInputMappingFactory__uget_inputToGameKeyMapping(this)
    Return 0
    Return 0
End Function

