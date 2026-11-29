; jpackage org.allbinary.media.audio
; jclass BaseSoundsFactory extends Object implements SoundsFactoryInterface
; jfield BaseSoundsFactory initialized
Global BaseSoundsFactory__sinit% = 0
Function BaseSoundsFactory__clinit%()
    If (BaseSoundsFactory__sinit <> 0) Then
        Return 0
    EndIf
    BaseSoundsFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseSoundsFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseSoundsFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseSoundsFactory__initFields(this)
    Return 0
End Function
Function BaseSoundsFactory__new_0%()
    Local this%
    BaseSoundsFactory__clinit()
    this = jnew(jcid_BaseSoundsFactory, jsize_BaseSoundsFactory)
    BaseSoundsFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseSoundsFactory__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function BaseSoundsFactory__m_getSoundInterfaceArray_0%(this%)
    Return jr_newArray(0)
    Return 0
    Return 0
End Function
Function BaseSoundsFactory__m_setInitialized_1__pZ%(this%, p_initialized%)
    Local l_initialized%
    l_initialized = p_initialized
    BaseSoundsFactory__uset_initialized(this, l_initialized)
    Return 0
    Return 0
End Function
Function BaseSoundsFactory__m_isInitialized_0%(this%)
    Return BaseSoundsFactory__uget_initialized(this)
    Return 0
    Return 0
End Function

