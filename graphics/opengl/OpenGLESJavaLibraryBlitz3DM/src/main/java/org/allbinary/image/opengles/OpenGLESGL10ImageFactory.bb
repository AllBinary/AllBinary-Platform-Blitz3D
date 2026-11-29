; jpackage org.allbinary.image.opengles
; jclass OpenGLESGL10ImageFactory extends OpenGLImageFactory
Global OpenGLESGL10ImageFactory__sinit% = 0
Function OpenGLESGL10ImageFactory__clinit%()
    If (OpenGLESGL10ImageFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESGL10ImageFactory__sinit = 1
    OpenGLImageFactory__clinit()
    Return 0
    Return 0
End Function
Function OpenGLESGL10ImageFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESGL10ImageFactory__init_0%(this%)
    OpenGLImageFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESGL10ImageFactory__initFields(this)
    Return 0
End Function
Function OpenGLESGL10ImageFactory__new_0%()
    Local this%
    OpenGLESGL10ImageFactory__clinit()
    this = jnew(jcid_OpenGLESGL10ImageFactory, jsize_OpenGLESGL10ImageFactory)
    OpenGLESGL10ImageFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESGL10ImageFactory__m_getInstance_3__pOOO%(this%, p_image%, p_bitmapFactory%, p_textureFactory%)
    Local l_image%, l_bitmapFactory%, l_textureFactory%
    l_image = p_image
    l_bitmapFactory = p_bitmapFactory
    l_textureFactory = p_textureFactory
    Return OpenGLESGL10Image__new_3(l_image, l_bitmapFactory, l_textureFactory)
    Return 0
    Return 0
End Function

