; jpackage org.allbinary.input.motion.button
; jclass TouchScreenType extends Object
; jfield TouchScreenType name
Global TouchScreenType__sinit% = 0
Function TouchScreenType__clinit%()
    If (TouchScreenType__sinit <> 0) Then
        Return 0
    EndIf
    TouchScreenType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TouchScreenType__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchScreenType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchScreenType__initFields(this)
    TouchScreenType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function TouchScreenType__new_1%(p_name%)
    Local this%
    TouchScreenType__clinit()
    this = jnew(jcid_TouchScreenType, jsize_TouchScreenType)
    TouchScreenType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchScreenType__m_getName_0%(this%)
    Return TouchScreenType__uget_name(this)
    Return 0
    Return 0
End Function
Function TouchScreenType__m_toString_0%(this%)
    Return jm_getName_0(this)
    Return 0
    Return 0
End Function

