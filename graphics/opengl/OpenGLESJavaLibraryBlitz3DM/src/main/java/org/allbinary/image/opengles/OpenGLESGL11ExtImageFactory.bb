; jpackage org.allbinary.image.opengles
; jclass OpenGLESGL11ExtImageFactory extends OpenGLImageFactory
Global OpenGLESGL11ExtImageFactory__sinit% = 0
Function OpenGLESGL11ExtImageFactory__clinit%()
    If (OpenGLESGL11ExtImageFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESGL11ExtImageFactory__sinit = 1
    OpenGLImageFactory__clinit()
    Return 0
    Return 0
End Function
Function OpenGLESGL11ExtImageFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLESGL11ExtImageFactory__init_0%(this%)
    OpenGLImageFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESGL11ExtImageFactory__initFields(this)
    Return 0
End Function
Function OpenGLESGL11ExtImageFactory__new_0%()
    Local this%
    OpenGLESGL11ExtImageFactory__clinit()
    this = jnew(jcid_OpenGLESGL11ExtImageFactory, jsize_OpenGLESGL11ExtImageFactory)
    OpenGLESGL11ExtImageFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESGL11ExtImageFactory__m_getInstance_3__pOOO%(this%, p_image%, p_bitmapFactory%, p_textureFactory%)
    Local l_image%, l_bitmapFactory%, l_textureFactory%
    l_image = p_image
    l_bitmapFactory = p_bitmapFactory
    l_textureFactory = p_textureFactory
    Return OpenGLESGL11ExtImage__new_3(l_image, l_bitmapFactory, l_textureFactory)
    Return 0
    Return 0
End Function

