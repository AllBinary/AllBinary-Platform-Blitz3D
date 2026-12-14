; jpackage org.allbinary.graphics.opengles.renderer
; jclass AllBinaryRendererBase3 extends Object
; jfield AllBinaryRendererBase3 list
Global AllBinaryRendererBase3__sinit% = 0
Function AllBinaryRendererBase3__clinit%()
    If (AllBinaryRendererBase3__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryRendererBase3__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryRendererBase3__initFields%(this%)
    AllBinaryRendererBase3__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryRendererBase3__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryRendererBase3__initFields(this)
    Return 0
End Function
Function AllBinaryRendererBase3__new_0%()
    Local this%
    AllBinaryRendererBase3__clinit()
    this = jnew(jcid_AllBinaryRendererBase3, jsize_AllBinaryRendererBase3)
    AllBinaryRendererBase3__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryRendererBase3__m_update_1__pO%(this%, p_gl%)
    Local l_gl%, l_openGLESImage%
    l_gl = p_gl
    While (jm_size_0(AllBinaryRendererBase3__uget_list(this)) > 0)
        l_openGLESImage = jm_removeAt_1__hI(AllBinaryRendererBase3__uget_list(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_openGLESImage <> 0) Then
            jm_set_1__hO__xGL10(l_openGLESImage, l_gl)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryRendererBase3__m_add_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    jm_add_1__hO__xImage(AllBinaryRendererBase3__uget_list(this), l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

