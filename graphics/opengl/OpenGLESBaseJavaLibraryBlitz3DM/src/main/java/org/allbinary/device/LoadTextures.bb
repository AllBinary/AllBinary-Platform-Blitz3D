; jpackage org.allbinary.device
; jclass LoadTextures extends Object
Global LoadTextures__sinit% = 0
Function LoadTextures__clinit%()
    If (LoadTextures__sinit <> 0) Then
        Return 0
    EndIf
    LoadTextures__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LoadTextures__initFields%(this%)
    Return 0
    Return 0
End Function
Function LoadTextures__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LoadTextures__initFields(this)
    Return 0
End Function
Function LoadTextures__new_0%()
    Local this%
    LoadTextures__clinit()
    this = jnew(jcid_LoadTextures, jsize_LoadTextures)
    LoadTextures__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LoadTextures__m_load_1__pO%(this%, p_gl%)
    Local l_gl%
    l_gl = p_gl
    Return 0
    Return 0
End Function

