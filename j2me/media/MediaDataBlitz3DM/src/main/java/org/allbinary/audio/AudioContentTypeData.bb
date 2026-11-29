; jpackage org.allbinary.audio
; jclass AudioContentTypeData extends Object
; jfield AudioContentTypeData name
Global AudioContentTypeData__sinit% = 0
Function AudioContentTypeData__clinit%()
    If (AudioContentTypeData__sinit <> 0) Then
        Return 0
    EndIf
    AudioContentTypeData__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AudioContentTypeData__initFields%(this%)
    Return 0
    Return 0
End Function
Function AudioContentTypeData__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AudioContentTypeData__initFields(this)
    AudioContentTypeData__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function AudioContentTypeData__new_1%(p_name%)
    Local this%
    AudioContentTypeData__clinit()
    this = jnew(jcid_AudioContentTypeData, jsize_AudioContentTypeData)
    AudioContentTypeData__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AudioContentTypeData__m_getName_0%(this%)
    Return AudioContentTypeData__uget_name(this)
    Return 0
    Return 0
End Function

