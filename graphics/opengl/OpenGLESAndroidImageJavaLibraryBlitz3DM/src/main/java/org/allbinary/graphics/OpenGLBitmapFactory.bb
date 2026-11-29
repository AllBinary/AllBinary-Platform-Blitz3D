; jpackage org.allbinary.graphics
; jclass OpenGLBitmapFactory extends PlatformBitmapBaseFactory
; jfield OpenGLBitmapFactory ARGB_8888
Global OpenGLBitmapFactory__sinit% = 0
Global OpenGLBitmapFactory__sv_instance% = 0
Function OpenGLBitmapFactory__sget_instance%()
    OpenGLBitmapFactory__clinit()
    Return OpenGLBitmapFactory__sv_instance
    Return 0
End Function
Function OpenGLBitmapFactory__sset_instance%(v%)
    OpenGLBitmapFactory__clinit()
    OpenGLBitmapFactory__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLBitmapFactory__clinit%()
    If (OpenGLBitmapFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLBitmapFactory__sinit = 1
    PlatformBitmapBaseFactory__clinit()
    OpenGLBitmapFactory__sv_instance = OpenGLBitmapFactory__new_0()
    Return 0
    Return 0
End Function
Function OpenGLBitmapFactory__initFields%(this%)
    OpenGLBitmapFactory__uset_ARGB_8888(this, OpenGLBitmapConfig__new_1(jgetf_ARGB_8888(Bitmap__sget_Config())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLBitmapFactory__init_0%(this%)
    PlatformBitmapBaseFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLBitmapFactory__initFields(this)
    Return 0
End Function
Function OpenGLBitmapFactory__new_0%()
    Local this%
    OpenGLBitmapFactory__clinit()
    this = jnew(jcid_OpenGLBitmapFactory, jsize_OpenGLBitmapFactory)
    OpenGLBitmapFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLBitmapFactory__s_getInstance_0%()
    OpenGLBitmapFactory__clinit()
    Return OpenGLBitmapFactory__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLBitmapFactory__m_createBitmap_3__pIIO%(this%, p_width%, p_height%, p_config%)
    Local l_width%, l_height%, l_config%
    l_width = p_width
    l_height = p_height
    l_config = p_config
    Return OpenGLBitmap__new_1(Bitmap__s_createBitmap_3__hIIU(l_width, l_height, jgetf_bitmapConfig(l_config)))
    Return 0
    Return 0
End Function
Function OpenGLBitmapFactory__m_decodeStream_1__pO%(this%, p_inputStream%)
    Local l_inputStream%
    l_inputStream = p_inputStream
    Return OpenGLBitmap__new_1(BitmapFactory__s_decodeStream_1__hO(l_inputStream))
    Return 0
    Return 0
End Function
Function OpenGLBitmapFactory__m_createBitmap_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    Return OpenGLBitmap__new_1(jm_getBitmap_0((l_image)))
    Return 0
    Return 0
End Function

