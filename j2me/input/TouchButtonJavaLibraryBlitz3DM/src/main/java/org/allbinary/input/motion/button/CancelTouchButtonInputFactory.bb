; jpackage org.allbinary.input.motion.button
; jclass CancelTouchButtonInputFactory extends Object
; jfield CancelTouchButtonInputFactory cancelInputArray
Global CancelTouchButtonInputFactory__sinit% = 0
Global CancelTouchButtonInputFactory__sv_instance% = 0
Function CancelTouchButtonInputFactory__sget_instance%()
    CancelTouchButtonInputFactory__clinit()
    Return CancelTouchButtonInputFactory__sv_instance
    Return 0
End Function
Function CancelTouchButtonInputFactory__sset_instance%(v%)
    CancelTouchButtonInputFactory__clinit()
    CancelTouchButtonInputFactory__sv_instance = v
    Return v
    Return 0
End Function
Function CancelTouchButtonInputFactory__clinit%()
    If (CancelTouchButtonInputFactory__sinit <> 0) Then
        Return 0
    EndIf
    CancelTouchButtonInputFactory__sinit = 1
    Object__clinit()
    CancelTouchButtonInputFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function CancelTouchButtonInputFactory__initFields%(this%)
    CancelTouchButtonInputFactory__uset_cancelInputArray(this, jr_newArray(jgetf_MAX(InputFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CancelTouchButtonInputFactory__s_getInstance_0%()
    CancelTouchButtonInputFactory__clinit()
    If (CancelTouchButtonInputFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        CancelTouchButtonInputFactory__sset_instance(CancelTouchButtonInputFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return CancelTouchButtonInputFactory__sget_instance()
    Return 0
    Return 0
End Function
Function CancelTouchButtonInputFactory__init_0%(this%)
    Local l_basicTouchInputFactory%, l_index%, jfirst_N67580%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CancelTouchButtonInputFactory__initFields(this)
    l_basicTouchInputFactory = BasicTouchInputFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(CancelTouchButtonInputFactory__uget_cancelInputArray(this)) - 1)
    jfirst_N67580 = 1
    Repeat
        If (Not jfirst_N67580) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67580 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(CancelTouchButtonInputFactory__uget_cancelInputArray(this), l_index, jgetf_NONE(l_basicTouchInputFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(CancelTouchButtonInputFactory__uget_cancelInputArray(this), jm_getSourceId_0(jgetf_UP(l_basicTouchInputFactory)), jgetf_DOWN(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(CancelTouchButtonInputFactory__uget_cancelInputArray(this), jm_getSourceId_0(jgetf_DOWN(l_basicTouchInputFactory)), jgetf_UP(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(CancelTouchButtonInputFactory__uget_cancelInputArray(this), jm_getSourceId_0(jgetf_LEFT(l_basicTouchInputFactory)), jgetf_RIGHT(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(CancelTouchButtonInputFactory__uget_cancelInputArray(this), jm_getSourceId_0(jgetf_RIGHT(l_basicTouchInputFactory)), jgetf_LEFT(l_basicTouchInputFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CancelTouchButtonInputFactory__new_0%()
    Local this%
    CancelTouchButtonInputFactory__clinit()
    this = jnew(jcid_CancelTouchButtonInputFactory, jsize_CancelTouchButtonInputFactory)
    CancelTouchButtonInputFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CancelTouchButtonInputFactory__m_getCancel_1__pO%(this%, p_touchButtonInput%)
    Local l_touchButtonInput%
    l_touchButtonInput = p_touchButtonInput
    Return jr_aget(CancelTouchButtonInputFactory__uget_cancelInputArray(this), jm_getSourceId_0(l_touchButtonInput))
    Return 0
    Return 0
End Function

