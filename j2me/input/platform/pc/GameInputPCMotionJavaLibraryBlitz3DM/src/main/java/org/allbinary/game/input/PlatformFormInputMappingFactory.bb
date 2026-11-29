; jpackage org.allbinary.game.input
; jclass PlatformFormInputMappingFactory extends Object
; jfield PlatformFormInputMappingFactory logUtil inputToGameKeyMapping
Global PlatformFormInputMappingFactory__sinit% = 0
Global PlatformFormInputMappingFactory__sv_instance% = 0
Function PlatformFormInputMappingFactory__sget_instance%()
    PlatformFormInputMappingFactory__clinit()
    Return PlatformFormInputMappingFactory__sv_instance
    Return 0
End Function
Function PlatformFormInputMappingFactory__sset_instance%(v%)
    PlatformFormInputMappingFactory__clinit()
    PlatformFormInputMappingFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PlatformFormInputMappingFactory__clinit%()
    If (PlatformFormInputMappingFactory__sinit <> 0) Then
        Return 0
    EndIf
    PlatformFormInputMappingFactory__sinit = 1
    Object__clinit()
    PlatformFormInputMappingFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function PlatformFormInputMappingFactory__initFields%(this%)
    PlatformFormInputMappingFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlatformFormInputMappingFactory__uset_inputToGameKeyMapping(this, InputToGameKeyMapping__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlatformFormInputMappingFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformFormInputMappingFactory__initFields(this)
    Return 0
End Function
Function PlatformFormInputMappingFactory__new_0%()
    Local this%
    PlatformFormInputMappingFactory__clinit()
    this = jnew(jcid_PlatformFormInputMappingFactory, jsize_PlatformFormInputMappingFactory)
    PlatformFormInputMappingFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlatformFormInputMappingFactory__s_getInstance_0%()
    PlatformFormInputMappingFactory__clinit()
    If (PlatformFormInputMappingFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        PlatformFormInputMappingFactory__sset_instance(PlatformFormInputMappingFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return PlatformFormInputMappingFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PlatformFormInputMappingFactory__m_getOrCreate_0%(this%)
    Local l_pcKeyFactory%, l_inputToGameKeyMapping%, l_gameKeyFactory%, l_basicTouchInputFactory%
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        If (PlatformFormInputMappingFactory__uget_inputToGameKeyMapping(this) = InputToGameKeyMapping__s_getNullInstance_0()) Then
            l_pcKeyFactory = PCKeyFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_inputToGameKeyMapping = InputToGameKeyMapping__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_gameKeyFactory = GameKeyFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_basicTouchInputFactory = BasicTouchInputFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf_DPAD_UP(l_pcKeyFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf_DPAD_DOWN(l_pcKeyFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf_DPAD_LEFT(l_pcKeyFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf_DPAD_RIGHT(l_pcKeyFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM1(l_gameKeyFactory), jgetf_ENTER(l_pcKeyFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf_UP(l_basicTouchInputFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf_LEFT(l_basicTouchInputFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf_RIGHT(l_basicTouchInputFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf_DOWN(l_basicTouchInputFactory))
            If (jexc <> 0) Then
                Exit
            EndIf
            PlatformFormInputMappingFactory__uset_inputToGameKeyMapping(this, l_inputToGameKeyMapping)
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
        jm_put_4__hSOSU(PlatformFormInputMappingFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlatformFormInputMappingFactory__uget_inputToGameKeyMapping(this)
    Return 0
    Return 0
End Function

