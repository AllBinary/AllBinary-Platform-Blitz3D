; jpackage org.allbinary.image.opengles
; jclass OpenGLImageUtilBase extends Object
Global OpenGLImageUtilBase__sinit% = 0
Function OpenGLImageUtilBase__clinit%()
    If (OpenGLImageUtilBase__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLImageUtilBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function OpenGLImageUtilBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLImageUtilBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLImageUtilBase__initFields(this)
    Return 0
End Function
Function OpenGLImageUtilBase__new_0%()
    Local this%
    OpenGLImageUtilBase__clinit()
    this = jnew(jcid_OpenGLImageUtilBase, jsize_OpenGLImageUtilBase)
    OpenGLImageUtilBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLImageUtilBase__m_paint_3__pOOI%(this%, p_alphaBitmap%, p_originalBitmap%, p_index%)
    Local l_alphaBitmap%, l_originalBitmap%, l_index%
    l_alphaBitmap = p_alphaBitmap
    l_originalBitmap = p_originalBitmap
    l_index = p_index
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLImageUtilBase__m_paint_4__pOOIO%(this%, p_colorBitmap%, p_originalBitmap%, p_alpha%, p_basicColor%)
    Local l_colorBitmap%, l_originalBitmap%, l_alpha%, l_basicColor%
    l_colorBitmap = p_colorBitmap
    l_originalBitmap = p_originalBitmap
    l_alpha = p_alpha
    l_basicColor = p_basicColor
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLImageUtilBase__m_createImage_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLImageUtilBase__m_createImageFromInputStream_1__pO%(this%, p_inputStream%)
    Local l_inputStream%
    l_inputStream = p_inputStream
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

