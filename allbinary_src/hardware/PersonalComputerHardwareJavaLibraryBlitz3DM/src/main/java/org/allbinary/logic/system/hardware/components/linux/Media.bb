; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass Media extends Object implements HardwareComponentInterface MediaInterface
; jfield Media data
Global Media__sinit% = 0
Function Media__clinit%()
    If (Media__sinit <> 0) Then
        Return 0
    EndIf
    Media__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Media__initFields%(this%)
    Return 0
    Return 0
End Function
Function Media__init_1%(this%, p_data%)
    Local l_data%
    l_data = p_data
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Media__initFields(this)
    Media__uset_data(this, l_data)
    Return 0
    Return 0
End Function
Function Media__new_1%(p_data%)
    Local this%
    Media__clinit()
    this = jnew(jcid_Media, jsize_Media)
    Media__init_1(this, p_data)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Media__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function Media__m_toString_0%(this%)
    Return Media__uget_data(this)
    Return 0
    Return 0
End Function

