; jpackage org.allbinary.image.opengles
; jclass OpenGLESGL11VBOImageFactory extends OpenGLImageFactory
Global OpenGLESGL11VBOImageFactory__sinit% = 0
Function OpenGLESGL11VBOImageFactory__clinit%()
    If (OpenGLESGL11VBOImageFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESGL11VBOImageFactory__sinit = 1
    OpenGLImageFactory__clinit()
    Return 0
    Return 0
End Function
Function OpenGLESGL11VBOImageFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESGL11VBOImageFactory__init_0%(this%)
    OpenGLImageFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESGL11VBOImageFactory__initFields(this)
    Return 0
End Function
Function OpenGLESGL11VBOImageFactory__new_0%()
    Local this%
    OpenGLESGL11VBOImageFactory__clinit()
    this = jnew(jcid_OpenGLESGL11VBOImageFactory, jsize_OpenGLESGL11VBOImageFactory)
    OpenGLESGL11VBOImageFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESGL11VBOImageFactory__m_getInstance_3__pOOO%(this%, p_image%, p_bitmapFactory%, p_textureFactory%)
    Local l_image%, l_bitmapFactory%, l_textureFactory%
    l_image = p_image
    l_bitmapFactory = p_bitmapFactory
    l_textureFactory = p_textureFactory
    Return OpenGLESGL10Image__new_3(l_image, l_bitmapFactory, l_textureFactory)
    Return 0
    Return 0
End Function

