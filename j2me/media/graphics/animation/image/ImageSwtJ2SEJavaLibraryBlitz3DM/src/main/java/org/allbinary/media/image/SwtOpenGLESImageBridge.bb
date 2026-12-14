; jpackage org.allbinary.media.image
; jclass SwtOpenGLESImageBridge extends Object
Global SwtOpenGLESImageBridge__sinit% = 0
Function SwtOpenGLESImageBridge__clinit%()
    If (SwtOpenGLESImageBridge__sinit <> 0) Then
        Return 0
    EndIf
    SwtOpenGLESImageBridge__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SwtOpenGLESImageBridge__initFields%(this%)
    Return 0
    Return 0
End Function
Function SwtOpenGLESImageBridge__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SwtOpenGLESImageBridge__initFields(this)
    Return 0
    Return 0
End Function
Function SwtOpenGLESImageBridge__new_0%()
    Local this%
    SwtOpenGLESImageBridge__clinit()
    this = jnew(jcid_SwtOpenGLESImageBridge, jsize_SwtOpenGLESImageBridge)
    SwtOpenGLESImageBridge__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SwtOpenGLESImageBridge__s_addImage_2__pOO%(p_util%, p_image%)
    Local l_util%, l_image%
    SwtOpenGLESImageBridge__clinit()
    l_util = p_util
    l_image = p_image
    Return jm_addImage_1__hO__xImage(l_util, l_image)
    Return 0
    Return 0
End Function
Function SwtOpenGLESImageBridge__s_isCustomScaling_2__pOO%(p_util%, p_image%)
    Local l_util%, l_image%
    SwtOpenGLESImageBridge__clinit()
    l_util = p_util
    l_image = p_image
    Return jm_isCustomScaling_1__hO__xImage(l_util, l_image)
    Return 0
    Return 0
End Function
Function SwtOpenGLESImageBridge__s_getOpenGLESImage_1__pO%(p_image%)
    Local l_image%
    SwtOpenGLESImageBridge__clinit()
    l_image = p_image
    Return l_image
    Return 0
    Return 0
End Function
Function SwtOpenGLESImageBridge__s_getBitmapImage_1__pO%(p_image%)
    Local l_image%
    SwtOpenGLESImageBridge__clinit()
    l_image = p_image
    Return jm_getImage_0(jgetf_openGLBitmap(l_image))
    Return 0
    Return 0
End Function
Function SwtOpenGLESImageBridge__s_asImage_1__pO%(p_image%)
    Local l_image%
    SwtOpenGLESImageBridge__clinit()
    l_image = p_image
    Return l_image
    Return 0
    Return 0
End Function

