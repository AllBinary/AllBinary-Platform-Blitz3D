; jpackage org.allbinary.graphics.threed
; jclass GLHolder extends Object
; jfield GLHolder isCreated
Global GLHolder__sinit% = 0
Function GLHolder__clinit%()
    If (GLHolder__sinit <> 0) Then
        Return 0
    EndIf
    GLHolder__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GLHolder__initFields%(this%)
    GLHolder__uset_isCreated(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GLHolder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GLHolder__initFields(this)
    Return 0
    Return 0
End Function
Function GLHolder__new_0%()
    Local this%
    GLHolder__clinit()
    this = jnew(jcid_GLHolder, jsize_GLHolder)
    GLHolder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GLHolder__m_runOnSurfaceCreated_1__pO%(this%, p_renderer%)
    Local l_renderer%
    l_renderer = p_renderer
    Return 0
    Return 0
End Function
Function GLHolder__m_runOnSurfaceChanged_3__pOII%(this%, p_renderer%, p_width%, p_height%)
    Local l_renderer%, l_width%, l_height%
    l_renderer = p_renderer
    l_width = p_width
    l_height = p_height
    Return 0
    Return 0
End Function
Function GLHolder__m_run_1__pO%(this%, p_renderer%)
    Local l_renderer%
    l_renderer = p_renderer
    Return 0
    Return 0
End Function

